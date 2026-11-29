package dev.chronicle.serialize;

import dev.chronicle.model.PayloadCodec;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import org.bukkit.DyeColor;
import org.bukkit.block.Banner;
import org.bukkit.block.BlockState;
import org.bukkit.block.BrushableBlock;
import org.bukkit.block.BrewingStand;
import org.bukkit.block.Campfire;
import org.bukkit.block.CommandBlock;
import org.bukkit.block.Container;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.block.DecoratedPot;
import org.bukkit.block.Furnace;
import org.bukkit.block.Jukebox;
import org.bukkit.block.Lectern;
import org.bukkit.block.Skull;
import org.bukkit.block.Sign;
import org.bukkit.block.banner.Pattern;
import org.bukkit.block.sign.Side;
import org.bukkit.block.sign.SignSide;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import org.bukkit.profile.PlayerTextures;

/**
 * Captures and restores block entity ("tile") state through the public Bukkit API only.
 *
 * <p>No NMS and no CraftBukkit internals are used, so the codec is stable across server
 * versions. Tile kinds that are not covered are reported by {@link #supports} and are
 * recorded as block-data-only, which the recovery engine surfaces rather than silently
 * pretending to restore.</p>
 */
public final class TileCodec {

    private static final GsonComponentSerializer GSON = GsonComponentSerializer.gson();

    private TileCodec() {
    }

    public static boolean supports(BlockState state) {
        return state instanceof Container || state instanceof Sign || state instanceof Banner
                || state instanceof Skull || state instanceof CreatureSpawner
                || state instanceof CommandBlock || state instanceof DecoratedPot
                || state instanceof BrushableBlock || state instanceof Jukebox
                || state instanceof Lectern || state instanceof Campfire;
    }

    /** Human readable name of the captured tile kind, for audit output. */
    public static String kind(BlockState state) {
        if (state instanceof Container) {
            return "container";
        }
        if (state instanceof Sign) {
            return "sign";
        }
        if (state instanceof Banner) {
            return "banner";
        }
        if (state instanceof Skull) {
            return "skull";
        }
        if (state instanceof CreatureSpawner) {
            return "spawner";
        }
        if (state instanceof CommandBlock) {
            return "command_block";
        }
        if (state instanceof DecoratedPot) {
            return "decorated_pot";
        }
        if (state instanceof BrushableBlock) {
            return "brushable";
        }
        if (state instanceof Jukebox) {
            return "jukebox";
        }
        if (state instanceof Campfire) {
            return "campfire";
        }
        return state.getClass().getSimpleName();
    }

