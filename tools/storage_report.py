#!/usr/bin/env python3
"""Break a Chronicle (or CoreProtect) database down by object, column and index.

Answers the question "where do the bytes actually go?" with measurements rather than
assumptions. Uses SQLite's dbstat virtual table when available; falls back to page
counts otherwise. Also reports which indexes the real query shapes actually use, so
an index can only be dropped on evidence.

Usage:
    python3 tools/storage_report.py <db> [--schema chronicle|coreprotect] [--json OUT]
"""

import argparse
import json
import os
import sqlite3
import sys
import time


def connect_ro(path):
    return sqlite3.connect(f"file:{path}?mode=ro", uri=True, timeout=20)


def object_sizes(c):
    try:
        rows = list(c.execute(
            "SELECT name, SUM(pgsize) AS bytes, COUNT(*) AS pages"
            " FROM dbstat GROUP BY name ORDER BY bytes DESC"))
        return [{"name": n, "bytes": b, "pages": p} for n, b, p in rows]
    except sqlite3.Error as e:
        return [{"error": str(e)}]


def column_bytes(c, table, cols):
    out = {}
    for col in cols:
        try:
            v = c.execute(
                f"SELECT SUM(COALESCE(LENGTH({col}),0)), COUNT(DISTINCT {col}),"
                f" SUM(CASE WHEN {col} IS NOT NULL THEN 1 ELSE 0 END)"
                f" FROM {table}").fetchone()
            out[col] = {"total_bytes": v[0] or 0, "distinct": v[1], "non_null": v[2]}
        except sqlite3.Error as e:
            out[col] = {"error": str(e)}
    return out


def index_definitions(c, table):
    out = []
    for r in c.execute(f"PRAGMA index_list({table})"):
        name = r[1]
        try:
            cols = [x[2] for x in c.execute(f"PRAGMA index_info({name})")]
            sql = c.execute("SELECT sql FROM sqlite_master WHERE name=?",
                            (name,)).fetchone()
            out.append({"name": name, "columns": cols,
                        "unique": bool(r[3]), "partial": bool(r[4]) if len(r) > 4 else False,
                        "sql": sql[0] if sql else None})
        except sqlite3.Error:
            pass
    return out


