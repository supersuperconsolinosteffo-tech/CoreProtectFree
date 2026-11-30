# Performance

> **Measured build:** these figures were recorded on **1.0.0**. They are kept
> as-measured rather than relabelled; 1.0.1 changes recovery correctness, not the
> capture or query paths, and has not been re-benchmarked.

Full methodology and raw data: [`benchmarks/METHODOLOGY.md`](../benchmarks/METHODOLOGY.md)
and [`benchmarks/RESULTS.md`](../benchmarks/RESULTS.md). Every number below was measured.

## Headline, stated honestly

Under 38,400 player-attributed WorldEdit block changes, three repetitions each:

| Configuration | Median wall seconds | Median MSPT |
|---|---|---|
| No logger (WorldEdit only) | 15.085 | 1.038 |
| CoreProtect CE 24.1 | 15.094 | 1.100 |
| Chronicle 1.0.0 | 15.092 | 1.050 |

**These are indistinguishable.** The load generator is the bottleneck: each region costs
a teleport, two selection commands and their reply waits, capping throughput near
2,500 changes/second. At that rate the harness **cannot resolve** a small per-event
logging overhead.

The correct conclusion is *"no difference detectable at this load"* — **not** *"zero
overhead"*. Resolving it would need a harness plugin generating changes inside the tick
loop.

Both loggers recorded **all 38,400 changes**, so neither is fast because it dropped work.

## Where Chronicle costs more

| Metric | CoreProtect CE 24.1 | Chronicle 1.0.0 |
|---|---|---|
| Database bytes for 38,400 changes | 3,317,760 | 12,042,240 |

Chronicle's database is **3.63x** larger. That is a real cost, not noise: it stores
before *and* after block state, a server id, a world identity row, a global sequence
number and a payload column, and maintains more indexes. Disk is traded for
reconstructable history and faster coordinate lookups.

## Where Chronicle is faster

Storage-layer query latency, median of 7 runs, ~38,400 rows:

| Query | CoreProtect CE 24.1 | Chronicle 1.0.0 |
|---|---|---|
| `point_lookup` | 2.297 ms | **0.009 ms** |
| `range_scan` | 2.250 ms | 2.267 ms |
| `time_filtered` | 2.105 ms | 2.241 ms |

These are **direct SQL measurements**, deliberately bypassing command parsing and chat
formatting. They are not end-to-end `/lookup` timings and must not be quoted as such.

## The two defects the benchmark found

This is the most useful thing the benchmark produced.

**1. Point lookups did a full index scan.** The first Chronicle run was *slower* than
CoreProtect (9.967 ms vs 2.096 ms). `EXPLAIN QUERY PLAN` showed:

```
SCAN chr_event USING INDEX ix_event_seq
```

The only spatial index led with `world`, which the query did not constrain, so the
planner walked the sequence index backwards and filtered. Adding
`ix_event_xyz (x, z, y, seq)` changed the plan to:

```
SEARCH chr_event USING INDEX ix_event_xyz (x=? AND z=? AND y=?)
```

**9.967 ms → 0.008 ms.**

**2. That index regressed the time-filtered count** (4.996 ms → 14.851 ms), because the
planner switched to it and then had to visit every row to read `time`. A covering
`ix_event_x_time (x, time)` answers the count from the index alone:

**13.012 ms → 1.839 ms** on the same data.

Both indexes ship in **schema v3** and are created automatically on existing databases.

## WAL read behaviour

Chronicle runs SQLite in WAL mode. Reads immediately after a write burst also consult an
uncheckpointed WAL, so both the as-is and post-checkpoint figures are published rather
than only the flattering one. See the results file for both columns.

## Design properties

| Property | Implementation |
|---|---|
| No main-thread database I/O | All JDBC on the pipeline writer or DB executor |
| Bounded queue | Default 100,000, explicit saturation policy, never unbounded |
| Batched writes | 500 records per transaction, flushed at most every 50 ms |
| Prepared statements | Everywhere; no string-concatenated SQL |
| Index-aware planning | Query bounds map to the indexes above |
| Bounded recovery | 256 blocks/tick, 250,000-record ceiling, truncation reported |
| Bounded queries | `require-bounded`, `max-limit` 1000, `max-radius` 1000 |
| Async chunk loads | Bounded timeout, then skip and count |

## What was not measured

- Rollback/restore throughput.
- MySQL/MariaDB.
- A busy production server (this rig has one player, a flat world, no redstone, no mobs).
- Queue saturation and spill replay under sustained overload.
- Patreon/experimental CoreProtect builds — never accessible, never inspected.

Three repetitions on a single 2-vCPU container. The run-to-run spread printed in the
raw results is larger than several of the gaps discussed; treat small differences as
noise.

## Reproducing

```bash
./tools/bench-config.sh chronicle     # or coreprotect / baseline
# start the server and bot, then:
python3 tools/benchmark.py chronicle --regions 8
python3 tools/benchmark.py chronicle --regions 8 --base-x 2000 --tag r2
python3 tools/benchmark.py chronicle --regions 8 --base-x 3000 --tag r3
python3 tools/bench-report.py
```
