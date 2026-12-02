package dev.chronicle.command;

import dev.chronicle.ChroniclePlugin;
import dev.chronicle.i18n.Messages;
import dev.chronicle.model.Category;
import dev.chronicle.query.EventRow;
import dev.chronicle.query.QuerySpec;
import dev.chronicle.recovery.ConflictPolicy;
import dev.chronicle.recovery.OperationJournal;
import dev.chronicle.recovery.PlannedChange;
import dev.chronicle.recovery.RecoveryPlan;
import dev.chronicle.recovery.RecoveryTask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

/**
 * The {@code /chronicle} command surface.
 *
 * <p>Query grammar intentionally mirrors CoreProtect so existing operational habits keep
 * working. Permissions are granular: being able to look something up never implies being
 * able to change the world, and destructive operations require both a dedicated permission
 * and, above a configurable size, an explicit confirmation.</p>
 */
public final class ChronicleCommand implements CommandExecutor, TabCompleter {

    private static final List<String> SUBCOMMANDS = List.of(
            "help", "inspect", "lookup", "rollback", "restore", "undo", "resume", "history", "operations",
            "cancel", "status", "reload", "purge", "verify", "heatmap", "top", "checkpoint",
            "save", "saved", "page", "near", "migrate", "gui", "version", "perf");

    private static final List<String> PARAM_KEYS =
            List.of("u:", "t:", "r:", "a:", "i:", "e:", "f:", "w:", "s:", "l:", "op:", "q:");
    private static final List<String> HASHTAGS =
            List.of("#preview", "#count", "#summary", "#verbose", "#silent", "#confirm",
                    "#global", "#skip", "#abort", "#overwrite");
    private static final List<String> ACTIONS =
            List.of("block", "+block", "-block", "container", "+container", "-container",
                    "inventory", "item", "entity", "kill", "spawn", "chat", "command", "sign",
                    "session", "username", "interaction");

    private final ChroniclePlugin plugin;
    private final Map<String, PendingConfirmation> confirmations = new HashMap<>();
    private final Map<String, List<EventRow>> lookupPages = new HashMap<>();

    private record PendingConfirmation(String commandLine, long expiresAt, String argsJoined) {
    }

    public ChronicleCommand(ChroniclePlugin plugin) {
        this.plugin = plugin;
    }

    private Messages msg() {
        return plugin.messages();
    }

