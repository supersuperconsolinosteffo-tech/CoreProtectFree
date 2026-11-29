package dev.chronicle.gui;

import dev.chronicle.ChroniclePlugin;
import dev.chronicle.model.Category;
import dev.chronicle.query.EventRow;
import dev.chronicle.query.QuerySpec;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * Filterable in-game investigation browser.
 *
 * <p>This is a read-only view: it never exposes rollback or purge actions, so opening the
 * GUI cannot escalate an inspection permission into a destructive one. Destructive actions
 * stay on the command surface where confirmation and permission checks are explicit.</p>
 */
public final class InvestigationGui implements InventoryHolder {

    private static final DateTimeFormatter TIME =
            DateTimeFormatter.ofPattern("MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());
    private static final int SIZE = 54;
    private static final int PAGE_ROWS = 45;

    private static final Map<UUID, InvestigationGui> OPEN = new HashMap<>();

    private final ChroniclePlugin plugin;
    private final Player viewer;
    private final QuerySpec spec = new QuerySpec();
    private final Inventory inventory;
    private List<EventRow> rows = new ArrayList<>();
    private int page;
    private Category categoryFilter;
    private boolean loading;

    public InvestigationGui(ChroniclePlugin plugin, Player viewer) {
        this.plugin = plugin;
        this.viewer = viewer;
        this.inventory = Bukkit.createInventory(this, SIZE,
                plugin.messages().component("gui.title"));
        spec.limit = PAGE_ROWS;
        spec.timeFrom = System.currentTimeMillis() - 86_400_000L;
        spec.timeTo = System.currentTimeMillis();
        if (viewer.getWorld() != null) {
            spec.world = viewer.getWorld().getName();
        }
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    public void open() {
        OPEN.put(viewer.getUniqueId(), this);
        viewer.openInventory(inventory);
        refresh();
    }

    private void refresh() {
        if (loading) {
            return;
        }
        loading = true;
        QuerySpec query = spec.copy();
        query.categories.clear();
        if (categoryFilter != null) {
            query.categories.add(categoryFilter);
        }
        query.offset = page * PAGE_ROWS;
        query.limit = PAGE_ROWS + 1;
        CompletableFuture.supplyAsync(() -> plugin.eventStore().query(query), plugin.dbExecutor())
                .thenAccept(result -> Bukkit.getScheduler().runTask(plugin, () -> {
                    loading = false;
                    boolean more = result.size() > PAGE_ROWS;
                    rows = more ? new ArrayList<>(result.subList(0, PAGE_ROWS))
                            : new ArrayList<>(result);
                    render(more);
                }));
    }

    private void render(boolean more) {
        inventory.clear();
        for (int i = 0; i < rows.size() && i < PAGE_ROWS; i++) {
            inventory.setItem(i, iconFor(rows.get(i)));
        }
        inventory.setItem(45, button(Material.ARROW, "gui.prev", page + 1));
        inventory.setItem(46, button(Material.BOOK, "gui.page-info", page + 1, rows.size()));
        inventory.setItem(47, button(Material.HOPPER, "gui.filter",
                categoryFilter == null ? "all" : categoryFilter.key));
        inventory.setItem(48, button(Material.CLOCK, "gui.window", "24h"));
        inventory.setItem(49, button(Material.BARRIER, "gui.close"));
        inventory.setItem(53, button(Material.SPECTRAL_ARROW, "gui.next", page + 2));
        if (!more) {
            inventory.setItem(53, button(Material.GRAY_STAINED_GLASS_PANE, "gui.no-more"));
        }
    }

    private ItemStack iconFor(EventRow row) {
        Material material = switch (row.category()) {
            case BLOCK -> materialOr(row.action() == dev.chronicle.model.Action.PLACE
                    ? row.matAfter() : row.matBefore(), Material.STONE);
            case CONTAINER -> Material.CHEST;
            case INVENTORY -> Material.ENDER_CHEST;
            case ITEM -> materialOr(row.matAfter(), Material.ITEM_FRAME);
            case ENTITY -> Material.ARMOR_STAND;
            case CHAT -> Material.WRITABLE_BOOK;
            case COMMAND -> Material.COMMAND_BLOCK;
            case SIGN -> Material.OAK_SIGN;
            case SESSION -> Material.PLAYER_HEAD;
            case USERNAME -> Material.NAME_TAG;
            case INTERACTION -> Material.LEVER;
            case CUSTOM -> Material.NETHER_STAR;
        };
        List<Component> lore = new ArrayList<>();
        lore.add(plugin.messages().component("gui.lore-actor", row.actorName()));
        lore.add(plugin.messages().component("gui.lore-action", row.category().key,
                row.action().key));
        lore.add(plugin.messages().component("gui.lore-location", row.worldName(), row.x(),
                row.y(), row.z()));
        lore.add(plugin.messages().component("gui.lore-time",
                TIME.format(Instant.ofEpochMilli(row.time()))));
        lore.add(plugin.messages().component("gui.lore-state", row.matBefore(), row.matAfter()));
        if (row.amount() != 0) {
            lore.add(plugin.messages().component("gui.lore-amount", row.amount(), row.slot()));
        }
        lore.add(plugin.messages().component("gui.lore-id", row.id(), row.seq(), row.reverted()));
        return button(material, "gui.entry-title", lore, row.actorName());
    }

    private static Material materialOr(String key, Material fallback) {
        if (key == null || key.isEmpty()) {
            return fallback;
        }
        Material m = Material.matchMaterial(key);
        if (m == null || !m.isItem()) {
            return fallback;
        }
        return m;
    }

    private ItemStack button(Material material, String key, Object... args) {
        return button(material, key, null, args);
    }

    private ItemStack button(Material material, String key, List<Component> lore, Object... args) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(plugin.messages().component(key, args));
            if (lore != null) {
                meta.lore(lore);
            }
            item.setItemMeta(meta);
        }
        return item;
    }

