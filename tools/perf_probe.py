#!/usr/bin/env python3
"""Rollback and restore latency against a real Paper server for the 1.3.0 comparison.

tools/benchmark.py already measures capture throughput, allocation, writer latency,
lookup latency, memory and tick cost. It does not time a recovery, so this probe adds
the two directions that matter operationally: rollback and restore.

The rule that makes the number meaningful: a timing is only recorded once the server
itself confirms the region reached the requested state. Timing the command reply would
measure how fast the plugin accepts work, not how fast it finishes it, and a rollback
that silently did nothing would produce a very fast, entirely fake result.

Each repetition uses fresh coordinates, so no repetition benefits from a previous one's
chunk cache or from records already marked reverted.

Usage:
    python3 tools/perf_probe.py --tag old --out benchmarks/raw [--reps 3]
"""

import argparse
import json
import os
import statistics
import subprocess
import sys
import time
import urllib.request

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RCON = [sys.executable, os.path.join(ROOT, "tools", "rcon.py")]
BOT_URL = "http://127.0.0.1:25580"
FLOOR_Y = -60
DX, DY, DZ = 16, 6, 16
VOLUME = DX * DY * DZ


def wait_settled(player="TestBot", timeout=40):
    """Wait until client and server agree the player is placed and on the ground.

    The flood used to teleport and then sleep 1 s. mineflayer keeps simulating physics
    from its previous position, so it can emit movement packets the server considers
    invalid right after a teleport; Paper answers with invalid_player_movement and kicks
    the client, which is why the measurement phase never completed. Agreement on position
    and ground state is the precondition for a stable client, not a delay.
    """
    deadline = time.time() + timeout
    while time.time() < deadline:
        ground = rcon(f"data get entity {player} OnGround")
        st = bot("settled", timeout=30)
        if "1b" in ground and st.get("onGround") is True:
            return True
        time.sleep(0.4)
    return False


def rcon(cmd, timeout=180):
    p = subprocess.run(RCON + [cmd], capture_output=True, text=True, timeout=timeout)
    return p.stdout.strip()


def bot(op, timeout=180, **kw):
    payload = json.dumps(dict(op=op, **kw)).encode()
    req = urllib.request.Request(BOT_URL, data=payload,
                                 headers={"Content-Type": "application/json"})
    with urllib.request.urlopen(req, timeout=timeout) as r:
        return json.loads(r.read().decode())


