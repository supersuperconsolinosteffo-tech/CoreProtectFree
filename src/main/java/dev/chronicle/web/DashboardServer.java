package dev.chronicle.web;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import dev.chronicle.config.ChronicleConfig;
import dev.chronicle.metrics.MetricsService;
import dev.chronicle.model.Category;
import dev.chronicle.query.EventRow;
import dev.chronicle.query.QuerySpec;
import dev.chronicle.recovery.OperationJournal;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import org.bukkit.plugin.Plugin;

/**
 * Optional, read-only web dashboard. Disabled by default.
 *
 * <p><b>Security model.</b> The dashboard exposes no destructive endpoint at all: it can
 * read status, operations and history, and nothing else. Rollback, purge and restore stay
 * on the in-game command surface where Minecraft permissions apply. That is a deliberate
 * design decision, not an omission — an HTTP surface that can rewrite the world would need
 * a full account and permission system to be safe.</p>
 *
 * <ul>
 *   <li>Refuses to start without a token of at least 24 characters.</li>
 *   <li>Constant-time token comparison; per-IP login throttling with lockout.</li>
 *   <li>Random 256-bit session ids in {@code HttpOnly}, {@code SameSite=Strict} cookies,
 *       with idle expiry.</li>
 *   <li>Per-IP request rate limiting.</li>
 *   <li>Double-submit CSRF token required on every POST, including logout.</li>
 *   <li>Security headers: CSP with no inline scripts, {@code X-Frame-Options: DENY},
 *       {@code X-Content-Type-Options: nosniff}, {@code Referrer-Policy: no-referrer}.</li>
 *   <li>All rendered values HTML-escaped; no user text is ever interpolated as markup.</li>
 * </ul>
 *
 * <p>Bind address defaults to loopback. Exposing it publicly additionally requires TLS in
 * front of it, which the documentation states plainly.</p>
 */
public final class DashboardServer {

    private static final long SESSION_IDLE_MS = 30L * 60 * 1000;
    private static final int MAX_LOGIN_FAILURES = 5;
    private static final long LOGIN_WINDOW_MS = 5L * 60 * 1000;

    private final Plugin plugin;
    private final ChronicleConfig config;
    private final MetricsService metrics;
    private final OperationJournal journal;
    private final SecureRandom random = new SecureRandom();
    private final Map<String, Session> sessions = new ConcurrentHashMap<>();
    private final Map<String, RateWindow> rates = new ConcurrentHashMap<>();
    private final Map<String, LoginAttempts> loginAttempts = new ConcurrentHashMap<>();

    private HttpServer server;
    private volatile boolean running;

    /** One authenticated browser session. */
    private static final class Session {
        final String csrf;
        final long createdAt;
        volatile long lastSeen;

        Session(String csrf, long createdAt) {
            this.csrf = csrf;
            this.createdAt = createdAt;
            this.lastSeen = createdAt;
        }

        String csrf() {
            return csrf;
        }
    }

    private static final class RateWindow {
        long windowStart;
        int count;
    }

    private static final class LoginAttempts {
        long windowStart;
        int failures;
    }

    public DashboardServer(Plugin plugin, ChronicleConfig config, MetricsService metrics,
                           OperationJournal journal) {
        this.plugin = plugin;
        this.config = config;
        this.metrics = metrics;
        this.journal = journal;
    }

    public boolean isRunning() {
        return running;
    }

    public void start() {
        if (config.dashboardToken == null || config.dashboardToken.length() < 24) {
            plugin.getLogger().severe("dashboard.enabled is true but dashboard.token is missing "
                    + "or shorter than 24 characters; the dashboard will NOT start. Generate one "
                    + "with: openssl rand -hex 32");
            return;
        }
        try {
            server = HttpServer.create(new InetSocketAddress(config.dashboardBind,
                    config.dashboardPort), 16);
            server.createContext("/", this::handle);
            server.setExecutor(Executors.newFixedThreadPool(2, runnable -> {
                Thread t = new Thread(runnable, "Chronicle-Dashboard");
                t.setDaemon(true);
                return t;
            }));
            server.start();
            running = true;
            plugin.getLogger().info("Read-only dashboard listening on " + config.dashboardBind
                    + ":" + config.dashboardPort + " (no destructive endpoints; token required)");
        } catch (IOException e) {
            plugin.getLogger().severe("dashboard failed to start: " + e.getMessage());
        }
    }

    public void stop() {
        running = false;
        sessions.clear();
        if (server != null) {
            server.stop(0);
            server = null;
        }
    }

