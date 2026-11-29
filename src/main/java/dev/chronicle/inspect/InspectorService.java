package dev.chronicle.inspect;

import dev.chronicle.i18n.Messages;
import dev.chronicle.model.Category;
import dev.chronicle.query.EventRow;
import dev.chronicle.storage.EventStore;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

/**
 * Block inspection with interactive, paginated chat output.
 *
 * <p>Left click reports the history of the clicked block; right click reports the history
 * of the adjacent face, which is how an administrator finds who removed a block that is no
 * longer there.</p>
 */
public final class InspectorService implements Listener {

    private static final DateTimeFormatter TIME =
            DateTimeFormatter.ofPattern("MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());

    private final Plugin plugin;
    private final EventStore store;
    private final Messages messages;
    private final Map<UUID, Boolean> enabled = new ConcurrentHashMap<>();
    private final Map<UUID, Session> sessions = new ConcurrentHashMap<>();

    public InspectorService(Plugin plugin, EventStore store, Messages messages) {
        this.plugin = plugin;
        this.store = store;
        this.messages = messages;
    }

    private static final class Session {
        String worldName;
        int worldId;
        int x;
        int y;
        int z;
        int page;
        int pageSize = 8;
        List<EventRow> rows = new ArrayList<>();
    }

    public boolean isEnabled(Player player) {
        return enabled.getOrDefault(player.getUniqueId(), false);
    }

    public boolean toggle(Player player) {
        boolean next = !isEnabled(player);
        enabled.put(player.getUniqueId(), next);
        if (!next) {
            sessions.remove(player.getUniqueId());
        }
        return next;
    }

    public void setEnabled(Player player, boolean value) {
        enabled.put(player.getUniqueId(), value);
    }

    public int activeInspectors() {
        return enabled.size();
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onQuit(PlayerQuitEvent event) {
        enabled.remove(event.getPlayer().getUniqueId());
        sessions.remove(event.getPlayer().getUniqueId());
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = false)
    public void onInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        if (!isEnabled(player)) {
            return;
        }
        if (event.getAction() != Action.LEFT_CLICK_BLOCK
                && event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        Block block = event.getClickedBlock();
        if (block == null) {
            return;
        }
        var config = ((dev.chronicle.ChroniclePlugin) plugin).chronicleConfig();
        if (config.inspectorRequireTool) {
            ItemStack hand = player.getInventory().getItemInMainHand();
            if (hand.getType() != config.inspectorTool) {
                return;
            }
        }
        event.setCancelled(true);
        Block target = event.getAction() == Action.RIGHT_CLICK_BLOCK
                ? block.getRelative(event.getBlockFace()) : block;
        inspect(player, target.getLocation());
    }

    /** Loads and renders the history of one position. */
    public void inspect(Player player, Location location) {
        if (!player.hasPermission("chronicle.inspect")) {
            player.sendMessage(messages.prefixed("error.no-permission"));
            return;
        }
        int worldId = store.resolveWorldId(
                ((dev.chronicle.ChroniclePlugin) plugin).chronicleConfig().serverId,
                location.getWorld().getName());
        Session session = new Session();
        session.worldName = location.getWorld().getName();
        session.worldId = worldId;
        session.x = location.getBlockX();
        session.y = location.getBlockY();
        session.z = location.getBlockZ();
        session.pageSize = Math.max(1,
                ((dev.chronicle.ChroniclePlugin) plugin).chronicleConfig().inspectorHistoryLines);
        sessions.put(player.getUniqueId(), session);
        if (worldId < 0) {
            player.sendMessage(messages.prefixed("inspect.empty",
                    session.x, session.y, session.z, session.worldName));
            return;
        }
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            List<EventRow> rows = store.atLocation(worldId, session.x, session.y, session.z, 500);
            plugin.getServer().getScheduler().runTask(plugin, () -> {
                session.rows = rows;
                render(player, session);
            });
        });
    }

    public void page(Player player, int page) {
        Session session = sessions.get(player.getUniqueId());
        if (session == null) {
            player.sendMessage(messages.prefixed("inspect.no-session"));
            return;
        }
        session.page = Math.max(0, page - 1);
        render(player, session);
    }