    void onClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof InvestigationGui gui)) {
            return;
        }
        event.setCancelled(true);
        if (event.getClickedInventory() != gui.inventory) {
            return;
        }
        int slot = event.getRawSlot();
        if (slot < PAGE_ROWS && slot < gui.rows.size()) {
            EventRow row = gui.rows.get(slot);
            gui.viewer.sendMessage(gui.plugin.inspector().renderLookupRow(row));
            return;
        }
        switch (slot) {
            case 45 -> {
                gui.page = Math.max(0, gui.page - 1);
                gui.refresh();
            }
            case 47 -> {
                Category[] values = Category.values();
                int index = gui.categoryFilter == null ? -1
                        : java.util.Arrays.asList(values).indexOf(gui.categoryFilter);
                index = (index + 1) % (values.length + 1);
                gui.categoryFilter = index == values.length ? null : values[index];
                gui.page = 0;
                gui.refresh();
            }
            case 48 -> {
                long now = System.currentTimeMillis();
                long window = gui.spec.timeTo - gui.spec.timeFrom;
                long next = window <= 86_400_000L ? 7L * 86_400_000L
                        : window <= 7L * 86_400_000L ? 30L * 86_400_000L : 86_400_000L;
                gui.spec.timeFrom = now - next;
                gui.spec.timeTo = now;
                gui.page = 0;
                gui.refresh();
            }
            case 49 -> gui.viewer.closeInventory();
            case 53 -> {
                gui.page++;
                gui.refresh();
            }
            default -> {
                // Decorative slot.
            }
        }
    }

    /** Registers the shared GUI listener once, at plugin startup. */
    public static void registerListener(ChroniclePlugin plugin) {
        Bukkit.getPluginManager().registerEvents(new SharedListener(), plugin);
    }

    /** Single listener instance dispatching to whichever GUI is open. */
    public static final class SharedListener implements Listener {

        @EventHandler
        public void onClick(InventoryClickEvent event) {
            if (event.getInventory().getHolder() instanceof InvestigationGui gui) {
                gui.handleClick(event);
            }
        }

        @EventHandler
        public void onDrag(InventoryDragEvent event) {
            if (event.getInventory().getHolder() instanceof InvestigationGui) {
                event.setCancelled(true);
            }
        }

        @EventHandler
        public void onClose(org.bukkit.event.inventory.InventoryCloseEvent event) {
            if (event.getInventory().getHolder() instanceof InvestigationGui gui) {
                OPEN.remove(gui.viewer.getUniqueId());
            }
        }
    }

    private void handleClick(InventoryClickEvent event) {
        onClick(event);
    }

    public static int openCount() {
        return OPEN.size();
    }
}