    public int activeSessions() {
        purgeExpired();
        return sessions.size();
    }

    // ------------------------------------------------------------------ routing

    private void handle(HttpExchange exchange) throws IOException {
        try {
            String ip = exchange.getRemoteAddress().getAddress().getHostAddress();
            if (!allowRequest(ip)) {
                respond(exchange, 429, "text/plain", "rate limit exceeded");
                return;
            }
            exchange.getResponseHeaders().add("X-Content-Type-Options", "nosniff");
            exchange.getResponseHeaders().add("X-Frame-Options", "DENY");
            exchange.getResponseHeaders().add("Referrer-Policy", "no-referrer");
            exchange.getResponseHeaders().add("Content-Security-Policy",
                    "default-src 'none'; style-src 'unsafe-inline'; form-action 'self';"
                            + " frame-ancestors 'none'");
            exchange.getResponseHeaders().add("Cache-Control", "no-store");

            String path = exchange.getRequestURI().getPath();
            String method = exchange.getRequestMethod();
            if ("GET".equals(method) && ("/".equals(path) || "/index.html".equals(path))) {
                serveIndex(exchange, ip);
                return;
            }
            if ("POST".equals(method) && "/login".equals(path)) {
                handleLogin(exchange, ip);
                return;
            }
            Session session = authenticate(exchange);
            if (session == null) {
                respond(exchange, 401, "application/json", "{\"error\":\"unauthorized\"}");
                return;
            }
            if ("POST".equals(method)) {
                if (!verifyCsrf(exchange, session)) {
                    respond(exchange, 403, "application/json", "{\"error\":\"csrf\"}");
                    return;
                }
                if ("/logout".equals(path)) {
                    String id = sessionId(exchange);
                    if (id != null) {
                        sessions.remove(id);
                    }
                    respond(exchange, 200, "application/json", "{\"ok\":true}");
                    return;
                }
                respond(exchange, 404, "application/json", "{\"error\":\"not found\"}");
                return;
            }
            if (!"GET".equals(method)) {
                respond(exchange, 405, "application/json", "{\"error\":\"method not allowed\"}");
                return;
            }
            switch (path) {
                case "/api/status" -> respond(exchange, 200, "application/json", statusJson());
                case "/api/operations" -> respond(exchange, 200, "application/json",
                        operationsJson());
                case "/api/query" -> respond(exchange, 200, "application/json",
                        queryJson(exchange));
                case "/api/session" -> respond(exchange, 200, "application/json",
                        "{\"csrf\":\"" + session.csrf() + "\"}");
                default -> respond(exchange, 404, "application/json", "{\"error\":\"not found\"}");
            }
        } catch (Throwable t) {
            plugin.getLogger().warning("dashboard request failed: " + t);
            respond(exchange, 500, "application/json", "{\"error\":\"internal\"}");
        } finally {
            exchange.close();
        }
    }

    private void serveIndex(HttpExchange exchange, String ip) throws IOException {
        Session session = authenticate(exchange);
        if (session == null) {
            respond(exchange, 200, "text/html; charset=utf-8", loginPage());
            return;
        }
        respond(exchange, 200, "text/html; charset=utf-8", dashboardPage(session));
    }

    private void handleLogin(HttpExchange exchange, String ip) throws IOException {
        LoginAttempts attempts = loginAttempts.computeIfAbsent(ip, k -> new LoginAttempts());
        long now = System.currentTimeMillis();
        synchronized (attempts) {
            if (now - attempts.windowStart > LOGIN_WINDOW_MS) {
                attempts.windowStart = now;
                attempts.failures = 0;
            }
            if (attempts.failures >= MAX_LOGIN_FAILURES) {
                respond(exchange, 429, "text/plain", "too many failed attempts; wait 5 minutes");
                return;
            }
        }
        Map<String, String> form = readForm(exchange);
        String token = form.getOrDefault("token", "");
        if (!constantTimeEquals(token, config.dashboardToken)) {
            synchronized (attempts) {
                attempts.failures++;
            }
            plugin.getLogger().warning("dashboard login failure from " + ip);
            respond(exchange, 401, "text/html; charset=utf-8",
                    loginPage("Invalid token."));
            return;
        }
        synchronized (attempts) {
            attempts.failures = 0;
        }
        String id = randomHex(32);
        String csrf = randomHex(32);
        sessions.put(id, new Session(csrf, now));
        exchange.getResponseHeaders().add("Set-Cookie",
                "chronicle_session=" + id + "; Path=/; HttpOnly; SameSite=Strict; Max-Age=1800");
        exchange.getResponseHeaders().add("Location", "/");
        respond(exchange, 303, "text/plain", "logged in");
    }

