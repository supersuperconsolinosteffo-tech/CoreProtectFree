package dev.chronicle.metrics;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Exact per-thread allocation accounting via the HotSpot thread-allocation counter.
 *
 * <p>JFR allocation events are sampled and weighted, so they support relative attribution
 * but not an absolute bytes-per-event figure. {@code com.sun.management.ThreadMXBean
 * .getThreadAllocatedBytes} is an exact counter maintained by the JVM, which makes
 * "bytes allocated per logged event" a real measurement rather than an estimate.</p>
 *
 * <p>The counter is read only when someone asks for metrics, never on the capture or
 * write path, so enabling this costs nothing during normal operation. On a JVM without
 * the extension the meter reports {@code supported=false} instead of guessing.</p>
 */
public final class AllocationMeter {

    /** Named roles so a reader can tell capture cost from write cost. */
    public enum Role {
        /** The server thread that runs capture listeners and seals payloads. */
        CAPTURE,
        /** The pipeline writer thread that prepares and executes statements. */
        WRITER
    }

    private static final ThreadMXBean BEAN = ManagementFactory.getThreadMXBean();
    private static final boolean SUPPORTED = detect();

    private static final Map<Role, Long> THREAD_IDS = new LinkedHashMap<>();
    private static final Map<Role, Long> BASELINE = new LinkedHashMap<>();

    private AllocationMeter() {
    }

    private static boolean detect() {
        try {
            if (BEAN instanceof com.sun.management.ThreadMXBean ext) {
                if (ext.isThreadAllocatedMemorySupported()) {
                    if (!ext.isThreadAllocatedMemoryEnabled()) {
                        ext.setThreadAllocatedMemoryEnabled(true);
                    }
                    return ext.isThreadAllocatedMemoryEnabled();
                }
            }
        } catch (Throwable ignored) {
            // Not a HotSpot JVM, or the extension is unavailable.
        }
        return false;
    }

    public static boolean supported() {
        return SUPPORTED;
    }

    /**
     * Registers the calling thread under a role. Called once when a thread starts, so
     * the meter knows which thread to attribute to which part of the pipeline.
     */
    public static void register(Role role) {
        if (!SUPPORTED) {
            return;
        }
        long id = Thread.currentThread().threadId();
        synchronized (THREAD_IDS) {
            THREAD_IDS.put(role, id);
            BASELINE.put(role, allocated(id));
        }
    }

    private static long allocated(long threadId) {
        try {
            long v = ((com.sun.management.ThreadMXBean) BEAN).getThreadAllocatedBytes(threadId);
            return v < 0 ? 0L : v;
        } catch (Throwable t) {
            return 0L;
        }
    }

    /** Sets the zero point for every registered role. */
    public static void reset() {
        if (!SUPPORTED) {
            return;
        }
        synchronized (THREAD_IDS) {
            for (Map.Entry<Role, Long> e : THREAD_IDS.entrySet()) {
                BASELINE.put(e.getKey(), allocated(e.getValue()));
            }
        }
    }

    /** Bytes allocated by a role since the last reset, or -1 when unknown. */
    public static long bytes(Role role) {
        if (!SUPPORTED) {
            return -1L;
        }
        synchronized (THREAD_IDS) {
            Long id = THREAD_IDS.get(role);
            if (id == null) {
                return -1L;
            }
            long base = BASELINE.getOrDefault(role, 0L);
            return Math.max(0L, allocated(id) - base);
        }
    }

    public static final class Snapshot {
        private final boolean supported;
        private final long capture;
        private final long writer;

        Snapshot(boolean supported, long capture, long writer) {
            this.supported = supported;
            this.capture = capture;
            this.writer = writer;
        }

        public boolean isSupported() {
            return supported;
        }

        public long captureBytes() {
            return capture;
        }

        public long writerBytes() {
            return writer;
        }

        public String toJson() {
            return "{\"supported\":" + supported
                    + ",\"capture_bytes\":" + capture
                    + ",\"writer_bytes\":" + writer
                    + ",\"total_bytes\":" + (capture < 0 || writer < 0 ? -1 : capture + writer)
                    + "}";
        }
    }

    public static Snapshot snapshot() {
        return new Snapshot(SUPPORTED, bytes(Role.CAPTURE), bytes(Role.WRITER));
    }
}
