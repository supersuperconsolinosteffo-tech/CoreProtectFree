# Correction — per-event metrics used a lifetime denominator

**Status:** the plugin defect is fixed, a regression test pins it, and every affected
figure in this repository has been recomputed from the preserved raw JSON. The
optimisation claims survive; one headline percentage was overstated and the absolute
per-event values were roughly half their true size.

This file exists because the original numbers were published in a release. Deleting them
quietly would make the record impossible to audit.

## What was wrong

`chronicle perf reset` clears the measurement windows between benchmark repetitions. It
re-zeroed the **numerators**:

- `enqueueNanos` (producer `seal()` + `offer()` time), and
- the `AllocationMeter` baselines for the capture and writer threads.

It did **not** clear the **denominators**. `submitted` and `written` are lifetime
counters — deliberately, because the durability invariant
`submitted = written + queued + spilled + dropped` is asserted against them and must
survive a diagnostic reset.

So every per-event figure after the first repetition divided a one-repetition numerator
by a count covering *all* repetitions so far:

| Repetition | Numerator covers | Denominator covered | Understated by |
|---|---|---|---|
| 1 | rep 1 | rep 1 | — (correct) |
| 2 | rep 2 | reps 1–2 | **2.00×** |
| 3 | rep 3 | reps 1–3 | **3.01×** |

The inflation factors are recoverable exactly from the raw files and come out at 1.0,
1.9992–1.9997 and 3.0036–3.0059 — the signature of a cumulative denominator, not noise.

**Why it survived review.** The resulting series falls monotonically
(6301 → 2509 → 1664 B/event), which is exactly what a JIT warm-up curve looks like. The
report even offered that explanation. A plausible story stopped the investigation.

## A second, independent error in the same row

The producer-cost row was labelled "median of 3" but carried the **rep-3** values
(0.513 → 0.117 µs). The medians of the published series were 0.906 → 0.247 µs. Correcting
the denominator alone would not have caught this; both are fixed here.

## Corrected figures

Medians of three repetitions, each with a window-local denominator. Recovered by
[`tools/recompute-window-metrics.py`](../../tools/recompute-window-metrics.py) from
`raw/`; machine-readable output in
[`window-corrected.json`](window-corrected.json).

| Metric | 1.0.1 | 1.1.0 | Change | Previously published |
|---|---|---|---|---|
| Bytes allocated / event | **5,015.15** | **3,542.46** | **−29.4%** | 2,508.60 → 1,771.50 (−29.4%) |
| — capture thread | 4,247.83 | 3,008.36 | −29.2% | 2,124.80 → 1,504.40 |
| — writer thread | 767.32 | 534.10 | −30.4% | 383.80 → 267.10 |
| Producer cost / event | **1.811 µs** | **0.494 µs** | **−72.7%** | 0.513 → 0.117 µs (−77.2%) |
| Capture allocation | 657.19 MB | 464.33 MB | −29.3% | 653.9 → 461.5 MB |
| Writer allocation | 118.71 MB | 82.44 MB | −30.6% | 116.2 → 81.3 MB |

### What changed and what did not

- **The allocation reduction is unchanged at −29.4%.** Both builds were divided by the
  same inflated count, so the ratio cancelled. The *absolute* bytes/event were wrong —
  roughly half the true cost — but the comparison between builds was sound.
- **The producer reduction is −72.7%, not −77.2%.** The overstatement came from quoting
  rep 3 as the median. Per repetition the reduction is −38.2%, −72.7%, −77.2%; rep 1 is
  the JIT outlier, and the median is the honest central value.
- **Unaffected:** marginal disk bytes/row (−28.1%), event-table size (−52.5%), query
  latency, migration proofs, and all correctness results. Those use per-run row deltas or
  direct file measurement, never the perf counters.

The direction and rough magnitude of every optimisation claim hold. No claim reverses.

## How the true values were recovered without re-running

The raw JSON preserved everything needed:

- `alloc.capture_bytes` / `writer_bytes` were already window-local (the reset did clear
  those baselines correctly), so only the denominator needed fixing;
- `pipeline.written` is cumulative, so consecutive differences give each window's count;
- `enqueue_us` was `numerator / lifetime`, so the numerator is recoverable as
  `enqueue_us × written_cumulative`, then divided by the window count.

**Independent cross-check.** `rows_logged` is a per-repetition row count read from the
database, not from the perf counters. It agrees with every recovered denominator to
within **0.13%** (111–200 rows out of ~154,000, from ambient capture between the two
snapshots). Two independent sources agreeing is what makes the recovery trustworthy
rather than a re-interpretation.

## The fix

`LoggingPipeline` now keeps `enqueueSamples`, incremented beside `enqueueNanos` and
cleared by the same reset, and `enqueueMicros()` divides by it. `submitted` remains a
lifetime counter, so the durability invariant is untouched. `perf` exposes
`enqueue_samples` so a reader can see the window size and check the arithmetic.

`tools/benchmark.py` snapshots `written` after the reset and divides allocation by the
delta, recording `alloc_window_events` and `written_lifetime` in the output.
`tools/instrument-baseline.py` received the identical change so the baseline stays
comparable.

`perf` also exposes `enqueue_nanos`, so the window is auditable from the outside:
`enqueue_us` must equal `enqueue_nanos / enqueue_samples / 1000`.

`src/test/java/dev/chronicle/storage/PerfWindowTest.java` pins that identity exactly
(tolerance 1e-9, no timing slack). The strong case submits 2,000 events, resets, then
submits 20: the old code returned `nanos / 2020` instead of `nanos / 20`, so the assertion
fails by a factor of ~101. A second case checks the same identity across a reset.

**A note on the first attempt at this test.** It asserted only that the sample count was
zero after a reset and that the mean was 0.0. The old code passes the latter — `0 / 100`
is still `0.0` — so that version would not have caught the defect. Running the negative
control is what exposed it, and the identity assertion replaced it. A regression test is
only worth what its negative control demonstrates.

T37 asserts the same identity against the live server, before and after a reset, and that
`submitted` survives while `enqueue_samples` does not.

## Lesson

A reset that clears half a ratio is worse than no reset, because the output still looks
like a measurement. Any windowed metric must clear its numerator and denominator
together, and a monotonic "warm-up" trend deserves the same suspicion as a regression —
here it was an artefact of the harness, not a property of the JVM.
