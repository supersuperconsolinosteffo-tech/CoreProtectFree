#!/usr/bin/env python3
"""Repeatable Chronicle vs CoreProtect benchmark against a real Paper server.

Runs one configuration per invocation. The caller starts the server with the
matching plugin set (see benchmarks/METHODOLOGY.md); this script drives an
identical, bot-attributed load and samples real counters. No number here is
estimated or synthesised: every value is read from the server, the JVM's
/proc entries, or the plugin's own database.

Usage:
    python3 tools/benchmark.py <config> [--regions N] [--out DIR]

<config> is a label: baseline | coreprotect | chronicle
"""

import argparse
import json
import os
import re
import sqlite3
import statistics
import subprocess
import sys
import time
import urllib.request

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SERVER = os.path.join(ROOT, ".testserver")
BOT_URL = "http://127.0.0.1:25580"
RCON = [sys.executable, os.path.join(ROOT, "tools", "rcon.py")]

FLOOR_Y = -60
# Region geometry. The default 40 x 3 x 40 = 4,800 changes per region is the
# historical workload, kept so old results stay comparable.
#
# IMPORTANT: the write phase is paced by the harness (a teleport, two selection
# commands and their reply waits per region), NOT by the plugins. At 4,800 changes
# per region that fixed cost dominates and the harness cannot resolve a per-event
# logging overhead. --dy raises the volume per command without adding any harness
# round-trips, so plugin work dominates and CPU differences become measurable.
REGION_DX, REGION_DY, REGION_DZ = 40, 3, 40
BLOCKS_PER_REGION = REGION_DX * REGION_DY * REGION_DZ
BASE_X, BASE_Z = 1000, 1000


def wait_settled(player="TestBot", timeout=40):
    """Client and server must agree the player is on the ground before driving load.

    A teleport followed by a fixed sleep let mineflayer emit movement the server rejects
    (invalid_player_movement), which disconnected the client mid-measurement.
    """
    deadline = time.time() + timeout
    while time.time() < deadline:
        ground = rcon(f"data get entity {player} OnGround")
        st = bot("settled", timeout=30)
        if "1b" in ground and st.get("onGround") is True:
            return True
        time.sleep(0.4)
    return False


def rcon(cmd, timeout=60):
    try:
        p = subprocess.run(RCON + [cmd], capture_output=True, text=True, timeout=timeout)
        return p.stdout.strip()
    except subprocess.TimeoutExpired:
        return ""


def bot(op, timeout=120, **kw):
    payload = json.dumps(dict(op=op, **kw)).encode()
    req = urllib.request.Request(BOT_URL, data=payload,
                                 headers={"Content-Type": "application/json"})
    with urllib.request.urlopen(req, timeout=timeout) as r:
        return json.loads(r.read().decode())


def server_pid():
    out = subprocess.run(["pgrep", "-f", "paper.jar"], capture_output=True, text=True)
    for line in out.stdout.split():
        return int(line)
    return None


def proc_sample(pid):
    """Resident memory and cumulative CPU seconds, straight from the kernel."""
    rss_kb = 0
    try:
        with open(f"/proc/{pid}/status") as f:
            for line in f:
                if line.startswith("VmRSS:"):
                    rss_kb = int(line.split()[1])
                    break
    except OSError:
        pass
    cpu = 0.0
    try:
        with open(f"/proc/{pid}/stat") as f:
            parts = f.read().rsplit(")", 1)[1].split()
            # fields 14/15 (utime, stime) are indices 11/12 after the comm field
            ticks = int(parts[11]) + int(parts[12])
            cpu = ticks / os.sysconf("SC_CLK_TCK")
    except (OSError, IndexError, ValueError):
        pass
    return rss_kb / 1024.0, cpu


MSPT_RE = re.compile(r"([\d.]+)/([\d.]+)/([\d.]+)")


def mspt():
    """Paper /mspt -> the 5-second window's min/avg/max, with colour codes stripped."""
    raw = rcon("mspt")
    clean = re.sub(r"\u00a7.", "", raw)
    groups = MSPT_RE.findall(clean)
    if not groups:
        return None
    return {"min": float(groups[0][0]), "avg": float(groups[0][1]),
            "max": float(groups[0][2])}


