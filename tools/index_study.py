#!/usr/bin/env python3
"""Measure the cost and benefit of every chr_event index on a COPY of a real database.

Never touches the source file. For each candidate index set it reports database size,
per-index bytes, and the plan plus latency of every query shape EventStore actually
builds, so an index is only dropped when its absence is shown not to regress a real
query.

Usage: python3 tools/index_study.py <source.db> [--json OUT]
"""
import argparse
import json
import os
import shutil
import sqlite3
import statistics
import tempfile
import time

# Query shapes taken from EventStore.buildWhere / newestAt / at and the recovery engine.
# Each must return rows, otherwise the timing is vacuous.
def shapes(c):
    r = c.execute("SELECT MIN(x), MAX(x), MIN(z), MAX(z), MIN(y), MAX(y), "
                  "MIN(time), MAX(time) FROM chr_event").fetchone()
    x0, x1, z0, z1, y0, y1, t0, t1 = r
    xm = (x0 + x1) // 2
    zm = (z0 + z1) // 2
    world = c.execute("SELECT id FROM chr_world LIMIT 1").fetchone()[0]
    actor = c.execute("SELECT actor FROM chr_event WHERE actor >= 0 LIMIT 1").fetchone()[0]
    cat = c.execute("SELECT category FROM chr_event LIMIT 1").fetchone()[0]
    oprow = c.execute("SELECT id FROM chr_operation LIMIT 1").fetchone()
    op = oprow[0] if oprow else 1
    mid = (t0 + t1) // 2
    return {
        "point_newest": ("SELECT * FROM chr_event e WHERE e.x=? AND e.z=? AND e.y=? "
                         "ORDER BY e.seq DESC LIMIT 20", (xm, zm, y0 + 1)),
        "box": ("SELECT e.* FROM chr_event e JOIN chr_world w ON w.id=e.world "
                "WHERE w.name=? AND e.x>=? AND e.x<=? AND e.y>=? AND e.y<=? "
                "AND e.z>=? AND e.z<=? ORDER BY e.seq DESC LIMIT 200",
                ("world", xm, xm + 40, y0, y1, z0, z0 + 40)),
        "radius": ("SELECT e.* FROM chr_event e WHERE e.x>=? AND e.x<=? AND e.z>=? "
                   "AND e.z<=? AND e.y>=? AND e.y<=? ORDER BY e.seq DESC LIMIT 200",
                   (xm - 20, xm + 20, zm - 20, zm + 20, y0, y1)),
        "x_range": ("SELECT COUNT(*) FROM chr_event e WHERE e.x BETWEEN ? AND ? "
                    "AND e.z BETWEEN ? AND ?", (x0, x1, z0, z1)),
        "time_filtered_x": ("SELECT COUNT(*) FROM chr_event e WHERE e.time > ? "
                            "AND e.x BETWEEN ? AND ?", (mid, x0, x1)),
        "actor_time": ("SELECT e.* FROM chr_event e WHERE e.actor=? AND e.time>=? "
                       "ORDER BY e.seq DESC LIMIT 200", (actor, mid)),
        "category_time": ("SELECT COUNT(*) FROM chr_event e WHERE e.category=? "
                          "AND e.time>=?", (cat, mid)),
        "time_only": ("SELECT e.* FROM chr_event e WHERE e.time>=? "
                      "ORDER BY e.seq DESC LIMIT 200", (mid,)),
        "world_only": ("SELECT e.* FROM chr_event e WHERE e.world=? "
                       "ORDER BY e.seq DESC LIMIT 200", (world,)),
        "world_time": ("SELECT e.* FROM chr_event e WHERE e.world=? AND e.time>=? "
                       "ORDER BY e.seq DESC LIMIT 200", (world, mid)),
        "world_xrange": ("SELECT e.* FROM chr_event e WHERE e.world=? AND e.x>=? "
                         "AND e.x<=? ORDER BY e.seq DESC LIMIT 200",
                         (world, xm, xm + 200)),
        "seq_order": ("SELECT e.* FROM chr_event e ORDER BY e.seq DESC LIMIT 200", ()),
        "by_op": ("SELECT e.* FROM chr_event e WHERE e.op = ? "
                  "ORDER BY e.seq DESC LIMIT 200", (op,)),
        "by_op_guarded": ("SELECT e.* FROM chr_event e WHERE e.op >= 0 AND e.op = ? "
                          "ORDER BY e.seq DESC LIMIT 200", (op,)),
        # Worst case for a seq-trailing index: a narrow window at the OLD end. The
        # index must walk past every newer row instead of seeking the time range.
        "actor_old_window": ("SELECT e.* FROM chr_event e WHERE e.actor=? AND e.time>=? "
                             "AND e.time<=? ORDER BY e.seq DESC LIMIT 200",
                             (actor, t0, t0 + max(1, (t1 - t0) // 50))),
        "world_old_window": ("SELECT e.* FROM chr_event e WHERE e.world=? AND e.time>=? "
                             "AND e.time<=? ORDER BY e.seq DESC LIMIT 200",
                             (world, t0, t0 + max(1, (t1 - t0) // 50))),
        "actor_no_time": ("SELECT e.* FROM chr_event e WHERE e.actor=? "
                          "ORDER BY e.seq DESC LIMIT 200", (actor,)),
        "actor_count_window": ("SELECT COUNT(*) FROM chr_event e WHERE e.actor=? "
                               "AND e.time>=? AND e.time<=?",
                               (actor, t0, t0 + max(1, (t1 - t0) // 50))),
    }


def measure(path, reps=9):
    c = sqlite3.connect(f"file:{path}?mode=ro", uri=True)
    out = {}
    for name, (sql, args) in shapes(c).items():
        plan = [p[3] for p in c.execute("EXPLAIN QUERY PLAN " + sql, args)]
        ts = []
        n = 0
        for _ in range(reps):
            t = time.perf_counter()
            rows = c.execute(sql, args).fetchall()
            ts.append((time.perf_counter() - t) * 1000)
            n = len(rows)
            if rows and isinstance(rows[0][0], int) and len(rows[0]) == 1:
                n = rows[0][0]
        out[name] = {"median_ms": round(statistics.median(ts), 3),
                     "min_ms": round(min(ts), 3), "rows": n, "plan": plan}
    c.close()
    return out


def sizes(path):
    c = sqlite3.connect(f"file:{path}?mode=ro", uri=True)
    per = {}
    try:
        for name, b in c.execute("SELECT name, SUM(pgsize) FROM dbstat GROUP BY name"):
            per[name] = b
    except sqlite3.Error:
        pass
    n = c.execute("SELECT COUNT(*) FROM chr_event").fetchone()[0]
    c.close()
    return {"file_bytes": os.path.getsize(path), "rows": n, "objects": per}


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("source")
    ap.add_argument("--json")
    ap.add_argument("--reps", type=int, default=9)
    ap.add_argument("--all-variants", action="store_true",
                    help="also measure the rejected drop/narrow variants")
    a = ap.parse_args()

    tmp = tempfile.mkdtemp(prefix="idxstudy-")
    base = os.path.join(tmp, "study.db")
    shutil.copyfile(a.source, base)
    for ext in ("-wal", "-shm"):
        if os.path.exists(a.source + ext):
            shutil.copyfile(a.source + ext, base + ext)

    report = {"source": a.source, "variants": {}}

    conn = sqlite3.connect(base)
    conn.execute("PRAGMA wal_checkpoint(TRUNCATE)")
    conn.close()
    report["variants"]["as_is"] = {**sizes(base), "queries": measure(base, a.reps)}
    print("== as_is")
    s = report["variants"]["as_is"]
    print(f"   file={s['file_bytes']:,}  rows={s['rows']:,}")
    for k, v in sorted(s["objects"].items(), key=lambda kv: -kv[1])[:11]:
        print(f"   {k:34} {v:>12,}")

    # Variant 1: partial index on op. The unguarded query cannot use it (SQLite cannot
    # prove ? >= 0), so the guarded form is measured too.
    v1 = os.path.join(tmp, "partial_op.db")
    shutil.copyfile(base, v1)
    c = sqlite3.connect(v1)
    c.execute("DROP INDEX ix_event_op")
    c.execute("CREATE INDEX ix_event_op ON chr_event (op) WHERE op >= 0")
    c.execute("PRAGMA wal_checkpoint(TRUNCATE)")
    c.commit()
    c.close()
    c = sqlite3.connect(v1)
    c.execute("VACUUM")
    c.close()
    report["variants"]["partial_op"] = {**sizes(v1), "queries": measure(v1, a.reps)}

    # Variant 2: partial op + drop the wide world-leading index.
    v2 = os.path.join(tmp, "partial_op_no_loc.db")
    shutil.copyfile(v1, v2)
    c = sqlite3.connect(v2)
    c.execute("DROP INDEX ix_event_loc")
    c.commit()
    c.execute("VACUUM")
    c.close()
    if a.all_variants:
        report["variants"]["partial_op_no_loc"] = {**sizes(v2), "queries": measure(v2, a.reps)}

    # Variant 3: partial op + narrower world index (world, time) instead of 5 columns.
    v3 = os.path.join(tmp, "partial_op_narrow_loc.db")
    shutil.copyfile(v1, v3)
    c = sqlite3.connect(v3)
    c.execute("DROP INDEX ix_event_loc")
    c.execute("CREATE INDEX ix_event_world_time ON chr_event (world, time)")
    c.commit()
    c.execute("VACUUM")
    c.close()
    if a.all_variants:
        report["variants"]["partial_op_narrow_loc"] = {**sizes(v3), "queries": measure(v3, a.reps)}

    # Variant 4: also drop ix_event_seq to see what ORDER BY seq costs without it.
    v4 = os.path.join(tmp, "no_seq.db")
    shutil.copyfile(v1, v4)
    c = sqlite3.connect(v4)
    c.execute("DROP INDEX ix_event_seq")
    c.commit()
    c.execute("VACUUM")
    c.close()
    if a.all_variants:
        report["variants"]["partial_op_no_seq"] = {**sizes(v4), "queries": measure(v4, a.reps)}

    # Control: VACUUM alone. Without this, compaction savings would be misattributed
    # to the index change.
    v0 = os.path.join(tmp, "vacuum_only.db")
    shutil.copyfile(base, v0)
    c = sqlite3.connect(v0)
    c.execute("VACUUM")
    c.close()
    report["variants"]["vacuum_only"] = {**sizes(v0), "queries": measure(v0, a.reps)}

    # Hypothesis: every lookup ends in ORDER BY seq DESC LIMIT n, so an index that
    # trails with seq can serve the filter AND the ordering, while a narrower key costs
    # less disk than the 5-column world index.
    v5 = os.path.join(tmp, "seq_trailing.db")
    shutil.copyfile(v1, v5)
    c = sqlite3.connect(v5)
    c.execute("DROP INDEX ix_event_loc")
    c.execute("DROP INDEX ix_event_actor")
    c.execute("CREATE INDEX ix_event_world_seq ON chr_event (world, seq)")
    c.execute("CREATE INDEX ix_event_actor_seq ON chr_event (actor, seq)")
    c.commit()
    c.execute("VACUUM")
    c.close()
    report["variants"]["seq_trailing"] = {**sizes(v5), "queries": measure(v5, a.reps)}

    # Same, but keep the wide world index too, to isolate the actor change.
    v6 = os.path.join(tmp, "actor_seq_only.db")
    shutil.copyfile(v1, v6)
    c = sqlite3.connect(v6)
    c.execute("DROP INDEX ix_event_actor")
    c.execute("CREATE INDEX ix_event_actor_seq ON chr_event (actor, seq)")
    c.commit()
    c.execute("VACUUM")
    c.close()
    report["variants"]["actor_seq_only"] = {**sizes(v6), "queries": measure(v6, a.reps)}

    # Additive: keep every existing index and ADD seq-trailing ones, so the planner can
    # choose a seek for an old narrow window and an ordered scan for a newest-first page.
    v7 = os.path.join(tmp, "additive.db")
    shutil.copyfile(v1, v7)
    c = sqlite3.connect(v7)
    c.execute("CREATE INDEX ix_event_world_seq ON chr_event (world, seq)")
    c.execute("CREATE INDEX ix_event_actor_seq ON chr_event (actor, seq)")
    c.commit()
    c.execute("VACUUM")
    c.close()
    report["variants"]["additive"] = {**sizes(v7), "queries": measure(v7, a.reps)}

    # Replace only the wide 5-column world index with (world,seq) + (world,time).
    # Keeps a time seek for old world windows, adds ordering, drops 3 unused columns.
    v8 = os.path.join(tmp, "split_world.db")
    shutil.copyfile(v1, v8)
    c = sqlite3.connect(v8)
    c.execute("DROP INDEX ix_event_loc")
    c.execute("CREATE INDEX ix_event_world_seq ON chr_event (world, seq)")
    c.execute("CREATE INDEX ix_event_world_time ON chr_event (world, time)")
    c.execute("CREATE INDEX ix_event_actor_seq ON chr_event (actor, seq)")
    c.commit()
    c.execute("VACUUM")
    c.close()
    report["variants"]["split_world"] = {**sizes(v8), "queries": measure(v8, a.reps)}

    # Partial op + ADD (actor,seq) while KEEPING (actor,time). The additive variant
    # showed the world seq index caused a world_old_window regression, so this isolates
    # the actor half, which showed none.
    v9 = os.path.join(tmp, "actor_seq_added.db")
    shutil.copyfile(v1, v9)
    c = sqlite3.connect(v9)
    c.execute("CREATE INDEX ix_event_actor_seq ON chr_event (actor, seq)")
    c.commit()
    c.execute("VACUUM")
    c.close()
    report["variants"]["actor_seq_added"] = {**sizes(v9), "queries": measure(v9, a.reps)}

    print()
    for name, v in report["variants"].items():
        idx = sum(b for k, b in v["objects"].items() if k.startswith("ix_event"))
        print(f"{name:26} file={v['file_bytes']:>12,}  event_indexes={idx:>12,}")

    print("\nquery medians (ms) and returned rows:")
    names = list(report["variants"]["as_is"]["queries"])
    hdr = f"{'shape':20}" + "".join(f"{n[:18]:>20}" for n in report["variants"])
    print(hdr)
    for q in names:
        line = f"{q:20}"
        for vn, v in report["variants"].items():
            d = v["queries"][q]
            line += f"{d['median_ms']:>13.3f}({d['rows']:>5})"
        print(line)

    print("\nplans that changed:")
    for q in names:
        base_plan = report["variants"]["as_is"]["queries"][q]["plan"]
        for vn, v in report["variants"].items():
            if vn == "as_is":
                continue
            p = v["queries"][q]["plan"]
            if p != base_plan:
                print(f"  {q} [{vn}]: {p}")

    if a.json:
        with open(a.json, "w") as f:
            json.dump(report, f, indent=2, sort_keys=True)
        print("\nwritten:", a.json)
    shutil.rmtree(tmp, ignore_errors=True)


if __name__ == "__main__":
    main()