    private Session authenticate(HttpExchange exchange) {
        String id = sessionId(exchange);
        if (id == null) {
            return null;
        }
        Session session = sessions.get(id);
        if (session == null) {
            return null;
        }
        long now = System.currentTimeMillis();
        if (now - session.lastSeen > SESSION_IDLE_MS) {
            sessions.remove(id);
            return null;
        }
        session.lastSeen = now;
        return session;
    }

    private String sessionId(HttpExchange exchange) {
        List<String> cookies = exchange.getRequestHeaders().get("Cookie");
        if (cookies == null) {
            return null;
        }
        for (String header : cookies) {
            for (String part : header.split(";")) {
                String trimmed = part.trim();
                if (trimmed.startsWith("chronicle_session=")) {
                    String value = trimmed.substring("chronicle_session=".length());
                    return value.matches("[0-9a-f]{64}") ? value : null;
                }
            }
        }
        return null;
    }

    private boolean verifyCsrf(HttpExchange exchange, Session session) throws IOException {
        String header = exchange.getRequestHeaders().getFirst("X-CSRF-Token");
        String candidate = header;
        if (candidate == null) {
            candidate = readForm(exchange).getOrDefault("csrf", "");
        }
        return constantTimeEquals(candidate, session.csrf());
    }

    private boolean allowRequest(String ip) {
        long now = System.currentTimeMillis();
        RateWindow window = rates.computeIfAbsent(ip, k -> new RateWindow());
        synchronized (window) {
            if (now - window.windowStart > 60_000L) {
                window.windowStart = now;
                window.count = 0;
            }
            window.count++;
            return window.count <= Math.max(10, config.dashboardRateLimit);
        }
    }

    private void purgeExpired() {
        long now = System.currentTimeMillis();
        sessions.entrySet().removeIf(e -> now - e.getValue().lastSeen > SESSION_IDLE_MS);
    }

    // ------------------------------------------------------------------ payloads

    private String statusJson() {
        var snapshot = metrics.snapshot();
        StringBuilder sb = new StringBuilder(512);
        sb.append('{');
        field(sb, "version", plugin.getDescription().getVersion()).append(',');
        field(sb, "backend", config.databaseType).append(',');
        field(sb, "server", config.serverId).append(',');
        num(sb, "uptimeMs", snapshot.uptimeMs()).append(',');
        num(sb, "submitted", snapshot.submitted()).append(',');
        num(sb, "written", snapshot.written()).append(',');
        num(sb, "dropped", snapshot.dropped()).append(',');
        num(sb, "spilled", snapshot.spilled()).append(',');
        num(sb, "queueDepth", snapshot.queueDepth()).append(',');
        num(sb, "eventsPerSecond", (long) snapshot.eventsPerSecond()).append(',');
        num(sb, "lastBatchMs", (long) snapshot.lastBatchMs()).append(',');
        num(sb, "heapUsedMb", snapshot.heapUsedMb()).append(',');
        sb.append("\"categories\":{");
        boolean first = true;
        for (Map.Entry<Category, Long> entry : snapshot.byCategory().entrySet()) {
            if (!first) {
                sb.append(',');
            }
            first = false;
            sb.append('"').append(entry.getKey().key).append("\":").append(entry.getValue());
        }
        sb.append("}}");
        return sb.toString();
    }

