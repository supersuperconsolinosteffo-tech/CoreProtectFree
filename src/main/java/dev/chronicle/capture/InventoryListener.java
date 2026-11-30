package dev.chronicle.capture;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import dev.chronicle.model.Action;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.block.BlockState;
import org.bukkit.block.Container;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.inventory.InventoryPickupItemEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerItemBreakEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

/**
 * Container and inventory transaction capture.
 *
 * <p>Click and drag interactions are resolved by comparing exact before/after snapshots
 * of the affected inventories, rather than by guessing from the click type. This is what
 * makes shift-clicks, number-key swaps, double-click collection, drags and offhand swaps
 * record the true per-slot delta instead of an approximation.</p>
 *
 * <p>Snapshots are <em>chained</em>: when several interactions happen in one tick, each
 * one is settled against the contents observed immediately before the next interaction,
 * and only the last is settled at the end of the tick. Diffing every interaction against
 * the same end-of-tick state would report the cumulative change once per click and
 * multiply the recorded quantities.</p>
 *
 * <p>Hopper/dropper transfers are captured from {@link InventoryMoveItemEvent}, which
 * reports both endpoints, so both sides of the transfer are recorded exactly once.</p>
 */
public final class InventoryListener implements Listener {

    private final Recorder recorder;
    private final Plugin plugin;
    private final List<Pending> pending = new ArrayList<>();
    private boolean tickScheduled;

    public InventoryListener(Recorder recorder, Plugin plugin) {
        this.recorder = recorder;
        this.plugin = plugin;
    }

    private record Pending(Player player, Inventory top, Inventory bottom,
                           ItemStack[] topBefore, ItemStack[] bottomBefore, String cause) {
    }

    private static ItemStack[] snapshot(Inventory inv) {
        if (inv == null) {
            return new ItemStack[0];
        }
        ItemStack[] contents = inv.getContents();
        ItemStack[] copy = new ItemStack[contents.length];
        for (int i = 0; i < contents.length; i++) {
            copy[i] = contents[i] == null ? null : contents[i].clone();
        }
        return copy;
    }

    private void capture(InventoryEvent event, Player player, String cause) {
        if (player == null) {
            return;
        }
        if (!recorder.config().logContainers && !recorder.config().logInventories) {
            return;
        }
        // Settle any earlier interaction first. Its "after" state is the state
        // immediately before this interaction, NOT the end-of-tick state. Without
        // this, several clicks in one tick would each be diffed against the same
        // final contents and every one of them would report the whole cumulative
        // delta, multiplying the recorded quantities.
        settlePending();
        Inventory top = event.getInventory();
        Inventory bottom = player.getInventory();
        boolean same = top.equals(bottom);
        pending.add(new Pending(player, top, same ? null : bottom, snapshot(top),
                same ? null : snapshot(bottom), cause));
        scheduleTick();
    }

    /**
     * Arranges for the pending interactions to be settled.
     *
     * <p>The authoritative settle point is {@link ServerTickEndEvent}, which fires at the
     * end of the tick the click happened in. A {@code runTask} callback runs on the
     * <em>next</em> tick, which widened the observation window by up to 50 ms: a hopper
     * or another plugin mutating the same inventory in between would be attributed to
     * the clicking player. The scheduled task is kept only as a backstop for servers
     * that do not fire the tick-end event; {@code settlePending} clears the queue, so
     * whichever runs first wins and the second is a no-op.</p>
     */
    private void scheduleTick() {
        if (tickScheduled) {
            return;
        }
        tickScheduled = true;
        plugin.getServer().getScheduler().runTask(plugin, this::resolvePending);
    }