def tps():
    clean = re.sub(r"\u00a7.", "", rcon("tps"))
    nums = re.findall(r"([\d.]+)", clean.split(":")[-1])
    return [float(n) for n in nums[:3]] if nums else []


def db_path(config):
    if config == "coreprotect":
        return os.path.join(SERVER, "plugins", "CoreProtect", "database.db")
    if config == "chronicle":
        return os.path.join(SERVER, "plugins", "Chronicle", "chronicle.db")
    return None


def count_rows(config):
    path = db_path(config)
    if not path or not os.path.exists(path):
        return None
    try:
        c = sqlite3.connect(f"file:{path}?mode=ro", uri=True)
        try:
            if config == "coreprotect":
                return c.execute("SELECT COUNT(*) FROM co_block").fetchone()[0]
            return c.execute("SELECT COUNT(*) FROM chr_event").fetchone()[0]
        finally:
            c.close()
    except sqlite3.Error:
        return None


def perf(config, reset=False):
    """Read the plugin's exact pipeline counters. Chronicle only; CoreProtect has no
    equivalent surface, so its latency/allocation figures stay unavailable rather than
    being estimated from whole-process CPU."""
    if config != "chronicle":
        return None
    try:
        raw = rcon("chronicle perf reset" if reset else "chronicle perf")
    except Exception:
        return None
    if not raw:
        return None
    for line in raw.splitlines():
        line = line.strip()
        if line.startswith("{") and line.endswith("}"):
            try:
                return json.loads(line)
            except json.JSONDecodeError:
                continue
    return None


def flush(config):
    if config == "chronicle":
        rcon("chronicle status")
    # Both plugins batch; give the writers time to drain before measuring size.
    time.sleep(4.0)


