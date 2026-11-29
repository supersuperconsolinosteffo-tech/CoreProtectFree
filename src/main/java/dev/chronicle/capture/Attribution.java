package dev.chronicle.capture;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.projectiles.ProjectileSource;

/**
 * Resolves the true cause of delayed and indirect changes.
 *
 * <p>Chronicle never attributes an environmental change to a nearby player. Instead it
 * propagates a known cause forward along a causal chain: a player who primes TNT owns the
 * explosion; a player who places a fluid source owns the flow that descends from it. Both
 * caches are bounded and time limited, so attribution can never grow without limit or
 * survive long enough to become misleading.</p>
 */
public final class Attribution {

    private static final long TTL_MS = 5 * 60 * 1000L;
    private static final int MAX_FLUID_ENTRIES = 8192;
    private static final int MAX_TNT_ENTRIES = 2048;

    private record Entry(ActorRef actor, long expires) {
    }

    private final Map<UUID, Entry> tnt = new ConcurrentHashMap<>();
    private final Map<Long, Entry> fluids = new ConcurrentHashMap<>();
    private final Map<Long, Entry> fire = new ConcurrentHashMap<>();

    private static long key(String world, int x, int y, int z) {
        // World identity is folded in so identical coordinates in different worlds never
        // share attribution.
        long h = world.hashCode() & 0xFFFFFFFFL;
        return (h << 32) ^ (((long) x & 0x3FFFFFF) << 38) ^ (((long) z & 0x3FFFFFF) << 12)
                ^ ((long) y & 0xFFF);
    }

    public static long positionKey(Location loc) {
        return key(loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
    }

    public void registerTnt(Entity entity, ActorRef actor) {
        if (entity == null || actor == null) {
            return;
        }
        prune(tnt, MAX_TNT_ENTRIES);
        tnt.put(entity.getUniqueId(), new Entry(actor, System.currentTimeMillis() + TTL_MS));
    }

    /** Resolves who primed a TNT entity, falling back to the environmental TNT actor. */
    public ActorRef tntSource(Entity entity) {
        if (entity == null) {
            return ActorRef.TNT;
        }
        Entry e = tnt.get(entity.getUniqueId());
        if (e != null && e.expires() > System.currentTimeMillis()) {
            return e.actor();
        }
        if (entity instanceof TNTPrimed primed) {
            Entity src = primed.getSource();
            if (src instanceof Player p) {
                return ActorRef.player(p.getName(), p.getUniqueId().toString());
            }
        }
        return ActorRef.TNT;
    }

    public void clearTnt(Entity entity) {
        if (entity != null) {
            tnt.remove(entity.getUniqueId());
        }
    }

    public void registerFluid(Location loc, ActorRef actor) {
        if (loc == null || loc.getWorld() == null || actor == null) {
            return;
        }
        prune(fluids, MAX_FLUID_ENTRIES);
        fluids.put(positionKey(loc), new Entry(actor, System.currentTimeMillis() + TTL_MS));
    }

    /**
     * Looks up a fluid cause and, when found, propagates it to the destination so the
     * chain continues to be attributable as the fluid spreads.
     */
    public ActorRef fluidSource(Location from, Location to, ActorRef fallback) {
        Entry e = fluids.get(positionKey(from));
        long now = System.currentTimeMillis();
        if (e != null && e.expires() > now) {
            if (to != null && to.getWorld() != null) {
                fluids.put(positionKey(to), new Entry(e.actor(), now + TTL_MS));
            }
            return e.actor();
        }
        return fallback;
    }

    public void registerFire(Location loc, ActorRef actor) {
        if (loc == null || loc.getWorld() == null || actor == null) {
            return;
        }
        prune(fire, MAX_FLUID_ENTRIES);
        fire.put(positionKey(loc), new Entry(actor, System.currentTimeMillis() + TTL_MS));
    }

    public ActorRef fireSource(Location loc, ActorRef fallback) {
        Entry e = fire.get(positionKey(loc));
        if (e != null && e.expires() > System.currentTimeMillis()) {
            return e.actor();
        }
        return fallback;
    }

    /** Resolves a projectile's shooter, if it was a player. */
    public ActorRef projectileSource(Projectile projectile, ActorRef fallback) {
        ProjectileSource src = projectile.getShooter();
        if (src instanceof Player p) {
            return ActorRef.player(p.getName(), p.getUniqueId().toString());
        }
        return fallback;
    }

    private static void prune(Map<?, Entry> map, int max) {
        if (map.size() < max) {
            return;
        }
        long now = System.currentTimeMillis();
        Iterator<? extends Map.Entry<?, Entry>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().expires() <= now) {
                it.remove();
            }
        }
        // Still too large: drop the oldest quarter deterministically.
        if (map.size() >= max) {
            int toRemove = Math.max(1, max / 4);
            Iterator<? extends Map.Entry<?, Entry>> it2 = map.entrySet().iterator();
            while (it2.hasNext() && toRemove-- > 0) {
                it2.next();
                it2.remove();
            }
        }
    }

    public int trackedFluids() {
        return fluids.size();
    }

    public int trackedTnt() {
        return tnt.size();
    }

    public void clear() {
        tnt.clear();
        fluids.clear();
        fire.clear();
    }
}
