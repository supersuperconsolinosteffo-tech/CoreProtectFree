package dev.chronicle.capture;

import dev.chronicle.config.ChronicleConfig;
import dev.chronicle.model.Action;
import dev.chronicle.serialize.BlockImage;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBurnEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockFadeEvent;
import org.bukkit.event.block.BlockFertilizeEvent;
import org.bukkit.event.block.BlockFormEvent;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.block.BlockGrowEvent;
import org.bukkit.event.block.BlockIgniteEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.block.BlockSpreadEvent;
import org.bukkit.event.block.LeavesDecayEvent;
import org.bukkit.event.block.MoistureChangeEvent;
import org.bukkit.event.block.SpongeAbsorbEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.world.PortalCreateEvent;
import org.bukkit.event.world.StructureGrowEvent;

/**
 * Natural, environmental and mechanical world changes.
 *
 * <p>Every handler resolves an explicit cause. Where a reliable causal chain exists (a
 * player primed the TNT, a player placed the fluid source) the human actor is propagated;
 * otherwise an environmental actor is recorded. Nearby players are never guessed.</p>
 */
public final class EnvironmentListener implements Listener {

    private final Recorder recorder;

    public EnvironmentListener(Recorder recorder) {
        this.recorder = recorder;
    }

    private ChronicleConfig cfg() {
        return recorder.config();
    }

    // ------------------------------------------------------------------ explosions

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEntityExplode(EntityExplodeEvent event) {
        if (!cfg().logExplosions) {
            return;
        }
        Entity entity = event.getEntity();
        ActorRef actor = explosionActor(entity);
        List<Block> blocks = event.blockList();
        for (Block block : blocks) {
            recorder.blockChange(actor, block, BlockImage.of(block), BlockImage.AIR,
                    Action.BREAK, "explosion");
        }
        if (entity != null && "tnt".equals(entity.getType().getKey().getKey())) {
            recorder.attribution().clearTnt(entity);
        }
    }