    private String key(CommandSender sender) {
        return sender instanceof Player p ? p.getUniqueId().toString() : "@console";
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            help(sender);
            return true;
        }
        String sub = args[0].toLowerCase(Locale.ROOT);
        String[] rest = Arrays.copyOfRange(args, 1, args.length);
        try {
            switch (sub) {
                case "help", "?" -> help(sender);
                case "inspect", "i" -> inspect(sender, rest);
                case "lookup", "l", "search" -> lookup(sender, rest);
                case "rollback", "rb" -> recovery(sender, rest, RecoveryPlan.Kind.ROLLBACK);
                case "restore", "rs" -> recovery(sender, rest, RecoveryPlan.Kind.RESTORE);
                case "undo" -> undo(sender, rest);
                case "history", "h" -> history(sender, rest);
                case "resume" -> resume(sender, rest);
                case "operations", "ops" -> operations(sender, rest);
                case "cancel" -> cancel(sender, rest);
                case "status", "stats" -> status(sender);
                case "perf" -> perf(sender, rest.length > 0 ? rest[0] : "");
                case "reload" -> reload(sender);
                case "purge" -> purge(sender, rest);
                case "verify", "integrity" -> verify(sender, rest);
                case "heatmap" -> heatmap(sender, rest);
                case "top" -> top(sender, rest);
                case "checkpoint", "cp" -> checkpoint(sender, rest);
                case "save" -> saveQuery(sender, rest);
                case "saved" -> savedQueries(sender);
                case "page" -> page(sender, rest);
                case "near" -> near(sender, rest);
                case "migrate" -> migrate(sender, rest);
                case "gui" -> gui(sender);
                case "version", "ver", "v" -> version(sender);
                default -> sender.sendMessage(msg().prefixed("error.unknown-subcommand", sub));
            }
        } catch (Throwable t) {
            sender.sendMessage(msg().prefixed("error.internal", String.valueOf(t.getMessage())));
            plugin.getLogger().warning("command failed: " + t);
            if (plugin.chronicleConfig().debug) {
                t.printStackTrace();
            }
        }
        return true;
    }

    // ------------------------------------------------------------------ help / inspect

    private void help(CommandSender sender) {
        if (!sender.hasPermission("chronicle.help")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        sender.sendMessage(msg().component("help.header", plugin.getDescription().getVersion()));
        for (String line : List.of("help.inspect", "help.lookup", "help.rollback", "help.restore",
                "help.undo", "help.history", "help.status", "help.verify", "help.checkpoint",
                "help.heatmap", "help.purge", "help.migrate", "help.perf")) {
            if (msg().has(line)) {
                sender.sendMessage(msg().component(line));
            }
        }
        sender.sendMessage(msg().component("help.footer"));
    }

    private void inspect(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(msg().prefixed("error.players-only"));
            return;
        }
        if (!player.hasPermission("chronicle.inspect")) {
            player.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        if (args.length > 0 && args[0].equalsIgnoreCase("off")) {
            plugin.inspector().setEnabled(player, false);
            player.sendMessage(msg().prefixed("inspect.disabled"));
            return;
        }
        if (args.length > 0 && args[0].equalsIgnoreCase("on")) {
            plugin.inspector().setEnabled(player, true);
            player.sendMessage(msg().prefixed("inspect.enabled"));
            return;
        }
        boolean on = plugin.inspector().toggle(player);
        player.sendMessage(msg().prefixed(on ? "inspect.enabled" : "inspect.disabled"));
    }

    private void gui(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(msg().prefixed("error.players-only"));
            return;
        }
        if (!player.hasPermission("chronicle.gui")) {
            player.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        new dev.chronicle.gui.InvestigationGui(plugin, player).open();
    }

    // ------------------------------------------------------------------ lookup

    private void lookup(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.lookup")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        QueryParser parser = new QueryParser(plugin.chronicleConfig().maxRadius,
                plugin.chronicleConfig().defaultLimit);
        QueryParser.Parsed parsed = parser.parse(args, sender);
        applyNamedQuery(parsed);
        if (!parsed.errors.isEmpty()) {
            for (String error : parsed.errors) {
                sender.sendMessage(msg().prefixed("error.parse", error));
            }
            return;
        }
        if (!checkCategoryPermissions(sender, parsed.spec)) {
            return;
        }
        applyWorldEdit(sender, parsed);
        clamp(parsed.spec);
        if (plugin.chronicleConfig().requireBounded && !parsed.spec.isBounded()) {
            sender.sendMessage(msg().prefixed("error.unbounded"));
            return;
        }
        int pageSize = parsed.pageSize != null ? parsed.pageSize
                : plugin.chronicleConfig().pageSize;
        int page = parsed.page != null ? Math.max(1, parsed.page) : 1;
        QuerySpec spec = parsed.spec;
        spec.limit = Math.min(spec.limit, plugin.chronicleConfig().maxLimit);
        if (parsed.count) {
            CompletableFuture.supplyAsync(() -> plugin.eventStore().count(spec),
                    plugin.dbExecutor()).thenAccept(n -> sync(() ->
                    sender.sendMessage(msg().prefixed("lookup.count", n))));
            return;
        }
        if (parsed.summary) {
            CompletableFuture.supplyAsync(() -> plugin.eventStore().summary(spec, 20),
                    plugin.dbExecutor()).thenAccept(rows -> sync(() -> {
                sender.sendMessage(msg().prefixed("lookup.summary-header", rows.size()));
                for (Map<String, Object> row : rows) {
                    sender.sendMessage(msg().prefixed("lookup.summary-row",
                            row.get("actor"), row.get("count")));
                }
            }));
            return;
        }
        // Fetch one extra row so the next-page control is accurate without a second query.
        QuerySpec pageSpec = spec.copy();
        pageSpec.limit = pageSize + 1;
        pageSpec.offset = (page - 1) * pageSize;
        CompletableFuture.supplyAsync(() -> plugin.eventStore().query(pageSpec),
                plugin.dbExecutor()).thenAccept(rows -> sync(() -> {
            boolean more = rows.size() > pageSize;
            List<EventRow> visible = more ? rows.subList(0, pageSize) : rows;
            if (visible.isEmpty()) {
                sender.sendMessage(msg().prefixed("lookup.empty"));
                return;
            }
            lookupPages.put(key(sender), new ArrayList<>(visible));
            sender.sendMessage(msg().prefixed("lookup.header", visible.size(), page,
                    spec.describe()));
            for (EventRow row : visible) {
                sender.sendMessage(plugin.inspector().renderLookupRow(row));
            }
            String base = "/chronicle lookup " + String.join(" ", args);
            Component nav = Component.empty();
            if (page > 1) {
                nav = nav.append(msg().component("lookup.prev")
                        .clickEvent(ClickEvent.runCommand(base + " " + (page - 1))));
            }
            if (more) {
                nav = nav.append(Component.text("  ")).append(msg().component("lookup.next")
                        .clickEvent(ClickEvent.runCommand(base + " " + (page + 1))));
            }
            sender.sendMessage(nav);
        }));
    }

    private void near(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(msg().prefixed("error.players-only"));
            return;
        }
        String radius = args.length > 0 ? args[0] : "5";
        lookup(sender, new String[] {"r:" + radius, "t:1h"});
    }

    private void page(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(msg().prefixed("error.players-only"));
            return;
        }
        int page = 1;
        if (args.length > 0) {
            try {
                page = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                sender.sendMessage(msg().prefixed("error.parse", "page must be a number"));
                return;
            }
        }
        plugin.inspector().page(player, page);
    }

    private void history(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.history")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        if (args.length == 0) {
            operations(sender, args);
            return;
        }
        long id;
        try {
            id = Long.parseLong(args[0]);
        } catch (NumberFormatException e) {
            sender.sendMessage(msg().prefixed("error.parse", "id must be a number"));
            return;
        }
        CompletableFuture.supplyAsync(() -> {
            EventRow row = plugin.eventStore().byId(id);
            OperationJournal.Operation op = plugin.journal().byId(id);
            return new Object[] {row, op};
        }, plugin.dbExecutor()).thenAccept(result -> sync(() -> {
            EventRow row = (EventRow) result[0];
            OperationJournal.Operation op = (OperationJournal.Operation) result[1];
            if (row != null) {
                sender.sendMessage(msg().prefixed("history.event-header", row.id(), row.seq()));
                sender.sendMessage(plugin.inspector().renderLookupRow(row));
                Map<String, Object> data = row.data();
                for (Map.Entry<String, Object> entry : data.entrySet()) {
                    Object value = entry.getValue();
                    String rendered = value instanceof byte[] bytes
                            ? "<" + bytes.length + " bytes>" : String.valueOf(value);
                    sender.sendMessage(msg().prefixed("history.payload", entry.getKey(), rendered));
                }
            }
            if (op != null) {
                sender.sendMessage(msg().prefixed("history.operation-header", op.id(),
                        op.uuid(), op.kind(), op.actor(), op.state(), op.applied(), op.skipped(),
                        op.conflicts()));
                sender.sendMessage(msg().prefixed("history.operation-params", op.params()));
                if (sender.hasPermission("chronicle.undo")) {
                    sender.sendMessage(msg().component("history.undo-hint")
                            .clickEvent(ClickEvent.runCommand("/chronicle undo " + op.id())));
                }
            }
            if (row == null && op == null) {
                sender.sendMessage(msg().prefixed("history.not-found", id));
            }
        }));
    }

    private void operations(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.history")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        int limit = 10;
        if (args.length > 0) {
            try {
                limit = Math.min(100, Math.max(1, Integer.parseInt(args[0])));
            } catch (NumberFormatException ignored) {
                // Fall back to the default page size.
            }
        }
        int n = limit;
        CompletableFuture.supplyAsync(() -> plugin.journal().recent(n), plugin.dbExecutor())
                .thenAccept(ops -> sync(() -> {
                    if (ops.isEmpty()) {
                        sender.sendMessage(msg().prefixed("operations.empty"));
                        return;
                    }
                    sender.sendMessage(msg().prefixed("operations.header", ops.size()));
                    for (OperationJournal.Operation op : ops) {
                        Component line = msg().component("operations.row", op.id(), op.kind(),
                                op.actor(), op.state(), op.applied(), op.skipped());
                        sender.sendMessage(line.clickEvent(
                                ClickEvent.runCommand("/chronicle history " + op.id())));
                    }
                }));
    }

    // ------------------------------------------------------------------ recovery

    private void recovery(CommandSender sender, String[] args, RecoveryPlan.Kind kind) {
        String permission = kind == RecoveryPlan.Kind.ROLLBACK
                ? "chronicle.rollback" : "chronicle.restore";
        if (!sender.hasPermission(permission)) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        QueryParser parser = new QueryParser(plugin.chronicleConfig().maxRadius,
                plugin.chronicleConfig().defaultLimit);
        QueryParser.Parsed parsed = parser.parse(args, sender);
        applyNamedQuery(parsed);
        if (!parsed.errors.isEmpty()) {
            for (String error : parsed.errors) {
                sender.sendMessage(msg().prefixed("error.parse", error));
            }
            return;
        }
        if (!checkCategoryPermissions(sender, parsed.spec)) {
            return;
        }
        applyWorldEdit(sender, parsed);
        clamp(parsed.spec);
        if (!parsed.spec.isBounded()) {
            sender.sendMessage(msg().prefixed("error.recovery-unbounded"));
            return;
        }
        ConflictPolicy policy = parsed.conflictPolicy != null
                ? ConflictPolicy.parse(parsed.conflictPolicy, ConflictPolicy.SKIP)
                : plugin.recovery().defaultPolicy();
        if (policy == ConflictPolicy.OVERWRITE && !sender.hasPermission("chronicle.overwrite")) {
            sender.sendMessage(msg().prefixed("error.no-overwrite-permission"));
            return;
        }
        if (parsed.global && !sender.hasPermission("chronicle.global")) {
            sender.sendMessage(msg().prefixed("error.no-global-permission"));
            return;
        }
        int limit = plugin.recovery().maxBlocks();
        String joined = String.join(" ", args);
        sender.sendMessage(msg().prefixed("recovery.planning", kind.name()
                .toLowerCase(Locale.ROOT)));
        plugin.recovery().plan(parsed.spec, kind, policy, limit).thenAccept(plan -> sync(() -> {
            if (plan.changes.isEmpty()) {
                sender.sendMessage(msg().prefixed("recovery.nothing-matched"));
                return;
            }
            renderPlan(sender, plan, parsed.verbose);
            if (parsed.preview || parsed.count) {
                return;
            }
            int applicable = plan.applicableCount();
            if (applicable == 0) {
                sender.sendMessage(msg().prefixed("recovery.nothing-applicable"));
                return;
            }
            boolean needsConfirm = applicable > plugin.recovery().confirmThreshold()
                    || policy == ConflictPolicy.OVERWRITE || parsed.global;
            if (needsConfirm && !parsed.confirm) {
                String line = "/chronicle " + (kind == RecoveryPlan.Kind.ROLLBACK
                        ? "rollback" : "restore") + " " + joined + " #confirm";
                confirmations.put(key(sender), new PendingConfirmation(line,
                        System.currentTimeMillis() + 60_000L, joined));
                sender.sendMessage(msg().prefixed("recovery.confirm-required", applicable));
                sender.sendMessage(msg().component("recovery.confirm-button", applicable)
                        .clickEvent(ClickEvent.runCommand(line))
                        .hoverEvent(HoverEvent.showText(msg().component("recovery.confirm-hover"))));
                return;
            }
            confirmations.remove(key(sender));
            String actorName = sender instanceof Player p ? p.getName() : "@console";
            String actorUuid = sender instanceof Player p ? p.getUniqueId().toString() : "";
            RecoveryTask task = plugin.recovery().execute(plan, parsed.silent ? null : sender,
                    actorName, actorUuid);
            sender.sendMessage(msg().prefixed("recovery.started", task.operationId(), applicable));
        }));
    }

    private void renderPlan(CommandSender sender, RecoveryPlan plan, boolean verbose) {
        sender.sendMessage(msg().prefixed("recovery.plan-header", plan.summary()));
        for (Map.Entry<Category, Integer> entry : plan.byCategory.entrySet()) {
            sender.sendMessage(msg().prefixed("recovery.plan-category",
                    entry.getKey().key, entry.getValue()));
        }
        if (plan.truncated) {
            sender.sendMessage(msg().prefixed("recovery.plan-truncated",
                    plugin.recovery().maxBlocks()));
        }
        if (!verbose) {
            return;
        }
        int shown = 0;
        for (PlannedChange change : plan.changes) {
            if (shown++ >= 20) {
                sender.sendMessage(msg().prefixed("recovery.plan-more",
                        plan.changes.size() - 20));
                break;
            }
            EventRow row = change.event;
            sender.sendMessage(msg().prefixed("recovery.plan-row", row.id(), row.actorName(),
                    row.category().key, row.action().key, row.matBefore(), row.matAfter(),
                    row.worldName() + " " + row.x() + "," + row.y() + "," + row.z(),
                    change.disposition.name(), change.detail));
        }
    }

    private void undo(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.undo")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        if (args.length == 0) {
            sender.sendMessage(msg().prefixed("undo.usage"));
            return;
        }
        long id;
        try {
            id = Long.parseLong(args[0]);
        } catch (NumberFormatException e) {
            sender.sendMessage(msg().prefixed("error.parse", "operation id must be a number"));
            return;
        }
        boolean confirmed = args.length > 1 && args[1].equalsIgnoreCase("#confirm");
        String actorName = sender instanceof Player p ? p.getName() : "@console";
        String actorUuid = sender instanceof Player p ? p.getUniqueId().toString() : "";
        plugin.recovery().planUndo(id).thenAccept(items -> sync(() -> {
            if (items == null) {
                sender.sendMessage(msg().prefixed("undo.unknown-operation", id));
                return;
            }
            if (items.isEmpty()) {
                sender.sendMessage(msg().prefixed("undo.nothing", id));
                return;
            }
            if (items.size() > plugin.recovery().confirmThreshold() && !confirmed) {
                String line = "/chronicle undo " + id + " #confirm";
                sender.sendMessage(msg().prefixed("recovery.confirm-required", items.size()));
                sender.sendMessage(msg().component("recovery.confirm-button", items.size())
                        .clickEvent(ClickEvent.runCommand(line)));
                return;
            }
            RecoveryTask task = plugin.recovery().executeUndo(id, items, sender, actorName,
                    actorUuid);
            sender.sendMessage(msg().prefixed("undo.started", task.operationId(), id,
                    items.size()));
        }));
    }

    /**
     * Resumes an operation interrupted by a shutdown, after verifying the world.
     *
     * <p>Never replays the journal blindly. The plan reports what the world already has,
     * what it is missing, and what conflicts; a conflict blocks the resume entirely rather
     * than overwriting an unrelated edit. Re-running the command is safe: anything already
     * applied is recognised and skipped.</p>
     */
    private void resume(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.undo")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        if (args.length == 0) {
            sender.sendMessage(Component.text(
                    "Usage: /chronicle resume <operation-id> [#confirm]", net.kyori.adventure.text.format.NamedTextColor.GRAY));
            return;
        }
        long id;
        try {
            id = Long.parseLong(args[0]);
        } catch (NumberFormatException e) {
            sender.sendMessage(msg().prefixed("error.parse", "operation id must be a number"));
            return;
        }
        boolean confirmed = args.length > 1 && args[1].equalsIgnoreCase("#confirm");
        String actorName = sender instanceof Player p ? p.getName() : "@console";
        String actorUuid = sender instanceof Player p ? p.getUniqueId().toString() : "";
        plugin.recovery().planResume(id).thenAccept(plan -> sync(() -> {
            if (plan == null) {
                sender.sendMessage(msg().prefixed("undo.unknown-operation", id));
                return;
            }
            sender.sendMessage(Component.text("Operation " + id + " (" + plan.state() + "): "
                    + plan.items().size() + " pending, " + plan.alreadyApplied()
                    + " already applied, " + plan.conflicts() + " conflicts, "
                    + plan.unsupported() + " not verifiable"));
            for (String detail : plan.details()) {
                sender.sendMessage(Component.text("  - " + detail));
            }
            if (!dev.chronicle.recovery.OperationJournal.STATE_INTERRUPTED.equals(plan.state())) {
                sender.sendMessage(Component.text(
                        "Only an INTERRUPTED operation can be resumed. This one is "
                        + plan.state() + "; use /chronicle history " + id + " to inspect it."));
                return;
            }
            if (plan.conflicts() > 0) {
                sender.sendMessage(Component.text(
                        "Refusing to resume: the world no longer matches the journal at the"
                        + " positions above. Resolve them, or roll the operation back with"
                        + " /chronicle undo " + id + "."));
                return;
            }
            if (plan.unsupported() > 0) {
                sender.sendMessage(Component.text(
                        "Refusing to resume: " + plan.unsupported() + " record(s) cannot be"
                        + " verified automatically. Inspect them with /chronicle history "
                        + id + " before deciding."));
                return;
            }
            if (plan.items().isEmpty()) {
                // Nothing left to apply: close the operation out without touching the world.
                plugin.recovery().markResumed(id, 0);
                sender.sendMessage(Component.text(
                        "Every recorded change is already present in the world. Operation "
                        + id + " marked completed; nothing was re-applied."));
                return;
            }
            if (plan.items().size() > plugin.recovery().confirmThreshold() && !confirmed) {
                sender.sendMessage(msg().prefixed("recovery.confirm-required",
                        plan.items().size()));
                sender.sendMessage(msg().component("recovery.confirm-button",
                                plan.items().size())
                        .clickEvent(ClickEvent.runCommand("/chronicle resume " + id + " #confirm")));
                return;
            }
            dev.chronicle.recovery.RecoveryTask task = plugin.recovery()
                    .executeResume(plan, sender, actorName, actorUuid);
            sender.sendMessage(Component.text("Resume started as operation "
                    + task.operationId() + ", applying " + plan.items().size()
                    + " verified change(s) from operation " + id + "."));
        }));
    }

    private void cancel(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.cancel")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        if (args.length == 0) {
            int n = 0;
            for (RecoveryTask task : plugin.recovery().activeOperations()) {
                task.cancelOperation();
                n++;
            }
            sender.sendMessage(msg().prefixed("cancel.all", n));
            return;
        }
        try {
            long id = Long.parseLong(args[0]);
            if (plugin.recovery().cancel(id)) {
                sender.sendMessage(msg().prefixed("cancel.one", id));
            } else {
                sender.sendMessage(msg().prefixed("cancel.unknown", id));
            }
        } catch (NumberFormatException e) {
            sender.sendMessage(msg().prefixed("error.parse", "operation id must be a number"));
        }
    }

    // ------------------------------------------------------------------ admin

    private void status(CommandSender sender) {
        if (!sender.hasPermission("chronicle.status")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        var snapshot = plugin.metrics().snapshot();
        sender.sendMessage(msg().prefixed("status.header", plugin.getDescription().getVersion(),
                plugin.chronicleConfig().databaseType, plugin.chronicleConfig().serverId));
        sender.sendMessage(msg().prefixed("status.pipeline", snapshot.submitted(),
                snapshot.written(), snapshot.queueDepth(), snapshot.overflowDepth(),
                snapshot.dropped(), snapshot.spilled(), snapshot.replayed()));
        sender.sendMessage(msg().prefixed("status.performance",
                String.format(Locale.ROOT, "%.2f", snapshot.eventsPerSecond()),
                String.format(Locale.ROOT, "%.2f", snapshot.lastBatchMs()),
                String.format(Locale.ROOT, "%.2f", snapshot.msptAverage()),
                snapshot.heapUsedMb(), snapshot.heapMaxMb()));
        sender.sendMessage(msg().prefixed("status.filtered", snapshot.filtered(),
                snapshot.failedBatches(), snapshot.poolSize()));
        for (Map.Entry<Category, Long> entry : snapshot.byCategory().entrySet()) {
            if (entry.getValue() > 0) {
                sender.sendMessage(msg().prefixed("status.category", entry.getKey().key,
                        entry.getValue()));
            }
        }
        // Editor integration visibility. A logger that silently captures nothing is the
        // failure mode this line exists to expose: an operator can see which integration
        // attached and how many records it has actually produced.
        var fawe = plugin.faweIntegration();
        var we = plugin.worldEditIntegration();
        if (fawe != null && fawe.isAttached()) {
            sender.sendMessage(Component.text("integrations: FAWE attached"
                    + " captured=" + fawe.capturedCount()
                    + " sessions=" + fawe.sessionCount()
                    + " duplicateSections=" + fawe.duplicateCount()
                    + " tileUnknown=" + fawe.tileUnknownCount()
                    + " errors=" + fawe.errorCount()
                    + " unsupportedExtents=" + fawe.unsupportedExtentCount()));
        } else if (we != null && we.isAttached()) {
            sender.sendMessage(Component.text("integrations: WorldEdit attached"
                    + " captured=" + we.capturedCount()));
        } else {
            sender.sendMessage(Component.text("integrations: none attached"));
        }
        int active = plugin.recovery().activeOperations().size();
        sender.sendMessage(msg().prefixed("status.operations", active,
                plugin.inspector().activeInspectors()));
        if (plugin.worldEditIntegration() != null) {
            sender.sendMessage(msg().prefixed("status.worldedit",
                    plugin.worldEditIntegration().capturedCount()));
        }
    }

    private void reload(CommandSender sender) {
        if (!sender.hasPermission("chronicle.reload")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        plugin.reloadChronicle();
        sender.sendMessage(msg().prefixed("reload.done", plugin.messages().size(),
                plugin.chronicleConfig().locale));
    }

    private void purge(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.purge")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        if (args.length == 0) {
            sender.sendMessage(msg().prefixed("purge.usage"));
            return;
        }
        boolean confirmed = false;
        List<String> filtered = new ArrayList<>();
        for (String arg : args) {
            if (arg.equalsIgnoreCase("#confirm")) {
                confirmed = true;
            } else {
                filtered.add(arg);
            }
        }
        String timeArg = null;
        for (String arg : filtered) {
            if (arg.toLowerCase(Locale.ROOT).startsWith("t:")) {
                timeArg = arg.substring(2);
            }
        }
        if (timeArg == null) {
            sender.sendMessage(msg().prefixed("purge.time-required"));
            return;
        }
        long duration = TimeParser.parseDuration(timeArg);
        if (duration < 86_400_000L) {
            sender.sendMessage(msg().prefixed("purge.minimum"));
            return;
        }
        long cutoff = System.currentTimeMillis() - duration;
        if (!confirmed) {
            String line = "/chronicle purge " + String.join(" ", filtered) + " #confirm";
            sender.sendMessage(msg().prefixed("purge.confirm", timeArg));
            sender.sendMessage(msg().component("purge.confirm-button")
                    .clickEvent(ClickEvent.runCommand(line)));
            return;
        }
        sender.sendMessage(msg().prefixed("purge.started", timeArg));
        CompletableFuture.supplyAsync(() -> plugin.database().read(c -> {
            try (var ps = c.prepareStatement("SELECT COUNT(*) FROM "
                    + plugin.database().table("event") + " WHERE time < ?")) {
                ps.setLong(1, cutoff);
                try (var rs = ps.executeQuery()) {
                    return rs.next() ? rs.getLong(1) : 0L;
                }
            }
        }), plugin.dbExecutor()).thenAccept(count -> sync(() -> {
            sender.sendMessage(msg().prefixed("purge.matched", count));
            CompletableFuture.supplyAsync(() -> {
                return plugin.retention().purgeManual(cutoff,
                        plugin.chronicleConfig().retentionChunkSize);
            }, plugin.dbExecutor()).handle((removed, error) -> {
                sync(() -> {
                    if (error != null) {
                        Throwable cause = error instanceof java.util.concurrent.CompletionException
                                && error.getCause() != null ? error.getCause() : error;
                        if (cause instanceof IllegalStateException) {
                            sender.sendMessage(msg().prefixed("purge.busy"));
                        } else {
                            sender.sendMessage(msg().prefixed("purge.failed",
                                    String.valueOf(cause.getMessage())));
                            plugin.getLogger().warning("manual purge failed: " + cause);
                        }
                        return;
                    }
                    sender.sendMessage(msg().prefixed("purge.done", removed));
                });
                return null;
            });
        }));
    }

    private void verify(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.verify")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        boolean deep = args.length > 0 && args[0].equalsIgnoreCase("deep");
        sender.sendMessage(msg().prefixed("verify.started", deep ? "deep" : "standard"));
        plugin.integrity().verify(deep, 5000).thenAccept(report -> sync(() -> {
            sender.sendMessage(msg().prefixed("verify.header",
                    report.healthy() ? "HEALTHY" : "PROBLEMS FOUND", report.durationMs()));
            for (var finding : report.findings()) {
                sender.sendMessage(msg().prefixed(
                        finding.ok() ? "verify.ok" : "verify.problem",
                        finding.check(), finding.detail()));
            }
        }));
    }

    private void heatmap(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.heatmap")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        int days = args.length > 0 ? parseIntOr(args[0], 7) : 7;
        Category category = null;
        if (args.length > 1) {
            category = Category.parse(args[1]);
        }
        plugin.analytics().heatmap(days, 15, category).thenAccept(cells -> sync(() -> {
            if (cells.isEmpty()) {
                sender.sendMessage(msg().prefixed("heatmap.empty", days));
                return;
            }
            sender.sendMessage(msg().prefixed("heatmap.header", days, cells.size()));
            long max = cells.get(0).hits();
            for (var cell : cells) {
                int bar = (int) Math.max(1, Math.round(20.0 * cell.hits() / Math.max(1, max)));
                sender.sendMessage(msg().prefixed("heatmap.row", cell.worldName(),
                        cell.chunkX() * 16, cell.chunkZ() * 16, cell.hits(),
                        "=".repeat(bar)));
            }
        }));
    }

    private void top(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.lookup")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        int days = args.length > 0 ? parseIntOr(args[0], 7) : 7;
        plugin.analytics().topActors(days, 15).thenAccept(rows -> sync(() -> {
            if (rows.isEmpty()) {
                sender.sendMessage(msg().prefixed("top.empty", days));
                return;
            }
            sender.sendMessage(msg().prefixed("top.header", days));
            for (var row : rows) {
                sender.sendMessage(msg().prefixed("top.row", row.actor(), row.hits(),
                        row.blocks(), row.containers()));
            }
        }));
    }

    private void checkpoint(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.checkpoint")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        if (args.length == 0) {
            sender.sendMessage(msg().prefixed("checkpoint.usage"));
            return;
        }
        String action = args[0].toLowerCase(Locale.ROOT);
        switch (action) {
            case "list" -> CompletableFuture.supplyAsync(() -> plugin.checkpoints().list(),
                    plugin.dbExecutor()).thenAccept(list -> sync(() -> {
                if (list.isEmpty()) {
                    sender.sendMessage(msg().prefixed("checkpoint.empty"));
                    return;
                }
                sender.sendMessage(msg().prefixed("checkpoint.header", list.size()));
                for (var info : list) {
                    sender.sendMessage(msg().prefixed("checkpoint.row", info.name(),
                            info.world(), info.blocks(), info.minX(), info.minY(), info.minZ(),
                            info.maxX(), info.maxY(), info.maxZ()));
                }
            }));
            case "create", "save" -> {
                if (args.length < 2) {
                    sender.sendMessage(msg().prefixed("checkpoint.name-required"));
                    return;
                }
                QuerySpec.Box box = selectionBox(sender, args);
                if (box == null) {
                    sender.sendMessage(msg().prefixed("checkpoint.selection-required"));
                    return;
                }
                plugin.checkpoints().create(args[1], box,
                        args.length > 2 ? String.join(" ",
                                Arrays.copyOfRange(args, 2, args.length)) : "")
                        .whenComplete((info, error) -> sync(() -> {
                            if (error != null) {
                                sender.sendMessage(msg().prefixed("checkpoint.failed",
                                        String.valueOf(error.getMessage())));
                            } else {
                                sender.sendMessage(msg().prefixed("checkpoint.created",
                                        info.name(), info.blocks(),
                                        info.checksum().substring(0, 12)));
                            }
                        }));
            }
            case "restore" -> {
                if (!sender.hasPermission("chronicle.checkpoint.restore")) {
                    sender.sendMessage(msg().prefixed("error.no-permission"));
                    return;
                }
                if (args.length < 2) {
                    sender.sendMessage(msg().prefixed("checkpoint.name-required"));
                    return;
                }
                boolean confirmed = args.length > 2 && args[2].equalsIgnoreCase("#confirm");
                if (!confirmed) {
                    sender.sendMessage(msg().component("checkpoint.confirm-button")
                            .clickEvent(ClickEvent.runCommand("/chronicle checkpoint restore "
                                    + args[1] + " #confirm")));
                    return;
                }
                int result = plugin.checkpoints().restore(args[1],
                        plugin.chronicleConfig().blocksPerTick);
                if (result == -1) {
                    sender.sendMessage(msg().prefixed("checkpoint.unknown", args[1]));
                } else if (result == -2) {
                    sender.sendMessage(msg().prefixed("checkpoint.world-missing", args[1]));
                } else {
                    sender.sendMessage(msg().prefixed("checkpoint.restoring", args[1], result));
                }
            }
            case "verify" -> {
                if (args.length < 2) {
                    sender.sendMessage(msg().prefixed("checkpoint.name-required"));
                    return;
                }
                CompletableFuture.supplyAsync(() -> plugin.checkpoints().verify(args[1]),
                        plugin.dbExecutor()).thenAccept(ok -> sync(() ->
                        sender.sendMessage(msg().prefixed(
                                ok ? "checkpoint.verified" : "checkpoint.verify-failed", args[1]))));
            }
            case "delete" -> {
                if (args.length < 2) {
                    sender.sendMessage(msg().prefixed("checkpoint.name-required"));
                    return;
                }
                boolean confirmed = args.length > 2 && args[2].equalsIgnoreCase("#confirm");
                if (!confirmed) {
                    sender.sendMessage(msg().component("checkpoint.delete-button")
                            .clickEvent(ClickEvent.runCommand("/chronicle checkpoint delete "
                                    + args[1] + " #confirm")));
                    return;
                }
                boolean removed = plugin.checkpoints().delete(args[1]);
                sender.sendMessage(msg().prefixed(
                        removed ? "checkpoint.deleted" : "checkpoint.unknown", args[1]));
            }
            default -> sender.sendMessage(msg().prefixed("checkpoint.usage"));
        }
    }

    private void saveQuery(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.saved")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        if (args.length < 2) {
            sender.sendMessage(msg().prefixed("save.usage"));
            return;
        }
        String name = args[0];
        String spec = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
        String owner = sender instanceof Player p ? p.getUniqueId().toString() : "@console";
        CompletableFuture.supplyAsync(() -> plugin.database().write(c -> {
            try (var ps = c.prepareStatement("INSERT INTO "
                    + plugin.database().table("saved_query")
                    + " (name, owner, created, spec) VALUES(?,?,?,?)"
                    + (plugin.database().dialect().isSqlite()
                        ? " ON CONFLICT(name) DO UPDATE SET spec=excluded.spec,"
                            + " created=excluded.created"
                        : " ON DUPLICATE KEY UPDATE spec=VALUES(spec), created=VALUES(created)"))) {
                ps.setString(1, name);
                ps.setString(2, owner);
                ps.setLong(3, System.currentTimeMillis());
                ps.setString(4, spec);
                return ps.executeUpdate();
            }
        }), plugin.dbExecutor()).thenAccept(n -> sync(() ->
                sender.sendMessage(msg().prefixed("save.done", name, spec))));
    }

    private void savedQueries(CommandSender sender) {
        if (!sender.hasPermission("chronicle.saved")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        CompletableFuture.supplyAsync(() -> plugin.database().read(c -> {
            List<String[]> out = new ArrayList<>();
            try (var st = c.createStatement();
                 var rs = st.executeQuery("SELECT name, spec FROM "
                         + plugin.database().table("saved_query") + " ORDER BY name")) {
                while (rs.next()) {
                    out.add(new String[] {rs.getString(1), rs.getString(2)});
                }
            }
            return out;
        }), plugin.dbExecutor()).thenAccept(list -> sync(() -> {
            if (list.isEmpty()) {
                sender.sendMessage(msg().prefixed("saved.empty"));
                return;
            }
            sender.sendMessage(msg().prefixed("saved.header", list.size()));
            for (String[] row : list) {
                sender.sendMessage(msg().component("saved.row", row[0], row[1])
                        .clickEvent(ClickEvent.runCommand("/chronicle lookup q:" + row[0])));
            }
        }));
    }

    private void migrate(CommandSender sender, String[] args) {
        if (!sender.hasPermission("chronicle.migrate")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        dev.chronicle.migration.CoreProtectMigration.run(plugin, sender, args);
    }

    // ------------------------------------------------------------------ helpers

    private void applyNamedQuery(QueryParser.Parsed parsed) {
        if (parsed.namedQuery == null) {
            return;
        }
        String spec = plugin.database().read(c -> {
            try (var ps = c.prepareStatement("SELECT spec FROM "
                    + plugin.database().table("saved_query") + " WHERE name = ?")) {
                ps.setString(1, parsed.namedQuery);
                try (var rs = ps.executeQuery()) {
                    return rs.next() ? rs.getString(1) : null;
                }
            }
        });
        if (spec == null) {
            parsed.errors.add("no saved query named " + parsed.namedQuery);
            return;
        }
        // Re-parse the saved parameter string, then merge only the fields the caller did
        // not override, so `q:name t:1h` narrows a saved query rather than replacing it.
        QueryParser inner = new QueryParser(plugin.chronicleConfig().maxRadius,
                plugin.chronicleConfig().defaultLimit);
        QueryParser.Parsed saved = inner.parse(spec.split("\\s+"), null);
        if (parsed.spec.actors.isEmpty()) {
            parsed.spec.actors.addAll(saved.spec.actors);
        }
        if (parsed.spec.actorUuids.isEmpty()) {
            parsed.spec.actorUuids.addAll(saved.spec.actorUuids);
        }
        if (parsed.spec.categories.isEmpty()) {
            parsed.spec.categories.addAll(saved.spec.categories);
        }
        if (parsed.spec.actions.isEmpty()) {
            parsed.spec.actions.addAll(saved.spec.actions);
        }
        if (parsed.spec.includeMaterials.isEmpty()) {
            parsed.spec.includeMaterials.addAll(saved.spec.includeMaterials);
        }
        if (parsed.spec.excludeMaterials.isEmpty()) {
            parsed.spec.excludeMaterials.addAll(saved.spec.excludeMaterials);
        }
        if (parsed.spec.timeFrom == 0) {
            parsed.spec.timeFrom = saved.spec.timeFrom;
            parsed.spec.timeTo = saved.spec.timeTo;
        }
        if (parsed.spec.box == null && saved.spec.box != null) {
            parsed.spec.box = saved.spec.box;
        }
        parsed.anyFilter |= saved.anyFilter;
    }

    private void applyWorldEdit(CommandSender sender, QueryParser.Parsed parsed) {
        if (!parsed.worldEdit) {
            return;
        }
        QuerySpec.Box box = selectionBox(sender, null);
        if (box == null) {
            parsed.errors.add("no WorldEdit selection available");
            return;
        }
        parsed.spec.box = box;
        parsed.spec.world = box.world();
        parsed.spec.radius = null;
        parsed.anyFilter = true;
    }

    private QuerySpec.Box selectionBox(CommandSender sender, String[] args) {
        if (plugin.worldEditIntegration() != null && sender instanceof Player player) {
            QuerySpec.Box box = dev.chronicle.integration.WorldEditSelection.of(player);
            if (box != null) {
                return box;
            }
        }
        // Explicit coordinate form: x1,y1,z1 x2,y2,z2 [world]
        if (args != null && args.length >= 4) {
            try {
                int[] a = parseTriple(args[args.length - 3]);
                int[] b = parseTriple(args[args.length - 2]);
                String world = args[args.length - 1];
                if (Bukkit.getWorld(world) != null) {
                    return new QuerySpec.Box(world, Math.min(a[0], b[0]), Math.min(a[1], b[1]),
                            Math.min(a[2], b[2]), Math.max(a[0], b[0]), Math.max(a[1], b[1]),
                            Math.max(a[2], b[2]));
                }
            } catch (RuntimeException ignored) {
                // Not a coordinate triple; fall through.
            }
        }
        return null;
    }

    private static int[] parseTriple(String text) {
        String[] parts = text.split(",");
        if (parts.length != 3) {
            throw new IllegalArgumentException("expected x,y,z");
        }
        return new int[] {Integer.parseInt(parts[0]), Integer.parseInt(parts[1]),
                Integer.parseInt(parts[2])};
    }

    private void clamp(QuerySpec spec) {
        spec.limit = Math.max(1, Math.min(spec.limit, plugin.chronicleConfig().maxLimit));
        if (spec.radius != null) {
            spec.radius = Math.min(spec.radius, plugin.chronicleConfig().maxRadius);
        }
        if (spec.timeTo == 0) {
            spec.timeTo = System.currentTimeMillis();
        }
    }

    private boolean checkCategoryPermissions(CommandSender sender, QuerySpec spec) {
        if (spec.categories.isEmpty()) {
            return true;
        }
        for (Category category : spec.categories) {
            if (!sender.hasPermission("chronicle.lookup." + category.key)) {
                sender.sendMessage(msg().prefixed("error.category-permission", category.key));
                return false;
            }
        }
        return true;
    }

    private void sync(Runnable action) {
        if (Bukkit.isPrimaryThread()) {
            action.run();
        } else {
            Bukkit.getScheduler().runTask(plugin, action);
        }
    }

    private static int parseIntOr(String text, int fallback) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    // ------------------------------------------------------------------ tab completion

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias,
                                      String[] args) {
        List<String> out = new ArrayList<>();
        if (args.length == 1) {
            String prefix = args[0].toLowerCase(Locale.ROOT);
            for (String sub : SUBCOMMANDS) {
                if (sub.startsWith(prefix) && sender.hasPermission(permissionFor(sub))) {
                    out.add(sub);
                }
            }
            return out;
        }
        String sub = args[0].toLowerCase(Locale.ROOT);
        String current = args[args.length - 1];
        if (!sender.hasPermission(permissionFor(sub))) {
            return out;
        }
        if (sub.equals("checkpoint")) {
            if (args.length == 2) {
                for (String option : List.of("create", "list", "restore", "delete", "verify")) {
                    if (option.startsWith(current.toLowerCase(Locale.ROOT))) {
                        out.add(option);
                    }
                }
            }
            return out;
        }
        if (sub.equals("undo") || sub.equals("resume") || sub.equals("cancel")
                || sub.equals("history")) {
            if (args.length == 2) {
                for (OperationJournal.Operation op : plugin.journal().recent(10)) {
                    out.add(String.valueOf(op.id()));
                }
            }
            return out;
        }
        if (current.startsWith("#")) {
            for (String tag : HASHTAGS) {
                if (tag.startsWith(current.toLowerCase(Locale.ROOT))) {
                    out.add(tag);
                }
            }
            return out;
        }
        int colon = current.indexOf(':');
        if (colon > 0) {
            String key = current.substring(0, colon + 1).toLowerCase(Locale.ROOT);
            String value = current.substring(colon + 1);
            String lastToken = value.contains(",")
                    ? value.substring(value.lastIndexOf(',') + 1) : value;
            String head = value.contains(",")
                    ? value.substring(0, value.lastIndexOf(',') + 1) : "";
            switch (key) {
                case "u:", "p:" -> {
                    for (Player online : Bukkit.getOnlinePlayers()) {
                        if (online.getName().toLowerCase(Locale.ROOT)
                                .startsWith(lastToken.toLowerCase(Locale.ROOT))) {
                            out.add(key + head + online.getName());
                        }
                    }
                    for (String env : List.of("#tnt", "#creeper", "#water", "#lava", "#fire",
                            "#explosion", "#growth", "#piston", "#hopper", "#gravity")) {
                        if (env.startsWith(lastToken)) {
                            out.add(key + head + env);
                        }
                    }
                }
                case "a:" -> {
                    for (String action : ACTIONS) {
                        if (action.startsWith(lastToken.toLowerCase(Locale.ROOT))) {
                            out.add(key + head + action);
                        }
                    }
                }
                case "t:" -> {
                    for (String time : List.of("1h", "6h", "1d", "7d", "30d", "1h-2h", "1d-7d")) {
                        if (time.startsWith(lastToken)) {
                            out.add(key + time);
                        }
                    }
                }
                case "r:" -> {
                    for (String radius : List.of("5", "10", "32", "#global", "#worldedit",
                            "#" + (sender instanceof Player p
                                ? p.getWorld().getName() : "world"))) {
                        out.add(key + radius);
                    }
                }
                case "w:" -> {
                    for (var world : Bukkit.getWorlds()) {
                        if (world.getName().toLowerCase(Locale.ROOT)
                                .startsWith(lastToken.toLowerCase(Locale.ROOT))) {
                            out.add(key + world.getName());
                        }
                    }
                }
                case "i:", "e:" -> {
                    String needle = lastToken.toLowerCase(Locale.ROOT);
                    int added = 0;
                    for (org.bukkit.Material material : org.bukkit.Material.values()) {
                        if (!material.isItem()) {
                            continue;
                        }
                        String name = material.getKey().getKey();
                        if (name.startsWith(needle)) {
                            out.add(key + head + name);
                            if (++added >= 50) {
                                break;
                            }
                        }
                    }
                }
                default -> {
                    // No completion for free-form values.
                }
            }
            return out;
        }
        for (String key : PARAM_KEYS) {
            if (key.startsWith(current.toLowerCase(Locale.ROOT)) || current.isEmpty()) {
                out.add(key);
            }
        }
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online.getName().toLowerCase(Locale.ROOT)
                    .startsWith(current.toLowerCase(Locale.ROOT))) {
                out.add(online.getName());
            }
        }
        return out;
    }

    /**
     * Reports the exact running build: plugin version, schema version, storage dialect
     * and the server implementation. Deliberately readable by everyone - it exposes no
     * player data and is the first thing an administrator needs when reporting a bug.
     */
    private void version(CommandSender sender) {
        if (!sender.hasPermission("chronicle.version")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        var desc = plugin.getDescription();
        sender.sendMessage(msg().prefixed("version.header", desc.getVersion()));
        sender.sendMessage(msg().prefixed("version.schema",
                dev.chronicle.storage.Database.SCHEMA_VERSION,
                plugin.chronicleConfig().databaseType));
        sender.sendMessage(msg().prefixed("version.server",
                plugin.getServer().getName(), plugin.getServer().getVersion()));
        sender.sendMessage(msg().prefixed("version.integrations",
                plugin.worldEditIntegration() != null ? "WorldEdit" : "none",
                plugin.chronicleConfig().serverId));
    }

    /**
     * Machine-readable performance counters, one JSON object per line.
     *
     * <p>Exists so the benchmark harness can read queue pressure, write-latency
     * percentiles and exact allocation instead of inferring them from whole-process CPU.
     * {@code perf reset} clears the latency windows between measurement phases.</p>
     */
    private void perf(CommandSender sender, String rest) {
        if (!sender.hasPermission("chronicle.perf")) {
            sender.sendMessage(msg().prefixed("error.no-permission"));
            return;
        }
        var pipeline = plugin.pipeline();
        if (rest != null && rest.trim().equalsIgnoreCase("reset")) {
            pipeline.resetLatencyMetrics();
            dev.chronicle.metrics.AllocationMeter.reset();
            sender.sendMessage("{\"reset\":true}");
            return;
        }
        var b = pipeline.batchLatency();
        var e = pipeline.persistLatency();
        var alloc = dev.chronicle.metrics.AllocationMeter.snapshot();
        StringBuilder sb = new StringBuilder(512);
        sb.append('{');
        // Read order matters. The counters are sampled one at a time, so a record captured
        // mid-build can appear in a later term after an earlier one was read. Reading
        // `submitted` LAST makes an over-count impossible: anything counted in a queue or a
        // terminal counter was already submitted, so the sum can never exceed it. Reading it
        // first produced snapshots where the accounting identity failed for a sampling
        // reason rather than a real imbalance, which is indistinguishable from loss to
        // whoever reads the output.
        sb.append("\"written\":").append(pipeline.writtenCount()).append(',');
        sb.append("\"dropped\":").append(pipeline.droppedCount()).append(',');
        sb.append("\"spilled\":").append(pipeline.spilledCount()).append(',');
        sb.append("\"replayed\":").append(pipeline.replayedCount()).append(',');
        sb.append("\"replay_failed\":").append(pipeline.replayFailedCount()).append(',');
        sb.append("\"failed_batches\":").append(pipeline.failedBatchCount()).append(',');
        sb.append("\"queue_depth\":").append(pipeline.queueDepth()).append(',');
        sb.append("\"queue_peak\":").append(pipeline.peakQueueDepth()).append(',');
        sb.append("\"overflow_depth\":").append(pipeline.overflowDepth()).append(',');
        sb.append("\"in_flight\":").append(pipeline.inFlightCount()).append(',');
        sb.append("\"submitted\":").append(pipeline.submittedCount()).append(',');
        sb.append("\"idle\":").append(pipeline.isIdleNow()).append(',');
        sb.append("\"batches\":").append(pipeline.batchCount()).append(',');
        sb.append("\"enqueue_us\":").append(round(pipeline.enqueueMicros())).append(',');
        sb.append("\"enqueue_samples\":").append(pipeline.enqueueSampleCount()).append(',');
        sb.append("\"enqueue_nanos\":").append(pipeline.enqueueWindowNanos()).append(',');
        sb.append("\"batch_ms\":").append(b.toJson()).append(',');
        sb.append("\"persist_ms\":").append(e.toJson()).append(',');
        sb.append("\"alloc\":").append(alloc.toJson()).append(',');
        sb.append("\"schema\":").append(dev.chronicle.storage.Database.SCHEMA_VERSION);
        sb.append('}');
        sender.sendMessage(sb.toString());
    }

    private static double round(double v) {
        return Math.round(v * 1000.0) / 1000.0;
    }

    private static String permissionFor(String sub) {
        return switch (sub) {
            case "inspect" -> "chronicle.inspect";
            case "lookup", "near", "page", "top" -> "chronicle.lookup";
            case "rollback" -> "chronicle.rollback";
            case "restore" -> "chronicle.restore";
            case "undo", "resume" -> "chronicle.undo";
            case "history", "operations" -> "chronicle.history";
            case "cancel" -> "chronicle.cancel";
            case "status" -> "chronicle.status";
            case "reload" -> "chronicle.reload";
            case "purge" -> "chronicle.purge";
            case "verify" -> "chronicle.verify";
            case "heatmap" -> "chronicle.heatmap";
            case "checkpoint" -> "chronicle.checkpoint";
            case "save", "saved" -> "chronicle.saved";
            case "migrate" -> "chronicle.migrate";
            case "gui" -> "chronicle.gui";
            case "version" -> "chronicle.version";
            case "perf" -> "chronicle.perf";
            default -> "chronicle.help";
        };
    }
}