def pcmd(text, wait=3000):
    return bot("cmd", text=text, wait=wait, timeout=max(120, wait // 1000 + 60)).get("messages", [])


def drain(timeout=120):
    """Wait until everything submitted has been written and nothing is queued.

    Uses shared counters with defensive defaults, so an absent optional counter is
    never interpreted as measured work in either phase.
    """
    deadline = time.time() + timeout
    while time.time() < deadline:
        raw = rcon("chronicle perf")
        for line in raw.splitlines():
            line = line.strip()
            if line.startswith("{") and line.endswith("}"):
                try:
                    c = json.loads(line)
                except ValueError:
                    continue
                if (c.get("queue_depth", 1) == 0 and c.get("overflow_depth", 0) == 0
                        and c.get("in_flight", 0) == 0
                        and c.get("written", 0) >= c.get("submitted", 1)):
                    return True
        time.sleep(0.3)
    return False


def region_is(x0, y0, z0, x1, y1, z1, ref, want_air):
    """Whole-region equality answered by the server, never a client-side sample."""
    rx, ry, rz = ref
    out = rcon(f"execute if blocks {x0} {y0} {z0} {x1} {y1} {z1} {rx} {ry} {rz} all run list")
    return ("players online" in out) == bool(want_air)


def wait_state(geo, ref, want_air, timeout):
    deadline = time.time() + timeout
    while time.time() < deadline:
        if region_is(*geo, ref, want_air):
            return True
        time.sleep(0.25)
    return False


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--tag", required=True, help="phase label, e.g. old / new")
    ap.add_argument("--out", default=os.path.join(ROOT, "benchmarks", "raw"))
    ap.add_argument("--reps", type=int, default=3)
    ap.add_argument("--base-x", type=int, default=70000)
    ap.add_argument("--base-z", type=int, default=70000)
    args = ap.parse_args()

    rcon("op TestBot")
    rcon("gamerule doMobSpawning false")
    rcon("difficulty peaceful")
    # A guaranteed-air reference region of the same shape, used as the comparison target.
    refx, refz = args.base_x + 4000, args.base_z
    rcon(f"forceload add {refx - 16} {refz - 16} {refx + DX + 16} {refz + DZ + 16}")
    rcon(f"fill {refx} {FLOOR_Y + 1} {refz} {refx + DX - 1} {FLOOR_Y + DY} {refz + DZ - 1} air")
    ref = (refx, FLOOR_Y + 1, refz)

    result = {"tag": args.tag, "volume": VOLUME, "geometry": [DX, DY, DZ],
              "repetitions": [], "started_at": time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime())}

    for i in range(args.reps):
        bx = args.base_x + i * (DX + 32)
        bz = args.base_z
        rcon(f"forceload add {bx - 16} {bz - 16} {bx + DX + 16} {bz + DZ + 16}")
        rcon(f"fill {bx} {FLOOR_Y} {bz} {bx + DX - 1} {FLOOR_Y} {bz + DZ - 1} minecraft:stone")
        rcon(f"fill {bx} {FLOOR_Y + 1} {bz} {bx + DX - 1} {FLOOR_Y + DY} {bz + DZ - 1} air")
        time.sleep(0.6)
        rcon(f"setblock {bx} {FLOOR_Y} {int(bz + DZ + 2)} minecraft:stone")
        bot("tp", x=bx + 0.5, y=FLOOR_Y + 1, z=bz + DZ + 2.5)
        if not wait_settled():
            print(f"the client did not settle on the ground before repetition {i + 1}; "
                  f"refusing to measure an unstable client")
            sys.exit(1)
        pcmd(f"//pos1 {bx},{FLOOR_Y + 1},{bz}", wait=2000)
        pcmd(f"//pos2 {bx + DX - 1},{FLOOR_Y + DY},{bz + DZ - 1}", wait=2000)
        reply = pcmd(f"//set minecraft:smooth_quartz", wait=30000)
        if not any("operation completed" in m.lower() for m in reply):
            print(f"//set gave no completion reply on repetition {i + 1}: {reply}")
            sys.exit(1)
        # Let capture settle so the timing measures recovery, not a plan racing the
        # writer. There is no flush command; drain is read from the plugin's own
        # counters. Missing optional keys default to 0 only for control flow; they
        # are not used as performance measurements in the comparison report.
        drain()
        time.sleep(1.0)

        geo = (bx, FLOOR_Y + 1, bz, bx + DX - 1, FLOOR_Y + DY, bz + DZ - 1)
        rec = {"repetition": i + 1, "x": bx, "z": bz}

        t0 = time.perf_counter()
        pcmd(f"/chronicle rollback u:TestBot a:block t:3m r:40 #confirm", wait=1500)
        if not wait_state(geo, ref, True, 180):
            print(f"rollback did not reach air on repetition {i + 1}; refusing to record a time")
            sys.exit(1)
        rec["rollback_ms"] = round((time.perf_counter() - t0) * 1000, 1)

        t0 = time.perf_counter()
        pcmd(f"/chronicle restore u:TestBot a:block t:5m r:40 #confirm", wait=1500)
        if not wait_state(geo, ref, False, 180):
            print(f"restore did not refill the region on repetition {i + 1}; "
                  f"refusing to record a time")
            sys.exit(1)
        rec["restore_ms"] = round((time.perf_counter() - t0) * 1000, 1)
        rec["blocks"] = VOLUME
        result["repetitions"].append(rec)
        print(f"rep {i + 1}: rollback {rec['rollback_ms']} ms, restore {rec['restore_ms']} ms "
              f"for {VOLUME} blocks")

    for key in ("rollback_ms", "restore_ms"):
        vals = [r[key] for r in result["repetitions"]]
        result[key] = {"median": round(statistics.median(vals), 1),
                       "min": min(vals), "max": max(vals), "runs": len(vals),
                       "ms_per_block": round(statistics.median(vals) / VOLUME, 4)}
    result["finished_at"] = time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime())
    os.makedirs(args.out, exist_ok=True)
    path = os.path.join(args.out, f"recovery-{args.tag}.json")
    with open(path, "w") as f:
        json.dump(result, f, indent=2, sort_keys=True)
    print(f"wrote {path}")
    print(json.dumps({k: result[k] for k in ("rollback_ms", "restore_ms")}, indent=2))


if __name__ == "__main__":
    main()