def query_plans(c, schema, table):
    """EXPLAIN QUERY PLAN for the shapes the plugin actually issues."""
    now_ms = int(time.time() * 1000)
    if schema == "coreprotect":
        shapes = {
            "point": (f"SELECT * FROM {table} WHERE x=? AND y=? AND z=?"
                      " ORDER BY time DESC LIMIT 20", (1000, -59, 1000)),
            "range": (f"SELECT COUNT(*) FROM {table} WHERE x BETWEEN ? AND ?"
                      " AND z BETWEEN ? AND ?", (1000, 1400, 1000, 1040)),
            "time_filtered": (f"SELECT COUNT(*) FROM {table} WHERE time > ?"
                              " AND x BETWEEN ? AND ?", (now_ms // 1000 - 600, 1000, 1400)),
        }
    else:
        shapes = {
            "point": (f"SELECT * FROM {table} WHERE x=? AND y=? AND z=?"
                      " ORDER BY seq DESC LIMIT 20", (1000, -59, 1000)),
            "point_world": (f"SELECT * FROM {table} WHERE world=? AND x=? AND y=? AND z=?"
                            " ORDER BY seq DESC LIMIT 20", (1, 1000, -59, 1000)),
            "range": (f"SELECT COUNT(*) FROM {table} WHERE x BETWEEN ? AND ?"
                      " AND z BETWEEN ? AND ?", (1000, 1400, 1000, 1040)),
            "time_filtered": (f"SELECT COUNT(*) FROM {table} WHERE time > ?"
                              " AND x BETWEEN ? AND ?", (now_ms - 600_000, 1000, 1400)),
            "actor_time": (f"SELECT * FROM {table} WHERE actor=? AND time > ?"
                           " ORDER BY seq DESC LIMIT 50", (1, now_ms - 600_000)),
            "category_time": (f"SELECT COUNT(*) FROM {table} WHERE category=? AND time > ?",
                              (0, now_ms - 600_000)),
            "time_only": (f"SELECT COUNT(*) FROM {table} WHERE time > ?", (now_ms - 600_000,)),
            "by_op": (f"SELECT * FROM {table} WHERE op=?", (1,)),
            "seq_order": (f"SELECT * FROM {table} ORDER BY seq DESC LIMIT 50", ()),
            "reverted_scan": (f"SELECT COUNT(*) FROM {table} WHERE reverted=1", ()),
        }
    out = {}
    for name, (sql, args) in shapes.items():
        try:
            plan = [r[3] for r in c.execute("EXPLAIN QUERY PLAN " + sql, args)]
            out[name] = {"sql": sql, "plan": plan}
        except sqlite3.Error as e:
            out[name] = {"error": str(e)}
    return out


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("db")
    ap.add_argument("--schema", default="chronicle", choices=["chronicle", "coreprotect"])
    ap.add_argument("--prefix", default=None)
    ap.add_argument("--json", default=None)
    args = ap.parse_args()

    if not os.path.exists(args.db):
        sys.exit(f"no such database: {args.db}")
    prefix = args.prefix or ("chr_" if args.schema == "chronicle" else "co_")
    table = prefix + ("event" if args.schema == "chronicle" else "block")

    c = connect_ro(args.db)
    report = {
        "db": os.path.abspath(args.db),
        "schema": args.schema,
        "file_bytes": os.path.getsize(args.db),
        "wal_bytes": (os.path.getsize(args.db + "-wal")
                      if os.path.exists(args.db + "-wal") else 0),
        "page_size": c.execute("PRAGMA page_size").fetchone()[0],
        "journal_mode": c.execute("PRAGMA journal_mode").fetchone()[0],
        "rows": c.execute(f"SELECT COUNT(*) FROM {table}").fetchone()[0],
    }
    report["objects"] = object_sizes(c)
    if args.schema == "chronicle":
        report["event_columns"] = column_bytes(c, table, [
            "server", "cause", "message", "payload", "seq", "time", "x", "y", "z"])
        report["op_distribution"] = {
            "rows_with_op": c.execute(
                f"SELECT COUNT(*) FROM {table} WHERE op >= 0").fetchone()[0],
            "rows_reverted": c.execute(
                f"SELECT COUNT(*) FROM {table} WHERE reverted <> 0").fetchone()[0],
        }
        report["payload_stats"] = {}
        for label, where in (("all", "payload IS NOT NULL"),):
            r = c.execute(f"SELECT COUNT(*), AVG(LENGTH(payload)), MAX(LENGTH(payload)),"
                          f" SUM(LENGTH(payload)) FROM {table} WHERE {where}").fetchone()
            report["payload_stats"][label] = {
                "count": r[0], "avg_bytes": round(r[1] or 0, 2),
                "max_bytes": r[2], "total_bytes": r[3] or 0}
    report["indexes"] = index_definitions(c, table)
    report["query_plans"] = query_plans(c, args.schema, table)
    c.close()

    total = sum(o.get("bytes", 0) for o in report["objects"])
    idx = sum(o.get("bytes", 0) for o in report["objects"]
              if o.get("name", "").startswith("ix_")
              or o.get("name", "").startswith("sqlite_autoindex"))
    tbl = sum(o.get("bytes", 0) for o in report["objects"]
              if o.get("name") == table)
    report["summary"] = {
        "dbstat_total_bytes": total,
        "event_table_bytes": tbl,
        "index_bytes": idx,
        "index_pct": round(100.0 * idx / total, 1) if total else None,
        "bytes_per_row": round(total / report["rows"], 1) if report["rows"] else None,
    }

    print(f"# Storage report: {report['db']}")
    print(f"rows={report['rows']:,}  file={report['file_bytes']:,}  "
          f"wal={report['wal_bytes']:,}  page_size={report['page_size']}")
    s = report["summary"]
    print(f"table={s['event_table_bytes']:,}  indexes={s['index_bytes']:,} "
          f"({s['index_pct']}%)  bytes/row={s['bytes_per_row']}")
    print(f"\n{'object':34} {'bytes':>13} {'%':>6}")
    for o in report["objects"][:20]:
        if "name" not in o:
            print("  dbstat unavailable:", o.get("error"))
            break
        pct = 100.0 * o["bytes"] / total if total else 0
        print(f"{o['name']:34} {o['bytes']:13,} {pct:5.1f}%")
    if "event_columns" in report:
        print(f"\n{'column':16} {'bytes':>13} {'distinct':>9}")
        for k, v in report["event_columns"].items():
            if "total_bytes" in v:
                print(f"{k:16} {v['total_bytes']:13,} {v['distinct']:9,}")
        print("\nop distribution:", report["op_distribution"])
        print("payload:", report["payload_stats"])
    print("\n== query plans")
    for k, v in report["query_plans"].items():
        print(f"  {k}:")
        for line in v.get("plan", [v.get("error")]):
            print(f"      {line}")

    if args.json:
        os.makedirs(os.path.dirname(os.path.abspath(args.json)), exist_ok=True)
        with open(args.json, "w") as f:
            json.dump(report, f, indent=2, sort_keys=True)
        print(f"\nwritten: {args.json}")


if __name__ == "__main__":
    main()
