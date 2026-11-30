# Cycle 2 baseline — Chronicle 1.0.1 vs CoreProtect CE 24.1

Measured **before any optimization**, on the verified 1.0.1 code.
Baseline checkpoint tag: `checkpoint-baseline`.

## Why the workload changed

The historical harness used 8 regions of 40×3×40 = 4,800 changes each (38,400 total).
At that volume the write phase is paced by the **harness**, not the plugins: each
region costs a teleport, two selection commands and their reply waits (~1 s), which
dominated the ~15 s wall time. The old report correctly concluded "no difference
detectable at this load".

This cycle raises the region height to 12 (`--dy 12`), giving 8 × 19,200 =
**153,600 changes per repetition** with **identical harness round-trips**. Plugin work
now dominates: measured throughput rose from ~2,500 to ~9,500 events/s. CPU
differences are resolvable at this volume.

The historical 1.0.0 figures (8.52 s CPU, 3.63× disk) are **not** comparable to these
and are kept only as history.

## Environment

| Item | Value |
|---|---|
| CPU | Intel Xeon @ 2.60 GHz, **2 vCPU** |
| RAM | 3,939 MiB |
| Java | Temurin 21.0.3 (JRE) |
| Server | Paper 1.21-99-master@f1f01a1, API 1.21-R0.1-SNAPSHOT |
| JVM flags | `-Xms1G -Xmx1500M -XX:+UseG1GC` |
| WorldEdit | 7.3.9+6959-7adf70b (both configs) |
| Storage | SQLite, plugin defaults, local disk |
| Chronicle | 1.0.1, jar `bdd3a158bacc…` |
| CoreProtect | CE 24.1 (`vendor/CoreProtect-CE-24.1.jar`) |

Both configurations ran on the same machine, same server build, same JVM flags, same
WorldEdit, same workload script, three repetitions each. Repetitions 2 and 3 shift to
fresh coordinates in the same session, so the database grows across reps.

## Write phase — 153,600 block changes per repetition

| Metric | Chronicle 1.0.1 | CoreProtect CE 24.1 |
|---|---|---|
| CPU s (each rep) | 21.93, 13.66, 12.08 | 18.36, 10.02, 10.77 |
| **CPU s (median)** | **13.66** | **10.77** |
| **CPU ms / 1000 events (median)** | **87.96** | **70.12** |
| Wall s (median) | 16.448 | 15.985 |
| Events/s (median) | 9,441.7 | 9,609.1 |
| MSPT avg (median) | 1.337 | 1.438 |
| TPS after | 20.0 / 20.0 / 20.0 | 20.0 / 20.0 / 20.0 |
| Rows logged (median) | 155,300 | 153,600 |

Rep 1 is higher for both plugins (JIT warm-up); the median is the reported figure.

**Chronicle costs ~1.27× CoreProtect's CPU** at this load. This is the gap to close.

### Coverage difference (fairness note)

Chronicle logged ~1,700 more rows per rep than CoreProtect on the same edits. The
extra rows are natural-process events (`fade`, `spread`, `entity-change`) that
Chronicle captures and CoreProtect does not count in `co_block`. The comparison is
therefore slightly **unfavourable to Chronicle**, not favourable. Normalising by
actual rows logged (`cpu_ms_per_1000_events`) accounts for it.

## Storage — after 3 repetitions

| Metric | Chronicle 1.0.1 | CoreProtect CE 24.1 |
|---|---|---|
| Rows | 468,494 | 460,800 |
| Database bytes | 161,554,432 | 39,116,800 |
| **Bytes / row** | **344.8** | **84.9** |
| Event table bytes | 93,487,104 | 13,500,416 |
| Index bytes | 68,145,152 | 25,415,680 |
| Index count on event table | **8** | **3** |
| Index share of database | 42.1% | 65.0% |

**Chronicle uses 4.06× the disk per row.** Two distinct causes, measured separately:

### Cause 1 — the event table is 6.9× larger

Breakdown of the Chronicle event table (from `tools/storage_report.py`):

| Component | Bytes (mixed 95k-row sample) | Note |
|---|---|---|
| `payload` | 6,547,982 | avg 68.8 B; **131 B for WorldEdit rows** |
| `cause` | 1,409,612 | only **13 distinct values** |
| `server` | 761,816 | only **1 distinct value** |
| `message` | 60,556 | mostly NULL |

A WorldEdit payload is 131 bytes and contains, verbatim, every row:

```
bdBefore = "minecraft:air"
bdAfter  = "minecraft:purpur_block"
source   = "worldedit"
session  = "3b9992de-2796-4051-88d0-3…"   (36-char UUID, identical for the whole session)
```

Every key name is length-prefixed UTF, every string carries the `minecraft:` namespace,
and the session UUID is stored as text. **`bdBefore`/`bdAfter` duplicate the material
already stored in `mat_before`/`mat_after` whenever the block has no extra state.**

CoreProtect stores only material ids, so it does not pay this cost — but it also
cannot restore block orientation. Chronicle must keep that capability; the target is
to encode the same information in fewer bytes, not to store less.

### Cause 2 — eight indexes, one of which is pure waste

