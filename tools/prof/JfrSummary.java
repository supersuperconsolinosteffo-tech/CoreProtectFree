import jdk.jfr.consumer.RecordedEvent;
import jdk.jfr.consumer.RecordedFrame;
import jdk.jfr.consumer.RecordedStackTrace;
import jdk.jfr.consumer.RecordingFile;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Summarises a Java Flight Recorder file without the {@code jfr} tool, which is absent
 * from a JRE-only toolchain. Reads execution samples and allocation events directly
 * through the {@code jdk.jfr.consumer} API and aggregates them by method and by package.
 *
 * <p>Usage: java -cp <dir> JfrSummary <recording.jfr> [topN] [packageFilter]
 */
public final class JfrSummary {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args[0]);
        int top = args.length > 1 ? Integer.parseInt(args[1]) : 30;
        String filter = args.length > 2 ? args[2] : "dev.chronicle";

        Map<String, Long> selfTime = new HashMap<>();
        Map<String, Long> allocBytes = new HashMap<>();
        Map<String, Long> allocCount = new HashMap<>();
        Map<String, Long> allocByClass = new HashMap<>();
        Map<String, Long> packSample = new HashMap<>();
        long samples = 0;
        long allocEvents = 0;
        long totalAlloc = 0;
        long gcCount = 0;
        double gcPauseMs = 0;
        Map<String, Long> chronicleFrames = new HashMap<>();
        Map<String, Long> chronicleAlloc = new HashMap<>();
        Map<String, Long> chronicleAllocClass = new HashMap<>();
        long chronicleAllocBytes = 0;
        long chronicleSamples = 0;

        try (RecordingFile rf = new RecordingFile(file)) {
            while (rf.hasMoreEvents()) {
                RecordedEvent e = rf.readEvent();
                String name = e.getEventType().getName();
                switch (name) {
                    case "jdk.ExecutionSample", "jdk.NativeMethodSample" -> {
                        RecordedStackTrace st = e.getStackTrace();
                        if (st == null || st.getFrames().isEmpty()) {
                            break;
                        }
                        samples++;
                        RecordedFrame leaf = st.getFrames().get(0);
                        String key = frame(leaf);
                        selfTime.merge(key, 1L, Long::sum);
                        String pkg = packageOf(key);
                        packSample.merge(pkg, 1L, Long::sum);
                        // First Chronicle frame in the stack: attributes the sample to
                        // our code even when the leaf is inside the JDK or SQLite.
                        for (RecordedFrame f : st.getFrames()) {
                            String k = frame(f);
                            if (k.startsWith(filter)) {
                                chronicleFrames.merge(k, 1L, Long::sum);
                                chronicleSamples++;
                                break;
                            }
                        }
                    }
                    case "jdk.ObjectAllocationSample", "jdk.ObjectAllocationInNewTLAB",
                         "jdk.ObjectAllocationOutsideTLAB" -> {
                        allocEvents++;
                        long w = 0;
                        if (e.hasField("weight")) {
                            w = e.getLong("weight");
                        } else if (e.hasField("tlabSize")) {
                            w = e.getLong("tlabSize");
                        } else if (e.hasField("allocationSize")) {
                            w = e.getLong("allocationSize");
                        }
                        totalAlloc += w;
                        String cls = e.hasField("objectClass")
                                ? String.valueOf(e.getClass("objectClass").getName())
                                : "unknown";
                        allocByClass.merge(cls, w, Long::sum);
                        RecordedStackTrace st = e.getStackTrace();
                        if (st != null && !st.getFrames().isEmpty()) {
                            String key = frame(st.getFrames().get(0));
                            allocBytes.merge(key, w, Long::sum);
                            allocCount.merge(key, 1L, Long::sum);
                            // Attribute to the nearest Chronicle frame: an allocation
                            // inside the JDK still belongs to the caller that caused it.
                            for (RecordedFrame f : st.getFrames()) {
                                String k = frame(f);
                                if (k.startsWith(filter)) {
                                    chronicleAlloc.merge(k, w, Long::sum);
                                    chronicleAllocClass.merge(cls, w, Long::sum);
                                    chronicleAllocBytes += w;
                                    break;
                                }
                            }
                        }
                    }
                    case "jdk.GCPhasePause", "jdk.YoungGarbageCollection",
                         "jdk.OldGarbageCollection" -> {
                        if (name.equals("jdk.GCPhasePause")) {
                            gcCount++;
                            gcPauseMs += e.getDuration().toNanos() / 1_000_000.0;
                        }
                    }
                    default -> { }
                }
            }
        }

        System.out.println("== JFR summary: " + file.getFileName());
        System.out.println("execution samples : " + samples);
        System.out.println("allocation events : " + allocEvents
                + "  (sampled, weighted bytes = " + totalAlloc + ")");
        System.out.println("GC pauses         : " + gcCount
                + "  total " + String.format("%.1f", gcPauseMs) + " ms");

        print("Top self-time methods (all code)", selfTime, top, samples);
        print("Top samples by package", packSample, 15, samples);
        print("Top " + filter + " frames (inclusive, first match in stack)",
                chronicleFrames, top, samples);
        print("Top allocation sites by weighted bytes", allocBytes, top, totalAlloc);
        print("Top allocated classes by weighted bytes", allocByClass, 20, totalAlloc);
        System.out.println("\n== " + filter + " attribution");
        System.out.println("  samples with a " + filter + " frame : " + chronicleSamples
                + (samples > 0 ? String.format(" (%.2f%% of all samples)",
                        100.0 * chronicleSamples / samples) : ""));
        System.out.println("  allocated bytes attributed to " + filter + " : "
                + chronicleAllocBytes
                + (totalAlloc > 0 ? String.format(" (%.2f%% of sampled bytes)",
                        100.0 * chronicleAllocBytes / totalAlloc) : ""));
        print(filter + " allocation sites (nearest " + filter + " frame)",
                chronicleAlloc, top, chronicleAllocBytes);
        print("classes allocated under " + filter, chronicleAllocClass, 20,
                chronicleAllocBytes);
    }

    private static void print(String title, Map<String, Long> m, int top, long total) {
        System.out.println("\n== " + title);
        if (m.isEmpty()) {
            System.out.println("  (no data)");
            return;
        }
        List<Map.Entry<String, Long>> list = new ArrayList<>(m.entrySet());
        list.sort(Comparator.comparingLong((Map.Entry<String, Long> e) -> e.getValue())
                .reversed());
        for (int i = 0; i < Math.min(top, list.size()); i++) {
            Map.Entry<String, Long> e = list.get(i);
            String pct = total > 0
                    ? String.format("%5.1f%%", 100.0 * e.getValue() / total) : "     ";
            System.out.printf("  %s %10d  %s%n", pct, e.getValue(), e.getKey());
        }
    }

    private static String frame(RecordedFrame f) {
        if (f.getMethod() == null) {
            return "<unknown>";
        }
        String type = f.getMethod().getType().getName();
        return type + "." + f.getMethod().getName();
    }

    private static String packageOf(String fq) {
        int dot = fq.lastIndexOf('.');
        if (dot <= 0) {
            return "<default>";
        }
        String cls = fq.substring(0, dot);
        int p = cls.lastIndexOf('.');
        return p <= 0 ? cls : cls.substring(0, p);
    }
}
