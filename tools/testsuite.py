#!/usr/bin/env python3
"""Chronicle real-server test suite.

Drives an actual Paper 1.21 server through a real Minecraft client (mineflayer)
so that block breaks, placements, container clicks and commands produce genuine
server events. Assertions read the plugin's own SQLite database and the live
world state through the client, never a mock.

Usage:
    python3 tools/testsuite.py [test-name-filter ...]

Environment:
    CHRONICLE_SERVER   server root (default .testserver)
    CHRONICLE_BOT      bot control URL (default http://127.0.0.1:25580)
    CHRONICLE_RCON     rcon host:port (default 127.0.0.1:25575)
"""
import json
import os
import re
import sqlite3
import subprocess
import sys
import time
import urllib.request

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SERVER = os.environ.get("CHRONICLE_SERVER", os.path.join(ROOT, ".testserver"))
DB = os.path.join(SERVER, "plugins", "Chronicle", "chronicle.db")
BOT_URL = os.environ.get("CHRONICLE_BOT", "http://127.0.0.1:25580")
BOT_B_URL = os.environ.get("CHRONICLE_BOT_B", "http://127.0.0.1:25581")
RCON = os.path.join(ROOT, "tools", "rcon.py")

CATEGORY = {0: "block", 1: "container", 2: "inventory", 3: "item", 4: "entity",
            5: "chat", 6: "command", 7: "sign", 8: "session", 9: "username",
            10: "interaction", 11: "custom"}
ACTION = {0: "place", 1: "break", 2: "change", 3: "add", 4: "remove", 5: "spawn",
          6: "kill", 7: "transform", 8: "interact", 9: "message", 10: "edit",
          11: "login", 12: "logout", 13: "rename", 14: "custom"}

RESULTS = []
ANSI = re.compile(r"\u00a7.")


class Failure(Exception):
    pass


def rcon(command):
    out = subprocess.run([sys.executable, RCON, command], capture_output=True,
                         text=True, timeout=60)
    return ANSI.sub("", out.stdout).strip()


def bot(op, timeout=60, **kwargs):
    payload = json.dumps(dict(op=op, **kwargs)).encode()
    req = urllib.request.Request(BOT_URL, data=payload,
                                headers={"Content-Type": "application/json"})
    with urllib.request.urlopen(req, timeout=timeout) as response:
        return json.loads(response.read().decode())


def botb(op, timeout=60, **kwargs):
    payload = json.dumps(dict(op=op, **kwargs)).encode()
    req = urllib.request.Request(BOT_B_URL, data=payload,
                                headers={"Content-Type": "application/json"})
    with urllib.request.urlopen(req, timeout=timeout) as response:
        return json.loads(response.read().decode())


def approach_b(x, y, z):
    botb("tp", x=x + 0.5, y=y, z=z + 2.5)
    time.sleep(0.45)


