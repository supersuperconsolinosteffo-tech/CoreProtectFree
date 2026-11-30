# Benchmark methodology

This document describes exactly how the numbers in [RESULTS.md](RESULTS.md) were
produced, so you can repeat them and so you can judge what they do and do not prove.

## Principles

1. **Nothing is estimated.** Every value comes from the running server, the kernel's
   `/proc` counters for the JVM, WorldEdit's own completion message, or the plugin's
   database. If a measurement could not be taken, the field is `n/a`, not a guess.
2. **Both plugins do the same work.** A logger that silently drops events would look
   fast. Capture completeness is asserted before any speed claim is made.
3. **A null result is reported as a null result.** Where the harness cannot resolve a
   difference, the report says so instead of rounding in our favour.

## Environment

| Item | Value |
|---|---|
| CPU | Intel Xeon @ 2.60 GHz, **2 vCPU** |
| RAM | 3,939 MiB |
| Java | Temurin OpenJDK 21.0.3+9 LTS |
| Server | Paper 1.21-99-master@f1f01a1 (2024-07-19), API 1.21-R0.1-SNAPSHOT |
| JVM flags | `-Xms1G -Xmx1500M -XX:+UseG1GC` |
| WorldEdit | 7.3.9+6959-7adf70b (identical in all configurations) |
| Storage | SQLite on local disk, each plugin's default settings |
| Players | 1 (a real protocol-level client, not a mock) |

This is a small container, not production hardware. Absolute numbers will not transfer
to a dedicated server; the *comparison* is the point, and even that is limited by the
2-vCPU noise floor.

## Configurations

Each configuration is a **separate server process** with a **fresh plugin data
directory**, so no configuration inherits another's database or warm caches.

| Config | Plugins loaded |
|---|---|
| `baseline` | WorldEdit only |
| `coreprotect` | WorldEdit + CoreProtect CE 24.1 |
| `chronicle` | WorldEdit + Chronicle 1.0.0 |

`tools/bench-config.sh <config>` swaps the plugin set and deletes both data directories.
Running both loggers in the same process was deliberately avoided: they would contend
for the same disk and CPU, and neither one's cost could be attributed.

The comparison build is the **free Community Edition**, obtained from Modrinth and
vendored with its SHA-256 in `vendor/`. Patreon and experimental CoreProtect builds were
not accessible, were never downloaded, and were never inspected. No claim is made about
them.

## Load

Per run: **8 regions x 40 x 40 x 3 = 38,400 block changes.**

For each region the harness:

1. teleports the real player to the region (WorldEdit selections are player-relative);
2. issues `//pos1` and `//pos2` as that player;
3. issues `//set <material>`, alternating `bricks` and `smooth_quartz` per region;
4. waits for WorldEdit's `Operation completed (N blocks affected)` reply and **aborts the
   run if N != 4,800**.

During warm-up the edit volume is filled with `air` and the floor with `stone`. Without
that step, re-running a configuration would find the target material already in place and
log zero changes, which would make the comparison meaningless. The row-count baseline is
taken *after* warm-up so the clearing itself is not counted as load.

All edits are attributed to the same real player, so both plugins exercise their
WorldEdit integration path rather than a console path.

### Repetitions

Three repetitions per configuration. Repetition 1 starts from an empty database.
Repetitions 2 and 3 shift to fresh coordinates (`--base-x`) inside the same server
session, so the database grows across them. This is why query latency is tabulated
separately for repetition 1: comparing a 38,400-row database against a 115,200-row one
would not be a like-for-like claim.

## Metrics

| Metric | Source |
|---|---|
| Wall seconds | `time.perf_counter()` around the write phase, in the harness |
| MSPT | Paper's `/mspt`, 5-second window, colour codes stripped |
| TPS | Paper's `/tps` after the load |
| CPU seconds | `/proc/<pid>/stat` utime+stime, delta over the run |
| RSS | `/proc/<pid>/status` `VmRSS` |
| Rows logged | `SELECT COUNT(*)` on `co_block` / `chr_event`, before and after |
| DB size | `os.path.getsize` on the database file after a drain window |
| Query latency | median of 7 executions, direct SQL against each schema |

### Query latency is a storage-layer measurement

The three queries use equivalent predicates on each schema:

- `point_lookup` — one block's history, newest first, limit 20;
- `range_scan` — count within an x/z rectangle;
- `time_filtered` — count within an x range and a recent time window.

They are issued **directly over JDBC-equivalent SQL**, bypassing command parsing,
permission checks and chat formatting. This is intentional — it isolates the storage
layer — but it means these are **not** end-to-end `/co lookup` vs `/chronicle lookup`
timings, and must not be quoted as such.

CoreProtect stores `time` in seconds; Chronicle stores milliseconds. The harness converts
so both queries cover the same real window.

Chronicle runs SQLite in WAL mode, so reads right after a write burst also consult an
uncheckpointed WAL. Both the as-is and post-`wal_checkpoint(TRUNCATE)` figures are
reported rather than only the flattering one.

## Known limitations

- **The load generator is the bottleneck.** Each region costs a teleport, two selection
  commands and their reply waits. That caps throughput near 2,500 changes/second and
  makes the wall-clock medians for all three configurations agree to ~0.01 s. The harness
  therefore **cannot resolve** a small per-event logging overhead. Resolving it would
  need a harness plugin generating changes inside the server tick loop.
- **No rollback/restore throughput is measured.** Only capture and lookup.
- **SQLite only.** MySQL/MariaDB was not benchmarked.
- **One player, flat world, no redstone, no mobs, no chunk generation during load.**
  A production server's profile is different.
- **Three repetitions on one 2-vCPU machine.** The run-to-run spread printed in the
  tables is larger than several of the differences discussed. Treat small gaps as noise.
- **First-repetition JIT effects are visible**: run 1 is slower than runs 2 and 3 in
  every configuration, including the baseline.

## Reproducing

```bash
# 1. Build
JAVA_HOME="$PWD/.tools/jdk21-full" ./tools/build.sh

# 2. For each config: swap plugins, start the server, start the bot, measure
./tools/bench-config.sh baseline      # or coreprotect / chronicle
(cd .testserver && ../.tools/jdk21-full/bin/java -Xms1G -Xmx1500M -XX:+UseG1GC \
    -jar paper.jar --nogui) &
(cd .testbot && node bot.js) &

python3 tools/benchmark.py baseline --regions 8
python3 tools/benchmark.py baseline --regions 8 --base-x 2000 --tag r2
python3 tools/benchmark.py baseline --regions 8 --base-x 3000 --tag r3

# 3. Aggregate
python3 tools/bench-report.py
```

The bot is a [mineflayer](https://github.com/PrismarineJS/mineflayer) client speaking the
real 1.21 protocol (`.testbot/bot.js`), controlled over a local HTTP API. It is a genuine
client connection: the server sees a normal player, and both plugins attribute the edits
to it exactly as they would to a human.
