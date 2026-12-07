#!/usr/bin/env python3
"""Provenance header for every validation report.

A report is only evidence if it says exactly what it measured. Without this block a
passing result could belong to any commit: the earlier evidence files in this repository
were repeatedly found pinned to an older SHA than the push that triggered the run, and
there was no way to tell from the report itself whether that had happened.

This writes a single fenced block of key=value lines that every consumer can read
mechanically:

    commit=<full sha>            the commit the run actually checked out
    run_id=<workflow run id>     the GitHub Actions run that produced this file
    workflow=<workflow name>     which workflow produced it
    engine=<engine>              database engine under test
    engine_version=<version>     exact engine version, when the workflow knows it
    category=<deterministic|real-client|both|not-applicable>
    retries=separately reported  the retry policy of the workflow
    first_attempts=<see body>    where the first-attempt/retry split is recorded
    rc_commit=<sha|unknown>      the intended release candidate
    tested_rc_commit=<yes|no|unknown>
    generated_at=<iso8601 utc>

`tested_rc_commit` is deliberately tri-state. "unknown" means no release candidate has
been declared, which is the normal state during validation -- it is never silently
reported as a match.
"""

import argparse
import datetime
import os
import sys


def main():
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--commit", default=os.environ.get("GITHUB_SHA", ""))
    ap.add_argument("--run-id", default=os.environ.get("GITHUB_RUN_ID", ""))
    ap.add_argument("--workflow", default=os.environ.get("GITHUB_WORKFLOW", ""))
    ap.add_argument("--engine", default="not-applicable")
    ap.add_argument("--engine-version", default="")
    ap.add_argument("--category", default="both")
    ap.add_argument("--first-attempts",
                    default="see the attempt list and per-test retry markers in this file")
    ap.add_argument("--rc-commit", default=os.environ.get("CHRONICLE_RC_COMMIT", ""))
    args = ap.parse_args()

    if not args.commit:
        print("provenance: refusing to write a report with no commit SHA", file=sys.stderr)
        return 2
    # An empty engine is what an unset or misspelled matrix field produces, and a report
    # that says "engine=" is exactly as useless as one with no commit. It is an error here
    # rather than a blank line, because the failure is silent at the point it happens.
    if not args.engine or not args.engine.strip():
        print("provenance: refusing to write a report with an empty engine", file=sys.stderr)
        return 3

    rc = args.rc_commit.strip()
    if not rc:
        tested = "unknown"
        rc_display = "unknown (no release candidate declared)"
    else:
        tested = "yes" if rc == args.commit else "no"
        rc_display = rc

    stamp = datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ")
    lines = [
        "## Provenance",
        "",
        "```",
        f"commit={args.commit}",
        f"run_id={args.run_id or 'unknown'}",
        f"workflow={args.workflow or 'unknown'}",
        f"engine={args.engine}",
        f"engine_version={args.engine_version or 'not recorded by this workflow'}",
        f"category={args.category}",
        "retries=separately reported (first attempts and retries are never merged)",
        f"first_attempts={args.first_attempts}",
        f"rc_commit={rc_display}",
        f"tested_rc_commit={tested}",
        f"generated_at={stamp}",
        "```",
        "",
    ]
    out = "\n".join(lines)
    sys.stdout.write(out)
    return 0


if __name__ == "__main__":
    sys.exit(main())