    private String operationsJson() {
        List<OperationJournal.Operation> ops = journal.recent(50);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < ops.size(); i++) {
            OperationJournal.Operation op = ops.get(i);
            if (i > 0) {
                sb.append(',');
            }
            sb.append('{');
            num(sb, "id", op.id()).append(',');
            field(sb, "uuid", op.uuid()).append(',');
            field(sb, "kind", op.kind()).append(',');
            field(sb, "actor", op.actor()).append(',');
            field(sb, "state", op.state()).append(',');
            num(sb, "applied", op.applied()).append(',');
            num(sb, "skipped", op.skipped()).append(',');
            num(sb, "created", op.created());
            sb.append('}');
        }
        return sb.append(']').toString();
    }

    private String queryJson(HttpExchange exchange) {
        Map<String, String> params = parseQuery(exchange.getRequestURI().getRawQuery());
        QuerySpec spec = new QuerySpec();
        spec.limit = Math.min(100, Math.max(1, intOr(params.get("limit"), 25)));
        spec.offset = Math.max(0, intOr(params.get("offset"), 0));
        String actor = params.get("actor");
        if (actor != null && !actor.isBlank()) {
            spec.actors.add(actor);
        }
        String world = params.get("world");
        if (world != null && !world.isBlank()) {
            spec.world = world;
        }
        Category category = Category.parse(params.getOrDefault("category", ""));
        if (category != null) {
            spec.categories.add(category);
        }
        long hours = Math.min(24L * 365, Math.max(1, intOr(params.get("hours"), 24)));
        spec.timeTo = System.currentTimeMillis();
        spec.timeFrom = spec.timeTo - hours * 3_600_000L;
        List<EventRow> rows;
        try {
            rows = ((dev.chronicle.ChroniclePlugin) plugin).eventStore().query(spec);
        } catch (Throwable t) {
            return "{\"error\":\"query failed\"}";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < rows.size(); i++) {
            EventRow row = rows.get(i);
            if (i > 0) {
                sb.append(',');
            }
            sb.append('{');
            num(sb, "id", row.id()).append(',');
            num(sb, "time", row.time()).append(',');
            field(sb, "actor", row.actorName()).append(',');
            field(sb, "world", row.worldName()).append(',');
            num(sb, "x", row.x()).append(',');
            num(sb, "y", row.y()).append(',');
            num(sb, "z", row.z()).append(',');
            field(sb, "category", row.category().key).append(',');
            field(sb, "action", row.action().key).append(',');
            field(sb, "before", row.matBefore()).append(',');
            field(sb, "after", row.matAfter()).append(',');
            num(sb, "amount", row.amount());
            sb.append('}');
        }
        return sb.append(']').toString();
    }

    // ------------------------------------------------------------------ pages

    private String loginPage() {
        return loginPage(null);
    }

    private String loginPage(String error) {
        return "<!doctype html><html lang=\"en\"><head><meta charset=\"utf-8\">"
                + "<title>Chronicle</title><style>" + STYLE + "</style></head><body>"
                + "<main><h1>Chronicle</h1><p class=\"muted\">Read-only investigation dashboard."
                + " No world-modifying action is available here.</p>"
                + (error == null ? "" : "<p class=\"error\">" + escape(error) + "</p>")
                + "<form method=\"post\" action=\"/login\">"
                + "<label for=\"token\">Access token</label>"
                + "<input id=\"token\" name=\"token\" type=\"password\" autocomplete=\"off\""
                + " required minlength=\"24\">"
                + "<button type=\"submit\">Sign in</button></form></main></body></html>";
    }

    private String dashboardPage(Session session) {
        var snapshot = metrics.snapshot();
        StringBuilder sb = new StringBuilder(2048);
        sb.append("<!doctype html><html lang=\"en\"><head><meta charset=\"utf-8\">")
                .append("<title>Chronicle</title><style>").append(STYLE)
                .append("</style></head><body><main><h1>Chronicle</h1>")
                .append("<p class=\"muted\">Read-only view. Rollback, restore and purge are")
                .append(" only available in-game, where Minecraft permissions apply.</p>")
                .append("<h2>Pipeline</h2><table>");
        row(sb, "Version", plugin.getDescription().getVersion());
        row(sb, "Backend", config.databaseType);
        row(sb, "Server id", config.serverId);
        row(sb, "Uptime", (snapshot.uptimeMs() / 1000) + "s");
        row(sb, "Submitted", String.valueOf(snapshot.submitted()));
        row(sb, "Written", String.valueOf(snapshot.written()));
        row(sb, "Queue depth", String.valueOf(snapshot.queueDepth()));
        row(sb, "Spilled", String.valueOf(snapshot.spilled()));
        row(sb, "Dropped", String.valueOf(snapshot.dropped()));
        row(sb, "Events/s", String.valueOf((long) snapshot.eventsPerSecond()));
        row(sb, "Last batch", snapshot.lastBatchMs() + " ms");
        row(sb, "Heap", snapshot.heapUsedMb() + " / " + snapshot.heapMaxMb() + " MB");
        sb.append("</table><h2>Recent operations</h2><table><tr><th>Id</th><th>Kind</th>")
                .append("<th>Actor</th><th>State</th><th>Applied</th><th>Skipped</th></tr>");
        for (OperationJournal.Operation op : journal.recent(20)) {
            sb.append("<tr><td>").append(op.id()).append("</td><td>")
                    .append(escape(op.kind())).append("</td><td>")
                    .append(escape(op.actor())).append("</td><td>")
                    .append(escape(op.state())).append("</td><td>")
                    .append(op.applied()).append("</td><td>")
                    .append(op.skipped()).append("</td></tr>");
        }
        sb.append("</table><h2>API</h2><p class=\"muted\">Authenticated JSON endpoints:")
                .append(" <code>/api/status</code>, <code>/api/operations</code>,")
                .append(" <code>/api/query?actor=&amp;world=&amp;category=&amp;hours=</code>.")
                .append(" POST requires the <code>X-CSRF-Token</code> header.</p>")
                .append("<form method=\"post\" action=\"/logout\">")
                .append("<input type=\"hidden\" name=\"csrf\" value=\"")
                .append(escape(session.csrf())).append("\">")
                .append("<button type=\"submit\">Sign out</button></form>")
                .append("</main></body></html>");
        return sb.toString();
    }

    private static final String STYLE =
            "body{font-family:system-ui,sans-serif;background:#12141a;color:#e6e8ef;margin:0;"
            + "padding:2rem}main{max-width:60rem;margin:0 auto}h1{font-size:1.6rem}"
            + "h2{font-size:1.1rem;margin-top:2rem}table{border-collapse:collapse;width:100%}"
            + "td,th{border-bottom:1px solid #2a2f3a;padding:.4rem .6rem;text-align:left;"
            + "font-size:.9rem}input{display:block;width:100%;padding:.6rem;margin:.5rem 0 1rem;"
            + "background:#1b1f27;border:1px solid #2a2f3a;color:#e6e8ef;border-radius:.3rem}"
            + "button{padding:.6rem 1.2rem;background:#3b82f6;color:#fff;border:0;"
            + "border-radius:.3rem;cursor:pointer}.muted{color:#9aa3b2;font-size:.85rem}"
            + ".error{color:#f87171}code{background:#1b1f27;padding:.1rem .3rem;"
            + "border-radius:.2rem}";

    private static void row(StringBuilder sb, String label, String value) {
        sb.append("<tr><td>").append(escape(label)).append("</td><td>")
                .append(escape(value)).append("</td></tr>");
    }

    // ------------------------------------------------------------------ utilities

    private static StringBuilder field(StringBuilder sb, String key, String value) {
        sb.append('"').append(key).append("\":\"").append(jsonEscape(value)).append('"');
        return sb;
    }

    private static StringBuilder num(StringBuilder sb, String key, long value) {
        sb.append('"').append(key).append("\":").append(value);
        return sb;
    }

    private static String jsonEscape(String value) {
        if (value == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(value.length() + 8);
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> {
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }

    private static boolean constantTimeEquals(String a, String b) {
        if (a == null || b == null) {
            return false;
        }
        return MessageDigest.isEqual(a.getBytes(StandardCharsets.UTF_8),
                b.getBytes(StandardCharsets.UTF_8));
    }

    private String randomHex(int bytes) {
        byte[] buffer = new byte[bytes];
        random.nextBytes(buffer);
        return HexFormat.of().formatHex(buffer);
    }

    private static Map<String, String> readForm(HttpExchange exchange) throws IOException {
        byte[] body = exchange.getRequestBody().readAllBytes();
        if (body.length > 8192) {
            return Map.of();
        }
        return parseQuery(new String(body, StandardCharsets.UTF_8));
    }

    private static Map<String, String> parseQuery(String raw) {
        Map<String, String> out = new HashMap<>();
        if (raw == null || raw.isEmpty()) {
            return out;
        }
        for (String pair : raw.split("&")) {
            int eq = pair.indexOf('=');
            if (eq <= 0) {
                continue;
            }
            String key = URLDecoder.decode(pair.substring(0, eq), StandardCharsets.UTF_8);
            String value = URLDecoder.decode(pair.substring(eq + 1), StandardCharsets.UTF_8);
            out.put(key, value);
        }
        return out;
    }

    private static int intOr(String value, int fallback) {
        try {
            return Integer.parseInt(value);
        } catch (RuntimeException e) {
            return fallback;
        }
    }

    private static void respond(HttpExchange exchange, int code, String contentType, String body)
            throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", contentType);
        exchange.sendResponseHeaders(code, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }

    /** Exposed for tests: verifies the token gate without opening a socket. */
    public boolean tokenAcceptable() {
        return config.dashboardToken != null && config.dashboardToken.length() >= 24;
    }

    /** Exposed for tests: session table size after expiry pruning. */
    public List<String> sessionIds() {
        purgeExpired();
        return new ArrayList<>(sessions.keySet());
    }
}