    private void render(Player player, Session session) {
        if (session.rows.isEmpty()) {
            player.sendMessage(messages.prefixed("inspect.empty",
                    session.x, session.y, session.z, session.worldName));
            return;
        }
        int pages = (session.rows.size() + session.pageSize - 1) / session.pageSize;
        session.page = Math.min(session.page, pages - 1);
        player.sendMessage(messages.prefixed("inspect.header",
                session.x, session.y, session.z, session.worldName,
                session.rows.size(), session.page + 1, pages));
        int start = session.page * session.pageSize;
        int end = Math.min(session.rows.size(), start + session.pageSize);
        for (int i = start; i < end; i++) {
            player.sendMessage(renderRow(session.rows.get(i)));
        }
        player.sendMessage(navigation(session.page + 1, pages));
    }

    /** Renders one record as a rich, hoverable line. */
    public Component renderRow(EventRow row) {
        String time = TIME.format(Instant.ofEpochMilli(row.time()));
        String action = describeAction(row);
        Component line = messages.component("inspect.row", time, row.actorName(), action);
        String detail = messages.plain("inspect.detail",
                row.category().key, row.action().key, row.matBefore(), row.matAfter(),
                row.cause(), row.seq(), row.id(), row.reverted());
        return line.hoverEvent(HoverEvent.showText(Component.text(detail)))
                .clickEvent(ClickEvent.runCommand("/chronicle history " + row.id()));
    }

    private String describeAction(EventRow row) {
        return switch (row.category()) {
            case BLOCK -> row.action().key + " " + (row.action() == dev.chronicle.model.Action.PLACE
                    ? row.matAfter() : row.matBefore());
            case CONTAINER, INVENTORY, ITEM -> (row.amount() >= 0 ? "+" : "") + row.amount()
                    + " " + row.matAfter();
            case ENTITY -> row.action().key + " " + row.matAfter();
            case CHAT, COMMAND, SIGN, USERNAME -> row.cause();
            case SESSION -> row.action().key;
            default -> row.action().key;
        };
    }

    private Component navigation(int page, int pages) {
        Component prev = messages.component("inspect.prev")
                .clickEvent(ClickEvent.runCommand("/chronicle page " + Math.max(1, page - 1)))
                .hoverEvent(HoverEvent.showText(messages.component("inspect.prev-hover")));
        Component next = messages.component("inspect.next")
                .clickEvent(ClickEvent.runCommand("/chronicle page " + Math.min(pages, page + 1)))
                .hoverEvent(HoverEvent.showText(messages.component("inspect.next-hover")));
        return prev.append(Component.text("  ")).append(next)
                .append(Component.text("  " + page + "/" + pages));
    }

    /** Lookup rendering shared with the command layer. */
    public Component renderLookupRow(EventRow row) {
        String time = TIME.format(Instant.ofEpochMilli(row.time()));
        String where = row.worldName() + " " + row.x() + "," + row.y() + "," + row.z();
        Component line = messages.component("lookup.row", time, row.actorName(),
                describeAction(row), where);
        return line.hoverEvent(HoverEvent.showText(Component.text(
                        messages.plain("inspect.detail", row.category().key, row.action().key,
                                row.matBefore(), row.matAfter(), row.cause(), row.seq(),
                                row.id(), row.reverted()))))
                .clickEvent(ClickEvent.runCommand("/chronicle history " + row.id()));
    }

    public Map<String, Object> sessionInfo(Player player) {
        Session s = sessions.get(player.getUniqueId());
        Map<String, Object> out = new HashMap<>();
        if (s != null) {
            out.put("world", s.worldName);
            out.put("x", s.x);
            out.put("y", s.y);
            out.put("z", s.z);
            out.put("records", s.rows.size());
        }
        return out;
    }

    public void clear() {
        enabled.clear();
        sessions.clear();
    }

    public static Category[] inspectableCategories() {
        return Category.values();
    }
}
