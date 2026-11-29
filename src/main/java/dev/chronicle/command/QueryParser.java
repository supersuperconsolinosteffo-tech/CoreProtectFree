package dev.chronicle.command;

import dev.chronicle.model.Action;
import dev.chronicle.model.Category;
import dev.chronicle.query.QuerySpec;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Parses the familiar CoreProtect query grammar into a {@link QuerySpec}.
 *
 * <p>Supports {@code u: t: r: a: i: e: f:} parameters, bare player names, page numbers and
 * {@code #hashtags}. Keeping the grammar familiar is deliberate: administrators migrating
 * from CoreProtect should not have to relearn investigation workflows.</p>
 */
public final class QueryParser {

    /** Parse outcome: the spec plus the modifiers that control execution. */
    public static final class Parsed {
        public final QuerySpec spec = new QuerySpec();
        public final List<String> hashtags = new ArrayList<>();
        public boolean preview;
        public boolean count;
        public boolean summary;
        public boolean verbose;
        public boolean silent;
        public boolean confirm;
        public boolean global;
        public boolean worldEdit;
        public String conflictPolicy;
        public Integer page;
        public Integer pageSize;
        public String namedQuery;
        public final List<String> errors = new ArrayList<>();
        public boolean anyFilter;
    }

    private final int maxRadius;
    private final int defaultLimit;

    public QueryParser(int maxRadius, int defaultLimit) {
        this.maxRadius = maxRadius;
        this.defaultLimit = defaultLimit;
    }

    public Parsed parse(String[] args, CommandSender sender) {
        Parsed p = new Parsed();
        p.spec.limit = defaultLimit;
        Location origin = sender instanceof Player player ? player.getLocation() : null;
        if (origin != null) {
            p.spec.world = origin.getWorld().getName();
            p.spec.centerX = origin.getBlockX();
            p.spec.centerY = origin.getBlockY();
            p.spec.centerZ = origin.getBlockZ();
        }
        boolean first = true;
        for (String raw : args) {
            if (raw == null || raw.isBlank()) {
                continue;
            }
            String arg = raw.trim();
            if (arg.startsWith("#")) {
                String tag = arg.substring(1).toLowerCase(Locale.ROOT);
                p.hashtags.add(tag);
                switch (tag) {
                    case "preview" -> p.preview = true;
                    case "count" -> p.count = true;
                    case "summary" -> p.summary = true;
                    case "verbose" -> p.verbose = true;
                    case "silent" -> p.silent = true;
                    case "confirm" -> p.confirm = true;
                    case "global" -> p.global = true;
                    case "overwrite", "abort", "skip" -> p.conflictPolicy = tag;
                    default -> p.errors.add("unknown hashtag: #" + tag);
                }
                continue;
            }
            int colon = arg.indexOf(':');
            if (colon <= 0) {
                // Bare token: a page number, or a player name.
                if (arg.matches("\\d+(?::\\d+)?")) {
                    String[] parts = arg.split(":");
                    p.page = Integer.parseInt(parts[0]);
                    continue;
                }
                if (first) {
                    p.spec.actors.add(arg);
                    p.anyFilter = true;
                    first = false;
                    continue;
                }
                p.errors.add("unrecognised argument: " + arg);
                continue;
            }
            first = false;
            String key = arg.substring(0, colon).toLowerCase(Locale.ROOT);
            String value = arg.substring(colon + 1);
            switch (key) {
                case "u", "user", "p", "player" -> {
                    for (String token : split(value)) {
                        if (token.startsWith("#")) {
                            p.spec.actors.add(token);
                        } else if (token.matches("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}"
                                + "-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}")
                                || token.matches("[0-9a-fA-F]{32}")) {
                            p.spec.actorUuids.add(normaliseUuid(token));
                        } else {
                            p.spec.actors.add(token);
                        }
                    }
                    p.anyFilter = true;
                }
                case "t", "time" -> {
                    try {
                        TimeParser.Window w = TimeParser.parse(value, System.currentTimeMillis());
                        p.spec.timeFrom = w.from();
                        p.spec.timeTo = w.to();
                        p.anyFilter = true;
                    } catch (IllegalArgumentException e) {
                        p.errors.add(e.getMessage());
                    }
                }
                case "r", "radius" -> parseRadius(p, value, origin);
                case "a", "action" -> parseActions(p, value);
                case "i", "include" -> {
                    for (String token : split(value)) {
                        Material m = Material.matchMaterial(token);
                        if (m != null) {
                            p.spec.includeMaterials.add(m.getKey().toString());
                        } else {
                            p.spec.includeMaterials.add(normaliseMaterial(token));
                        }
                    }
                    p.anyFilter = true;
                }
                case "e", "exclude" -> {
                    for (String token : split(value)) {
                        if (token.startsWith("#")) {
                            p.spec.excludeActors.add(token);
                        } else {
                            Material m = Material.matchMaterial(token);
                            p.spec.excludeMaterials.add(m != null ? m.getKey().toString()
                                    : normaliseMaterial(token));
                        }
                    }
                    p.anyFilter = true;
                }
                case "f", "filter" -> {
                    for (String token : split(value)) {
                        if (token.startsWith("-")) {
                            p.spec.textExcludePrefixes.add(token.substring(1));
                        } else {
                            p.spec.textIncludePrefixes.add(token);
                        }
                    }
                    p.anyFilter = true;
                }
                case "w", "world" -> {
                    p.spec.world = value;
                    p.anyFilter = true;
                }
                case "s", "server" -> {
                    p.spec.server = value;
                    p.anyFilter = true;
                }
                case "l", "limit" -> {
                    try {
                        p.spec.limit = Integer.parseInt(value);
                    } catch (NumberFormatException e) {
                        p.errors.add("invalid limit: " + value);
                    }
                }
                case "q", "query" -> p.namedQuery = value;
                case "op", "operation" -> {
                    try {
                        p.spec.operationId = Long.parseLong(value);
                        p.anyFilter = true;
                    } catch (NumberFormatException e) {
                        p.errors.add("invalid operation id: " + value);
                    }
                }
                default -> p.errors.add("unknown parameter: " + key + ":");
            }
        }
        if (p.global) {
            p.spec.radius = null;
            p.spec.world = null;
            p.spec.box = null;
        }
        return p;
    }

    private void parseRadius(Parsed p, String value, Location origin) {
        String v = value.toLowerCase(Locale.ROOT);
        if (v.startsWith("#")) {
            String token = v.substring(1);
            switch (token) {
                case "global", "all" -> {
                    p.global = true;
                    p.spec.radius = null;
                    p.spec.world = null;
                }
                case "worldedit", "we" -> p.worldEdit = true;
                default -> {
                    p.spec.world = value.substring(1);
                    p.spec.radius = null;
                }
            }
            p.anyFilter = true;
            return;
        }
        if (origin == null) {
            p.errors.add("a numeric radius requires an in-game position");
            return;
        }
        try {
            String[] parts = v.split("x");
            int radius = Integer.parseInt(parts[0]);
            if (radius < 0 || radius > maxRadius) {
                p.errors.add("radius must be between 0 and " + maxRadius);
                return;
            }
            p.spec.radius = radius;
            p.spec.radiusY = parts.length > 1 ? Integer.parseInt(parts[1]) : radius;
            p.spec.centerX = origin.getBlockX();
            p.spec.centerY = origin.getBlockY();
            p.spec.centerZ = origin.getBlockZ();
            p.spec.world = origin.getWorld().getName();
            p.anyFilter = true;
        } catch (NumberFormatException e) {
            p.errors.add("invalid radius: " + value);
        }
    }

    private void parseActions(Parsed p, String value) {
        for (String token : split(value)) {
            String t = token.toLowerCase(Locale.ROOT);
            boolean plus = t.startsWith("+");
            boolean minus = t.startsWith("-");
            String base = plus || minus ? t.substring(1) : t;
            Category category = Category.parse(base);
            if (category == null) {
                p.errors.add("unknown action: " + token);
                continue;
            }
            p.spec.categories.add(category);
            switch (base) {
                case "block" -> {
                    if (plus) {
                        p.spec.actions.add(Action.PLACE);
                    } else if (minus) {
                        p.spec.actions.add(Action.BREAK);
                    }
                }
                case "container", "inventory", "item" -> {
                    if (plus) {
                        p.spec.actions.add(Action.ADD);
                    } else if (minus) {
                        p.spec.actions.add(Action.REMOVE);
                    }
                }
                case "kill" -> p.spec.actions.add(Action.KILL);
                case "spawn" -> p.spec.actions.add(Action.SPAWN);
                case "session", "login", "logout" -> {
                    if (plus || base.equals("login")) {
                        p.spec.actions.add(Action.LOGIN);
                    } else if (minus || base.equals("logout")) {
                        p.spec.actions.add(Action.LOGOUT);
                    }
                }
                default -> {
                    // Category-only filter.
                }
            }
            p.anyFilter = true;
        }
    }

    private static List<String> split(String value) {
        List<String> out = new ArrayList<>();
        for (String s : value.split(",")) {
            String t = s.trim();
            if (!t.isEmpty()) {
                out.add(t);
            }
        }
        return out;
    }

    private static String normaliseMaterial(String token) {
        String t = token.toLowerCase(Locale.ROOT);
        return t.contains(":") ? t : "minecraft:" + t;
    }

    private static String normaliseUuid(String token) {
        if (token.contains("-")) {
            return token.toLowerCase(Locale.ROOT);
        }
        return token.replaceFirst(
                "(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5")
                .toLowerCase(Locale.ROOT);
    }
}