| Index | Bytes | Used by |
|---|---|---|
| `ix_event_loc (world,x,z,y,time)` | 12,652,544 | world-only, world+time, world+x-range |
| `ix_event_xyz (x,z,y,seq)` | 10,317,824 | point lookup, conflict detection, box range |
| `ix_event_x_time (x,time)` | 9,158,656 | time-filtered x-range (covering) |
| `ix_event_cat (category,time)` | 8,556,544 | category+time (covering) |
| `ix_event_time (time)` | 8,044,544 | time-only (covering) |
| `ix_event_actor (actor,time)` | 7,626,752 | actor+time |
| `ix_event_seq (seq)` | 6,385,664 | ORDER BY seq |
| **`ix_event_op (op)`** | **5,353,472** | `WHERE op = ?` — **0 rows have op ≥ 0** |

`ix_event_op` indexes 468,494 copies of `-1`. It is 3.3% of the database and serves
nothing until a recovery operation runs. A **partial index** on `op >= 0` is
equivalent for every query the plugin issues.

## Query latency (after WAL checkpoint, median of 7)

| Query | Chronicle 1.0.1 | CoreProtect CE 24.1 |
|---|---|---|
| Point lookup | **0.014 ms** | 29.512 ms |
| Range scan | 15.615 ms | 23.161 ms |
| Time-filtered | 16.442 ms | 26.550 ms |

Chronicle's read path is already substantially faster. **Any storage optimization
must not regress this.**

## CPU / allocation profile (JFR)

Recording: `jfr/baseline-chronicle.jfr`, `settings=profile`, 9,492 execution samples.

**Whole-JVM CPU is dominated by idle network polling** (`epollWait` 58.4%,
`sun.nio.ch.poll` 17.8%). Only **4.21%** of samples contain a Chronicle frame. Whole-JVM
CPU seconds therefore include server idling and are a noisy proxy; the per-1000-event
normalisation and the Chronicle-attributed allocation below are the sharper signals.

Chronicle-attributed sampled allocation: **1,748,760,504 bytes (14.60% of all sampled
bytes)** across ~466k events.

| Allocation site (nearest Chronicle frame) | Share | Bytes |
|---|---|---|
| `PayloadCodec.encode` | **19.1%** | 334,875,856 |
| `WorldEditIntegration$CapturingExtent.setBlock` | 15.7% | 273,735,560 |
| `EventStore.lambda$2` (`insertBatch`) | **14.6%** | 255,972,040 |
| `BlockImage.of` | 6.1% | 106,357,176 |
| `LogEvent.put` | 5.4% | 93,851,184 |
| `CapturingExtent.record` | 5.1% | 88,700,296 |
| `Recorder.base` | 4.8% | 83,675,704 |
| `EventStore.actorId` | 3.3% | 57,171,072 |
| `ChronicleConfig.blockBlacklisted` | 2.6% | 45,693,792 |
| `BlockImage.materialKey` | 2.4% | 41,807,200 |
| `EventStore.worldId` | 2.1% | 36,768,744 |

Allocated classes under Chronicle: `byte[]` 38.5%, `String` 8.4%, `Integer` 5.5%,
`HashMap$Node[]` 5.2%, `LinkedHashMap$Entry` 5.1%, `Long` 2.8%.

GC: 60 pauses, 1,902.7 ms total across the whole recording (all three reps plus idle).

### Hotspots confirmed by reading the code

1. **`Recorder.base`** calls `world.getUID().toString()` and
   `world.getEnvironment().name()` **per event** — two String allocations for data that
   is constant per world.
2. **`ChronicleConfig.blockBlacklisted`** does `m.getKey().toString()` then a
   **`List.contains`** scan — a String allocation plus O(n) compare, per material,
   per event.
3. **`PayloadCodec.encode`** uses `ByteArrayOutputStream(64)`; a 131-byte payload
   grows 64→128→256, copying twice, then copies again in `toByteArray()`.
4. **`EventStore.insertBatch`** builds a **String** activity key by concatenation,
   then `split("\\|")` and six `Integer.parseInt` calls to undo it — per event.
5. **`EventStore.actorId`/`worldId`** concatenate a 3-part String key on **every**
   event, even on a cache hit.
6. **`BlockImage.materialKey`** allocates `material.getKey().toString()` per call.

## Metrics not reliably measurable here

| Metric | Status |
|---|---|
| Write-latency percentiles (p50/p95/p99) | **Unavailable at baseline** — 1.0.1 exposes only `lastBatchMs`. Instrumentation is added during this cycle, so no honest before/after percentile comparison exists. |
| Allocation rate (bytes/s) | **Approximate only** — JFR allocation sampling is weighted and probabilistic, not an exact counter. Used for relative attribution, not absolute rates. |
| Queue depth under saturation | Not exercised by this workload (queue never filled). Tested separately. |
| Startup / shutdown time | Not instrumented at baseline; measured after. |
| Concurrent-player throughput | Single bot at baseline; a multi-actor stress test is added during this cycle. |
| Per-thread CPU split | `/proc` gives whole-process CPU only; JFR attribution is sample-based. |

## Raw data

- `raw/chronicle-v101-r{1,2,3}.json`
- `raw/coreprotect-v241-r{1,2,3}.json`
- `storage-1.0.1-bench.json`, `storage-cp241-bench.json`
- `storage-1.0.1-accumulated.json` (95k-row mixed database, used for column analysis)
- `jfr/baseline-chronicle.jfr`, `jfr/baseline-coreprotect.jfr`
- `jfr/baseline-chronicle-gc.txt`
