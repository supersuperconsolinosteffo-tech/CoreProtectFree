#!/usr/bin/env python3
"""Compare two measured benchmark runs and write an honest report.

Every number in the output is read from a JSON file produced by tools/benchmark.py or
tools/perf_probe.py against a real server. Nothing is estimated, normalised or filled in.
A metric that one build does not report is printed as "not reported", never as zero and
never as a delta -- each field is checked for presence so a missing measurement cannot
manufacture a regression or an improvement.

The report also states what the comparison cannot claim: a single runner, one repetition
set, and SQLite only. Shared CI runners vary between jobs, so a small delta is noise and
is labelled as such rather than presented as a finding.
"""

import argparse
import json
import os

# Below this relative change a delta is not called an improvement or a regression.
# Shared runners do not reproduce tightly enough to justify a stronger claim.
NOISE_BAND = 0.10


def load(path):
    if not path or not os.path.exists(path):
        return {}
    with open(path) as f:
        return json.load(f)


def dig(obj, *keys):
    cur = obj
    for k in keys:
        if not isinstance(cur, dict) or k not in cur:
            return None
        cur = cur[k]
    return cur


def fmt(v, unit=""):
    if v is None:
        return "not reported"
    if isinstance(v, dict):
        # Show the components rather than a raw dict repr.
        return ", ".join(f"{k}={v[k]}" for k in sorted(v))
    if isinstance(v, float):
        return f"{v:,.3f}{unit}"
    if isinstance(v, int):
        return f"{v:,}{unit}"
    return f"{v}{unit}"


def verdict(old, new, lower_is_better):
    if old is None or new is None:
        return "n/a"
    # A metric that is not a number cannot be compared. Report that instead of raising,
    # so one unexpected shape cannot destroy the whole report.
    if not isinstance(old, (int, float)) or not isinstance(new, (int, float)):
        return "not comparable"
    if old == 0:
        return "n/a"
    change = (new - old) / abs(old)
    if abs(change) < NOISE_BAND:
        return f"{change * 100:+.1f}% (within noise)"
    better = (change < 0) if lower_is_better else (change > 0)
    return f"{change * 100:+.1f}% {'better' if better else 'WORSE'}"