    private ActorRef explosionActor(Entity entity) {
        if (entity == null) {
            return ActorRef.EXPLOSION;
        }
        // Use namespaced keys rather than newer EntityType enum constants: Paper renamed
        // and added several EntityType constants after 1.20.4. Keys are stable across the
        // supported generations, and unknown explosion sources retain the generic actor.
        return switch (entity.getType().getKey().getKey()) {
            case "tnt" -> recorder.attribution().tntSource(entity);
            case "creeper" -> ActorRef.CREEPER;
            case "fireball" -> ActorRef.GHAST;
            case "end_crystal", "ender_crystal" -> ActorRef.ENDER_CRYSTAL;
            case "wither_skull" -> ActorRef.env("#wither");
            default -> ActorRef.EXPLOSION;
        };
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockExplode(BlockExplodeEvent event) {
        if (!cfg().logExplosions) {
            return;
        }
        for (Block block : event.blockList()) {
            recorder.blockChange(ActorRef.EXPLOSION, block, BlockImage.of(block),
                    BlockImage.AIR, Action.BREAK, "block-explosion");
        }
    }

    // ------------------------------------------------------------------ fluids

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onFlow(BlockFromToEvent event) {
        if (!cfg().logFluids) {
            return;
        }
        Block from = event.getBlock();
        Block to = event.getToBlock();
        Material fluid = from.getType();
        if (fluid != Material.WATER && fluid != Material.LAVA) {
            // Dragon egg teleport and similar; record generically.
            recorder.blockChange(ActorRef.env("#physics"), to, BlockImage.of(to),
                    BlockImage.of(from), Action.CHANGE, "from-to");
            return;
        }
        ActorRef fallback = fluid == Material.LAVA ? ActorRef.LAVA : ActorRef.WATER;
        ActorRef actor = recorder.attribution()
                .fluidSource(from.getLocation(), to.getLocation(), fallback);
        BlockImage before = BlockImage.of(to);
        BlockImage after = BlockImage.of(fluid, fluid.createBlockData().getAsString());
        recorder.blockChange(actor, to, before, after, Action.CHANGE, "flow");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSpongeAbsorb(SpongeAbsorbEvent event) {
        if (!cfg().logFluids) {
            return;
        }
        for (BlockState state : event.getBlocks()) {
            Block block = state.getBlock();
            recorder.blockChange(ActorRef.mech("#sponge"), block, BlockImage.of(state),
                    BlockImage.AIR, Action.BREAK, "sponge");
        }
    }

    // ------------------------------------------------------------------ pistons

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPistonExtend(BlockPistonExtendEvent event) {
        if (!cfg().logPistons) {
            return;
        }
        recordPiston(event.getBlocks(), event.getDirection(), "piston-extend");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPistonRetract(BlockPistonRetractEvent event) {
        if (!cfg().logPistons) {
            return;
        }
        recordPiston(event.getBlocks(), event.getDirection(), "piston-retract");
    }

    private void recordPiston(List<Block> blocks, BlockFace direction, String cause) {
        for (Block block : blocks) {
            Block destination = block.getRelative(direction);
            BlockImage moving = BlockImage.of(block);
            BlockImage destBefore = BlockImage.of(destination);
            // Two records: what arrives at the destination and what leaves the origin.
            recorder.blockChange(ActorRef.PISTON, destination, destBefore, moving,
                    Action.CHANGE, cause);
            recorder.blockChange(ActorRef.PISTON, block, moving, BlockImage.AIR,
                    Action.CHANGE, cause);
        }
    }

    // ------------------------------------------------------------------ entity driven block changes

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEntityChangeBlock(EntityChangeBlockEvent event) {
        if (!cfg().logEntityGrief && !cfg().logGravity) {
            return;
        }
        Entity entity = event.getEntity();
        Block block = event.getBlock();
        Material to = event.getTo();
        ActorRef actor;
        String cause;
        if (entity instanceof FallingBlock falling) {
            if (!cfg().logGravity) {
                return;
            }
            actor = ActorRef.GRAVITY;
            cause = "gravity";
            BlockImage before = BlockImage.of(block);
            BlockImage after = to.isAir()
                    ? BlockImage.AIR
                    : BlockImage.of(to, falling.getBlockData().getAsString());
            recorder.blockChange(actor, block, before, after, Action.CHANGE, cause);
            return;
        }
        // EntityType enum names vary between Bukkit generations (e.g. SNOWMAN versus
        // SNOW_GOLEM). Minecraft registry keys are stable and avoid linking to constants
        // absent from the oldest API in the support range.
        switch (entity.getType().getKey().getKey()) {
            case "enderman" -> {
                actor = ActorRef.ENDERMAN;
                cause = "enderman";
            }
            case "ender_dragon" -> {
                actor = ActorRef.ENDER_DRAGON;
                cause = "ender-dragon";
            }
            case "silverfish" -> {
                actor = ActorRef.env("#silverfish");
                cause = "infest";
            }
            case "ravager" -> {
                actor = ActorRef.env("#ravager");
                cause = "ravager";
            }
            case "snow_golem", "snowman" -> {
                actor = ActorRef.env("#snowman");
                cause = "snowman";
            }
            case "wither" -> {
                actor = ActorRef.env("#wither");
                cause = "wither";
            }
            default -> {
                if (entity.getType().getKey().getKey().contains("zombie")) {
                    actor = ActorRef.env("#zombie");
                    cause = "door-break";
                } else {
                    actor = ActorRef.env("#" + entity.getType().getKey().getKey());
                    cause = "entity-change";
                }
            }
        }
        if (!cfg().logEntityGrief) {
            return;
        }
        BlockImage before = BlockImage.of(block);
        BlockImage after = to.isAir() ? BlockImage.AIR
                : BlockImage.of(to, to.createBlockData().getAsString());
        recorder.blockChange(actor, block, before, after, Action.CHANGE, cause);
    }

    // ------------------------------------------------------------------ fire

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onIgnite(BlockIgniteEvent event) {
        if (!cfg().logFire) {
            return;
        }
        Block block = event.getBlock();
        Player player = event.getPlayer();
        ActorRef actor = player != null
                ? ActorRef.player(player.getName(), player.getUniqueId().toString())
                : switch (event.getCause()) {
                    case LAVA -> ActorRef.LAVA;
                    case LIGHTNING -> ActorRef.LIGHTNING;
                    case SPREAD -> ActorRef.FIRE;
                    case ENDER_CRYSTAL -> ActorRef.ENDER_CRYSTAL;
                    default -> ActorRef.FIRE;
                };
        recorder.attribution().registerFire(block.getLocation(), actor);
        recorder.blockChange(actor, block, BlockImage.of(block),
                BlockImage.of(Material.FIRE, Material.FIRE.createBlockData().getAsString()),
                Action.PLACE, "ignite:" + event.getCause().name().toLowerCase(java.util.Locale.ROOT));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBurn(BlockBurnEvent event) {
        if (!cfg().logFire) {
            return;
        }
        Block block = event.getBlock();
        ActorRef actor = recorder.attribution().fireSource(block.getLocation(), ActorRef.FIRE);
        recorder.blockChange(actor, block, BlockImage.of(block), BlockImage.AIR,
                Action.BREAK, "burn");
    }

    // ------------------------------------------------------------------ growth and decay

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onGrow(BlockGrowEvent event) {
        if (!cfg().logGrowth) {
            return;
        }
        Block block = event.getBlock();
        recorder.blockChange(ActorRef.GROWTH, block, BlockImage.of(block),
                BlockImage.of(event.getNewState()), Action.CHANGE, "grow");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSpread(BlockSpreadEvent event) {
        if (!cfg().logGrowth) {
            return;
        }
        Block block = event.getBlock();
        Material newType = event.getNewState().getType();
        ActorRef actor = newType.getKey().getKey().startsWith("sculk")
                ? ActorRef.SCULK : ActorRef.GROWTH;
        recorder.blockChange(actor, block, BlockImage.of(block),
                BlockImage.of(event.getNewState()), Action.CHANGE, "spread");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onForm(BlockFormEvent event) {
        ChronicleConfig c = cfg();
        Material newType = event.getNewState().getType();
        boolean snow = newType == Material.SNOW || newType == Material.SNOW_BLOCK
                || newType == Material.POWDER_SNOW;
        if (snow ? !c.logSnow : !c.logFluids && !c.logGrowth) {
            return;
        }
        Block block = event.getBlock();
        ActorRef actor = snow ? ActorRef.SNOW
                : switch (newType) {
                    case OBSIDIAN -> ActorRef.LAVA;
                    case COBBLESTONE, STONE, BASALT -> ActorRef.WATER;
                    default -> ActorRef.env("#form");
                };
        recorder.blockChange(actor, block, BlockImage.of(block),
                BlockImage.of(event.getNewState()), Action.CHANGE, "form");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onFade(BlockFadeEvent event) {
        if (!cfg().logDecay) {
            return;
        }
        Block block = event.getBlock();
        recorder.blockChange(ActorRef.DECAY, block, BlockImage.of(block),
                BlockImage.of(event.getNewState()), Action.CHANGE, "fade");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onLeavesDecay(LeavesDecayEvent event) {
        if (!cfg().logDecay) {
            return;
        }
        Block block = event.getBlock();
        recorder.blockChange(ActorRef.DECAY, block, BlockImage.of(block), BlockImage.AIR,
                Action.BREAK, "leaf-decay");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onStructureGrow(StructureGrowEvent event) {
        if (!cfg().logGrowth) {
            return;
        }
        Player player = event.getPlayer();
        ActorRef actor = player != null
                ? ActorRef.player(player.getName(), player.getUniqueId().toString())
                : ActorRef.GROWTH;
        for (BlockState state : event.getBlocks()) {
            Block block = state.getBlock();
            recorder.blockChange(actor, block, BlockImage.of(block), BlockImage.of(state),
                    Action.CHANGE, "tree-growth");
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onFertilize(BlockFertilizeEvent event) {
        if (!cfg().logGrowth) {
            return;
        }
        Player player = event.getPlayer();
        ActorRef actor = player != null
                ? ActorRef.player(player.getName(), player.getUniqueId().toString())
                : ActorRef.GROWTH;
        for (BlockState state : event.getBlocks()) {
            Block block = state.getBlock();
            recorder.blockChange(actor, block, BlockImage.of(block), BlockImage.of(state),
                    Action.CHANGE, "fertilize");
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMoisture(MoistureChangeEvent event) {
        if (!cfg().logGrowth) {
            return;
        }
        Block block = event.getBlock();
        recorder.blockChange(ActorRef.DECAY, block, BlockImage.of(block),
                BlockImage.of(event.getNewState()), Action.CHANGE, "moisture");
    }

    // ------------------------------------------------------------------ portals

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPortalCreate(PortalCreateEvent event) {
        if (!cfg().logPortals) {
            return;
        }
        Entity entity = event.getEntity();
        ActorRef actor = entity instanceof Player p
                ? ActorRef.player(p.getName(), p.getUniqueId().toString())
                : ActorRef.PORTAL;
        for (BlockState state : event.getBlocks()) {
            Block block = state.getBlock();
            recorder.blockChange(actor, block, BlockImage.of(block), BlockImage.of(state),
                    Action.CHANGE, "portal:" + event.getReason().name()
                            .toLowerCase(java.util.Locale.ROOT));
        }
    }
}
