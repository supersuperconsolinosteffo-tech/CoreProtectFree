package dev.chronicle.capture;

import dev.chronicle.model.Action;
import dev.chronicle.serialize.EntityCodec;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.entity.EntityTransformEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.hanging.HangingBreakByEntityEvent;
import org.bukkit.event.hanging.HangingBreakEvent;
import org.bukkit.event.hanging.HangingPlaceEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;

/**
 * Entity lifecycle, interactions and projectile activity.
 */
public final class EntityListener implements Listener {

    private final Recorder recorder;

    public EntityListener(Recorder recorder) {
        this.recorder = recorder;
    }

    private static ActorRef player(Player p) {
        return ActorRef.player(p.getName(), p.getUniqueId().toString());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDeath(EntityDeathEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity instanceof Player) {
            // Player deaths are recorded with the death cause for investigation.
            Player p = (Player) entity;
            ActorRef killer = p.getKiller() != null ? player(p.getKiller()) : deathCause(entity);
            recorder.entity(killer, entity, Action.KILL,
                    "player-death:" + causeName(entity), EntityCodec.capture(entity));
            return;
        }
        Player killer = entity.getKiller();
        ActorRef actor = killer != null ? player(killer) : deathCause(entity);
        recorder.entity(actor, entity, Action.KILL, causeName(entity), EntityCodec.capture(entity));
    }

    private static String causeName(LivingEntity entity) {
        if (entity.getLastDamageCause() == null) {
            return "unknown";
        }
        return entity.getLastDamageCause().getCause().name().toLowerCase(java.util.Locale.ROOT);
    }

    private ActorRef deathCause(LivingEntity entity) {
        if (entity.getLastDamageCause() instanceof EntityDamageByEntityEvent byEntity) {
            Entity damager = byEntity.getDamager();
            if (damager instanceof Projectile projectile) {
                return recorder.attribution().projectileSource(projectile,
                        ActorRef.env("#" + damager.getType().getKey().getKey()));
            }
            if (damager instanceof Player p) {
                return player(p);
            }
            return ActorRef.env("#" + damager.getType().getKey().getKey());
        }
        return ActorRef.env("#" + causeName(entity));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSpawn(EntitySpawnEvent event) {
        if (!recorder.config().logEntitySpawns) {
            return;
        }
        Entity entity = event.getEntity();
        String reason = event instanceof org.bukkit.event.entity.CreatureSpawnEvent creature
                ? creature.getSpawnReason().name().toLowerCase(java.util.Locale.ROOT)
                : "spawn";
        recorder.entity(ActorRef.env("#spawn"), entity, Action.SPAWN, reason,
                EntityCodec.capture(entity));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTransform(EntityTransformEvent event) {
        Entity original = event.getEntity();
        recorder.entity(ActorRef.env("#transform"), original, Action.TRANSFORM,
                event.getTransformReason().name().toLowerCase(java.util.Locale.ROOT),
                EntityCodec.capture(event.getTransformedEntity()));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onInteractEntity(PlayerInteractEntityEvent event) {
        if (!recorder.config().logInteractions) {
            return;
        }
        Entity entity = event.getRightClicked();
        recorder.interaction(player(event.getPlayer()), entity.getLocation(),
                entity.getType().getKey().toString(), "entity-interact");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onHangingPlace(HangingPlaceEvent event) {
        if (event.getPlayer() == null) {
            return;
        }
        Entity entity = event.getEntity();
        recorder.entity(player(event.getPlayer()), entity, Action.SPAWN, "hanging-place",
                EntityCodec.capture(entity));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onHangingBreak(HangingBreakEvent event) {
        if (event instanceof HangingBreakByEntityEvent byEntity) {
            Entity remover = byEntity.getRemover();
            ActorRef actor = remover instanceof Player p ? player(p)
                    : remover == null ? ActorRef.UNKNOWN
                    : ActorRef.env("#" + remover.getType().getKey().getKey());
            recorder.entity(actor, event.getEntity(), Action.KILL, "hanging-break",
                    EntityCodec.capture(event.getEntity()));
            return;
        }
        recorder.entity(ActorRef.env("#" + event.getCause().name()
                        .toLowerCase(java.util.Locale.ROOT)),
                event.getEntity(), Action.KILL, "hanging-break",
                EntityCodec.capture(event.getEntity()));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onProjectileLaunch(ProjectileLaunchEvent event) {
        if (!recorder.config().logEntitySpawns) {
            return;
        }
        Projectile projectile = event.getEntity();
        ActorRef actor = recorder.attribution().projectileSource(projectile,
                ActorRef.env("#" + projectile.getType().getKey().getKey()));
        recorder.entity(actor, projectile, Action.SPAWN, "projectile",
                EntityCodec.capture(projectile));
    }
}
