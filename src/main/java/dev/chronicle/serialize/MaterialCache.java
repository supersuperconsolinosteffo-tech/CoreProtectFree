package dev.chronicle.serialize;

import java.util.EnumMap;
import java.util.Map;
import org.bukkit.Material;

/**
 * Per-material constants that the capture path needs on every event.
 *
 * <p>Profiling (JFR, cycle 2) showed {@code Material.getKey().toString()} allocating a
 * fresh String per call in {@code BlockImage.materialKey} and
 * {@code ChronicleConfig.blockBlacklisted}, together ~5% of Chronicle-attributed
 * allocation. A Material is an enum singleton and its key never changes, so the string
 * is computed once and reused.</p>
 *
 * <p>{@link #defaultData} additionally caches the canonical default block-data string.
 * That is what {@code Material.createBlockData().getAsString()} produces, and it is what
 * {@code WorldApplier.targetImage} already reconstructs when a payload carries no
 * explicit block data. Knowing it lets the recorder omit block-data strings that add no
 * information beyond the material id, without changing what a restore produces.</p>
 *
 * <p>Values are computed lazily and stored in an {@link EnumMap} guarded by a
 * double-checked lock on the array slot. Reads after warm-up are a plain array index:
 * no allocation, no hashing, no contention.</p>
 */
public final class MaterialCache {

    private static final Material[] VALUES = Material.values();
    private static final String[] KEYS = new String[VALUES.length];
    private static final String[] DEFAULT_DATA = new String[VALUES.length];
    private static final String[] DEFAULT_DATA_VERBOSE = new String[VALUES.length];

    static {
        for (Material m : VALUES) {
            KEYS[m.ordinal()] = m.getKey().toString();
        }
    }

    private MaterialCache() {
    }

    /** Canonical namespaced key, e.g. {@code minecraft:oak_door}. Never allocates. */
    public static String key(Material m) {
        if (m == null) {
            return "minecraft:air";
        }
        return KEYS[m.ordinal()];
    }

    /**
     * The default block-data string for this material, identical to
     * {@code m.createBlockData().getAsString()}.
     *
     * <p>Computed on first use because it needs the server's block-data registry to be
     * initialised. Returns {@code null} if the material has no block form (items), in
     * which case callers must keep whatever string they captured.</p>
     */
    public static String defaultData(Material m) {
        if (m == null || !m.isBlock()) {
            return null;
        }
        int i = m.ordinal();
        String cached = DEFAULT_DATA[i];
        if (cached != null) {
            return cached;
        }
        synchronized (DEFAULT_DATA) {
            cached = DEFAULT_DATA[i];
            if (cached == null) {
                try {
                    cached = m.createBlockData().getAsString();
                } catch (Throwable t) {
                    // Not a block, or the registry is not ready. Leave uncached so a
                    // later call can succeed; callers fall back to storing the string.
                    return null;
                }
                DEFAULT_DATA[i] = cached;
            }
            return cached;
        }
    }

    /**
     * The default block-data string in the hide-unspecified form, i.e. what
     * {@code m.createBlockData().getAsString(true)} produces. WorldEdit capture uses
     * that overload, the restore path uses {@code getAsString()}; both describe the same
     * block state but can differ textually (the verbose form may list defaulted
     * properties). Both spellings are cached so either can be recognised.
     *
     * @return null if the material has no block form or the registry is not ready
     */
    public static String defaultDataHidden(Material m) {
        if (m == null || !m.isBlock()) {
            return null;
        }
        int i = m.ordinal();
        String cached = DEFAULT_DATA_VERBOSE[i];
        if (cached != null) {
            return cached;
        }
        synchronized (DEFAULT_DATA_VERBOSE) {
            cached = DEFAULT_DATA_VERBOSE[i];
            if (cached == null) {
                try {
                    cached = m.createBlockData().getAsString(true);
                } catch (Throwable t) {
                    return null;
                }
                DEFAULT_DATA_VERBOSE[i] = cached;
            }
            return cached;
        }
    }

    /**
     * True when {@code data} carries no information beyond the material itself, i.e. it
     * is the default state in either spelling. Such a string can be omitted from a
     * payload because {@code WorldApplier.targetImage} reconstructs exactly
     * {@code material.createBlockData().getAsString()} from the material id, which
     * parses to the same block state.
     *
     * <p>Conservative by construction: anything not recognised as a default is stored
     * verbatim, so a non-default state can never be dropped.</p>
     */
    public static boolean isDefaultData(Material m, String data) {
        if (data == null || data.isEmpty()) {
            return true;
        }
        String def = defaultData(m);
        if (def != null && def.equals(data)) {
            return true;
        }
        String hidden = defaultDataHidden(m);
        return hidden != null && hidden.equals(data);
    }

    /** Test/diagnostic helper: how many materials have a cached default state. */
    public static Map<Material, String> warmSnapshot() {
        Map<Material, String> out = new EnumMap<>(Material.class);
        for (Material m : VALUES) {
            String d = DEFAULT_DATA[m.ordinal()];
            if (d != null) {
                out.put(m, d);
            }
        }
        return out;
    }
}
