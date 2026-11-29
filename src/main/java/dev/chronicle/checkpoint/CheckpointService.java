package dev.chronicle.checkpoint;

import dev.chronicle.config.ChronicleConfig;
import dev.chronicle.i18n.Messages;
import dev.chronicle.query.QuerySpec;
import dev.chronicle.serialize.BlockImage;
import dev.chronicle.storage.Database;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.plugin.Plugin;

/**
 * Named recovery checkpoints: explicit region snapshots, distinct from event history.
 *
 * <p>A checkpoint stores the full restorable state of a box (type, block data and block
 * entity payload) plus a SHA-256 checksum. It is a convenience for "save this build before
 * I let players loose on it", <b>not</b> a replacement for real server backups: it covers
 * only the named region and only block state.</p>
 */
public final class CheckpointService {

    public record CheckpointInfo(long id, String name, long created, String world,
                                 int minX, int minY, int minZ, int maxX, int maxY, int maxZ,
                                 int blocks, String checksum, String note) {
    }

    /** One stored block, relative to the checkpoint origin. */
    public record StoredBlock(int x, int y, int z, String material, String data, byte[] tile) {
    }

    private final Plugin plugin;
    private final Database db;
    private final Messages messages;
    private volatile ChronicleConfig config;

    public CheckpointService(Plugin plugin, Database db, ChronicleConfig config, Messages messages) {
        this.plugin = plugin;
        this.db = db;
        this.config = config;
        this.messages = messages;
    }

    public void updateConfig(ChronicleConfig config) {
        this.config = config;
    }

    /**
     * Captures a region. Must be called on the server thread; the scan is synchronous but
     * bounded by {@code checkpoints.max-volume}, and persistence happens off-thread.
     */
    public CompletableFuture<CheckpointInfo> create(String name, QuerySpec.Box box, String note) {
        if (!config.checkpointsEnabled) {
            return CompletableFuture.failedFuture(
                    new IllegalStateException("checkpoints are disabled in config"));
        }
        World world = Bukkit.getWorld(box.world());
        if (world == null) {
            return CompletableFuture.failedFuture(
                    new IllegalArgumentException("world is not loaded: " + box.world()));
        }
        if (box.volume() > config.checkpointMaxVolume) {
            return CompletableFuture.failedFuture(new IllegalArgumentException(
                    "region volume " + box.volume() + " exceeds checkpoints.max-volume "
                            + config.checkpointMaxVolume));
        }
        List<StoredBlock> blocks = new ArrayList<>();
        for (int x = box.minX(); x <= box.maxX(); x++) {
            for (int z = box.minZ(); z <= box.maxZ(); z++) {
                if (!world.isChunkLoaded(x >> 4, z >> 4)) {
                    return CompletableFuture.failedFuture(new IllegalStateException(
                            "chunk " + (x >> 4) + "," + (z >> 4) + " is not loaded"));
                }
                for (int y = box.minY(); y <= box.maxY(); y++) {
                    Block block = world.getBlockAt(x, y, z);
                    BlockImage image = BlockImage.of(block);
                    blocks.add(new StoredBlock(x - box.minX(), y - box.minY(), z - box.minZ(),
                            image.materialKey(), image.data(), image.tile()));
                }
            }
        }
        return CompletableFuture.supplyAsync(() -> {
            try {
                byte[] data = encode(blocks);
                String checksum = sha256(data);
                long created = System.currentTimeMillis();
                long id = db.write(c -> {
                    try (PreparedStatement ps = c.prepareStatement("INSERT INTO "
                            + db.table("checkpoint")
                            + " (name, created, server, world, min_x, min_y, min_z,"
                            + " max_x, max_y, max_z, blocks, data, checksum, note)"
                            + " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)",
                            Statement.RETURN_GENERATED_KEYS)) {
                        int i = 1;
                        ps.setString(i++, name);
                        ps.setLong(i++, created);
                        ps.setString(i++, config.serverId);
                        ps.setInt(i++, resolveWorldId(box.world()));
                        ps.setInt(i++, box.minX());
                        ps.setInt(i++, box.minY());
                        ps.setInt(i++, box.minZ());
                        ps.setInt(i++, box.maxX());
                        ps.setInt(i++, box.maxY());
                        ps.setInt(i++, box.maxZ());
                        ps.setInt(i++, blocks.size());
                        ps.setBytes(i++, data);
                        ps.setString(i++, checksum);
                        ps.setString(i, note == null ? "" : note);
                        ps.executeUpdate();
                        try (ResultSet keys = ps.getGeneratedKeys()) {
                            return keys.next() ? keys.getLong(1) : -1L;
                        }
                    }
                });
                return new CheckpointInfo(id, name, created, box.world(), box.minX(), box.minY(),
                        box.minZ(), box.maxX(), box.maxY(), box.maxZ(), blocks.size(), checksum,
                        note == null ? "" : note);
            } catch (IOException e) {
                throw new RuntimeException("checkpoint encoding failed", e);
            }
        }, ((dev.chronicle.ChroniclePlugin) plugin).dbExecutor());
    }

    private int resolveWorldId(String worldName) {
        return ((dev.chronicle.ChroniclePlugin) plugin).eventStore()
                .resolveWorldId(config.serverId, worldName);
    }

