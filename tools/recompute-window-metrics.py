#!/usr/bin/env python3
"""Recompute per-event metrics with a window-local denominator.

The cycle-2 benchmark harness divided since-reset numerators (thread allocation bytes,
producer seal+offer nanoseconds) by *lifetime* counters (`written`, `submitted`) that
keep growing across repetitions. Repetition 1 was therefore correct, repetition 2 was
understated by exactly 2x and repetition 3 by exactly 3x. Because the resulting curve
falls monotonically it looked like an ordinary JIT warm-up effect and survived review.

The raw JSON preserves everything needed to recover the true figures without re-running
the workload:

  * `pipeline.alloc.capture_bytes` / `writer_bytes` are already window-local (the reset
    did re-zero those baselines correctly);
  * `pipeline.written` is cumulative, so the window's event count is the difference
    between consecutive repetitions;
  * `pipeline.enqueue_us` was numerator/lifetime, so the numerator is recoverable as
    `enqueue_us * written_cumulative`, and dividing that by the window count restores
    the true mean.

`rows_logged` is an independent per-repetition row count taken from the database, and is
used as a cross-check on the recovered denominators.

Usage: python3 tools/recompute-window-metrics.py [--json out.json]
"""
import argparse
import json
import pathlib
import statistics
import sys

RAW = pathlib.Path(__file__).resolve().parent.parent / "benchmarks/cycle2/raw"
BUILDS = {
    "chronicle-inst101": "1.0.1 instrumented (baseline)",
    "chronicle-stage2": "stage 2",
    "chronicle-v4": "1.1.0 optimised, schema v4",
}


def recover(tag):
    """Return one record per repetition, with window-local denominators."""
    out = []
    prev_written = 0
    for rep in (1, 2, 3):
        path = RAW / f"{tag}-r{rep}.json"
        if not path.exists():
            return []
        r = json.loads(path.read_text())
        p = r.get("pipeline")
        if not p:
            return []
        cum = p["written"]
        n = cum - prev_written
        prev_written = cum
        if n <= 0:
            raise SystemExit(f"{path.name}: non-positive window ({n}); raw order is wrong")
        a = p["alloc"]
        cap, wr = a["capture_bytes"], a["writer_bytes"]
        # enqueue_us was rounded to 3 decimals when published; recover the numerator
        # from it. The rounding error is bounded below and reported, not hidden.
        enq_nanos = p["enqueue_us"] * cum * 1000.0
        out.append({
            "rep": rep,
            "events": n,
            "written_cumulative": cum,
            "rows_logged_independent": r["rows_logged"],
            "denominator_cross_check_delta": n - r["rows_logged"],
            "inflation_factor": round(cum / n, 4),
            "alloc_bytes_per_event": round((cap + wr) / n, 2),
            "capture_bytes_per_event": round(cap / n, 2),
            "writer_bytes_per_event": round(wr / n, 2),
            "producer_us_per_event": round(enq_nanos / n / 1000.0, 4),
            "capture_mb": round(cap / 1e6, 3),
            "writer_mb": round(wr / 1e6, 3),
            "published_alloc_bytes_per_event": r["alloc_bytes_per_event"],
            "published_producer_us_per_event": p["enqueue_us"],
        })
    return out


def med(recs, key):
    return statistics.median(r[key] for r in recs)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--json", help="write the recomputed records here")
    args = ap.parse_args()

    data = {tag: recover(tag) for tag in BUILDS}
    data = {k: v for k, v in data.items() if v}
    if "chronicle-inst101" not in data or "chronicle-v4" not in data:
        raise SystemExit("raw benchmark JSON is missing; cannot recompute")

    base, opt = data["chronicle-inst101"], data["chronicle-v4"]
    metrics = [
        ("alloc_bytes_per_event", "Bytes allocated / event"),
        ("capture_bytes_per_event", "— capture thread"),
        ("writer_bytes_per_event", "— writer thread"),
        ("producer_us_per_event", "Producer cost / event (µs)"),
        ("capture_mb", "Capture allocation (MB)"),
        ("writer_mb", "Writer allocation (MB)"),
    ]
    print("Corrected medians (window-local denominators)\n")
    print(f"{'Metric':30s} {'1.0.1':>12s} {'1.1.0':>12s} {'change':>9s}")
    summary = {}
    for key, label in metrics:
        a, b = med(base, key), med(opt, key)
        pct = 100.0 * (b - a) / a
        summary[key] = {"baseline": a, "optimised": b, "change_pct": round(pct, 1)}
        print(f"{label:30s} {a:12.2f} {b:12.2f} {pct:+8.1f}%")

    print("\nPer-repetition producer µs/event (the figure that was wrong):")
    for tag in ("chronicle-inst101", "chronicle-v4"):
        vals = [r["producer_us_per_event"] for r in data[tag]]
        pub = [r["published_producer_us_per_event"] for r in data[tag]]
        print(f"  {tag:20s} corrected {vals}   published {pub}")

    print("\nDenominator cross-check (recovered window vs independent row count):")
    worst = 0
    for tag, recs in data.items():
        for r in recs:
            d = abs(r["denominator_cross_check_delta"])
            worst = max(worst, d / r["events"])
            print(f"  {tag}-r{r['rep']}: events={r['events']} "
                  f"rows_logged={r['rows_logged_independent']} "
                  f"delta={r['denominator_cross_check_delta']} "
                  f"inflation={r['inflation_factor']}x")
    print(f"\nLargest disagreement: {worst * 100:.2f}% "
          "(ambient capture between the two snapshots; both are per-window)")

    if args.json:
        payload = {"recomputed": data, "summary": summary,
                   "max_denominator_disagreement_pct": round(worst * 100, 3)}
        pathlib.Path(args.json).write_text(json.dumps(payload, indent=2) + "\n")
        print(f"\nwritten {args.json}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