def run(config, regions, out_dir, base_x=None, tag=None):
    global BASE_X
    if base_x is not None:
        BASE_X = base_x
    pid = server_pid()
    if pid is None:
        raise SystemExit("no paper.jar process found; start the server first")
    bot("ping")
    rcon("op TestBot")
    rcon("gamerule doMobSpawning false")
    rcon("difficulty peaceful")

    result = {
        "config": config,
        "regions": regions,
        "blocks_per_region": BLOCKS_PER_REGION,
        "target_block_changes": regions * BLOCKS_PER_REGION,
        "region_geometry": [REGION_DX, REGION_DY, REGION_DZ],
        "started_at": time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime()),
        "pid": pid,
    }

    # ---- environment -----------------------------------------------------
    result["java"] = subprocess.run(
        # `java` from PATH. This used to point at a local sandbox toolchain
        # (.tools/jdk21-full/bin/java) that does not exist on a hosted runner, so the
        # whole benchmark aborted with FileNotFoundError before measuring anything.
        # JAVA_HOME is honoured when set, which is what setup-java provides.
        [os.path.join(os.environ["JAVA_HOME"], "bin", "java")
         if os.environ.get("JAVA_HOME") else "java", "-version"],
        capture_output=True, text=True).stderr.strip().splitlines()[:1]
    result["paper"] = re.sub(r"\u00a7.", "", rcon("version"))
    with open("/proc/cpuinfo") as f:
        result["cpu_model"] = next((l.split(":", 1)[1].strip() for l in f
                                    if l.startswith("model name")), "unknown")
    result["cpu_count"] = os.cpu_count()
    with open("/proc/meminfo") as f:
        result["mem_total_mb"] = int(next(l for l in f
                                          if l.startswith("MemTotal")).split()[1]) // 1024
    plugins = sorted(p for p in os.listdir(os.path.join(SERVER, "plugins"))
                     if p.endswith(".jar"))
    result["plugins"] = plugins

    # ---- warm-up ---------------------------------------------------------
    rcon(f"forceload add {BASE_X - 16} {BASE_Z - 16} "
         f"{BASE_X + regions * (REGION_DX + 10) + 16} {BASE_Z + REGION_DZ + 16}")
    for i in range(regions):
        x0 = BASE_X + i * (REGION_DX + 10)
        rcon(f"fill {x0} {FLOOR_Y} {BASE_Z} {x0 + REGION_DX - 1} {FLOOR_Y} "
             f"{BASE_Z + REGION_DZ - 1} minecraft:stone")
        # Clear the edit volume so every //set below is a genuine change even when
        # a previous configuration already filled it. Without this, re-running a
        # config would log zero changes and the comparison would be meaningless.
        rcon(f"fill {x0} {FLOOR_Y + 1} {BASE_Z} {x0 + REGION_DX - 1} "
             f"{FLOOR_Y + REGION_DY} {BASE_Z + REGION_DZ - 1} minecraft:air")
    rcon(f"setblock {BASE_X} {FLOOR_Y} {BASE_Z} minecraft:stone")
    bot("tp", x=BASE_X + 0.5, y=FLOOR_Y + 1, z=BASE_Z + 0.5)
    wait_settled()
    time.sleep(2.0)
    # Baseline the row count after warm-up so the clearing above is not counted.
    flush(config)

    rows_before = count_rows(config)
    # Bytes before the write phase. The storage metric must be marginal: dividing a
    # cumulative file size by total rows reports the whole database's average, which is
    # meaningless when repetitions append to one file (it produced 343 MB/1M events).
    _p0 = db_path(config)
    bytes_before = 0
    if _p0 and os.path.exists(_p0):
        bytes_before = os.path.getsize(_p0)
        _w0 = _p0 + "-wal"
        bytes_before += os.path.getsize(_w0) if os.path.exists(_w0) else 0
    perf(config, reset=True)
    # `perf reset` re-zeroes the allocation baselines, but `written` is a lifetime
    # counter that keeps growing across repetitions. Dividing a since-reset numerator
    # by it understates bytes/event by the number of repetitions already run (exactly
    # 2x on rep 2, 3x on rep 3). Snapshot the counter here and divide by the delta.
    p0 = perf(config) or {}
    written_before = p0.get("written") or 0
    rss0, cpu0 = proc_sample(pid)
    idle_mspt = mspt()
    result["idle_mspt"] = idle_mspt
    result["rss_before_mb"] = round(rss0, 1)

    # ---- write load ------------------------------------------------------
    # Alternating materials guarantee every block in every region is a real
    # change, so each configuration logs the same volume of work.
    materials = ["minecraft:bricks", "minecraft:smooth_quartz"]
    samples = []
    per_region = []
    confirmed = []
    t_start = time.perf_counter()
    for i in range(regions):
        x0 = BASE_X + i * (REGION_DX + 10)
        x1, z1 = x0 + REGION_DX - 1, BASE_Z + REGION_DZ - 1
        rcon(f"setblock {int(x0)} {FLOOR_Y} {BASE_Z} minecraft:stone")
        bot("tp", x=x0 + 0.5, y=FLOOR_Y + 1, z=BASE_Z + 0.5)
        wait_settled()
        time.sleep(0.25)
        for sel in (f"//pos1 {x0},{FLOOR_Y + 1},{BASE_Z}",
                    f"//pos2 {x1},{FLOOR_Y + REGION_DY},{z1}"):
            r = bot("cmd", text=sel, wait=400)
            if not r.get("ok"):
                raise SystemExit(f"selection failed: {sel} -> {r}")
        t0 = time.perf_counter()
        # The bot returns the server's replies for the command; WorldEdit reports
        # "Operation completed (N blocks affected)" when the edit is fully applied.
        r = bot("cmd", text=f"//set {materials[i % 2]}", wait=200, timeout=180)
        if not r.get("ok"):
            raise SystemExit(f"//set failed: {r}")
        msgs = list(r.get("messages", []))
        deadline = time.time() + 90
        while time.time() < deadline:
            if any("Operation completed" in m for m in msgs):
                break
            time.sleep(0.02)
            msgs = bot("messages", limit=8).get("messages", [])
        else:
            raise SystemExit(f"region {i}: WorldEdit never reported completion")
        elapsed = time.perf_counter() - t0
        affected = 0
        for m in msgs:
            match = re.search(r"Operation completed \((\d+) blocks? affected\)", m)
            if match:
                affected = int(match.group(1))
        if affected != BLOCKS_PER_REGION:
            raise SystemExit(f"region {i}: expected {BLOCKS_PER_REGION} changes, "
                             f"WorldEdit reported {affected}")
        per_region.append(round(elapsed * 1000, 1))
        confirmed.append(affected)
        m = mspt()
        if m:
            samples.append(m)
        rss, cpu = proc_sample(pid)
        samples.append({"rss_mb": round(rss, 1), "cpu_s": round(cpu - cpu0, 2)})
    write_seconds = time.perf_counter() - t_start
    result["write_phase_seconds"] = round(write_seconds, 3)
    result["per_region_ms"] = per_region
    result["blocks_confirmed_by_worldedit"] = sum(confirmed)
    result["write_mspt_avg"] = round(statistics.mean(
        [s["avg"] for s in samples if "avg" in s]), 3) if samples else None
    result["write_mspt_max"] = max(
        [s["max"] for s in samples if "max" in s], default=None)
    result["samples"] = samples

    # ---- drain and measure ----------------------------------------------
    flush(config)
    rss1, cpu1 = proc_sample(pid)
    result["rss_after_mb"] = round(rss1, 1)
    result["cpu_seconds_total"] = round(cpu1 - cpu0, 3)
    result["tps_after"] = tps()
    # Read counters after the drain so written/submitted reflect the whole phase.
    flush(config)
    p1 = perf(config)
    if p1:
        result["pipeline"] = p1
        # Window-local event count: allocation is measured since the reset, so its
        # denominator must cover exactly the same events.
        n_ev = max(0, (p1.get("written") or 0) - written_before)
        result["alloc_window_events"] = n_ev
        result["written_lifetime"] = p1.get("written") or 0
        alloc = p1.get("alloc") or {}
        if alloc.get("supported") and n_ev > 0:
            cap = alloc.get("capture_bytes", -1)
            wr = alloc.get("writer_bytes", -1)
            if cap >= 0:
                result["capture_bytes_per_event"] = round(cap / n_ev, 1)
            if wr >= 0:
                result["writer_bytes_per_event"] = round(wr / n_ev, 1)
            if cap >= 0 and wr >= 0:
                result["alloc_bytes_per_event"] = round((cap + wr) / n_ev, 1)
                result["alloc_mb_per_million_events"] = round(
                    (cap + wr) / 1_000_000.0, 2)
        else:
            result["alloc_bytes_per_event"] = None
            result["alloc_unavailable_reason"] = (
                "JVM thread-allocation counter unsupported"
                if not alloc.get("supported") else "no events written")
    rows_after = count_rows(config)
    result["rows_before"] = rows_before
    result["rows_after"] = rows_after
    if rows_before is not None and rows_after is not None:
        result["rows_logged"] = rows_after - rows_before
    path = db_path(config)
    if path and os.path.exists(path):
        result["db_bytes"] = os.path.getsize(path)
        wal = path + "-wal"
        result["wal_bytes"] = os.path.getsize(wal) if os.path.exists(wal) else 0
    if result.get("rows_logged"):
        result["logged_throughput_per_s"] = round(
            result["rows_logged"] / write_seconds, 1)
        n = result["rows_logged"]
        # Normalised CPU: the comparable metric once volume differs between runs.
        result["cpu_ms_per_1000_events"] = round(
            1000.0 * result["cpu_seconds_total"] * 1000.0 / n, 2)
        if result.get("db_bytes") is not None:
            # Marginal bytes written by THIS run / rows written by THIS run. WAL is
            # included because uncheckpointed pages are real bytes on disk.
            total_now = result["db_bytes"] + result.get("wal_bytes", 0)
            delta = total_now - bytes_before
            result["db_bytes_delta"] = delta
            result["db_bytes_per_row_marginal"] = round(delta / n, 2)
            result["db_bytes_per_million_events"] = int(delta * 1_000_000 / n)
            result["db_bytes_cumulative_per_row"] = round(
                result["db_bytes"] / max(1, rows_after or n), 2)

    # ---- storage-layer query latency ------------------------------------
    # Equivalent selective query on each schema. This isolates the storage
    # layer; it deliberately bypasses plugin command parsing and formatting.
    if path and os.path.exists(path):
        result["query_latency_ms"] = measure_queries(config, path, regions)
        # Chronicle runs SQLite in WAL mode, so reads immediately after a write
        # burst also consult an uncheckpointed WAL. Report the settled state too,
        # rather than only the number that flatters or penalises either plugin.
        result["journal_mode"] = journal_mode(path)
        if result["journal_mode"] == "wal":
            try:
                rw = sqlite3.connect(path)
                rw.execute("PRAGMA wal_checkpoint(TRUNCATE)")
                rw.close()
                result["query_latency_after_checkpoint_ms"] = measure_queries(
                    config, path, regions)
                result["db_bytes_after_checkpoint"] = os.path.getsize(path)
            except sqlite3.Error as e:
                result["checkpoint_error"] = str(e)

    result["finished_at"] = time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime())
    os.makedirs(out_dir, exist_ok=True)
    result["base_x"] = BASE_X
    name = f"{config}-{tag}" if tag else config
    out = os.path.join(out_dir, f"{name}.json")
    with open(out, "w") as f:
        json.dump(result, f, indent=2, sort_keys=True)
    print(json.dumps({k: v for k, v in result.items()
                      if k not in ("samples", "per_region_ms")}, indent=2, sort_keys=True))
    print(f"\nwritten: {out}")
    return result