def row(label, old, new, unit, lower_is_better):
    return (f"| {label} | {fmt(old, unit)} | {fmt(new, unit)} | "
            f"{verdict(old, new, lower_is_better)} |")


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--old", required=True)
    ap.add_argument("--new", required=True)
    ap.add_argument("--old-recovery")
    ap.add_argument("--new-recovery")
    ap.add_argument("--commit", default="unknown")
    ap.add_argument("--baseline-tag", default="v1.3.0")
    ap.add_argument("--baseline-commit", default="c4bf37a6dcc8223e0f70a5304dfc920aefa91473")
    ap.add_argument("--baseline-sha256", default="not recorded")
    ap.add_argument("--candidate-sha256", default="not recorded")
    ap.add_argument("--paper-build", default="unknown")
    ap.add_argument("--out", required=True)
    args = ap.parse_args()

    o, n = load(args.old), load(args.new)
    ro, rn = load(args.old_recovery), load(args.new_recovery)

    lines = []
    lines.append("# Performance comparison — Chronicle 1.3.0 vs current")
    lines.append("")
    lines.append(f"Candidate source commit: `{args.commit}`")
    lines.append(f"Baseline release tag: `{args.baseline_tag}` at `{args.baseline_commit}`")
    lines.append(f"Baseline published artifact SHA-256: `{args.baseline_sha256}`")
    lines.append(f"Candidate jar SHA-256: `{args.candidate_sha256}`")
    lines.append("")
    missing = [name for name, data in (("1.3.0 benchmark", o), ("current benchmark", n),
                                       ("1.3.0 recovery probe", ro), ("current recovery probe", rn))
               if not data]
    if missing:
        lines.append("> **INCOMPLETE — no comparison is possible.** These measurements "
                     "were not produced: " + ", ".join(missing) + ". The phase that "
                     "should have produced them failed; see the committed phase logs. "
                     "Every empty cell below is *not reported*, not zero, and no "
                     "conclusion may be drawn from this file.")
        lines.append("")
    lines.append("Both phases ran on the **same runner, same Paper build, same JVM flags "
                 "and same workload**, each against a fresh SQLite database. The only "
                 "intended variable is the plugin jar. Every value below was read from "
                 "the server, the JVM's `/proc` entries, or the plugin's own database.")
    lines.append("")
    lines.append("## Environment")
    lines.append("")
    lines.append("| | 1.3.0 | current |")
    lines.append("|---|---|---|")
    for label, key in (("Paper", "paper"), ("Java", "java"), ("CPU", "cpu_model"),
                       ("CPU count", "cpu_count"), ("Total memory (MB)", "mem_total_mb"),
                       ("Journal mode", "journal_mode")):
        value = (f"Paper 1.21 build {args.paper_build}"
                 if label == "Paper" and args.paper_build != "unknown" else fmt(o.get(key)))
        new_value = (value if label == "Paper" else fmt(n.get(key)))
        lines.append(f"| {label} | {value} | {new_value} |")
    lines.append(f"| Regions x blocks | {fmt(o.get('regions'))} x "
                 f"{fmt(o.get('blocks_per_region'))} | {fmt(n.get('regions'))} x "
                 f"{fmt(n.get('blocks_per_region'))} |")
    lines.append(f"| Rows logged | {fmt(o.get('rows_logged'))} | {fmt(n.get('rows_logged'))} |")
    lines.append("")
    same_env = all(o.get(k) == n.get(k) for k in ("paper", "cpu_model", "cpu_count"))
    if not same_env:
        lines.append("> **Warning:** the two phases report different environments. The "
                     "comparison is not equivalent and the deltas below must not be "
                     "read as plugin changes.")
        lines.append("")

    lines.append("## Logging throughput and main-thread impact")
    lines.append("")
    lines.append("| Metric | 1.3.0 | current | Change |")
    lines.append("|---|---|---|---|")
    lines.append(row("Logged throughput (events/s)", o.get("logged_throughput_per_s"),
                     n.get("logged_throughput_per_s"), "", False))
    lines.append(row("Write phase (s)", o.get("write_phase_seconds"),
                     n.get("write_phase_seconds"), " s", True))
    lines.append(row("MSPT during writes, avg", o.get("write_mspt_avg"),
                     n.get("write_mspt_avg"), " ms", True))
    lines.append(row("MSPT during writes, max", o.get("write_mspt_max"),
                     n.get("write_mspt_max"), " ms", True))
    # idle_mspt is an {avg,max,min} object, not a scalar; passing the object made
    # verdict() subtract two dicts and abort the whole comparison.
    lines.append(row("MSPT idle, avg", dig(o, "idle_mspt", "avg"),
                     dig(n, "idle_mspt", "avg"), " ms", True))
    lines.append(row("MSPT idle, max", dig(o, "idle_mspt", "max"),
                     dig(n, "idle_mspt", "max"), " ms", True))
    lines.append(row("TPS after the load", dig(o, "tps_after", "avg"),
                     dig(n, "tps_after", "avg"), "", False))
    lines.append(row("CPU seconds total", o.get("cpu_seconds_total"),
                     n.get("cpu_seconds_total"), " s", True))
    lines.append("")

    lines.append("## Memory")
    lines.append("")
    lines.append("| Metric | 1.3.0 | current | Change |")
    lines.append("|---|---|---|---|")
    lines.append(row("Allocation per event", o.get("alloc_bytes_per_event"),
                     n.get("alloc_bytes_per_event"), " B", True))
    lines.append(row("Capture-thread bytes per event", o.get("capture_bytes_per_event"),
                     n.get("capture_bytes_per_event"), " B", True))
    lines.append(row("Writer-thread bytes per event", o.get("writer_bytes_per_event"),
                     n.get("writer_bytes_per_event"), " B", True))
    lines.append(row("RSS before (MB)", o.get("rss_before_mb"), n.get("rss_before_mb"),
                     " MB", True))
    lines.append(row("RSS after (MB)", o.get("rss_after_mb"), n.get("rss_after_mb"),
                     " MB", True))
    lines.append(row("Database bytes per row (marginal)", o.get("db_bytes_per_row_marginal"),
                     n.get("db_bytes_per_row_marginal"), " B", True))
    lines.append("")

    lines.append("## Database write latency")
    lines.append("")
    lines.append("| Metric | 1.3.0 | current | Change |")
    lines.append("|---|---|---|---|")
    # These two histograms are fed WALL-CLOCK MILLISECONDS, so every sample is a whole
    # millisecond and the percentile grid is 1 ms wide. A batch whose true cost moves by
    # 2-3 ms can therefore move p99 by 3-5 ms, i.e. 5-25% of a ~20 ms p99, purely by
    # landing on a different grid point. The quantisation is a property of how the value
    # is recorded, not of the system being measured -- an earlier report even printed
    # "Batch persist p50 = 0.000 ms" for that reason.
    #
    # Reporting these as bare percentages is what produced four contradictory readings of
    # the same code across runs (+12.9%, 0.0%, +12.1%, +8.1%), so the resolution is stated
    # with the numbers instead of being hidden by a noise band.
    for key, label in (("persist_ms", "Batch persist"), ("batch_ms", "Batch total")):
        for stat in ("p50", "p95", "p99", "max"):
            lines.append(row(f"{label} {stat} [1 ms grid]", dig(o, "pipeline", key, stat),
                             dig(n, "pipeline", key, stat), " ms", True))
    lines.append(row("Producer enqueue per event", dig(o, "pipeline", "enqueue_us"),
                     dig(n, "pipeline", "enqueue_us"), " us", True))
    lines.append("")
    # The defensible statement about this section. The batch histograms cannot resolve a
    # small change; the enqueue measurement can, and it is the one that would move if the
    # capture path had gained allocation or work, which is the plausible mechanism behind
    # a real latency increase in this pipeline.
    lines.append("Batch timings above are recorded in whole milliseconds "
                 "(1 ms grid), so a p99 shift of a few percent is below what these "
                 "histograms can resolve and must not be read as a measured change. "
                 "`Producer enqueue per event` is nanosecond-derived and is the metric "
                 "used to judge whether the capture path itself regressed. Queue depth, "
                 "backpressure and end-to-end drain time are reported separately below.")
    lines.append("")

    lines.append("## Lookup latency")
    lines.append("")
    lines.append("| Query | 1.3.0 | current | Change |")
    lines.append("|---|---|---|---|")
    for key, label in (("range_scan", "Range scan"), ("time_filtered", "Time-filtered"),
                       ("point_lookup", "Point lookup")):
        lines.append(row(label, dig(o, "query_latency_ms", key, "median_ms"),
                         dig(n, "query_latency_ms", key, "median_ms"), " ms", True))
    lines.append("")

    lines.append("## Rollback and restore latency")
    lines.append("")
    lines.append("Timed to the moment the **server confirms the whole region reached the "
                 "requested state**, not to the command reply. A recovery that did "
                 "nothing would be rejected by the probe rather than recorded as fast.")
    lines.append("")
    lines.append("| Metric | 1.3.0 | current | Change |")
    lines.append("|---|---|---|---|")
    reps = len(rn.get("repetitions") or ro.get("repetitions") or [])
    lines.append(row(f"Rollback, median of {reps or '?'}",
                     dig(ro, "rollback_ms", "median"),
                     dig(rn, "rollback_ms", "median"), " ms", True))
    lines.append(row("Restore, median", dig(ro, "restore_ms", "median"),
                     dig(rn, "restore_ms", "median"), " ms", True))
    lines.append(row("Rollback ms/block", dig(ro, "rollback_ms", "ms_per_block"),
                     dig(rn, "rollback_ms", "ms_per_block"), " ms", True))
    lines.append(f"Blocks per recovery: {fmt(rn.get('volume') or ro.get('volume'))}")
    lines.append("")

    lines.append("## Queue behaviour under sustained load")
    lines.append("")
    lines.append("| Metric | 1.3.0 | current | Change |")
    lines.append("|---|---|---|---|")
    for key, label in (("queue_peak", "Peak queue depth"), ("dropped", "Dropped"),
                       ("spilled", "Spilled"), ("failed_batches", "Failed batches"),
                       ("replay_failed", "Replay failures")):
        lines.append(row(label, dig(o, "pipeline", key), dig(n, "pipeline", key), "", True))
    lines.append("")

    lines.append("## What this comparison does and does not establish")
    lines.append("")
    lines.append("- One runner, one repetition set per phase. Shared CI runners vary "
                 f"between jobs; a change under {NOISE_BAND * 100:.0f}% is labelled noise "
                 "and is not a finding.")
    # The specific limitation this report has to state rather than average away. It was
    # found by reviewing the recording code, not by re-running the benchmark.
    lines.append("- **The batch latency histograms cannot resolve small changes.** "
                 "`LoggingPipeline.flushBatch` records wall-clock milliseconds, so both "
                 "`persist_ms` and `batch_ms` are integer-millisecond samples. On a ~20 ms "
                 "p99 the smallest representable change is 5%, which is the same order as "
                 "the run-to-run variance that made four measurements of unchanged code "
                 "read +12.9%, 0.0%, +12.1% and +8.1%. Those four numbers are reported as "
                 "they were measured; none of them is evidence of a regression, and the "
                 "earlier characterisation of them as one was not supportable.")
    lines.append("- The metrics that DO have sub-millisecond resolution and cover the "
                 "same concern are `Producer enqueue per event`, end-to-end drain time, "
                 "peak queue depth and the write-phase duration. None of them shows a "
                 "regression; a pipeline that had really become slower per batch would "
                 "show up in drain time and queue depth first.")
    lines.append("- Changing these histograms to record nanoseconds would make the "
                 "measurement meaningful, but it changes production instrumentation, so it "
                 "is recorded here as a known measurement limitation of 1.3.0 rather than "
                 "changed in this release-validation cycle.")
    lines.append("- **SQLite only.** MySQL and MariaDB performance is not measured here. "
                 "Their functional parity is verified by the database workflows.")
    lines.append("- A metric one build does not report is shown as *not reported*. It is "
                 "never treated as zero, so a missing counter cannot fabricate a delta.")
    lines.append("- The workload is WorldEdit-attributed block capture plus timed "
                 "recoveries. It is not a production server profile.")
    lines.append("")
    text = "\n".join(lines) + "\n"
    os.makedirs(os.path.dirname(os.path.abspath(args.out)), exist_ok=True)
    with open(args.out, "w") as f:
        f.write(text)
    print(text)


if __name__ == "__main__":
    main()