    public static byte[] capture(BlockState state) {
        if (state == null) {
            return null;
        }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("kind", kind(state));

        if (state instanceof Container container) {
            Inventory inv = container.getSnapshotInventory();
            m.put("size", inv.getSize());
            for (int i = 0; i < inv.getSize(); i++) {
                byte[] item = ItemCodec.encode(inv.getItem(i));
                if (item != null) {
                    m.put("s" + i, item);
                }
            }
        }
        if (state instanceof Furnace furnace) {
            m.put("burnTime", furnace.getBurnTime());
            m.put("cookTime", furnace.getCookTime());
            m.put("cookSpeed", furnace.getCookSpeedMultiplier());
        }
        if (state instanceof BrewingStand stand) {
            m.put("brewTime", stand.getBrewingTime());
            m.put("fuel", stand.getFuelLevel());
        }
        if (state instanceof Lectern lectern) {
            m.put("page", lectern.getPage());
        }
        if (state instanceof Sign sign) {
            m.put("color", sign.getColor().name());
            m.put("waxed", sign.isWaxed());
            for (Side side : Side.values()) {
                SignSide ss = sign.getSide(side);
                m.put("glow_" + side.name(), ss.isGlowingText());
                List<Component> lines = ss.lines();
                for (int i = 0; i < lines.size(); i++) {
                    m.put("line_" + side.name() + "_" + i, GSON.serialize(lines.get(i)));
                }
            }
        }
        if (state instanceof Banner banner) {
            m.put("base", banner.getBaseColor().name());
            List<Pattern> patterns = banner.getPatterns();
            m.put("patterns", patterns.size());
            for (int i = 0; i < patterns.size(); i++) {
                Pattern p = patterns.get(i);
                m.put("pat_" + i, p.getPattern().name() + "|" + p.getColor().name());
            }
        }
        if (state instanceof Skull skull) {
            PlayerProfile profile = skull.getPlayerProfile();
            if (profile != null) {
                if (profile.getId() != null) {
                    m.put("skullUuid", profile.getId().toString());
                }
                if (profile.getName() != null) {
                    m.put("skullName", profile.getName());
                }
                for (ProfileProperty prop : profile.getProperties()) {
                    if ("textures".equals(prop.getName())) {
                        m.put("texValue", prop.getValue());
                        if (prop.getSignature() != null) {
                            m.put("texSig", prop.getSignature());
                        }
                    }
                }
            }
        }
        if (state instanceof CreatureSpawner spawner) {
            EntityType type = spawner.getSpawnedType();
            m.put("spawnType", type == null ? "PIG" : type.name());
            m.put("minDelay", spawner.getMinSpawnDelay());
            m.put("maxDelay", spawner.getMaxSpawnDelay());
            m.put("count", spawner.getSpawnCount());
            m.put("range", spawner.getSpawnRange());
            m.put("players", spawner.getRequiredPlayerRange());
            m.put("delay", spawner.getDelay());
        }
        if (state instanceof CommandBlock cmd) {
            m.put("command", cmd.getCommand());
            m.put("cmdName", cmd.getName());
        }
        if (state instanceof DecoratedPot pot) {
            StringBuilder sb = new StringBuilder();
            for (java.util.Map.Entry<DecoratedPot.Side, org.bukkit.Material> en
                    : pot.getSherds().entrySet()) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(en.getKey().name()).append('=').append(en.getValue().getKey());
            }
            m.put("sherds", sb.toString());
        }
        if (state instanceof BrushableBlock brush) {
            m.put("brushItem", ItemCodec.encode(brush.getItem()));
            m.put("loot", brush.getLootTable() == null ? "" : brush.getLootTable().getKey().toString());
        }
        if (state instanceof Jukebox juke) {
            m.put("record", ItemCodec.encode(juke.getRecord()));
            m.put("playing", juke.isPlaying());
        }
        if (state instanceof Campfire fire) {
            for (int i = 0; i < fire.getSize(); i++) {
                m.put("cf" + i, ItemCodec.encode(fire.getItem(i)));
            }
        }
        return PayloadCodec.encode(m);
    }

    /**
     * Applies a captured image onto a fresh snapshot state. The caller must call
     * {@code state.update(true, false)} afterwards.
     */
    public static void apply(BlockState state, byte[] data) {
        if (state == null || data == null || data.length == 0) {
            return;
        }
        Map<String, Object> m = PayloadCodec.decode(data);

        if (state instanceof Container container) {
            Inventory inv = container.getSnapshotInventory();
            int size = (int) PayloadCodec.num(m, "size", inv.getSize());
            for (int i = 0; i < inv.getSize(); i++) {
                byte[] item = PayloadCodec.bytes(m, "s" + i);
                inv.setItem(i, item == null ? null : ItemCodec.decode(item));
            }
            // Slots beyond the captured size are cleared so a larger container never keeps
            // stale contents from the block being replaced.
            for (int i = size; i < inv.getSize(); i++) {
                inv.setItem(i, null);
            }
        }
        if (state instanceof Furnace furnace) {
            furnace.setBurnTime((short) PayloadCodec.num(m, "burnTime", 0));
            furnace.setCookTime((short) PayloadCodec.num(m, "cookTime", 0));
            furnace.setCookSpeedMultiplier(PayloadCodec.num(m, "cookSpeed", 1));
        }
        if (state instanceof BrewingStand stand) {
            stand.setBrewingTime((int) PayloadCodec.num(m, "brewTime", 0));
            stand.setFuelLevel((int) PayloadCodec.num(m, "fuel", 0));
        }
        if (state instanceof Lectern lectern) {
            lectern.setPage((int) PayloadCodec.num(m, "page", 0));
        }
        if (state instanceof Sign sign) {
            String color = PayloadCodec.str(m, "color");
            if (color != null) {
                try {
                    sign.setColor(DyeColor.valueOf(color));
                } catch (IllegalArgumentException ignored) {
                    // Unknown dye from a newer version: keep the current colour.
                }
            }
            sign.setWaxed(PayloadCodec.bool(m, "waxed", false));
            for (Side side : Side.values()) {
                SignSide ss = sign.getSide(side);
                ss.setGlowingText(PayloadCodec.bool(m, "glow_" + side.name(), false));
                for (int i = 0; i < 4; i++) {
                    String line = PayloadCodec.str(m, "line_" + side.name() + "_" + i);
                    ss.line(i, line == null ? Component.empty() : GSON.deserialize(line));
                }
            }
        }
        if (state instanceof Banner banner) {
            String base = PayloadCodec.str(m, "base");
            if (base != null) {
                try {
                    banner.setBaseColor(DyeColor.valueOf(base));
                } catch (IllegalArgumentException ignored) {
                    // Keep current colour on unknown dye.
                }
            }
            int n = (int) PayloadCodec.num(m, "patterns", 0);
            List<Pattern> patterns = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                String raw = PayloadCodec.str(m, "pat_" + i);
                if (raw == null) {
                    continue;
                }
                String[] parts = raw.split("\\|");
                if (parts.length != 2) {
                    continue;
                }
                try {
                    patterns.add(new Pattern(DyeColor.valueOf(parts[1]),
                            org.bukkit.block.banner.PatternType.valueOf(parts[0])));
                } catch (IllegalArgumentException ignored) {
                    // Skip unknown pattern types rather than failing the whole restore.
                }
            }
            banner.setPatterns(patterns);
        }
        if (state instanceof Skull skull) {
            String uuid = PayloadCodec.str(m, "skullUuid");
            String name = PayloadCodec.str(m, "skullName");
            try {
                PlayerProfile profile = org.bukkit.Bukkit.createProfile(
                        uuid == null ? null : UUID.fromString(uuid), name);
                String skin = PayloadCodec.str(m, "texValue");
                String cape = PayloadCodec.str(m, "texSig");
                if (skin != null) {
                    profile.setProperty(new ProfileProperty("textures", skin, cape));
                }
                skull.setPlayerProfile(profile);
            } catch (Exception ignored) {
                // A malformed texture URL must not abort the surrounding recovery.
            }
        }
        if (state instanceof CreatureSpawner spawner) {
            String type = PayloadCodec.str(m, "spawnType");
            if (type != null) {
                try {
                    spawner.setSpawnedType(EntityType.valueOf(type));
                } catch (IllegalArgumentException ignored) {
                    // Unknown entity type from another version.
                }
            }
            spawner.setMinSpawnDelay((int) PayloadCodec.num(m, "minDelay", 200));
            spawner.setMaxSpawnDelay((int) PayloadCodec.num(m, "maxDelay", 800));
            spawner.setSpawnCount((int) PayloadCodec.num(m, "count", 4));
            spawner.setSpawnRange((int) PayloadCodec.num(m, "range", 4));
            spawner.setRequiredPlayerRange((int) PayloadCodec.num(m, "players", 16));
            spawner.setDelay((int) PayloadCodec.num(m, "delay", 0));
        }
        if (state instanceof CommandBlock cmd) {
            String command = PayloadCodec.str(m, "command");
            cmd.setCommand(command == null ? "" : command);
            String n = PayloadCodec.str(m, "cmdName");
            if (n != null) {
                cmd.setName(n);
            }
        }
        if (state instanceof DecoratedPot pot) {
            String sherds = PayloadCodec.str(m, "sherds");
            if (sherds != null && !sherds.isEmpty()) {
                for (String part : sherds.split(",")) {
                    String[] kv = part.split("=", 2);
                    if (kv.length != 2) {
                        continue;
                    }
                    try {
                        DecoratedPot.Side side = DecoratedPot.Side.valueOf(kv[0]);
                        org.bukkit.Material mat = org.bukkit.Material.matchMaterial(kv[1]);
                        if (mat != null) {
                            pot.setSherd(side, mat);
                        }
                    } catch (IllegalArgumentException ignored) {
                        // Unknown side or sherd from another version.
                    }
                }
            }
        }
        if (state instanceof BrushableBlock brush) {
            byte[] item = PayloadCodec.bytes(m, "brushItem");
            brush.setItem(item == null ? null : ItemCodec.decode(item));
        }
        if (state instanceof Jukebox juke) {
            byte[] record = PayloadCodec.bytes(m, "record");
            juke.setRecord(record == null ? null : ItemCodec.decode(record));
        }
        if (state instanceof Campfire fire) {
            for (int i = 0; i < fire.getSize(); i++) {
                byte[] item = PayloadCodec.bytes(m, "cf" + i);
                fire.setItem(i, item == null ? null : ItemCodec.decode(item));
            }
        }
    }
}