def journal_mode(path):
    try:
        c = sqlite3.connect(f"file:{path}?mode=ro", uri=True)
        try:
            return c.execute("PRAGMA journal_mode").fetchone()[0]
        finally:
            c.close()
    except sqlite3.Error:
        return "unknown"


def measure_queries(config, path, regions):
    """Time equivalent indexed lookups directly against each plugin's schema."""
    c = sqlite3.connect(f"file:{path}?mode=ro", uri=True)
    x_hi = BASE_X + regions * (REGION_DX + 10)
    now = int(time.time())
    if config == "coreprotect":
        queries = {
            "range_scan": (
                "SELECT COUNT(*) FROM co_block WHERE x BETWEEN ? AND ?"
                " AND z BETWEEN ? AND ?", (BASE_X, x_hi, BASE_Z, BASE_Z + REGION_DZ)),
            "time_filtered": (
                "SELECT COUNT(*) FROM co_block WHERE time > ? AND x BETWEEN ? AND ?",
                (now - 600, BASE_X, x_hi)),
            "point_lookup": (
                "SELECT * FROM co_block WHERE x = ? AND y = ? AND z = ?"
                " ORDER BY time DESC LIMIT 20", (BASE_X, FLOOR_Y + 1, BASE_Z)),
        }
    else:
        queries = {
            "range_scan": (
                "SELECT COUNT(*) FROM chr_event WHERE x BETWEEN ? AND ?"
                " AND z BETWEEN ? AND ?", (BASE_X, x_hi, BASE_Z, BASE_Z + REGION_DZ)),
            "time_filtered": (
                "SELECT COUNT(*) FROM chr_event WHERE time > ? AND x BETWEEN ? AND ?",
                ((now - 600) * 1000, BASE_X, x_hi)),
            "point_lookup": (
                "SELECT * FROM chr_event WHERE x = ? AND y = ? AND z = ?"
                " ORDER BY seq DESC LIMIT 20", (BASE_X, FLOOR_Y + 1, BASE_Z)),
        }
    out = {}
    try:
        for name, (sql, args) in queries.items():
            timings = []
            for _ in range(7):
                t0 = time.perf_counter()
                c.execute(sql, args).fetchall()
                timings.append((time.perf_counter() - t0) * 1000)
            timings.sort()
            out[name] = {"median_ms": round(statistics.median(timings), 3),
                         "min_ms": round(timings[0], 3),
                         "max_ms": round(timings[-1], 3),
                         "runs": len(timings)}
    finally:
        c.close()
    return out


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("config", choices=["baseline", "coreprotect", "chronicle"])
    ap.add_argument("--regions", type=int, default=8)
    ap.add_argument("--dy", type=int, default=3,
                    help="region height; raises block volume per command so plugin "
                         "work dominates the fixed harness cost (default 3)")
    ap.add_argument("--out", default=os.path.join(ROOT, "benchmarks", "raw"))
    ap.add_argument("--base-x", type=int, default=None,
                    help="shift the load to fresh coordinates for a repeat run")
    ap.add_argument("--tag", default=None, help="suffix for the output file")
    args = ap.parse_args()
    global REGION_DY, BLOCKS_PER_REGION
    REGION_DY = max(1, args.dy)
    BLOCKS_PER_REGION = REGION_DX * REGION_DY * REGION_DZ
    run(args.config, args.regions, args.out, args.base_x, args.tag)


if __name__ == "__main__":
    main()