    public List<CheckpointInfo> list() {
        return db.read(c -> {
            try (Statement st = st(c);
                 ResultSet rs = st.executeQuery("SELECT id, name, created, server, world,"
                         + " min_x, min_y, min_z, max_x, max_y, max_z, blocks, checksum, note"
                         + " FROM " + db.table("checkpoint") + " ORDER BY created DESC")) {
                List<CheckpointInfo> out = new ArrayList<>();
                while (rs.next()) {
                    out.add(new CheckpointInfo(rs.getLong(1), rs.getString(2), rs.getLong(3),
                            worldName(rs.getInt(5)), rs.getInt(6), rs.getInt(7), rs.getInt(8),
                            rs.getInt(9), rs.getInt(10), rs.getInt(11), rs.getInt(12),
                            rs.getString(13), rs.getString(14)));
                }
                return out;
            }
        });
    }

    private Statement st(java.sql.Connection c) throws java.sql.SQLException {
        return c.createStatement();
    }

    private String worldName(int worldId) {
        return ((dev.chronicle.ChroniclePlugin) plugin).eventStore().worldName(worldId);
    }

    public CheckpointInfo info(String name) {
        for (CheckpointInfo info : list()) {
            if (info.name().equalsIgnoreCase(name)) {
                return info;
            }
        }
        return null;
    }

    public boolean delete(String name) {
        return db.write(c -> {
            try (PreparedStatement ps = c.prepareStatement("DELETE FROM "
                    + db.table("checkpoint") + " WHERE name = ?")) {
                ps.setString(1, name);
                return ps.executeUpdate() > 0;
            }
        });
    }

    /** Loads and decodes a checkpoint's blocks. Runs off the server thread. */
    public CompletableFuture<List<StoredBlock>> load(String name) {
        return CompletableFuture.supplyAsync(() -> {
            byte[] data = db.read(c -> {
                try (PreparedStatement ps = c.prepareStatement("SELECT data FROM "
                        + db.table("checkpoint") + " WHERE name = ?")) {
                    ps.setString(1, name);
                    try (ResultSet rs = ps.executeQuery()) {
                        return rs.next() ? rs.getBytes(1) : null;
                    }
                }
            });
            if (data == null) {
                return null;
            }
            try {
                return decode(data);
            } catch (IOException e) {
                throw new RuntimeException("checkpoint decoding failed", e);
            }
        }, ((dev.chronicle.ChroniclePlugin) plugin).dbExecutor());
    }

    /** Verifies the stored checksum without applying anything. */
    public boolean verify(String name) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT data, checksum FROM "
                    + db.table("checkpoint") + " WHERE name = ?")) {
                ps.setString(1, name);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return false;
                    }
                    byte[] data = rs.getBytes(1);
                    String expected = rs.getString(2);
                    return data != null && sha256(data).equals(expected);
                }
            }
        });
    }

    /** Restores a checkpoint on the server thread, in bounded batches. */
    public int restore(String name, int budgetPerTick) {
        CheckpointInfo info = info(name);
        if (info == null) {
            return -1;
        }
        World world = Bukkit.getWorld(info.world());
        if (world == null) {
            return -2;
        }
        load(name).thenAccept(blocks -> {
            if (blocks == null) {
                return;
            }
            Bukkit.getScheduler().runTask(plugin, () -> {
                int[] index = {0};
                new org.bukkit.scheduler.BukkitRunnable() {
                    @Override
                    public void run() {
                        int budget = budgetPerTick;
                        while (budget-- > 0 && index[0] < blocks.size()) {
                            StoredBlock sb = blocks.get(index[0]++);
                            int x = info.minX() + sb.x();
                            int y = info.minY() + sb.y();
                            int z = info.minZ() + sb.z();
                            if (!world.isChunkLoaded(x >> 4, z >> 4)) {
                                continue;
                            }
                            dev.chronicle.recovery.WorldApplier.applyBlock(world, x, y, z,
                                    new BlockImage(org.bukkit.Material.matchMaterial(sb.material()),
                                            sb.data(), sb.tile()));
                        }
                        if (index[0] >= blocks.size()) {
                            cancel();
                        }
                    }
                }.runTaskTimer(plugin, 1L, 1L);
            });
        });
        return info.blocks();
    }

    static byte[] encode(List<StoredBlock> blocks) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (DataOutputStream out = new DataOutputStream(new GZIPOutputStream(bos, 8192))) {
            out.writeInt(1);
            out.writeInt(blocks.size());
            for (StoredBlock b : blocks) {
                out.writeInt(b.x());
                out.writeInt(b.y());
                out.writeInt(b.z());
                out.writeUTF(b.material());
                out.writeUTF(b.data());
                if (b.tile() == null) {
                    out.writeInt(-1);
                } else {
                    out.writeInt(b.tile().length);
                    out.write(b.tile());
                }
            }
        }
        return bos.toByteArray();
    }

    static List<StoredBlock> decode(byte[] data) throws IOException {
        List<StoredBlock> out = new ArrayList<>();
        try (DataInputStream in = new DataInputStream(new GZIPInputStream(
                new ByteArrayInputStream(data), 8192))) {
            int version = in.readInt();
            if (version != 1) {
                throw new IOException("unsupported checkpoint version " + version);
            }
            int count = in.readInt();
            for (int i = 0; i < count; i++) {
                int x = in.readInt();
                int y = in.readInt();
                int z = in.readInt();
                String material = in.readUTF();
                String blockData = in.readUTF();
                int len = in.readInt();
                byte[] tile = null;
                if (len >= 0) {
                    tile = new byte[len];
                    in.readFully(tile);
                }
                out.add(new StoredBlock(x, y, z, material, blockData, tile));
            }
        }
        return out;
    }

    static String sha256(byte[] data) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(data);
            StringBuilder sb = new StringBuilder(64);
            for (byte b : hash) {
                sb.append(Character.forDigit((b >> 4) & 0xF, 16));
                sb.append(Character.forDigit(b & 0xF, 16));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