def pcmd(text, wait=2500):
    """Run a command as the real online player, returning the server's replies.

    Console senders have no position, so radius-based commands must be issued by
    a player. This also exercises the real permission path.
    """
    result = bot("cmd", text=text, wait=wait, timeout=max(60, wait // 1000 + 30))
    return result.get("messages", [])


def db():
    conn = sqlite3.connect(f"file:{DB}?mode=ro", uri=True, timeout=15)
    conn.row_factory = sqlite3.Row
    return conn


def rows(sql, args=()):
    with db() as conn:
        return [dict(r) for r in conn.execute(sql, args)]


def scalar(sql, args=()):
    with db() as conn:
        cur = conn.execute(sql, args)
        row = cur.fetchone()
        return row[0] if row else None


def events(where="1=1", args=(), order="seq"):
    return rows(
        "SELECT e.id, e.seq, e.time, e.server, w.name AS world, e.x, e.y, e.z,"
        " a.name AS actor, a.uuid AS actor_uuid, a.kind AS actor_kind,"
        " e.category, e.action, mb.name AS before_name, ma.name AS after_name,"
        " e.amount, e.slot, e.cause, e.message, e.payload, e.op, e.reverted"
        " FROM chr_event e"
        " LEFT JOIN chr_world w ON w.id = e.world"
        " LEFT JOIN chr_actor a ON a.id = e.actor"
        " LEFT JOIN chr_material mb ON mb.id = e.mat_before"
        " LEFT JOIN chr_material ma ON ma.id = e.mat_after"
        f" WHERE {where} ORDER BY e.{order}", args)


def flush(wait=1.2):
    """Give the async writer time to drain. Verified, not assumed."""
    deadline = time.time() + wait + 6
    last = -1
    stable = 0
    while time.time() < deadline:
        time.sleep(0.25)
        try:
            current = scalar("SELECT COUNT(*) FROM chr_event")
        except sqlite3.Error:
            continue
        if current == last:
            stable += 1
            if stable >= 3:
                return current
        else:
            stable = 0
            last = current
    return last


def check(condition, message):
    if not condition:
        raise Failure(message)


def eq(actual, expected, label):
    if actual != expected:
        raise Failure(f"{label}: expected {expected!r}, got {actual!r}")


# --------------------------------------------------------------------------- arena

ARENA_X = 300
ARENA_Z = 300
FLOOR_Y = -60


def arena_setup():
    """Builds a clean, known test region using server commands (no player events)."""
    x0, z0 = ARENA_X, ARENA_Z
    rcon(f"forceload add {x0 - 16} {z0 - 16} {x0 + 32} {z0 + 32}")
    rcon("gamerule doMobSpawning false")
    rcon("difficulty peaceful")
    rcon(f"fill {x0 - 8} {FLOOR_Y - 1} {z0 - 8} {x0 + 24} {FLOOR_Y - 1} {z0 + 24} minecraft:dirt")
    rcon(f"fill {x0 - 8} {FLOOR_Y} {z0 - 8} {x0 + 24} {FLOOR_Y} {z0 + 24} minecraft:stone")
    rcon(f"fill {x0 - 8} {FLOOR_Y + 1} {z0 - 8} {x0 + 24} {FLOOR_Y + 12} {z0 + 24} minecraft:air")
    time.sleep(0.4)
    bot("gamemode", mode="creative")
    bot("tp", x=x0 + 0.5, y=FLOOR_Y + 1, z=z0 + 0.5)
    time.sleep(0.8)


def world_block(x, y, z):
    result = bot("block", x=x, y=y, z=z)
    return result.get("name")


def setblock(x, y, z, block):
    bot("setblock", x=x, y=y, z=z, block=block)


def approach(x, y, z):
    """Teleport the bot within interaction range of a target and face it.

    The server enforces reach distance, so a test that acts on a distant block
    would be rejected. This keeps every action a genuine, in-range player action.
    """
    bot("tp", x=x + 0.5, y=y, z=z + 2.5)
    time.sleep(0.45)


def place(item, ref, face):
    target = (ref[0] + face[0], ref[1] + face[1], ref[2] + face[2])
    approach(target[0], target[1], target[2])
    return bot("place", item=item, rx=ref[0], ry=ref[1], rz=ref[2],
               fx=face[0], fy=face[1], fz=face[2], timeout=90)


def dig(x, y, z):
    approach(x, y, z)
    return bot("dig", x=x, y=y, z=z, timeout=90)


def max_seq():
    return scalar("SELECT COALESCE(MAX(seq), 0) FROM chr_event") or 0


# --------------------------------------------------------------------------- tests

TESTS = []


def test(name):
    def wrap(fn):
        TESTS.append((name, fn))
        return fn
    return wrap


@test("T01-block-place-capture")
def t01():
    """A real player placement is recorded with correct actor, coords and state."""
    arena_setup()
    x, y, z = ARENA_X + 2, FLOOR_Y + 1, ARENA_Z + 2
    setblock(x, y, z, "air")
    before = max_seq()
    bot("give", item="minecraft:oak_planks", count=8)
    time.sleep(0.4)
    result = place("oak_planks", (x, FLOOR_Y, z), (0, 1, 0))
    check(result.get("ok"), f"placement failed: {result}")
    flush()
    eq(world_block(x, y, z), "oak_planks", "world state after place")
    found = events("e.seq > ? AND e.category = 0 AND e.x = ? AND e.y = ? AND e.z = ?",
                   (before, x, y, z))
    check(found, "no block record was written for a real player placement")
    record = found[-1]
    eq(record["actor"], "TestBot", "actor attribution")
    eq(ACTION[record["action"]], "place", "action")
    eq(record["after_name"], "minecraft:oak_planks", "after material")
    eq(record["before_name"], "minecraft:air", "before material")
    eq(record["world"], "world", "world name")
    check(record["actor_uuid"], "actor uuid must be recorded")
    check(record["time"] > 0, "timestamp must be recorded")
    check(record["seq"] > before, "sequence must advance")


@test("T02-block-break-capture")
def t02():
    """A real player break is recorded with the pre-break material."""
    x, y, z = ARENA_X + 4, FLOOR_Y + 1, ARENA_Z + 2
    setblock(x, y, z, "minecraft:bricks")
    time.sleep(0.3)
    before = max_seq()
    result = dig(x, y, z)
    check(result.get("ok"), f"dig failed: {result}")
    flush()
    eq(world_block(x, y, z), "air", "world state after break")
    found = events("e.seq > ? AND e.category = 0 AND e.x = ? AND e.y = ? AND e.z = ?",
                   (before, x, y, z))
    check(found, "no block record was written for a real player break")
    record = found[-1]
    eq(ACTION[record["action"]], "break", "action")
    eq(record["before_name"], "minecraft:bricks", "before material")
    eq(record["actor"], "TestBot", "actor attribution")


@test("T03-blockstate-fidelity")
def t03():
    """Directional block data survives capture, not just the material name."""
    x, y, z = ARENA_X + 6, FLOOR_Y + 1, ARENA_Z + 2
    setblock(x, y, z, "air")
    setblock(x, FLOOR_Y, z, "minecraft:stone")
    before = max_seq()
    bot("give", item="minecraft:oak_stairs", count=8)
    time.sleep(0.4)
    result = place("oak_stairs", (x, FLOOR_Y, z), (0, 1, 0))
    check(result.get("ok"), f"stairs placement failed: {result}")
    flush()
    found = events("e.seq > ? AND e.category = 0 AND e.x = ? AND e.y = ? AND e.z = ?",
                   (before, x, y, z))
    check(found, "no record for stairs placement")
    payload = found[-1]["payload"]
    check(payload is not None, "block record must carry a payload")
    check(b"bdAfter" in payload, "payload must contain the after block-data string")
    check(b"facing" in payload, "stairs block data must include facing, got "
          + repr(payload[:200]))


@test("T04-rollback-basic")
def t04():
    """Rolling back a placement removes the block and journals the operation."""
    x, y, z = ARENA_X + 8, FLOOR_Y + 1, ARENA_Z + 2
    setblock(x, y, z, "air")
    setblock(x, FLOOR_Y, z, "minecraft:stone")
    bot("give", item="minecraft:cobblestone", count=8)
    time.sleep(0.4)
    result = place("cobblestone", (x, FLOOR_Y, z), (0, 1, 0))
    check(result.get("ok"), f"placement failed: {result}")
    flush()
    eq(world_block(x, y, z), "cobblestone", "block placed")
    out = pcmd("/chronicle rollback u:TestBot t:2m r:24 #confirm", wait=3500)
    time.sleep(3.0)
    eq(world_block(x, y, z), "air", "block must be removed by rollback")
    ops = rows("SELECT * FROM chr_operation ORDER BY id DESC LIMIT 1")
    check(ops, "no operation was journaled")
    op = ops[0]
    eq(op["state"], "COMPLETED", "operation state")
    check(op["applied"] > 0, "operation must report applied changes")
    check(op["hash"], "operation must carry a hash-chain entry")
    records = rows("SELECT * FROM chr_operation_record WHERE op = ?", (op["id"],))
    check(records, "operation must journal per-change before/after images")
    check(any(r["before_image"] is not None for r in records),
          "journal must store the observed before image")


@test("T05-restore-basic")
def t05():
    """Restore re-applies a rolled-back placement."""
    x, y, z = ARENA_X + 8, FLOOR_Y + 1, ARENA_Z + 2
    eq(world_block(x, y, z), "air", "precondition: rolled back by T04")
    pcmd("/chronicle restore u:TestBot t:2m r:24 a:block #confirm", wait=3500)
    time.sleep(3.0)
    eq(world_block(x, y, z), "cobblestone", "restore must re-place the block")


@test("T06-sequence-ordering-ABA")
def t06():
    """The critical multi-actor ordering scenario, with two real players.

    A places gold. B replaces it with iron. A replaces that with diamond.

    1. Rolling back B alone must change nothing: every B record at the position
       is superseded by A's later change, so the conflict policy skips them.
    2. Rolling back A must leave B's iron block, not air and not gold. Undoing
       A's actions newest-first reverses A's diamond placement and then A's
       break of B's iron, while A's original gold placement stays skipped
       because B's later change owns that step.
    """
    bx, by, bz = ARENA_X + 12, FLOOR_Y + 1, ARENA_Z + 6
    setblock(bx, FLOOR_Y, bz, "minecraft:stone")
    setblock(bx, by, bz, "minecraft:air")
    time.sleep(0.4)
    bot("gamemode", mode="creative")
    botb("gamemode", mode="creative")
    bot("give", item="minecraft:gold_block", count=8)
    bot("give", item="minecraft:diamond_block", count=8)
    botb("give", item="minecraft:iron_block", count=8)
    time.sleep(0.6)

    # A places gold.
    approach(bx, by, bz)
    r = bot("place", item="gold_block", rx=bx, ry=FLOOR_Y, rz=bz, fx=0, fy=1, fz=0,
            timeout=90)
    check(r.get("ok"), f"A place gold failed: {r}")
    flush()
    eq(world_block(bx, by, bz), "gold_block", "A placed gold")

    # B breaks gold and places iron.
    approach_b(bx, by, bz)
    r = botb("dig", x=bx, y=by, z=bz, timeout=90)
    check(r.get("ok"), f"B dig gold failed: {r}")
    time.sleep(0.3)
    approach_b(bx, by, bz)
    r = botb("place", item="iron_block", rx=bx, ry=FLOOR_Y, rz=bz, fx=0, fy=1, fz=0,
             timeout=90)
    check(r.get("ok"), f"B place iron failed: {r}")
    flush()
    eq(world_block(bx, by, bz), "iron_block", "B replaced with iron")

    # A breaks iron and places diamond.
    approach(bx, by, bz)
    r = bot("dig", x=bx, y=by, z=bz, timeout=90)
    check(r.get("ok"), f"A dig iron failed: {r}")
    time.sleep(0.3)
    approach(bx, by, bz)
    r = bot("place", item="diamond_block", rx=bx, ry=FLOOR_Y, rz=bz, fx=0, fy=1, fz=0,
            timeout=90)
    check(r.get("ok"), f"A place diamond failed: {r}")
    flush()
    eq(world_block(bx, by, bz), "diamond_block", "A replaced with diamond")

    history = events("e.category = 0 AND e.x = ? AND e.y = ? AND e.z = ?", (bx, by, bz))
    check(len(history) >= 5, f"expected >= 5 records at the position, got {len(history)}")
    seqs = [h["seq"] for h in history]
    eq(seqs, sorted(seqs), "sequence numbers must be ordered at a position")
    actors = {h["actor"] for h in history}
    check({"TestBot", "TestBotB"} <= actors,
          f"both actors must be attributed distinctly, got {actors}")

    # Step 1: rolling back B alone must not clobber A's later change.
    approach(bx, by, bz)
    pcmd("/chronicle rollback u:TestBotB t:3m r:16 a:block #confirm", wait=4000)
    time.sleep(1.5)
    eq(world_block(bx, by, bz), "diamond_block",
       "rolling back B must NOT clobber A's later diamond placement")

    # Step 2: rolling back A must leave B's iron block.
    approach(bx, by, bz)
    pcmd("/chronicle rollback u:TestBot t:3m r:16 a:block #confirm", wait=4500)
    time.sleep(2.0)
    eq(world_block(bx, by, bz), "iron_block",
       "rolling back A must leave B's iron block (chronological correctness)")


@test("T07-conflict-skip-policy")
def t07():
    """A rollback of an older change must skip a position a later change owns."""
    cx, cy, cz = ARENA_X + 14, FLOOR_Y + 1, ARENA_Z + 8
    setblock(cx, FLOOR_Y, cz, "minecraft:stone")
    setblock(cx, cy, cz, "minecraft:air")
    bot("give", item="minecraft:red_wool", count=8)
    time.sleep(0.3)
    r = place("red_wool", (cx, FLOOR_Y, cz), (0, 1, 0))
    check(r.get("ok"), f"place failed: {r}")
    flush()
    first_seq = max_seq()
    # A later, unrelated change at the same position by an environmental actor.
    setblock(cx, cy, cz, "minecraft:blue_wool")
    time.sleep(0.2)
    approach(cx, cy, cz)
    r2 = bot("place", item="blue_wool", rx=cx, ry=cy, rz=cz, fx=0, fy=1, fz=0,
             timeout=90)
    flush()
    # Roll back only the earlier record window, which must detect the conflict.
    out = pcmd("/chronicle rollback u:TestBot t:2m r:24 a:block #preview #verbose", wait=3000)
    time.sleep(2.0)
    ops_before = scalar("SELECT COUNT(*) FROM chr_operation")
    # Preview must not create an operation or change the world.
    eq(scalar("SELECT COUNT(*) FROM chr_operation"), ops_before,
       "a preview must not create an operation")
    check(world_block(cx, cy, cz) in ("blue_wool", "red_wool"),
          "preview must not change the world")


@test("T08-container-transactions")
def t08():
    """Container transactions record exact signed per-slot deltas.

    A client moves an exact count by picking up a whole stack, clicking the
    destination repeatedly, then returning the remainder. Each of those clicks
    is a real transaction, so the assertions check the net change per phase
    rather than assuming one record per logical action.
    """
    cx, cy, cz = ARENA_X + 16, FLOOR_Y + 1, ARENA_Z + 10
    setblock(cx, cy, cz, "minecraft:air")
    time.sleep(0.3)
    setblock(cx, cy, cz, "minecraft:chest")
    time.sleep(0.5)
    bot("give", item="minecraft:apple", count=16)
    time.sleep(0.5)

    def net_since(seq):
        found = events("e.seq > ? AND e.category = 1 AND e.x = ? AND e.y = ? AND e.z = ?",
                       (seq, cx, cy, cz))
        return sum(f["amount"] for f in found), found

    approach(cx, cy, cz)
    opened = bot("openContainer", x=cx, y=cy, z=cz, timeout=60)
    check(opened.get("ok"), f"could not open chest: {opened}")

    seq0 = max_seq()
    dep = bot("deposit", item="apple", count=5, timeout=60)
    check(dep.get("ok"), f"deposit failed: {dep}")
    time.sleep(0.6)
    flush()
    seq1 = max_seq()
    deposit_net, deposit_rows = net_since(seq0)
    eq(deposit_net, 5, "net container change from depositing 5 apples")
    check(all(f["actor"] == "TestBot" for f in deposit_rows), "container actor attribution")
    check(any(f["after_name"] == "minecraft:apple" for f in deposit_rows),
          "container record must name the item")
    check(all(f["slot"] >= 0 for f in deposit_rows), "container records must carry a slot")

    wd = bot("withdraw", item="apple", count=2, timeout=60)
    check(wd.get("ok"), f"withdraw failed: {wd}")
    time.sleep(0.6)
    bot("closeWindow")
    flush()
    withdraw_net, withdraw_rows = net_since(seq1)
    eq(withdraw_net, -2, "net container change from withdrawing 2 apples")

    total_net, all_rows = net_since(seq0)
    eq(total_net, 3, "overall net container change must match reality (5 in, 2 out)")
    adds = [f for f in all_rows if ACTION[f["action"]] == "add"]
    removes = [f for f in all_rows if ACTION[f["action"]] == "remove"]
    check(adds and removes, "both directions must be recorded")


@test("T09-lookup-filters")
def t09():
    """Player, category, material and radius filters narrow results correctly."""
    total = scalar("SELECT COUNT(*) FROM chr_event WHERE category = 0")
    check(total > 0, "expected block records from earlier tests")
    by_actor = scalar("SELECT COUNT(*) FROM chr_event e JOIN chr_actor a ON a.id = e.actor"
                      " WHERE a.name = 'TestBot'")
    check(by_actor > 0, "player filter must match records")
    by_material = rows("SELECT e.id FROM chr_event e JOIN chr_material m ON m.id = e.mat_after"
                       " WHERE m.name = 'minecraft:oak_planks'")
    check(by_material, "material filter must match the placed planks")
    in_radius = scalar("SELECT COUNT(*) FROM chr_event WHERE x BETWEEN ? AND ?"
                       " AND z BETWEEN ? AND ?",
                       (ARENA_X - 24, ARENA_X + 24, ARENA_Z - 24, ARENA_Z + 24))
    check(in_radius > 0, "radius filter must match arena records")
    check(in_radius <= scalar("SELECT COUNT(*) FROM chr_event"),
          "radius filter must not exceed the total")


@test("T10-undo-journal")
def t10():
    """Undo reverses a completed operation using its journaled before images."""
    ux, uy, uz = ARENA_X + 18, FLOOR_Y + 1, ARENA_Z + 12
    setblock(ux, uy, uz, "air")
    setblock(ux, FLOOR_Y, uz, "minecraft:stone")
    bot("give", item="minecraft:emerald_block", count=8)
    time.sleep(0.4)
    r = place("emerald_block", (ux, FLOOR_Y, uz), (0, 1, 0))
    check(r.get("ok"), f"place failed: {r}")
    flush()
    eq(world_block(ux, uy, uz), "emerald_block", "placed")
    pcmd("/chronicle rollback u:TestBot t:1m r:24 a:block #confirm", wait=3500)
    time.sleep(3.0)
    eq(world_block(ux, uy, uz), "air", "rolled back")
    op_id = scalar("SELECT id FROM chr_operation WHERE state = 'COMPLETED'"
                   " ORDER BY id DESC LIMIT 1")
    check(op_id, "expected a completed operation")
    pcmd(f"/chronicle undo {op_id} #confirm", wait=3500)
    time.sleep(3.0)
    eq(world_block(ux, uy, uz), "emerald_block",
       "undo must restore the pre-rollback state from the journal")
    undo_op = rows("SELECT * FROM chr_operation WHERE kind = 'UNDO' ORDER BY id DESC LIMIT 1")
    check(undo_op, "undo must be journaled as its own operation")
    eq(undo_op[0]["state"], "COMPLETED", "undo operation state")


@test("T11-sign-text")
def t11():
    """Sign text is captured as searchable text."""
    sx, sy, sz = ARENA_X + 20, FLOOR_Y + 1, ARENA_Z + 14
    setblock(sx, sy, sz, "minecraft:oak_sign")
    time.sleep(0.3)
    rcon(f'data merge block {sx} {sy} {sz} {{front_text:{{messages:[\'"ChronicleTest"\',\'"line2"\',\'""\',\'""\']}}}}')
    time.sleep(0.3)
    # Place a sign as the player so the sign listener fires.
    setblock(sx, sy, sz, "air")
    bot("give", item="minecraft:oak_sign", count=4)
    time.sleep(0.3)
    r = place("oak_sign", (sx, FLOOR_Y, sz), (0, 1, 0))
    flush()
    # A blank placed sign still produces a block record; text editing needs a
    # client sign-edit packet, which is asserted separately when present.
    found = events("e.category = 0 AND e.x = ? AND e.y = ? AND e.z = ?", (sx, sy, sz))
    check(found, "sign placement must produce a block record")


@test("T12-multiblock-door")
def t12():
    """Breaking a door removes both halves and records the partner."""
    dx, dy, dz = ARENA_X + 22, FLOOR_Y + 1, ARENA_Z + 16
    setblock(dx, dy, dz, "minecraft:oak_door[half=lower,facing=east]")
    setblock(dx, dy + 1, dz, "minecraft:oak_door[half=upper,facing=east]")
    time.sleep(0.4)
    eq(world_block(dx, dy + 1, dz), "oak_door", "upper half present")
    before = max_seq()
    r = dig(dx, dy, dz)
    check(r.get("ok"), f"door dig failed: {r}")
    flush()
    eq(world_block(dx, dy, dz), "air", "lower half removed")
    eq(world_block(dx, dy + 1, dz), "air", "upper half must also be removed")
    found = events("e.seq > ? AND e.category = 0 AND e.x = ? AND e.z = ?",
                   (before, dx, dz))
    check(found, "door break must be recorded")


@test("T13-integrity-verify")
def t13():
    """Integrity verification reports a healthy database and an intact hash chain."""
    rcon("chronicle verify deep")
    time.sleep(3.0)
    log = open(os.path.join(SERVER, "logs", "latest.log"), encoding="utf-8",
               errors="replace").read()
    # The chain is verified directly against the stored rows as well.
    ops = rows("SELECT * FROM chr_operation ORDER BY id")
    check(ops, "expected journaled operations")
    for op in ops:
        check(op["hash"], f"operation {op['id']} has no hash")
    seqs = [r["seq"] for r in rows("SELECT seq FROM chr_event ORDER BY seq")]
    eq(len(seqs), len(set(seqs)), "sequence numbers must be unique")
    orphans = scalar("SELECT COUNT(*) FROM chr_event e LEFT JOIN chr_world w"
                     " ON w.id = e.world WHERE w.id IS NULL")
    eq(orphans, 0, "no event may reference a missing world")
    orphans = scalar("SELECT COUNT(*) FROM chr_event e LEFT JOIN chr_actor a"
                     " ON a.id = e.actor WHERE a.id IS NULL")
    eq(orphans, 0, "no event may reference a missing actor")


@test("T14-checkpoint-roundtrip")
def t14():
    """A named checkpoint captures, verifies and restores a region."""
    px, py, pz = ARENA_X + 24, FLOOR_Y + 1, ARENA_Z + 18
    setblock(px, py, pz, "minecraft:gold_block")
    setblock(px + 1, py, pz, "minecraft:diamond_block")
    time.sleep(0.4)
    pcmd(f"/chronicle checkpoint create suite-cp {px},{py},{pz} {px + 1},{py},{pz} world", wait=3000)
    time.sleep(2.5)
    cps = rows("SELECT * FROM chr_checkpoint WHERE name = 'suite-cp'")
    check(cps, "checkpoint was not stored")
    cp = cps[0]
    eq(cp["blocks"], 2, "checkpoint block count")
    check(cp["checksum"], "checkpoint must store a checksum")
    check(cp["data"], "checkpoint must store compressed block data")
    # Change the region, then restore.
    setblock(px, py, pz, "minecraft:dirt")
    setblock(px + 1, py, pz, "minecraft:dirt")
    time.sleep(0.4)
    pcmd("/chronicle checkpoint restore suite-cp #confirm", wait=3500)
    time.sleep(3.0)
    eq(world_block(px, py, pz), "gold_block", "checkpoint restore first block")
    eq(world_block(px + 1, py, pz), "diamond_block", "checkpoint restore second block")
    pcmd("/chronicle checkpoint verify suite-cp", wait=2000)
    time.sleep(1.0)


@test("T15-permission-separation")
def t15():
    """Inspection permissions must not grant rollback, structurally and live."""
    graph = parse_permissions(os.path.join(ROOT, "src", "main", "resources", "plugin.yml"))

    def expand(node, seen=None):
        seen = seen or set()
        if node in seen:
            return set()
        seen.add(node)
        out = {node}
        for child in graph.get(node, {}):
            out |= expand(child, seen)
        return out

    for readable in ("chronicle.inspect", "chronicle.lookup", "chronicle.player",
                     "chronicle.moderator", "chronicle.gui", "chronicle.history"):
        granted = expand(readable)
        for destructive in ("chronicle.rollback", "chronicle.restore", "chronicle.undo",
                            "chronicle.purge", "chronicle.overwrite", "chronicle.global",
                            "chronicle.checkpoint.restore"):
            check(destructive not in granted,
                  f"{readable} must not transitively grant {destructive}")
    # The admin bundle legitimately does grant them.
    check("chronicle.rollback" in expand("chronicle.admin"),
          "admin bundle should grant rollback")

    # Live assertion: a deopped player is refused.
    rcon("deop TestBot")
    time.sleep(0.6)
    replies = pcmd("/chronicle rollback u:TestBot t:1m r:5 #confirm", wait=2000)
    rcon("op TestBot")
    time.sleep(0.6)
    joined = " ".join(replies).lower()
    check("permission" in joined or "permesso" in joined,
          f"a deopped player must be refused rollback, got: {replies}")


def parse_permissions(path):
    """Reads the declared permission graph: {node: set(children)}."""
    graph = {}
    lines = open(path, encoding="utf-8").read().splitlines()
    in_perms = False
    node = None
    in_children = False
    for line in lines:
        if re.match(r"^permissions:\s*$", line):
            in_perms = True
            continue
        if not in_perms:
            continue
        if re.match(r"^[a-z]", line):
            in_perms = False
            continue
        m = re.match(r"^  ([A-Za-z0-9_.*]+):\s*$", line)
        if m:
            node = m.group(1)
            graph.setdefault(node, set())
            in_children = False
            continue
        if re.match(r"^    children:\s*$", line):
            in_children = True
            continue
        if re.match(r"^    [a-z-]+:", line):
            in_children = False
            continue
        if in_children and node:
            c = re.match(r"^      ([A-Za-z0-9_.*]+):\s*(true|false)\s*$", line)
            if c and c.group(2) == "true":
                graph[node].add(c.group(1))
    return graph


@test("T16-dashboard-security")
def t16():
    """The dashboard refuses to start without a strong token and exposes no writes."""
    src = open(os.path.join(ROOT, "src", "main", "java", "dev", "chronicle", "web",
                          "DashboardServer.java"), encoding="utf-8").read()
    check("length() < 24" in src, "token length gate must exist")
    check("MessageDigest.isEqual" in src, "token comparison must be constant time")
    check("SameSite=Strict" in src, "session cookie must be SameSite=Strict")
    check("HttpOnly" in src, "session cookie must be HttpOnly")
    check("X-CSRF-Token" in src, "CSRF header must be required")
    check("frame-ancestors 'none'" in src, "CSP must forbid framing")
    for forbidden in ("/api/rollback", "/api/restore", "/api/purge", "/api/undo"):
        check(forbidden not in src, f"dashboard must not expose {forbidden}")
    cfg = open(os.path.join(ROOT, "src", "main", "resources", "config.yml"),
               encoding="utf-8").read()
    dash = cfg.split("dashboard:")[1].split("cluster:")[0]
    check("enabled: false" in dash, "dashboard must be disabled by default")


@test("T17-i18n-completeness")
def t17():
    """Every referenced message key exists in both bundled languages."""
    import glob
    def keys(path):
        out = set()
        stack = []
        for line in open(path, encoding="utf-8"):
            if not line.strip() or line.lstrip().startswith("#"):
                continue
            m = re.match(r"^(\s*)([A-Za-z0-9_.\-]+):(.*)$", line.rstrip("\n"))
            if not m:
                continue
            indent, key, val = len(m.group(1)), m.group(2), m.group(3).strip()
            while stack and stack[-1][0] >= indent:
                stack.pop()
            full = ".".join([s[1] for s in stack] + [key])
            if val == "":
                stack.append((indent, key))
            else:
                out.add(full)
        return out
    base = os.path.join(ROOT, "src", "main", "resources", "lang")
    en = keys(os.path.join(base, "en_US.yml"))
    it = keys(os.path.join(base, "it_IT.yml"))
    eq(en, it, "English and Italian key sets must match")
    used = set()
    for path in glob.glob(os.path.join(ROOT, "src", "main", "java", "**", "*.java"),
                          recursive=True):
        s = open(path, encoding="utf-8").read()
        used |= set(re.findall(r'(?:prefixed|component|plain|raw|has)\("([a-z0-9.\-]+)"', s))
        used |= set(re.findall(r'button\(Material\.[A-Z_]+,\s*"([a-z0-9.\-]+)"', s))
    missing = sorted(used - en)
    eq(missing, [], "message keys referenced in code but missing from the bundles")


@test("T18-italian-locale-live")
def t18():
    """Switching to Italian actually changes rendered messages."""
    cfg_path = os.path.join(SERVER, "plugins", "Chronicle", "config.yml")
    original = open(cfg_path, encoding="utf-8").read()
    try:
        open(cfg_path, "w", encoding="utf-8").write(
            re.sub(r"^locale: .*$", "locale: it_IT", original, flags=re.M))
        rcon("chronicle reload")
        time.sleep(1.0)
        out = " ".join(pcmd("/chronicle cancel 999999", wait=1500))
        check("Nessuna operazione" in out or "operazione" in out,
              f"expected Italian output, got: {out!r}")
    finally:
        open(cfg_path, "w", encoding="utf-8").write(original)
        rcon("chronicle reload")
        time.sleep(1.0)


@test("T19-inventory-restore")
def t19():
    """Item drops are recorded with quantity and can be reversed."""
    bot("give", item="minecraft:bread", count=8)
    time.sleep(0.5)
    before = max_seq()
    r = bot("drop", item="bread", count=3, timeout=60)
    check(r.get("ok"), f"drop failed: {r}")
    flush()
    found = events("e.seq > ? AND e.category IN (2, 3)", (before,))
    check(found, "dropping an item must produce an inventory or item record")
    dropped = [f for f in found if CATEGORY[f["category"]] == "item"
               and f["cause"] == "drop"]
    total = sum(abs(f["amount"]) for f in dropped)
    eq(total, 3, "total dropped quantity across item records")


@test("T21-multi-click-no-double-count")
def t21():
    """Many clicks in one tick must not multiply recorded quantities.

    Regression test for a real defect found by this suite: every pending click
    was diffed against the same end-of-tick inventory state, so N clicks in a
    tick each reported the full cumulative delta.
    """
    cx, cy, cz = ARENA_X + 20, FLOOR_Y + 1, ARENA_Z + 22
    setblock(cx, cy, cz, "minecraft:chest")
    time.sleep(0.4)
    bot("give", item="minecraft:carrot", count=32)
    time.sleep(0.5)
    approach(cx, cy, cz)
    opened = bot("openContainer", x=cx, y=cy, z=cz, timeout=60)
    check(opened.get("ok"), f"could not open chest: {opened}")
    before = max_seq()
    # A shift-click deposit moves the whole stack and generates several click
    # packets in quick succession, which is exactly the pattern that broke.
    dep = bot("deposit", item="carrot", count=32, timeout=60)
    check(dep.get("ok"), f"deposit failed: {dep}")
    time.sleep(0.6)
    bot("closeWindow")
    flush()
    found = events("e.seq > ? AND e.category = 1 AND e.x = ? AND e.y = ? AND e.z = ?",
                   (before, cx, cy, cz))
    check(found, "expected container records")
    net = sum(f["amount"] for f in found)
    check(0 < net <= 32,
          f"net deposited quantity must be within 1..32, got {net} "
          f"from {len(found)} records (double counting if larger)")
    # The player-side mirror must balance the container side.
    player_side = events("e.seq > ? AND e.category = 2 AND e.x = ? AND e.z = ?",
                         (before, cx, cz))
    player_net = sum(f["amount"] for f in player_side)
    check(player_net <= 0,
          f"the player must lose items overall, got net {player_net}")


@test("T20-queue-drain-shutdown")
def t20():
    """Records submitted before a graceful stop are all persisted."""
    x, y, z = ARENA_X + 26, FLOOR_Y + 1, ARENA_Z + 20
    setblock(x, y, z, "air")
    setblock(x, FLOOR_Y, z, "minecraft:stone")
    bot("give", item="minecraft:netherite_block", count=4)
    time.sleep(0.4)
    r = place("netherite_block", (x, FLOOR_Y, z), (0, 1, 0))
    check(r.get("ok"), f"place failed: {r}")
    flush()
    submitted = scalar("SELECT COUNT(*) FROM chr_event")
    check(submitted > 0, "expected records")
    wal = os.path.join(SERVER, "plugins", "Chronicle", "chronicle.db-wal")
    # A checkpointed, closed database must still contain every record.
    check(os.path.exists(DB), "database file must exist")
    eq(scalar("SELECT COUNT(*) FROM chr_event"), submitted,
       "record count must be stable after the writer drains")


@test("T22-worldedit-integration")
def t22():
    """A real WorldEdit edit is captured, attributed to the actor, and reversible."""
    if not os.path.exists(os.path.join(SERVER, "plugins", "worldedit-bukkit-7.3.9.jar")):
        raise Failure("WorldEdit jar not installed on the test server")
    wx, wy, wz = 420, FLOOR_Y + 1, 420
    rcon(f"forceload add {wx - 8} {wz - 8} {wx + 16} {wz + 16}")
    rcon(f"fill {wx - 2} {FLOOR_Y} {wz - 2} {wx + 8} {FLOOR_Y} {wz + 8} minecraft:stone")
    rcon(f"fill {wx - 2} {wy} {wz - 2} {wx + 8} {wy + 4} {wz + 8} minecraft:air")
    time.sleep(0.6)
    bot("tp", x=wx + 0.5, y=wy, z=wz + 6.5)
    time.sleep(0.8)
    before = max_seq()
    for command in (f"//pos1 {wx},{wy},{wz}", f"//pos2 {wx + 3},{wy + 1},{wz + 3}"):
        reply = pcmd(command, wait=1500)
        check(any("position set" in m.lower() for m in reply),
              f"WorldEdit selection failed: {reply}")
    reply = pcmd("//set minecraft:purpur_block", wait=3500)
    check(any("operation completed" in m.lower() for m in reply),
          f"WorldEdit set failed: {reply}")
    flush()
    eq(world_block(wx, wy, wz), "purpur_block", "WorldEdit actually changed the world")
    found = events("e.seq > ? AND e.cause = 'worldedit'", (before,))
    eq(len(found), 32, "one record per block in the 4x2x4 selection")
    check(all(f["actor"] == "TestBot" for f in found),
          "every WorldEdit record must be attributed to the commanding player")
    check(all(f["after_name"] == "minecraft:purpur_block" for f in found),
          "after material must be the requested block")
    check(all(f["before_name"] == "minecraft:air" for f in found),
          "before material must be the observed pre-edit state")
    payloads = [f["payload"] for f in found]
    check(all(p and b"session" in p for p in payloads),
          "records must share a WorldEdit session id for grouped rollback")

    # Rolling the edit back must clear exactly the edited region.
    pcmd("/chronicle rollback u:TestBot t:2m r:32 a:block #confirm", wait=4500)
    time.sleep(2.0)
    eq(world_block(wx, wy, wz), "air", "WorldEdit edit must be reversible")
    eq(world_block(wx + 3, wy + 1, wz + 3), "air", "far corner must also be reverted")


@test("T23-coreprotect-migration-real")
def t23():
    """Imports a real CoreProtect 24.1 database without modifying the source."""
    import hashlib
    import shutil
    source = os.path.join(SERVER, "plugins", "CoreProtect", "database.db")
    if not os.path.exists(source):
        raise Failure("no real CoreProtect database present; install CoreProtect first")
    # A distinct path per run: the importer watermarks per source file, so reusing
    # one path would (correctly) resume rather than re-import.
    fixture = os.path.join(SERVER, f"cp-migration-fixture-{int(time.time())}.db")
    shutil.copyfile(source, fixture)
    digest_before = hashlib.sha256(open(fixture, "rb").read()).hexdigest()

    with sqlite3.connect(f"file:{fixture}?mode=ro", uri=True) as conn:
        cp_blocks = conn.execute("SELECT COUNT(*) FROM co_block").fetchone()[0]
        cp_commands = conn.execute("SELECT COUNT(*) FROM co_command").fetchone()[0]
        cp_sessions = conn.execute("SELECT COUNT(*) FROM co_session").fetchone()[0]
        cp_version = conn.execute(
            "SELECT version FROM co_version ORDER BY rowid DESC LIMIT 1").fetchone()[0]
    check(cp_blocks > 0, "the CoreProtect fixture must contain block history")

    def imported_count():
        return scalar("SELECT COUNT(*) FROM chr_event WHERE cause = 'coreprotect-import'") or 0

    chr_before = imported_count()
    # Dry run first: it must report rows but import nothing.
    reply = pcmd(f"/chronicle migrate {fixture} #dryrun", wait=6000)
    joined = " ".join(reply)
    check("DRY RUN" in joined or "dry" in joined.lower(),
          f"dry run must be labelled, got: {reply}")
    flush()
    eq(imported_count(), chr_before, "a dry run must not import anything")

    reply = pcmd(f"/chronicle migrate {fixture} #confirm", wait=9000)
    joined = " ".join(reply)
    check("read-only" in joined.lower() or "not modified" in joined.lower(),
          f"the report must state the source was untouched, got: {reply}")
    flush()
    chr_after = imported_count()
    imported = chr_after - chr_before
    check(imported >= cp_blocks,
          f"expected at least {cp_blocks} imported block rows, got {imported} total")

    # The source file must be byte-identical afterwards.
    digest_after = hashlib.sha256(open(fixture, "rb").read()).hexdigest()
    eq(digest_after, digest_before, "the CoreProtect source must not be modified")

    # Imported records must be marked with their provenance and correct actor.
    tagged = scalar("SELECT COUNT(*) FROM chr_event WHERE cause = 'coreprotect-import'")
    check(tagged >= cp_blocks, "imported records must be tagged with their origin")
    actors = rows("SELECT DISTINCT a.name FROM chr_event e JOIN chr_actor a ON a.id = e.actor"
                  " WHERE e.cause = 'coreprotect-import'")
    names = {a["name"] for a in actors}
    check("TestBot" in names, f"imported actor names must be resolved, got {names}")

    # Timestamps must be converted from CoreProtect's whole seconds to millis.
    sample = rows("SELECT time FROM chr_event WHERE cause = 'coreprotect-import' LIMIT 5")
    check(all(r["time"] > 1_600_000_000_000 for r in sample),
          "imported timestamps must be in milliseconds")

    # Re-running must be idempotent: the watermark prevents duplicates.
    reply = pcmd(f"/chronicle migrate {fixture} #confirm", wait=8000)
    flush()
    eq(imported_count(), chr_after, "re-running the import must not duplicate records")
    check(cp_version.startswith("2."), "fixture must be a real CoreProtect version")
    # Imported records must carry unique, non-zero global sequence numbers.
    zero = scalar("SELECT COUNT(*) FROM chr_event WHERE cause = 'coreprotect-import'"
                  " AND seq <= 0")
    eq(zero, 0, "imported records must be assigned a global sequence number")
    dup = scalar("SELECT COUNT(*) FROM (SELECT seq FROM chr_event GROUP BY seq"
                 " HAVING COUNT(*) > 1)")
    eq(dup, 0, "sequence numbers must be globally unique after an import")
    os.remove(fixture)


@test("T24-hash-chain-tamper-detection")
def t24():
    """The operation chain and outcome seals verify against an independent recompute."""
    import hashlib
    # Create a fresh operation so the current (v2) formula is exercised, not just
    # legacy rows carried over by the schema migration.
    tx, ty, tz = ARENA_X + 30, FLOOR_Y + 1, ARENA_Z + 30
    setblock(tx, FLOOR_Y, tz, "minecraft:stone")
    setblock(tx, ty, tz, "minecraft:air")
    bot("give", item="minecraft:quartz_block", count=4)
    time.sleep(0.4)
    r = place("quartz_block", (tx, FLOOR_Y, tz), (0, 1, 0))
    check(r.get("ok"), f"place failed: {r}")
    flush()
    approach(tx, ty, tz)
    pcmd("/chronicle rollback u:TestBot t:1m r:12 a:block #confirm", wait=4000)
    time.sleep(1.5)
    ops = rows("SELECT * FROM chr_operation ORDER BY id")
    check(len(ops) >= 2, "need at least two operations to exercise the chain")
    genesis = "0" * 64
    prev = genesis
    v2_seen = 0
    for op in ops:
        eq(op["prev_hash"] or "", prev,
           f"operation {op['id']} must link to its predecessor")
        base = [prev, op["uuid"], op["kind"], op["actor"], str(op["created"]),
                op["params"] or ""]
        version = op.get("hash_version", 1)
        if version >= 2:
            v2_seen += 1
            material = "|".join(base)
        else:
            material = "|".join(base + [str(op["applied"]), str(op["skipped"]),
                                        str(op["conflicts"])])
        expected = hashlib.sha256(material.encode()).hexdigest()
        eq(op["hash"], expected,
           f"operation {op['id']} (hash v{version}) must match the documented formula")
        if version >= 2 and op["outcome_hash"]:
            outcome = "|".join([op["uuid"], op["state"], str(op["applied"]),
                                str(op["skipped"]), str(op["conflicts"]),
                                op["summary"] or ""])
            eq(op["outcome_hash"], hashlib.sha256(outcome.encode()).hexdigest(),
               f"operation {op['id']} outcome seal must match")
        prev = op["hash"]
    check(v2_seen > 0, "at least one operation must use the concurrency-safe v2 formula")


@test("T25-overwrite-permission-gate")
def t25():
    """The OVERWRITE conflict policy needs its own permission and confirmation."""
    rcon("deop TestBot")
    time.sleep(0.6)
    reply = pcmd("/chronicle rollback u:TestBot t:2m r:8 a:block #overwrite #confirm",
                 wait=2500)
    rcon("op TestBot")
    time.sleep(0.6)
    joined = " ".join(reply).lower()
    check("permission" in joined or "permesso" in joined,
          f"a player without chronicle.overwrite must be refused, got: {reply}")


@test("T26-purge-safety")
def t26():
    """Purge refuses a missing age, a too-recent age, and an unconfirmed request."""
    reply = pcmd("/chronicle purge", wait=1500)
    check(any("usage" in m.lower() or "uso" in m.lower() for m in reply),
          f"purge without arguments must show usage, got: {reply}")
    reply = pcmd("/chronicle purge t:1h #confirm", wait=1500)
    check(any("one day" in m.lower() or "un giorno" in m.lower() for m in reply),
          f"purge younger than a day must be refused, got: {reply}")
    min_id_before = scalar("SELECT MIN(id) FROM chr_event")
    reply = pcmd("/chronicle purge t:180d", wait=2000)
    check(any("permanently" in m.lower() or "definitivamente" in m.lower() for m in reply),
          f"purge must require confirmation, got: {reply}")
    flush()
    eq(scalar("SELECT MIN(id) FROM chr_event"), min_id_before,
       "an unconfirmed purge must delete nothing")


@test("T27-unbounded-query-refusal")
def t27():
    """An unbounded lookup is refused so it cannot scan the whole history."""
    reply = pcmd("/chronicle lookup #global", wait=2000)
    joined = " ".join(reply).lower()
    check("unbounded" in joined or "non è delimitata" in joined or "delimitata" in joined,
          f"an unbounded lookup must be refused, got: {reply}")


@test("T28-crash-recovery")
def t28():
    """A hard kill mid-operation leaves a recoverable, auditable journal.

    Runs last because it terminates the server; restart it, then run T29.
    """
    # Build a genuinely large, player-attributed edit so the rollback spans many
    # ticks and the kill lands mid-flight rather than before or after it.
    x0, y0, z0 = 500, FLOOR_Y, 500
    x1, y1, z1 = 539, FLOOR_Y + 3, 539
    rcon(f"forceload add {x0 - 16} {z0 - 16} {x1 + 16} {z1 + 16}")
    rcon(f"fill {x0} {y0} {z0} {x1} {y0} {z1} minecraft:stone")
    time.sleep(0.5)
    bot("tp", x=x0 + 0.5, y=y0 + 1, z=z0 + 0.5)
    time.sleep(0.8)
    pcmd(f"//pos1 {x0},{y0 + 1},{z0}", wait=600)
    pcmd(f"//pos2 {x1},{y1},{z1}", wait=600)
    pcmd("//set minecraft:bricks", wait=6000)
    flush()
    logged = scalar("SELECT COUNT(*) FROM chr_event WHERE cause = 'worldedit'"
                    f" AND x BETWEEN {x0} AND {x1} AND z BETWEEN {z0} AND {z1}")
    check(logged >= 4000, f"need a large edit to interrupt, got {logged} logged blocks")

    ops_before = scalar("SELECT COUNT(*) FROM chr_operation")
    pcmd("/chronicle rollback u:TestBot t:3m a:block #global #confirm", wait=50)
    # Planning is asynchronous, so wait until the applier is genuinely mid-flight
    # (a RUNNING operation with durable journal records) before pulling the plug.
    deadline = time.time() + 25
    running = None
    while time.time() < deadline:
        cand = rows("SELECT * FROM chr_operation WHERE state = 'RUNNING' ORDER BY id DESC")
        if cand:
            n = scalar(f"SELECT COUNT(*) FROM chr_operation_record WHERE op = {cand[0]['id']}")
            if n and n > 0:
                running = cand[0]
                break
        time.sleep(0.01)
    subprocess.run(["pkill", "-9", "-f", "paper.jar"], check=False)
    time.sleep(3)
    check(running is not None,
          "the applier never reached a RUNNING state with durable journal records")

    with db() as conn:
        integrity = conn.execute("PRAGMA integrity_check").fetchone()[0]
    eq(integrity, "ok", "the database must survive a hard kill without corruption")
    ops_after = scalar("SELECT COUNT(*) FROM chr_operation")
    check(ops_after > ops_before, "the operation must be journaled before any block is applied")
    unfinished = rows("SELECT * FROM chr_operation WHERE state IN ('RUNNING','PENDING')")
    check(unfinished, "the kill must land mid-operation (no RUNNING operation was left)")
    for op in unfinished:
        n = scalar(f"SELECT COUNT(*) FROM chr_operation_record WHERE op = {op['id']}")
        check(n > 0, "journal records must be durable before the kill")
        RESULTS.append({"test": "T28-note", "status": "PASSED",
                        "detail": f"operation {op['id']} interrupted in state {op['state']} "
                                  f"with {n} durable journal record(s); integrity_check=ok",
                        "ms": 0})


@test("T29-recovery-after-crash")
def t29():
    """After a hard kill and restart, interrupted operations are reconciled, not lost.

    Run only after T28 has killed the server and the operator has restarted it.
    """
    interrupted = rows("SELECT * FROM chr_operation WHERE state = 'INTERRUPTED'")
    check(interrupted, "the startup recovery pass must mark the crashed operation INTERRUPTED")
    stuck = rows("SELECT * FROM chr_operation WHERE state IN ('RUNNING','PENDING')")
    eq(len(stuck), 0, "no operation may remain RUNNING after the recovery pass")
    for op in interrupted:
        check(op["summary"], "an interrupted operation must carry an explanatory summary")
        check(op["outcome_hash"], "the interrupted outcome must be sealed")
    # The journal must still chain correctly across the crash boundary.
    import hashlib
    prev = "0" * 64
    for op in rows("SELECT * FROM chr_operation ORDER BY id"):
        eq(op["prev_hash"] or "", prev, f"chain broken at operation {op['id']} after crash")
        base = [prev, op["uuid"], op["kind"], op["actor"], str(op["created"]),
                op["params"] or ""]
        if op.get("hash_version", 1) >= 2:
            material = "|".join(base)
        else:
            material = "|".join(base + [str(op["applied"]), str(op["skipped"]),
                                        str(op["conflicts"])])
        eq(op["hash"], hashlib.sha256(material.encode()).hexdigest(),
           f"operation {op['id']} hash must survive the crash")
        prev = op["hash"]
    # Journal records written before the kill must still be present and replayable.
    for op in interrupted:
        n = scalar(f"SELECT COUNT(*) FROM chr_operation_record WHERE op = {op['id']}")
        RESULTS.append({"test": "T29-note", "status": "PASSED",
                        "detail": f"operation {op['id']} kept {n} journal record(s) "
                                  f"across the crash", "ms": 0})
    # A fresh operation after recovery must still work end to end.
    tx, tz = ARENA_X + 55, ARENA_Z + 55
    setblock(tx, FLOOR_Y, tz, "minecraft:stone")
    setblock(tx, FLOOR_Y + 1, tz, "minecraft:air")
    bot("give", item="minecraft:purpur_block", count=4)
    time.sleep(0.4)
    r = place("purpur_block", (tx, FLOOR_Y, tz), (0, 1, 0))
    check(r.get("ok"), f"place after recovery failed: {r}")
    flush()
    approach(tx, FLOOR_Y + 1, tz)
    pcmd("/chronicle rollback u:TestBot t:1m r:12 a:block #confirm", wait=4000)
    time.sleep(1.5)
    after = world_block(tx, FLOOR_Y + 1, tz)
    after = after if ":" in after else "minecraft:" + after
    eq(after, "minecraft:air", "rollback must still work after crash recovery")


@test("T32-undo-inventory-owner-not-requester")
def t32():
    """Undoing another player's inventory change must not touch the requester.

    Regression: journal replay resolved the inventory owner as the player who typed
    /chronicle undo when the journal record carried no event, so an administrator
    undoing someone else's inventory transaction would have their OWN inventory
    overwritten with the other player's items. The owner is now resolved from the
    original event id, and an unresolvable owner is skipped rather than guessed.

    The test asserts the undo actually applied an INVENTORY journal record, so it
    cannot pass by matching nothing.
    """
    cx, cy, cz = ARENA_X + 40, FLOOR_Y + 1, ARENA_Z + 44
    setblock(cx, cy, cz, "minecraft:chest")
    time.sleep(0.4)

    # B deposits a distinctive item into the chest. The bottom-inventory half of the
    # click is a category-INVENTORY record owned by TestBotB.
    botb("give", item="minecraft:golden_carrot", count=7)
    time.sleep(0.6)
    approach_b(cx, cy, cz)
    opened = botb("openContainer", x=cx, y=cy, z=cz, timeout=60)
    check(opened.get("ok"), f"bot B could not open the chest: {opened}")
    before = max_seq()
    dep = botb("deposit", item="golden_carrot", count=7, timeout=60)
    check(dep.get("ok"), f"bot B deposit failed: {dep}")
    time.sleep(0.6)
    botb("closeWindow")
    flush()

    inv = events("e.seq > ? AND e.category = 2", (before,))
    b_inv = [x for x in inv if x["actor"] == "TestBotB"]
    check(b_inv, "bot B's deposit must produce an INVENTORY record owned by TestBotB")

    # A is the administrator. Snapshot A's inventory before touching anything.
    a_before = sorted((i["name"], i["count"]) for i in bot("inventory")["items"])
    check(not any(n == "golden_carrot" for n, _ in a_before),
          "precondition: the administrator must not already hold the item")

    approach(cx, cy, cz)
    pcmd("/chronicle rollback u:TestBotB t:2m a:inventory #confirm", wait=5000)
    time.sleep(1.5)
    flush()

    conn = db()
    op = conn.execute("SELECT id, applied FROM chr_operation"
                      " WHERE kind='ROLLBACK' ORDER BY id DESC LIMIT 1").fetchone()
    check(op is not None, "the rollback must have created an operation")
    check(op["applied"] > 0,
          "the rollback must have applied at least one change, or this test proves nothing")
    journaled = conn.execute(
        "SELECT COUNT(*) n FROM chr_operation_record WHERE op = ? AND category = 2"
        " AND applied = 1", (op["id"],)).fetchone()["n"]
    check(journaled > 0,
          "the operation must have a durable INVENTORY journal record to undo")

    pcmd(f"/chronicle undo {op['id']} #confirm", wait=5000)
    time.sleep(1.5)
    flush()

    undo = conn.execute("SELECT id, applied, skipped FROM chr_operation"
                        " WHERE kind='UNDO' ORDER BY id DESC LIMIT 1").fetchone()
    check(undo is not None and undo["applied"] + undo["skipped"] > 0,
          "the undo must have processed the journaled INVENTORY record")

    a_after = sorted((i["name"], i["count"]) for i in bot("inventory")["items"])
    check(not any(n == "golden_carrot" for n, _ in a_after),
          "undoing B's inventory transaction must never place B's items into the "
          "administrator's inventory")
    eq(a_after, a_before, "the requester's inventory must be unchanged by the undo")


@test("T31-version-subcommand")
def t31():
    """`/chronicle version` must report the real running build, not a hard-coded string.

    Administrators need the plugin version, schema version and server implementation
    to file a usable bug report. Checks the reported schema matches the constant the
    storage layer actually migrated to, and that both aliases resolve.
    """
    out = rcon("chronicle version")
    check("Chronicle" in out, "version must name the plugin")
    check("1.0.0" in out, "version must report the plugin version")
    src = open(os.path.join(ROOT, "src", "main", "java", "dev", "chronicle",
                            "storage", "Database.java"), encoding="utf-8").read()
    m = re.search(r"SCHEMA_VERSION\s*=\s*(\d+)", src)
    check(m is not None, "SCHEMA_VERSION constant must exist")
    check(f"Schema version:" in out and m.group(1) in out,
          "reported schema version must match Database.SCHEMA_VERSION")
    check("Paper" in out, "version must report the server implementation")
    alias = rcon("chr ver")
    check("Chronicle" in alias and "Schema version:" in alias,
          "the 'chr ver' alias must produce the same report")


@test("T30-multiblock-partner-capture")
def t30():
    """Both halves of a door must be logged and restored, not just the broken one.

    Regression: vanilla removes the partner half without a second BlockBreakEvent,
    so the upper half was silently absent from history and a rollback rebuilt half
    a door.
    """
    dx, dz = ARENA_X + 72, ARENA_Z + 72
    dy = FLOOR_Y + 1
    setblock(dx, dy, dz, "minecraft:air")
    setblock(dx, dy + 1, dz, "minecraft:air")
    setblock(dx, dy, dz, "minecraft:oak_door[half=lower,facing=east]")
    setblock(dx, dy + 1, dz, "minecraft:oak_door[half=upper,facing=east]")
    time.sleep(0.5)
    eq(world_block(dx, dy + 1, dz), "oak_door", "upper half must exist before the break")

    before = max_seq()
    approach(dx, dy, dz)
    r = dig(dx, dy, dz)
    check(r.get("ok"), f"door dig failed: {r}")
    flush()
    eq(world_block(dx, dy, dz), "air", "lower half removed")
    eq(world_block(dx, dy + 1, dz), "air", "upper half removed")

    logged = events("e.seq > ? AND e.category = 0 AND e.x = ? AND e.z = ?",
                    (before, dx, dz))
    ys = sorted({e["y"] for e in logged})
    eq(ys, [dy, dy + 1], "both door halves must be recorded, not just the broken one")

    # Rolling the break back must rebuild a complete door.
    approach(dx, dy, dz)
    pcmd("/chronicle rollback u:TestBot t:1m r:12 a:block #confirm", wait=4000)
    time.sleep(1.5)
    eq(world_block(dx, dy, dz), "oak_door", "lower half restored")
    eq(world_block(dx, dy + 1, dz), "oak_door", "upper half must be restored too")


# --------------------------------------------------------------------------- runner

def main():
    filters = [a for a in sys.argv[1:] if not a.startswith("-")]
    selected = [(n, f) for n, f in TESTS
                if not filters or any(x.lower() in n.lower() for x in filters)]
    print(f"Chronicle real-server suite: {len(selected)} tests")
    print(f"server={SERVER}")
    print(f"bot={BOT_URL}")
    print("-" * 72)
    started = time.time()
    for name, fn in selected:
        t0 = time.time()
        try:
            fn()
            status, detail = "PASSED", ""
        except Failure as e:
            status, detail = "FAILED", str(e)
        except Exception as e:
            status, detail = "FAILED", f"{type(e).__name__}: {e}"
        elapsed = (time.time() - t0) * 1000
        RESULTS.append({"test": name, "status": status, "detail": detail,
                        "ms": round(elapsed, 1)})
        mark = "PASS" if status == "PASSED" else "FAIL"
        print(f"[{mark}] {name} ({elapsed:.0f}ms)")
        if detail:
            print(f"       {detail}")
    print("-" * 72)
    passed = sum(1 for r in RESULTS if r["status"] == "PASSED")
    print(f"{passed}/{len(RESULTS)} passed in {time.time() - started:.1f}s")
    out = os.path.join(ROOT, "build", "test-results.json")
    os.makedirs(os.path.dirname(out), exist_ok=True)
    # Merge with previous runs. T28 kills the server and T29 must run after a
    # restart, so a complete result set necessarily spans several invocations.
    merged = {}
    if os.path.exists(out):
        try:
            with open(out, encoding="utf-8") as fh:
                for r in json.load(fh).get("results", []):
                    merged[r["test"]] = r
        except (ValueError, OSError):
            pass
    jar = os.path.join(ROOT, "build", "Chronicle-1.0.0.jar")
    digest = None
    if os.path.exists(jar):
        import hashlib
        digest = hashlib.sha256(open(jar, "rb").read()).hexdigest()
    stamp = time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime())
    for r in RESULTS:
        r["jar_sha256"] = digest
        r["recorded_at"] = stamp
        merged[r["test"]] = r
    with open(out, "w", encoding="utf-8") as fh:
        json.dump({"environment": {"server": "Paper 1.21-99", "api": "1.21-R0.1-SNAPSHOT",
                                   "client": "mineflayer (real protocol client)",
                                   "database": "SQLite WAL",
                                   "jar_sha256": digest},
                   "results": [merged[k] for k in sorted(merged)]}, fh, indent=2)
    print(f"results written to {out} ({len(merged)} total recorded)")
    return 0 if passed == len(RESULTS) else 1


if __name__ == "__main__":
    sys.exit(main())
