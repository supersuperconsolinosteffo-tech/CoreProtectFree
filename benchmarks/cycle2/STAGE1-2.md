# Cycle 2, stage 1–2 results: capture and encode allocation

Checkpoint before: `checkpoint-baseline` (1.0.1). After: `checkpoint-stage2`.

## How this was measured fairly

Three builds were compiled from the same tree state and run under identical conditions
(fresh database each time, same 8×40×12×40 regions, same base coordinates, same JVM
flags, same WorldEdit, 3 repetitions each):

| Build | sha256 | What it contains |
|---|---|---|
| `chronicle-fresh101` | `bdd3a158bacc…` | Pristine 1.0.1, rebuilt from `checkpoint-baseline` — **byte-identical** to the released offline build |
| `chronicle-inst101` | `42b6f93b6e99…` | 1.0.1 **+ measurement instrumentation only** |
| `chronicle-stage2` | `7b4f6fc89409…` | 1.0.1 + instrumentation + the optimisations |

The instrumented baseline matters: comparing an optimised build against an
uninstrumented one would conflate the cost of measuring with the cost of the code.
`tools/instrument-baseline.py` reproduces that build.

Allocation is read from the JVM's **exact** per-thread counter
(`com.sun.management.ThreadMXBean.getThreadAllocatedBytes`), not from JFR's sampled and
weighted allocation events. Latency percentiles come from a preallocated lock-free
histogram on the write path.

## Results — median of 3 repetitions

| Metric | 1.0.1 instrumented | Stage 2 | Change |
|---|---|---|---|
| **Producer cost per event (seal + enqueue)** | **1.811 µs** | **0.546 µs** | **−69.9%** |
| **Bytes allocated per event (total)** | **5,015.2** | **3,512.9** | **−30.0%** |
| — capture thread | 4,247.8 | 2,982.7 | −29.8% |
| — writer thread | 767.3 | 536.0 | −30.1% |
| **Marginal disk bytes per row** | **354.2** | **248.8** | **−29.7%** |
| Event table bytes (~463k rows) | 92,729,344 | 44,101,632 | **−52.4%** |
| Whole-process CPU ms / 1000 events | 67.63 | 62.27 | −7.9% (see caveat) |
| Throughput events/s | 9,565.4 | 9,731.1 | +1.7% (noise) |

Per-repetition values, showing the spread rather than only the median:

| Metric | rep 1 | rep 2 | rep 3 |
|---|---|---|---|
| alloc B/event — 1.0.1 | 6,301.2 | 5,015.2 | 5,000.5 |
| alloc B/event — stage 2 | 4,838.6 | 3,512.9 | 3,512.3 |
| disk B/row — 1.0.1 | 354.17 | 357.03 | 353.56 |
| disk B/row — stage 2 | 248.65 | 251.94 | 248.83 |

Allocation drops from rep 1 to rep 2 as the JIT warms and is then flat; the reduction is
consistent at every repetition (−22%, −30%, −30%). Disk bytes per row are stable to
within 1% in both builds.

> **These are corrected values.** The per-event figures originally published here used a
> since-reset numerator over a lifetime denominator, understating reps 2 and 3 by 2× and
> 3×. See [METRIC-CORRECTION.md](METRIC-CORRECTION.md).

## What did and did not improve

**Producer-side CPU cost per event fell 70%** (1.811 → 0.546 µs). This is the honest CPU
result: it measures the work Chronicle does on the server thread per captured event,
which is what competes with the tick loop.

**Whole-process CPU did not improve measurably.** The −7.9% median is inside the
run-to-run spread (1.0.1 ranged 58.83–126.64 ms/1000; stage 2 ranged 60.67–105.26). At
this workload the process is dominated by WorldEdit applying 153,600 blocks and Paper's
own block/lighting/chunk work, not by Chronicle — the baseline JFR profile found
Chronicle frames in only 4.21% of execution samples. **No claim is made that these
changes make the server faster overall.** They make Chronicle's own share smaller, which
is what the allocation counter and the producer timer show directly.

**Disk per row fell 29.7%**, and the event table itself fell 52.4%. Indexes are unchanged
by this stage, so they now dominate: 60.7% of the database, up from 42.4%. That is the
next target.

## Query latency — no regression

Measured on archived copies of both databases with the server stopped, 21 repetitions
each, after a WAL checkpoint. All three queries return real rows (154,152 / 154,065 for
the scans), so none of these timings is vacuous.

