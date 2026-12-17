package dev.chronicle.capture;

import dev.chronicle.model.Action;
import dev.chronicle.serialize.BlockImage;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.Sign;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockMultiPlaceEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.event.player.PlayerInteractEvent;

/**
 * Player caused block changes, sign edits and fluid source placement.
 *
 * <p>Listeners run at MONITOR with {@code ignoreCancelled = true} so only changes that
 * actually happen are recorded, and so protection plugins have already had their say.</p>
 */
public final class BlockListener implements Listener {

    private final Recorder recorder;

    public BlockListener(Recorder recorder) {
        this.recorder = recorder;
    }

    private ActorRef actor(Player p) {
        return ActorRef.player(p.getName(), p.getUniqueId().toString());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        if (event instanceof BlockMultiPlaceEvent) {
            return; // handled separately so every affected block is recorded
        }
        Block block = event.getBlockPlaced();
        BlockImage before = BlockImage.of(event.getBlockReplacedState());
        BlockImage after = BlockImage.of(block);
        recorder.blockChange(actor(event.getPlayer()), block, before, after,
                Action.PLACE, "place");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMultiPlace(BlockMultiPlaceEvent event) {
        ActorRef actor = actor(event.getPlayer());
        for (BlockState replaced : event.getReplacedBlockStates()) {
            Block block = replaced.getBlock();
            recorder.blockChange(actor, block, BlockImage.of(replaced), BlockImage.of(block),
                    Action.PLACE, "multi-place");
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        BlockImage before = BlockImage.of(block);
        ActorRef actor = actor(event.getPlayer());
        recorder.blockChange(actor, block, before, BlockImage.AIR, Action.BREAK, "break");

        // Vanilla removes the other half of a door, bed or tall plant as a side
        // effect, without firing a second BlockBreakEvent. Measured on Paper 1.21:
        // breaking a door's lower half left the upper half unlogged, so a rollback
        // restored half a door and the upper half's prior state was lost for good.
        // Record the partner explicitly, against the same actor and tick.
        Block partner = MultiBlock.partner(block);
        if (partner != null && MultiBlock.isMultiBlock(partner)
                && !partner.getType().isAir()) {
            recorder.blockChange(actor, partner, BlockImage.of(partner), BlockImage.AIR,
                    Action.BREAK, "break-partner");
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSignChange(SignChangeEvent event) {
        Block block = event.getBlock();
        if (block.getState() instanceof Sign sign) {
            // The event carries the new lines; apply them to a snapshot so the record
            // reflects what the sign will actually show.
            // The Bukkit legacy line accessors exist across the entire supported range;
            // relying on the newer Adventure overloads prevents loading on 1.20.4.
            for (int i = 0; i < 4 && i < event.getLines().length; i++) {
                sign.setLine(i, event.getLine(i));
            }
            recorder.sign(actor(event.getPlayer()), block, sign, "sign-edit");
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBucketEmpty(PlayerBucketEmptyEvent event) {
        Block block = event.getBlock();
        Material fluid = event.getBucket() == Material.LAVA_BUCKET ? Material.LAVA : Material.WATER;
        ActorRef actor = actor(event.getPlayer());
        recorder.blockChange(actor, block, BlockImage.of(block),
                BlockImage.of(fluid, fluid.createBlockData().getAsString()),
                Action.PLACE, "bucket");
        // Register the source so subsequent flow can be attributed to this player.
        recorder.attribution().registerFluid(block.getLocation(), actor);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBucketFill(PlayerBucketFillEvent event) {
        Block block = event.getBlock();
        recorder.blockChange(actor(event.getPlayer()), block, BlockImage.of(block),
                BlockImage.AIR, Action.BREAK, "bucket-fill");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTrample(PlayerInteractEvent event) {
        if (event.getAction() != org.bukkit.event.block.Action.PHYSICAL) {
            return;
        }
        Block block = event.getClickedBlock();
        if (block == null) {
            return;
        }
        Material type = block.getType();
        if (type == Material.FARMLAND || type == Material.TURTLE_EGG) {
            recorder.blockChange(actor(event.getPlayer()), block, BlockImage.of(block),
                    BlockImage.of(type == Material.FARMLAND ? Material.DIRT : Material.AIR,
                            type == Material.FARMLAND
                                    ? Material.DIRT.createBlockData().getAsString()
                                    : "minecraft:air"),
                    Action.CHANGE, "trample");
        }
    }
}