    /** True end-of-tick settle point on Paper. */
    @EventHandler
    public void onTickEnd(ServerTickEndEvent event) {
        if (!pending.isEmpty()) {
            resolvePending();
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onClick(InventoryClickEvent event) {
        capture(event, event.getWhoClicked() instanceof Player p ? p : null,
                "click:" + event.getClick().name().toLowerCase(java.util.Locale.ROOT));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDrag(InventoryDragEvent event) {
        capture(event, event.getWhoClicked() instanceof Player p ? p : null, "drag");
    }

    /**
     * Compares snapshots against the settled inventories and emits one record per changed
     * slot. Runs on the server thread at the end of the tick in which the click happened
     * (via {@link ServerTickEndEvent}), or on the following tick as a fallback.
     */
    public void resolvePending() {
        tickScheduled = false;
        settlePending();
    }

    /**
     * Emits one record per changed slot for every settled interaction, comparing each
     * interaction's own before snapshot with the inventory contents observed now.
     */
    private void settlePending() {
        if (pending.isEmpty()) {
            return;
        }
        List<Pending> batch = new ArrayList<>(pending);
        pending.clear();
        for (Pending p : batch) {
            try {
                diff(p.player(), p.top(), p.topBefore(), true, p.cause());
                if (p.bottom() != null) {
                    diff(p.player(), p.bottom(), p.bottomBefore(), false, p.cause());
                }
            } catch (Throwable t) {
                plugin.getLogger().warning("inventory diff failed: " + t);
            }
        }
    }

    private void diff(Player player, Inventory inv, ItemStack[] before, boolean top, String cause) {
        if (inv == null) {
            return;
        }
        ItemStack[] after = inv.getContents();
        int n = Math.max(before.length, after.length);
        ActorRef actor = ActorRef.player(player.getName(), player.getUniqueId().toString());
        Location loc = locationOf(inv, player);
        String holderType = holderTypeOf(inv);
        boolean isContainer = top && inv.getHolder() instanceof Container;
        for (int slot = 0; slot < n; slot++) {
            ItemStack b = slot < before.length ? before[slot] : null;
            ItemStack a = slot < after.length ? after[slot] : null;
            if (sameItem(b, a)) {
                continue;
            }
            boolean bEmpty = b == null || b.getType().isAir();
            boolean aEmpty = a == null || a.getType().isAir();
            if (!bEmpty && !aEmpty && b.isSimilar(a)) {
                // Same item and components, only the count moved. Record the signed
                // delta once. Emitting a REMOVE of the whole old stack plus an ADD of
                // the whole new stack would inflate both sides: a slot going 1 -> 2
                // would be logged as -1 and +2 instead of a single +1.
                int delta = a.getAmount() - b.getAmount();
                if (delta == 0) {
                    continue;
                }
                ItemStack portion = a.clone();
                portion.setAmount(Math.abs(delta));
                emit(actor, loc, isContainer, delta > 0 ? Action.ADD : Action.REMOVE,
                        portion, slot, holderType, cause);
                continue;
            }
            // The slot changed to a different item (or was filled/emptied): the old
            // contents really did leave and the new contents really did arrive.
            if (!bEmpty) {
                emit(actor, loc, isContainer, Action.REMOVE, b, slot, holderType, cause);
            }
            if (!aEmpty) {
                emit(actor, loc, isContainer, Action.ADD, a, slot, holderType, cause);
            }
        }
    }

    private void emit(ActorRef actor, Location loc, boolean container, Action action,
                      ItemStack item, int slot, String holderType, String cause) {
        if (container) {
            recorder.container(actor, loc, action, item, slot, holderType, null, cause);
        } else {
            recorder.inventory(actor, loc, action, item, slot, holderType, cause);
        }
    }

    private static boolean sameItem(ItemStack a, ItemStack b) {
        boolean aEmpty = a == null || a.getType().isAir();
        boolean bEmpty = b == null || b.getType().isAir();
        if (aEmpty && bEmpty) {
            return true;
        }
        if (aEmpty || bEmpty) {
            return false;
        }
        return a.equals(b);
    }

    private static Location locationOf(Inventory inv, Player player) {
        Location loc = inv.getLocation();
        if (loc != null) {
            return loc;
        }
        InventoryHolder holder = inv.getHolder();
        if (holder instanceof BlockState state) {
            return state.getLocation();
        }
        if (holder instanceof org.bukkit.entity.Entity entity) {
            return entity.getLocation();
        }
        // Automated transfers have no player. Returning null (rather than throwing)
        // lets the caller skip a holder whose position cannot be determined, such as
        // a virtual or plugin-created inventory.
        return player == null ? null : player.getLocation();
    }

    private static String holderTypeOf(Inventory inv) {
        InventoryHolder holder = inv.getHolder();
        if (holder instanceof Container) {
            return inv.getType().name().toLowerCase(java.util.Locale.ROOT);
        }
        if (holder instanceof Player) {
            return "player";
        }
        return inv.getType().name().toLowerCase(java.util.Locale.ROOT);
    }

    // ------------------------------------------------------------------ automated transfers

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMoveItem(InventoryMoveItemEvent event) {
        if (!recorder.config().logContainers) {
            return;
        }
        // An automated transfer must not be attributed to a player click that is
        // still pending: settle the click against the pre-transfer contents first.
        settlePending();
        Inventory source = event.getSource();
        Inventory dest = event.getDestination();
        ItemStack item = event.getItem();
        if (item == null || item.getType().isAir()) {
            return;
        }
        ActorRef actor = mechanismActor(event.getInitiator());
        Location srcLoc = locationOf(source, null);
        Location dstLoc = locationOf(dest, null);
        if (srcLoc == null || dstLoc == null) {
            return;
        }
        int srcSlot = findSlot(source, item);
        int dstSlot = firstEmptyOrMatching(dest, item);
        String cause = actor.name().substring(1) + "-transfer";
        recorder.container(actor, srcLoc, Action.REMOVE, item, srcSlot,
                holderTypeOf(source), dstLoc, cause);
        recorder.container(actor, dstLoc, Action.ADD, item, dstSlot,
                holderTypeOf(dest), srcLoc, cause);
    }

    private ActorRef mechanismActor(Inventory initiator) {
        InventoryType type = initiator.getType();
        return switch (type) {
            case HOPPER -> ActorRef.HOPPER;
            case DROPPER -> ActorRef.DROPPER;
            case DISPENSER -> ActorRef.DISPENSER;
            case CRAFTER -> ActorRef.CRAFTER;
            default -> ActorRef.mech("#" + type.name().toLowerCase(java.util.Locale.ROOT));
        };
    }

    private static int findSlot(Inventory inv, ItemStack item) {
        ItemStack[] contents = inv.getContents();
        for (int i = 0; i < contents.length; i++) {
            if (contents[i] != null && contents[i].isSimilar(item)) {
                return i;
            }
        }
        return -1;
    }

    private static int firstEmptyOrMatching(Inventory inv, ItemStack item) {
        ItemStack[] contents = inv.getContents();
        for (int i = 0; i < contents.length; i++) {
            if (contents[i] != null && contents[i].isSimilar(item)
                    && contents[i].getAmount() + item.getAmount()
                        <= contents[i].getMaxStackSize()) {
                return i;
            }
        }
        for (int i = 0; i < contents.length; i++) {
            if (contents[i] == null || contents[i].getType().isAir()) {
                return i;
            }
        }
        return -1;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onHopperPickup(InventoryPickupItemEvent event) {
        if (!recorder.config().logContainers) {
            return;
        }
        Inventory inv = event.getInventory();
        Location loc = locationOf(inv, null);
        if (loc == null) {
            return;
        }
        ItemStack item = event.getItem().getItemStack();
        ActorRef actor = mechanismActor(inv);
        recorder.container(actor, loc, Action.ADD, item, firstEmptyOrMatching(inv, item),
                holderTypeOf(inv), event.getItem().getLocation(), "hopper-pickup");
        recorder.item(actor, event.getItem().getLocation(), Action.REMOVE, item, "hopper-pickup");
    }

    // ------------------------------------------------------------------ loose items

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDrop(PlayerDropItemEvent event) {
        Player p = event.getPlayer();
        recorder.item(ActorRef.player(p.getName(), p.getUniqueId().toString()),
                event.getItemDrop().getLocation(), Action.REMOVE,
                event.getItemDrop().getItemStack(), "drop");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPickup(EntityPickupItemEvent event) {
        if (!(event.getEntity() instanceof Player p)) {
            return;
        }
        recorder.item(ActorRef.player(p.getName(), p.getUniqueId().toString()),
                event.getItem().getLocation(), Action.ADD,
                event.getItem().getItemStack(), "pickup");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onConsume(PlayerItemConsumeEvent event) {
        Player p = event.getPlayer();
        recorder.item(ActorRef.player(p.getName(), p.getUniqueId().toString()),
                p.getLocation(), Action.REMOVE, event.getItem(), "consume");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onItemBreak(PlayerItemBreakEvent event) {
        Player p = event.getPlayer();
        recorder.item(ActorRef.player(p.getName(), p.getUniqueId().toString()),
                p.getLocation(), Action.REMOVE, event.getBrokenItem(), "item-break");
    }
}