| Query | 1.0.1 | Stage 2 | Change | Plan |
|---|---|---|---|---|
| range_scan | 9.854 ms | 9.769 ms | −0.9% | covering `ix_event_xyz` |
| time_filtered | 9.293 ms | 9.290 ms | −0.0% | covering `ix_event_x_time` |
| point_lookup | 0.008 ms | 0.007 ms | −1.9% | `ix_event_xyz` |

The in-run benchmark reported range_scan rising 9.7 → 18.4 ms. Re-measuring both
archived databases with the JVM stopped showed no such regression: it was contention
from the server process on a 2-vCPU host. This is why the read-path numbers in this
report are taken with the server idle.

## Queue and latency, now measurable for the first time

1.0.1 exposed only `lastBatchMs`, so these had no baseline. Stage 2 values (rep 3):

| Metric | 1.0.1 instrumented | Stage 2 |
|---|---|---|
| Peak queue depth | 17,664 | 17,667 |
| Batches | 577 | 597 |
| Batch commit p50 / p95 / p99 / max (ms) | 5.898 / 20.447 / 28.836 / 61.71 | 5.636 / 19.399 / 36.700 / 54.303 |
| Capture→commit p50 / p95 / p99 / max (ms) | 29.36 / 352.32 / 419.43 / 447 | 30.41 / 385.88 / 486.54 / 500 |
| Dropped / spilled / failed batches | 0 / 0 / 0 | 0 / 0 / 0 |

The queue reaches ~17.7k of 100k capacity under this burst and never overflows. Batch
commit latency is essentially unchanged; capture-to-commit latency is dominated by queue
wait, not by the write itself, and its p99 moved within noise. **These are new metrics,
not improvements** — there is no 1.0.1 percentile to compare against beyond the
instrumented build above.

## Correctness verification

`tools/verify/CodecVerify.java` — **22,136 checks, 0 failures**:

- Three **real v1 payloads captured from a 1.0.1 production database** (WorldEdit 131 B,
  CoreProtect import, gzip container blob) decode to their exact original values.
- Re-encoding those payloads as v2 preserves every value and key order.
- Full 64-bit varint range including `Long.MIN_VALUE`/`MAX_VALUE`, plus 20,000 random longs.
- 2,000 random UUIDs; UUID look-alikes and upper-case UUID text preserved verbatim.
- 40,000 concurrent encodes across 8 threads with no cross-thread contamination.
- Truncation rejected at **every** byte offset; unknown version, key index and tag rejected.
- 200 KB blob and 50 KB string round-trip; oversized scratch is not retained.

`tools/verify/HistogramVerify.java` — **210,233 checks, 0 failures**: every value inside
its bucket bounds, buckets contiguous and monotonic across the whole long range,
percentiles ordered and never above the exact maximum.

Two bugs were found and fixed by inspecting output rather than trusting the build:
the histogram's bucket arithmetic initially produced p95 values above the observed
maximum, and percentiles could overshoot the true max by one bucket width. Both are
now covered by the verifier.

### Payload size, worked example

A default-state WorldEdit edit, exactly as captured from the 1.0.1 database:

| Encoding | Bytes | Contents |
|---|---|---|
| v1 (1.0.1) | 131 | 4 length-prefixed keys, `minecraft:` twice, 36-char UUID text |
| v2, all four entries | 53 | 1-byte keys, elided namespace, 16-byte UUID |
| v2, default states omitted | **32** | `source` + `session` only — **24.4% of v1** |
| v2, non-default door state | 90 | full `[facing=…,half=upper,hinge=right,open=true]` retained |

Omitting a block-data string is only done when it is provably the material's default
state in either spelling (`getAsString()` or `getAsString(true)`).
`WorldApplier.targetImage` already reconstructs exactly that string from the material id
when the payload omits it, so restore output is unchanged. Anything not recognised as a
default is stored verbatim.

## Not yet verified at this stage

- Rollback/restore of stateful blocks through the new payload format on a live server
  (the codec is proven lossless, but the end-to-end restore path is exercised by the
  integration suite, which has not been re-run yet).
- Migration of a real 1.0.1 database (no schema change in this stage, so v1 and v2 rows
  coexist by design; still to be proven on the archived copy).
- Multi-actor concurrency, saturation, disk-full and crash-recovery behaviour.
