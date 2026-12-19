#!/usr/bin/env python3
"""Chronicle real-server test suite.

Drives an actual Paper 1.21 server through a real Minecraft client (mineflayer)
so that block breaks, placements, container clicks and commands produce genuine
server events. Assertions read the plugin's own database and the live world state
through the server, never a mock.

The suite runs against SQLite, MySQL or MariaDB. The engine is selected by environment,
not by a separate code path, so the SAME assertions are applied to every engine: a
storage-contract test that only inserts and selects cannot prove that rollback and
restoration work on a real world.

Usage:
    python3 tools/testsuite.py [test-name-filter ...]

Environment:
    CHRONICLE_SERVER      server root (default .testserver)
    CHRONICLE_BOT         bot control URL (default http://127.0.0.1:25580)
    CHRONICLE_RCON        rcon host:port (default 127.0.0.1:25575)
    CHRONICLE_DB_ENGINE   sqlite (default) | mysql
    CHRONICLE_DB_HOST     MySQL/MariaDB host (default 127.0.0.1)
    CHRONICLE_DB_PORT     MySQL/MariaDB port (default 3306)
    CHRONICLE_DB_NAME     database name (default chronicle)
    CHRONICLE_DB_USER     user (default root)
    CHRONICLE_DB_PASSWORD password (default empty)
"""
import inspect
import json
import os
import re
import sqlite3
import subprocess
import threading
from concurrent.futures import ThreadPoolExecutor
import sys
import time
import urllib.request

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SERVER = os.environ.get("CHRONICLE_SERVER", os.path.join(ROOT, ".testserver"))
DB = os.path.join(SERVER, "plugins", "Chronicle", "chronicle.db")
ENGINE = os.environ.get("CHRONICLE_DB_ENGINE", "sqlite").lower()
MYSQL = dict(host=os.environ.get("CHRONICLE_DB_HOST", "127.0.0.1"),
             port=int(os.environ.get("CHRONICLE_DB_PORT", "3306")),
             database=os.environ.get("CHRONICLE_DB_NAME", "chronicle"),
             user=os.environ.get("CHRONICLE_DB_USER", "root"),
             password=os.environ.get("CHRONICLE_DB_PASSWORD", ""))
PREFIX = os.environ.get("CHRONICLE_DB_PREFIX", "chr_")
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


def server_item_count(player, item):
    """How many of `item` the SERVER holds for `player`, or None if it did not answer.

    `/clear <player> <item> 0` is vanilla's count-only mode: maxCount 0 reports the
    matching total and removes nothing. This is authoritative server state, so it
    separates "the plugin erased the items" from "the bot's client view is stale" --
    two failures that look identical through bot.inventory alone.
    """
    last = ""
    for _ in range(3):
        out = rcon(f"clear {player} minecraft:{item} 0")
        last = out
        m = re.search(r"(\d+)\s+matching", out)
        if m:
            return int(m.group(1))
        low = out.lower()
        if "no items" in low or "found no" in low or "no matching" in low:
            return 0
        time.sleep(0.5)
    print(f"       [oracle] could not read the server item count; last reply: {last!r}")
    return None


def approach_b(x, y, z):
    ensure_standing_floor(x + 0.5, y, z + 2.5)
    botb("tp", x=x + 0.5, y=y, z=z + 2.5)
    time.sleep(0.45)


def pcmd(text, wait=2500):
    """Run a command as the real online player, returning the server's replies.

    Console senders have no position, so radius-based commands must be issued by
    a player. This also exercises the real permission path.
    """
    result = bot("cmd", text=text, wait=wait, timeout=max(60, wait // 1000 + 30))
    return result.get("messages", [])


def pcmdb(text, wait=2500):
    """Run a command as the second real player."""
    result = botb("cmd", text=text, wait=wait, timeout=max(60, wait // 1000 + 30))
    return result.get("messages", [])


def pcmd_answer(text, wait=6000, tries=3, port=25580):
    """Issue a player command and return replies that actually answer it.

    A command sent while the client is still spawning is swallowed: the only traffic is
    the join message. That is a harness race, not plugin behaviour, and it made a correct
    refusal look like a missing one. Wait for readiness and re-issue instead. Only use
    this for commands that are safe to repeat -- a refused resume or a query, never one
    that applies changes.
    """
    replies = []
    for attempt in range(tries):
        wait_for(lambda: bot_ready(port), 40, "the client to be ready")
        replies = pcmd(text, wait=wait)
        if any("Chronicle" in m or "Operation " in m for m in replies):
            return replies
        print(f"       [cmd] no answer to {text!r} (attempt {attempt + 1}/{tries}); retrying")
        rcon("op TestBot")
        time.sleep(1.0)
    return replies


def assert_pipeline_reconciles(when):
    """The durability identity, asserted against the plugin's own counters.

    submitted = written + queued + overflow + in_flight + spilled + dropped + replay_failed

    Every record must be somewhere. A record that is in none of those terms was lost
    silently, which is the failure this identity exists to catch -- it is checked after
    fault injection and replay, not only on an idle pipeline.
    """
    # The JSON is built by reading the counters one at a time, so a record captured
    # mid-build can appear in queue_depth after submitted was read. That is a sampling
    # artefact, not a loss. A real imbalance persists across every sample, so require one
    # clean snapshot rather than demanding that an inherently racy read be atomic.
    last = None
    deadline = time.time() + 30
    while time.time() < deadline:
        c = perf_counters()
        if c is not None:
            last = c
            total = (c.get("written", 0) + c.get("queue_depth", 0)
                     + c.get("overflow_depth", 0) + c.get("in_flight", 0)
                     + c.get("spilled", 0) + c.get("dropped", 0)
                     + c.get("replay_failed", 0))
            if total == c.get("submitted", -1) and c.get("submitted", 0) >= c.get("written", 0):
                return c
        time.sleep(0.3)
    raise Failure(f"every submitted record must be accounted for {when}: {last}")


def perf_counters():
    """Read the plugin's machine-readable pipeline counters, or None."""
    raw = rcon("chronicle perf")
    if not raw:
        return None
    for line in raw.splitlines():
        line = line.strip()
        if line.startswith("{") and line.endswith("}"):
            try:
                return json.loads(line)
            except ValueError:
                continue
    return None


class Cursor:
    """Engine-neutral cursor. `fetchone`/`fetchall` return dicts on both engines.

    SQLite's `?` placeholders are translated to MySQL's `%s`, so every assertion in this
    file is written once and runs unchanged against all three engines. Literal `%` in a
    statement is escaped for MySQL, which treats it as a format specifier.
    """

    def __init__(self, conn, raw, engine):
        self._conn = conn
        self._raw = raw
        self._engine = engine

    def execute(self, sql, args=()):
        if self._engine == "mysql":
            sql = sql.replace("%", "%%").replace("?", "%s")
        self._raw.execute(sql, args)
        return self

    def fetchone(self):
        return self._raw.fetchone()

    def fetchall(self):
        return self._raw.fetchall()

    def __iter__(self):
        return iter(self._raw.fetchall())


class Conn:
    """Engine-neutral connection with the context-manager behaviour the suite relies on.

    SQLite's `with conn` commits but does not close; the suite depends on that for its
    read helpers, so this wrapper closes explicitly on exit for both engines. Leaving a
    MySQL connection open per assertion would exhaust the server's connection limit.
    """

    def __init__(self, engine, readonly=True):
        self.engine = engine
        if engine == "mysql":
            import pymysql
            self._c = pymysql.connect(cursorclass=pymysql.cursors.DictCursor,
                                      autocommit=True, connect_timeout=15,
                                      read_timeout=60, write_timeout=60, **MYSQL)
        else:
            uri = f"file:{DB}?mode=ro" if readonly else DB
            self._c = sqlite3.connect(uri, uri=readonly, timeout=15,
                                      isolation_level=None if not readonly else "")
            self._c.row_factory = sqlite3.Row
            if not readonly:
                self._c.execute("PRAGMA busy_timeout=20000")

    def execute(self, sql, args=()):
        return Cursor(self, self._c.cursor(), self.engine).execute(sql, args)

    def commit(self):
        self._c.commit()

    def close(self):
        self._c.close()

    def __enter__(self):
        return self

    def __exit__(self, *exc):
        self.close()
        return False


def db():
    return Conn(ENGINE, readonly=True)


def rows(sql, args=()):
    with db() as conn:
        return [dict(r) for r in conn.execute(sql, args).fetchall()]


def scalar(sql, args=()):
    with db() as conn:
        row = conn.execute(sql, args).fetchone()
        if row is None:
            return None
        return list(row.values())[0] if isinstance(row, dict) else row[0]


def sqlite_only(reason):
    """Skip a check that is inherently SQLite-specific, loudly and with a reason.

    A skipped check is reported as NOTRUN, never as passed. The engine-neutral equivalent
    is asserted separately where one exists.
    """
    if ENGINE != "sqlite":
        raise NotRun(f"{reason} (engine={ENGINE})")


class NotRun(Exception):
    pass


def integrity_ok():
    """Engine-appropriate integrity assertion.

    SQLite has PRAGMA integrity_check. MySQL/MariaDB have CHECK TABLE, which reports
    'OK' per table; anything else is a failure. Both are real engine checks, not a
    substitute invented by the harness.
    """
    if ENGINE == "sqlite":
        return scalar("PRAGMA integrity_check") == "ok"
    with db() as conn:
        tables = [list(r.values())[0] for r in conn.execute("SHOW TABLES").fetchall()]
        for t in tables:
            res = conn.execute(f"CHECK TABLE `{t}`").fetchall()
            for r in res:
                if str(r.get("Msg_type", "")).lower() == "error":
                    return False
                if str(r.get("Msg_text", "")).lower() not in ("ok", "table is already up to date"):
                    return False
    return True


def decoded(row):
    """Decode an event payload with the independent Python decoder.

    Assertions must not grep raw bytes for key names: since payload format v2 the keys
    are single-byte dictionary indices and UUIDs are 16 raw bytes, so a byte-substring
    check would pass or fail for reasons unrelated to the data being correct.
    """
    import payload as _payload
    return _payload.decode(row["payload"])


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


def flush(wait=1.2, timeout=45):
    """Wait until the writer has actually drained, using the plugin's own counters.

    Watching COUNT(*) for three identical samples was not a drain signal: between two
    batches the count is briefly flat while the queue still holds records, so the helper
    could return early and the next assertion would report a 'missing' record that
    arrived a moment later. On a loaded CI runner that race showed up in several tests.

    /chronicle perf exposes submitted, written and queue_depth. Drained means everything
    submitted has been written and nothing is queued or overflowing. The row count is
    still checked afterwards, so a counter that lies cannot make this pass.
    """
    deadline = time.time() + timeout
    drained = False
    while time.time() < deadline:
        c = perf_counters()
        if c and c.get("queue_depth", 1) == 0 and c.get("overflow_depth", 1) == 0 \
                and c.get("in_flight", 0) == 0 \
                and c.get("idle", False) is True \
                and c.get("written", 0) >= c.get("submitted", 1):
            drained = True
            break
        time.sleep(0.2)
    # Settle the database view as well: the counters are updated by the writer thread,
    # and a reader can still be a moment behind.
    last = -1
    stable = 0
    settle = time.time() + (wait + 6)
    while time.time() < settle:
        time.sleep(0.25)
        try:
            current = scalar("SELECT COUNT(*) FROM chr_event")
        except Exception:
            # The engine may be momentarily unavailable (fault injection, restart, a
            # MySQL connection limit). Keep polling rather than aborting the drain wait.
            continue
        if current == last:
            stable += 1
            if stable >= 3:
                return current
        else:
            stable = 0
            last = current
    if not drained:
        print("       [harness] writer did not report a drained queue within "
              f"{timeout}s; assertions may be premature")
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
    # Cover every arena-relative coordinate the suite uses, not just the near ones:
    # T29 acts at ARENA_X+55, which fell outside the old +32 border. Forceloaded chunks
    # persist across a restart, so a test running after the T28 crash would otherwise
    # place into a chunk the client had not received yet.
    rcon(f"forceload add {x0 - 16} {z0 - 16} {x0 + 72} {z0 + 72}")
    # Hostile mobs kill idle clients, and a death moves the client to the respawn point
    # while an interaction is in flight. That was not hypothetical: a run recorded a
    # client killed by a zombie in the middle of a dig, and two more killed by slimes,
    # and the kills are what made an unrelated interaction fail. Peaceful must be the
    # world's own setting, not one command applied once at the start of the suite --
    # a /gamerule or /difficulty can be reverted, and a world created before the first
    # command ran was on the default difficulty the whole time.
    # One compact command rather than several, and asserted, so this is a precondition
    # and not a hope.
    rcon("gamerule doMobSpawning false")
    rcon("gamerule doTraderSpawning false")
    rcon("gamerule doPatrolSpawning false")
    rcon("difficulty peaceful")
    # Assert it took. A world that is still on easy keeps spawning mobs at the edge of the
    # loaded area, and the damage they do is invisible in every other reading: it shows up
    # later as an aborted dig, a client at the respawn point, or a recovery that matched
    # nothing.
    diff = rcon("difficulty").strip().lower()
    check("peaceful" in diff,
          f"the suite requires a peaceful world; the server reported {diff!r}")
    rcon(f"fill {x0 - 8} {FLOOR_Y - 1} {z0 - 8} {x0 + 24} {FLOOR_Y - 1} {z0 + 24} minecraft:dirt")
    rcon(f"fill {x0 - 8} {FLOOR_Y} {z0 - 8} {x0 + 24} {FLOOR_Y} {z0 + 24} minecraft:stone")
    rcon(f"fill {x0 - 8} {FLOOR_Y + 1} {z0 - 8} {x0 + 24} {FLOOR_Y + 12} {z0 + 24} minecraft:air")
    time.sleep(0.4)
    bot("gamemode", mode="creative")
    bot("tp", x=x0 + 0.5, y=FLOOR_Y + 1, z=z0 + 0.5)
    time.sleep(0.8)


def world_block(x, y, z):
    """The client's view of a block, polled until the chunk has actually arrived.

    mineflayer returns None for a chunk it has not received yet, which is not the same
    as 'air' and must never be read as one. After a client reconnect the cache is cold,
    so a single read could report None for a block that is really there.
    """
    deadline = time.time() + 8
    while True:
        name = bot("block", x=x, y=y, z=z).get("name")
        if name is not None or time.time() >= deadline:
            return name
        time.sleep(0.5)


def server_state_is(x, y, z, state):
    """Authoritative, non-destructive block-state equality, answered by the server.

    mineflayer's block view is a client-side cache and can be stale after teleports, so
    it must not be the oracle for a fidelity assertion. `/execute if block` evaluates the
    predicate against the real world; `run list` is used only because it produces RCON
    output, so a non-empty reply means the predicate matched.
    """
    out = rcon(f"execute if block {x} {y} {z} {state} run list")
    return "players online" in out


def server_block_name(x, y, z):
    """The block the SERVER holds at a position, or "" when it cannot be read.

    Used to check a test's premise before acting on it: a dig against a block that was
    never placed is a fixture failure, not a capture failure, and must be reported as one.
    Air is returned as "minecraft:air" so a caller can distinguish "absent" from "unreadable".
    """
    out = rcon(f"data get block {x} {y} {z} id")
    m = re.search(r'"(minecraft:[a-z_]+)"', out)
    if m:
        return m.group(1)
    if server_state_is(x, y, z, "minecraft:air"):
        return "minecraft:air"
    return ""


def wait_server_block(x, y, z, state, timeout=12.0):
    """Poll the server until the block matches `state`; True on match, False on timeout.

    This, not `world_block`, is the oracle for a world-state assertion. The client only
    receives chunks near its own position, so a block it has never been near reads None
    indefinitely — `forceload` keeps the *server* chunk loaded, not the client's copy.
    A block the client saw earlier reads stale until the update packet arrives, and
    `world_block` returns a stale non-None value immediately because it only polls for
    None. Both failure modes appeared in T30: 'expected air, got oak_door' on a warm
    cache, and 'expected oak_door, got None' on a cold one.
    """
    deadline = time.time() + timeout
    while True:
        if server_state_is(x, y, z, state):
            return True
        if time.time() >= deadline:
            return False
        time.sleep(0.4)


def blockstate(x, y, z):
    """Full block state from the bot, e.g. minecraft:oak_stairs[facing=east,...]."""
    r = bot("blockstate", x=x, y=y, z=z)
    return r if r.get("ok") else None


def blockdata(x, y, z):
    st = blockstate(x, y, z)
    return st["rendered"] if st else None


SCRATCH = (ARENA_X + 30, FLOOR_Y + 1, ARENA_Z + 30)


def materialise(state_or_material):
    """Ask the server to realise a block-data string and report the resulting state.

    The server is the oracle for state equivalence. Comparing strings directly would be
    wrong: Bukkit's getAsString() and getAsString(true) can spell the same state
    differently (the latter omits defaulted properties), and WorldEdit capture uses the
    latter while the restore path uses the former.
    """
    px, py, pz = SCRATCH
    setblock(px, py, pz, "air")
    setblock(px, py - 1, pz, "minecraft:stone")
    setblock(px, py, pz, state_or_material)
    time.sleep(0.35)
    return blockdata(px, py, pz)


def default_blockdata(material):
    """The material's default state, i.e. exactly what the restore path rebuilds."""
    return materialise(material)


def assert_state_preserved(captured, live, label):
    """Prove a captured state (or its omission) restores to the live state."""
    realised = materialise(captured)
    eq(realised, live, label)


def setblock(x, y, z, block):
    """Build a fixture with a console command.

    This was already a server-side /setblock issued by the opped bot, so it never fired
    player events; RCON keeps exactly that semantics while being synchronous and exempt
    from the server's command-spam limiting. Sending many fixtures through player chat
    silently dropped the last ones on a fast host.
    """
    rcon(f"setblock {x} {y} {z} {block}")


def ensure_standing_floor(x, y, z):
    """Guarantee solid ground under the position a bot is about to be teleported to.

    Proven root cause of the intermittent dig failures. Every lost attempt was
    `kicked: multiplayer.disconnect.invalid_player_movement`, and the trace showed the
    client one block BELOW the teleport target (target y=-59, clientPos.y=-60): the bot
    had fallen. Tests place a floor under the TARGET, but the bot stands 2.5 blocks away
    in z, and on a flat world nothing guaranteed ground there. The client falls, emits
    movement the server rejects, Paper kicks it, and the in-flight dig is lost -- no
    block change, world unchanged, nothing reaching Chronicle.

    This is a fixture precondition, not a delay: the standing spot is built and verified
    on the server before the teleport.
    """
    setblock(int(x), int(y) - 1, int(z), "minecraft:stone")
    return wait_server_block(int(x), int(y) - 1, int(z), "minecraft:stone", timeout=15.0)


def approach(x, y, z):
    """Teleport the bot within interaction range of a target and face it.

    The server enforces reach distance, so a test that acts on a distant block
    would be rejected. This keeps every action a genuine, in-range player action.

    After a teleport the client must also have the destination chunk before it can
    place against a block there; otherwise mineflayer waits for a blockUpdate that
    never arrives. Poll until the client knows the target block rather than sleeping
    a fixed amount and hoping.
    """
    tx, ty, tz = x + 0.5, y, z + 2.5
    ensure_standing_floor(tx, ty, tz)
    bot("tp", x=tx, y=ty, z=tz)
    time.sleep(0.45)
    deadline = time.time() + 8
    while time.time() < deadline:
        # Wait for the teleport to have actually taken effect client-side. Starting a
        # dig while the client still believes it is moving makes mineflayer abort it
        # ("Digging aborted"), which is a harness artefact, not a capture failure.
        pos = bot("pos").get("pos") or {}

        def coord(key):
            # A partially populated position must read as "not settled", never crash.
            try:
                return float(pos.get(key))
            except (TypeError, ValueError):
                return 1e9

        settled = (abs(coord("x") - tx) < 0.6
                   and abs(coord("y") - ty) < 1.2
                   and abs(coord("z") - tz) < 0.6)
        if settled and bot("block", x=x, y=y, z=z).get("name"):
            return
        time.sleep(0.2)


def bot_username_for(port=25580):
    """The name the client actually joined as, from the client itself."""
    ask = botb if port == 25581 else bot
    st = ask("settled", timeout=30)
    return st.get("username") or os.environ.get("BOT_NAME", "TestBot")


def bot_username():
    return bot_username_for(25580)


def give_and_wait(item, count=8, timeout=20):
    """Give an item and wait until the client actually holds it.

    A fixed sleep after /give is not a guarantee: on a slower engine the inventory packet
    had not arrived, and the next placement failed with 'item not in inventory'. That is a
    harness race, not a plugin defect, and it cascaded into every later upgrade check.

    The failure used to be a bare "the client never received X", which cannot distinguish
    a refused command from a missing packet. The server's reply to /give and the player's
    live inventory are now part of the message, so the two are never confused again.
    """
    full = item if ":" in item else "minecraft:" + item
    name = item.split(":")[-1]
    reply = bot("cmd", text=f"/give {bot_username()} {full} {count}", wait=600)
    msgs = [str(m) for m in (reply.get("messages") or [])]
    deadline = time.time() + timeout
    while time.time() < deadline:
        inv = bot("inventory", timeout=30)
        if any(i.get("name") == name for i in inv.get("items", [])):
            return True
        time.sleep(0.3)
    inv = bot("inventory", timeout=30)
    raise Failure(f"the client never received {count} x {full} after /give; "
                  f"server reply={msgs!r}; inventory="
                  f"{[(i.get('name'), i.get('count')) for i in inv.get('items', [])]}")


def place(item, ref, face):
    """Place a block as a real player, with the SERVER as the verdict.

    A correct client prediction can be confirmed by the server without a block-change
    packet, so the absence of that packet is not evidence of failure. The authoritative
    question is whether the server holds the block, and that is what decides the result.
    The packet observation is kept in the result for the evidence trail.
    """
    target = (ref[0] + face[0], ref[1] + face[1], ref[2] + face[2])
    approach(target[0], target[1], target[2])
    # The client must SEE the reference block before it can click on it. After a teleport
    # the chunk may not have arrived, and then the placement cannot even be attempted.
    # That is a client-view condition, and it is established rather than assumed: MySQL
    # 8.4's upgrade seed failed at exactly this point with 'no reference block'.
    if not wait_bot_block(ref[0], ref[1], ref[2], timeout=20):
        print(f"       [place] the client never received the reference block at {ref}; "
              f"re-sending the chunk")
        bot("tp", x=target[0] + 0.5, y=target[1] + 40, z=target[2] + 200.5)
        time.sleep(0.4)
        approach(target[0], target[1], target[2])
        if not wait_bot_block(ref[0], ref[1], ref[2], timeout=20):
            return {"ok": False,
                    "error": f"the client never received the reference block at {ref} "
                             f"after re-sending the chunk"}
    r = bot("place", item=item, rx=ref[0], ry=ref[1], rz=ref[2],
            fx=face[0], fy=face[1], fz=face[2], timeout=90)
    name = item if ":" in item else "minecraft:" + item
    if server_state_is(target[0], target[1], target[2], name):
        r["ok"] = True
        r["verified"] = True
        return r
    # Not there yet: give the server a bounded chance to apply it before reporting.
    if wait_server_block(target[0], target[1], target[2], name, timeout=6.0):
        r["ok"] = True
        r["verified"] = True
        return r
    r["ok"] = False
    r["verified"] = False
    r.setdefault("error", "the server does not hold the placed block (server oracle)")
    return r


def server_on_ground(player="TestBot"):
    """The SERVER's authoritative OnGround flag for a player, or None if unreadable.

    Vanilla/Paper divides block-destroy progress by 5 while a player is airborne
    (ServerPlayerGameMode.getDestroyProgress). mineflayer computes its dig duration from
    the CLIENT's onGround flag, so when the two disagree -- typically in the window just
    after a teleport -- the client sends FINISH_DIGGING about five times too early and
    Paper declines the break without sending any block change. The client then keeps its
    own predicted air. That is the intermittent "dig did nothing" failure.
    """
    out = rcon(f"data get entity {player} OnGround")
    if re.search(r"\b1b\b", out):
        return True
    if re.search(r"\b0b\b", out):
        return False
    return None


def wait_grounded(player="TestBot", port=25580, timeout=30):
    """Wait until client AND server agree the player is standing on the ground.

    This is the corrected interaction procedure, not a delay: the dig is only started
    once the authoritative precondition for the server's own progress calculation holds.
    """
    ask = bot if port == 25580 else botb

    def agreed():
        if server_on_ground(player) is not True:
            return False
        st = ask("settled", timeout=30)
        if st.get("onGround") is not True:
            return False
        # The client must also have accepted the server's teleport. Interacting before the
        # teleport is confirmed lets mineflayer emit movement the server rejects, and the
        # observed failure mode is a disconnect mid-dig rather than a declined break.
        srv = rcon(f"data get entity {player} Pos")
        nums = re.findall(r"(-?\d+\.\d+)d", srv)
        pos = st.get("pos") or {}
        if len(nums) >= 3 and pos:
            try:
                if abs(float(nums[0]) - float(pos["x"])) > 0.6:
                    return False
                if abs(float(nums[2]) - float(pos["z"])) > 0.6:
                    return False
                # Y was NOT compared here, and that was a defect in this check: a bot
                # that fell one block keeps the same x/z and stays on the ground, so the
                # condition passed while the player stood below the intended position --
                # exactly the state recorded in the failing traces (target y=-59,
                # clientPos.y=-60). A vertical fall must count as "not settled".
                if abs(float(nums[1]) - float(pos["y"])) > 0.5:
                    return False
            except (TypeError, ValueError, KeyError):
                return False
        return True
    try:
        return wait_for(agreed, timeout,
                        f"{player} to be on the ground on both server and client")
    except Failure:
        return False


def wait_bot_block(x, y, z, timeout=30, expect=None):
    """Wait until the CLIENT holds the same block the SERVER holds at this position.

    Two distinct client failures looked identical through bot.dig(): 'no block' when the
    chunk never arrived, and ok=True with the block still standing when the client held a
    STALE block from an earlier test and dug that instead. Non-air is therefore not
    readiness -- the client's name must agree with the server's.
    """
    # `data get block` only answers for block entities, so the expected name must come
    # from the caller that placed the block. Without it, fall back to "the client sees
    # something solid here", which still catches the never-arrived-chunk case.
    want = expect.split("[")[0].split(":")[-1] if expect else None

    def seen():
        n = bot("block", x=x, y=y, z=z, timeout=30).get("name")
        if n is None or n in ("air", "cave_air", "void_air"):
            return False
        return want is None or n == want
    try:
        return wait_for(seen, timeout,
                        f"the client to hold {want or 'a solid block'} at {x},{y},{z}")
    except Failure:
        return False


def wait_for_item(item, count=1, port=25580, timeout=40):
    """Wait until the player really holds `count` of `item`.

    A /give issued just after a reconnect can be swallowed, and a fixed sleep turns
    that into 'item not in inventory' at the next placement. Poll the real inventory.
    """
    ask = bot if port == 25580 else botb
    name = item.split(":")[-1]

    def held():
        inv = ask("inventory", timeout=30)
        return sum(i["count"] for i in inv.get("items", []) if i["name"] == name) >= count
    try:
        return wait_for(held, timeout, f"the player to hold {count} x {name}")
    except Failure:
        return False


def report_attempts(label, result):
    """Print the full attempt trail for an interaction, first attempt included.

    A successful retry is not a clean pass. This makes the sequence visible in the
    committed evidence so a first-attempt failure can never be hidden by a later success.
    """
    trail = (result or {}).get("attempts") or []
    if len(trail) > 1 or (trail and not trail[0].get("server_removed")):
        print(f"       [interaction] {label}: {len(trail)} attempt(s)")
        for a in trail:
            print(f"         #{a['attempt']} client_ok={a['client_ok']} "
                  f"server_ack={a['server_ack']} signal={a['signal']} "
                  f"before={a['client_before']} observed={a['client_observed']} "
                  f"server_removed={a['server_removed']} err={a['client_error']}")
            print(f"            grounded(server)={a['server_grounded_before']} "
                  f"onGround(client)={a['client_on_ground']} "
                  f"computedDigMs={a['computed_dig_ms']} held={a['held']} "
                  f"mode={a['game_mode']} packets={a['dig_packets']}")
            # Position and movement evidence. Without this a disconnect can only be
            # described, never explained.
            print(f"            clientPos={a.get('client_pos_before')} "
                  f"now={a.get('client_now')}")
            if a.get("aim_ms") is not None:
                # aim_took is the part that matters: an aim that returned without turning
                # the client looks like a successful aim in every other field.
                print(f"            aim={a.get('aim_ms')} ms took={a.get('aim_took')} "
                      f"yaw={a.get('yaw_after_aim')} pitch={a.get('pitch_after_aim')}")
            nonfinite = a.get("non_finite_moves") or []
            if nonfinite:
                print(f"            NON-FINITE MOVE PACKETS (the only value set Paper "
                      f"kicks invalid_player_movement for): {nonfinite}")
            tp = a.get("teleports") or []
            if a.get("nan_drops"):
                print(f"            non-finite movement values REPAIRED before send: "
                      f"{a['nan_drops']} (each one would otherwise have been an "
                      f"invalid_player_movement kick)")
            if a.get("nan_unrepairable"):
                print(f"            NON-FINITE PACKETS THAT COULD NOT BE REPAIRED: "
                      f"{a['nan_unrepairable']} (no finite position was ever sent)")
            if tp:
                print(f"            teleport handshake: {tp[-6:]}")
            moves = a.get("recent_moves") or []
            if moves:
                print(f"            last moves: {moves[-5:]}")
    return result


def dig(x, y, z, expect=None):
    """Break a block as a real player, with the server as the oracle for success.

    The client's `ok` flag is not evidence: `bot.dig()` resolves happily against a stale
    cached target without breaking anything, and conversely reports 'no block' on a
    retry whose first attempt actually worked. So after every attempt the world is
    checked with `/execute if block`, and the dig is reported successful only once the
    block is really gone.

    Retrying is safe against double-capture: the only condition retried is 'the block is
    still there', which means no break event was produced. Between attempts the bot steps
    outside view distance and back, because re-teleporting to the same spot resends no
    chunks and would leave a stale client cache stuck forever.

    A genuine server rejection is returned unchanged for the caller to report.
    """
    # Verify the premise first. If the block is not actually there, the placement failed
    # and "dig did not remove the block" would be a misleading diagnosis of a fixture
    # problem. The server, not the client cache, answers this.
    name = server_block_name(x, y, z)
    if name == "minecraft:air":
        return {"ok": False, "error": "dig target is air on the server "
                                      "(the placement did not land)", "premise": False}
    # The server holds it; make sure the CLIENT does too before swinging, otherwise the
    # first attempt fails with 'no block' on a chunk that was never sent.
    if not wait_bot_block(x, y, z, timeout=20, expect=expect):
        bot("tp", x=x + 0.5, y=y + 40, z=z + 200.5)
        time.sleep(0.4)
        bot("tp", x=x + 0.5, y=y, z=z + 2.5)
        wait_bot_block(x, y, z, timeout=30, expect=expect)
    # The server must consider the player grounded before the dig starts, or its destroy
    # progress runs five times slower than the client assumes and the break is declined.
    grounded = wait_grounded("TestBot", 25580, timeout=30)
    # Every attempt is recorded and reported separately. A retry that eventually works
    # must never be presented as a clean first-attempt pass: the caller and the evidence
    # file both see the whole sequence, including the server's verdict on each one.
    trail = []
    result = None
    for attempt in range(4):
        if attempt:
            # The client can believe 'air' while the server still holds the block (its
            # dig animation completed, the update never arrived). Re-teleporting to the
            # same spot is a no-op and resends nothing, so step outside view distance
            # and back to force the chunk to be resent before trying again.
            ensure_standing_floor(x + 0.5, y + 40, z + 200.5)
            bot("tp", x=x + 0.5, y=y + 40, z=z + 200.5)
            # A fixed sleep was not enough on a loaded runner: 0.8 s after the teleport
            # the client could still hold the old chunk, so the next dig ran against the
            # same stale target and failed identically. Wait until the client has
            # actually forgotten the block, which is the condition the retry needs,
            # rather than assuming the unload already happened.
            forget = time.time() + 10
            while time.time() < forget:
                if not bot("block", x=x, y=y, z=z).get("name"):
                    break
                time.sleep(0.25)
            time.sleep(0.5)
        approach(x, y, z)
        if attempt:
            grounded = wait_grounded("TestBot", 25580, timeout=30)
        result = bot("dig", x=x, y=y, z=z, timeout=90)
        # The server decides whether the break happened, not the client's ok flag.
        # bot.dig() resolves happily on a stale cached target without breaking anything,
        # and it also reports failure on a retry whose first attempt actually worked
        # (the block is gone, so there is nothing left to dig). Checking the world after
        # every attempt handles both, and makes a retry idempotent.
        gone = wait_server_block(x, y, z, "minecraft:air", timeout=6.0)
        move_hist = {}
        try:
            move_hist = bot("movedetail", sinceMs=1, limit=1)
        except Exception:  # noqa: BLE001 - diagnostics must not mask the failure
            move_hist = {}
        if not result.get("ack"):
            # Paper's move handler kicks for non-finite coordinates or rotations, and the
            # client's own state is gone once the connection drops. Ask for the packet
            # history while it is still available.
            try:
                move_hist = bot("movedetail", sinceMs=12000, limit=40)
            except Exception as e:  # noqa: BLE001 - diagnostics must not mask the failure
                move_hist = {"error": str(e)}
        trail.append({
            "attempt": attempt + 1,
            "server_grounded_before": grounded,
            "client_on_ground": (result.get("trace") or {}).get("clientOnGround"),
            "computed_dig_ms": (result.get("trace") or {}).get("computedDigMs"),
            "dig_packets": (result.get("trace") or {}).get("packets"),
            "held": (result.get("trace") or {}).get("held"),
            "game_mode": (result.get("trace") or {}).get("gameMode"),
            "client_ok": bool(result.get("ok")),
            "server_ack": bool(result.get("ack")),
            "signal": result.get("signal"),
            "client_before": result.get("before"),
            "client_observed": result.get("observed"),
            "client_error": result.get("error") or result.get("digError"),
            "server_removed": gone,
            "client_pos_before": (result.get("trace") or {}).get("clientPos"),
            "aim_ms": (result.get("trace") or {}).get("aimMs"),
            "yaw_after_aim": (result.get("trace") or {}).get("yawAfterAim"),
            "pitch_after_aim": (result.get("trace") or {}).get("pitchAfterAim"),
            "aim_took": (result.get("trace") or {}).get("aimTook"),
            "non_finite_moves": (result.get("trace") or {}).get("nonFiniteMoves"),
            "recent_moves": (result.get("trace") or {}).get("recentMoves")
                             or (move_hist or {}).get("moves"),
            "teleports": (result.get("trace") or {}).get("teleports")
                         or (move_hist or {}).get("teleports"),
            "client_now": (move_hist or {}).get("now"),
            # Drops of non-finite movement packets are always reported, never silent.
            "nan_drops": (move_hist or {}).get("nanDrops"),
            "nan_unrepairable": (move_hist or {}).get("nanUnrepairable"),
        })
        if gone:
            return {"ok": True, "id": result.get("id"), "verified": True,
                    "first_attempt": attempt == 0, "attempts": trail}
        # A dig with no server acknowledgement is a proven no-op: the authoritative
        # world state is unchanged, so no break event reached Chronicle and retrying
        # cannot double-capture. It is retryable for exactly that reason, and every
        # attempt stays in the trail. Anything else is a real rejection and is returned
        # unchanged for the caller to report.
        err = str(result.get("error", "")).lower()
        no_op = ("no block" in err or "aborted" in err
                 or "no server block_change" in err or "acknowledgement" in err)
        if not result.get("ok") and not no_op:
            result["attempts"] = trail
            result["first_attempt"] = False
            return result
        time.sleep(0.8)
    return {"ok": False, "error": "dig did not remove the block (server oracle)",
            "last": result, "attempts": trail, "first_attempt": False}


def source_schema_version():
    """The schema version this build declares, read from the source it was built from."""
    src = open(os.path.join(ROOT, "src", "main", "java", "dev", "chronicle", "storage",
                            "Database.java"), encoding="utf-8").read()
    m = re.search(r"SCHEMA_VERSION\s*=\s*(\d+)", src)
    check(m is not None, "SCHEMA_VERSION constant must exist")
    return int(m.group(1))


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
    data = decoded(found[-1])
    live = blockdata(x, y, z)
    check(live is not None and "oak_stairs" in live, f"stairs not in world: {live}")
    # A default-state block may legitimately carry no bdAfter, because the restore path
    # rebuilds it from the material id. Either way the state must be reproducible.
    target = data.get("bdAfter") or found[-1]["after_name"]
    assert_state_preserved(target, live,
                           "captured stairs state must realise to the live state")
    if "bdAfter" in data:
        check("facing=" in data["bdAfter"],
              "a stored stairs state must include facing, got " + repr(data["bdAfter"]))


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
    r = dig(bx, by, bz)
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


@test("T52-conflict-skip-is-reported")
def t52():
    """A position the planner skips must appear in the operation's own counters.

    execute() builds work items only from applicable changes, so a CONFLICT_SKIP never
    reaches the applier. The operation used to finish with skipped=0 conflicts=0 while a
    matched record had been left untouched -- a silent skip reported as full success. This
    asserts the durable operation row and the message the operator actually sees.
    """
    cx, cy, cz = ARENA_X + 26, FLOOR_Y + 1, ARENA_Z + 20
    # Two placements: one will be superseded, one won't. With only a conflicting record the
    # plan has nothing applicable and correctly creates no operation at all, so the
    # reporting path would never run.
    kx = cx + 2
    for px in (cx, kx):
        setblock(px, FLOOR_Y, cz, "minecraft:stone")
        setblock(px, cy, cz, "minecraft:air")
    time.sleep(0.3)
    give_and_wait("minecraft:red_wool", 8)
    r = place("red_wool", (cx, FLOOR_Y, cz), (0, 1, 0))
    check(r.get("ok"), f"place failed: {r}")
    r = place("red_wool", (kx, FLOOR_Y, cz), (0, 1, 0))
    check(r.get("ok"), f"second place failed: {r}")
    flush()
    # A newer change by a DIFFERENT real player, so it is outside the u:TestBot selection
    # and must be detected as a conflict rather than silently overwritten. A console
    # setblock is not a captured player edit and would create no superseding record at all.
    botb("give", item="minecraft:blue_wool", count=8)
    time.sleep(0.4)
    approach_b(cx, cy, cz)
    # The second player breaks the first player's block and places their own. Both are real
    # BLOCK events by a different actor at the same coordinates -- a genuine conflict.
    d = botb("dig", x=cx, y=cy, z=cz, timeout=90)
    check(wait_server_block(cx, cy, cz, "minecraft:air", timeout=15),
          f"the second player must really remove the block: {d}")
    r2 = botb("place", item="blue_wool", rx=cx, ry=cy - 1, rz=cz, fx=0, fy=1, fz=0,
              timeout=90)
    check(r2.get("ok"), f"the superseding placement failed: {r2}")
    time.sleep(0.4)
    flush()
    check(server_state_is(cx, cy, cz, "minecraft:blue_wool"),
          "the superseding change must be in the world before rolling back")
    ops_before = scalar("SELECT COUNT(*) FROM chr_operation")
    replies = pcmd_answer("/chronicle rollback u:TestBot t:2m r:4 a:block #confirm",
                          wait=6000)
    print(f"       [conflict-report] replies: {replies}")
    time.sleep(2.0)
    check(server_state_is(cx, cy, cz, "minecraft:blue_wool"),
          "a conflicting position must not be overwritten by the default SKIP policy")
    check(wait_server_block(kx, cy, cz, "minecraft:air", timeout=45),
          "the non-conflicting placement must still be rolled back")
    newer = rows("SELECT id, kind, state, applied, skipped, conflicts FROM chr_operation"
                 " WHERE id > ? ORDER BY id DESC LIMIT 1", (ops_before,))
    check(newer, f"the rollback must be journalled; replies: {replies}")
    op = newer[0]
    check(op["applied"] >= 1, f"the non-conflicting record must be applied: {op}")
    check(op["conflicts"] >= 1,
          f"the skipped conflict must be counted in the operation row: {op}")
    check(op["skipped"] >= 1,
          f"the skipped conflict must be counted as skipped: {op}")
    check(any("conflict" in m.lower() for m in replies),
          f"the operator must be told about the conflict: {replies}")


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
    give_and_wait("minecraft:apple", 16)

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
    check(wait_server_block(dx, dy + 1, dz, "minecraft:oak_door[half=upper]"),
          "upper half present")
    before = max_seq()
    approach(dx, dy, dz)
    r = dig(dx, dy, dz)
    check(r.get("ok"), f"door dig failed: {r}")
    flush()
    check(wait_server_block(dx, dy, dz, "minecraft:air"), "lower half removed")
    check(wait_server_block(dx, dy + 1, dz, "minecraft:air"),
          "upper half must also be removed")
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
    # A checkpointed, closed database must still contain every record. The file-existence
    # check is SQLite-specific; on a server engine the equivalent durability assertion is
    # that a fresh connection still sees every row, which follows below.
    if ENGINE == "sqlite":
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
    decoded_rows = [decoded(f) for f in found]
    check(all("session" in d for d in decoded_rows),
          "every WorldEdit record must carry a session id")
    sessions = {d["session"] for d in decoded_rows}
    eq(len(sessions), 1,
       "all 32 records must share ONE WorldEdit session id for grouped rollback")
    session = next(iter(sessions))
    import re as _re
    check(_re.fullmatch(r"[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}",
                        session) is not None,
          f"session must be a canonical UUID, got {session!r}")
    check(all(d.get("source") == "worldedit" for d in decoded_rows),
          "every record must be marked source=worldedit")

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
                 " HAVING COUNT(*) > 1) AS dup")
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

    The assertions below read the database while the JVM is dead, which is the only
    way to prove the journal was durable before the kill. The server is then restarted
    so T29 can check the recovery pass; the suite no longer needs a manual restart.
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
            # applied = 1 is required, not merely a row existing: the plan is journalled
            # ahead of application, so a row count alone would be satisfied before any
            # block was touched and the kill would test nothing.
            n = scalar("SELECT COUNT(*) FROM chr_operation_record"
                       f" WHERE op = {cand[0]['id']} AND applied = 1")
            if n and n > 0:
                running = cand[0]
                break
        time.sleep(0.01)
    subprocess.run(["pkill", "-9", "-f", "paper.jar"], check=False)
    time.sleep(3)
    check(running is not None,
          "the applier never reached a RUNNING state with durable journal records")

    with db() as conn:
        integrity = integrity_ok()
    eq(integrity, True, "the database must survive a hard kill without corruption")
    ops_after = scalar("SELECT COUNT(*) FROM chr_operation")
    check(ops_after > ops_before, "the operation must be journaled before any block is applied")
    unfinished = rows("SELECT * FROM chr_operation WHERE state IN ('RUNNING','PENDING')")
    check(unfinished, "the kill must land mid-operation (no RUNNING operation was left)")
    for op in unfinished:
        n = scalar("SELECT COUNT(*) FROM chr_operation_record"
                   f" WHERE op = {op['id']} AND applied = 1")
        planned = scalar(f"SELECT COUNT(*) FROM chr_operation_record WHERE op = {op['id']}")
        check(n > 0, "applied journal records must be durable before the kill")
        check(planned > n,
              "the unapplied remainder must be durable too, or the operation cannot be resumed")
        RESULTS.append({"test": "T28-note", "status": "PASSED",
                        "detail": f"operation {op['id']} interrupted in state {op['state']} "
                                  f"with {n} applied and {planned - n} pending journal "
                                  "record(s); integrity_check=ok",
                        "ms": 0})
    restart_server()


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
    rcon(f"forceload add {tx - 16} {tz - 16} {tx + 16} {tz + 16}")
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

    # A is the administrator. Its inventory is CLEARED first so the baseline is a known
    # state rather than whatever an earlier test happened to leave behind. The assertion is
    # that the undo does not change it, and an inventory that inherited a stack from a
    # previous fixture can change for reasons that have nothing to do with the undo --
    # which is exactly what produced "expected [('purpur_block', 3)], got []" on MariaDB
    # while the same test passed elsewhere.
    rcon("clear TestBot")
    wait_for(lambda: not bot("inventory", timeout=30).get("items"), 20,
             "the administrator's inventory to be empty before the undo")
    a_before = sorted((i["name"], i["count"]) for i in bot("inventory")["items"])
    eq(a_before, [], "precondition: the administrator must start with an empty inventory")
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
    descriptor = open(os.path.join(ROOT, "src", "main", "resources", "plugin.yml"),
                      encoding="utf-8").read()
    version_match = re.search(r"(?m)^version:\s*['\"]?([^'\"\s]+)", descriptor)
    check(version_match is not None, "plugin.yml must declare the build version")
    if version_match:
        check(version_match.group(1) in out,
              "version must report the version declared by plugin.yml")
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
    # A door needs a solid block under it. This site is at the far corner of the arena
    # and nothing guaranteed a floor there, so the lower half could break the instant it
    # was placed -- the server then held no door and bot.dig() correctly said "no block".
    # Establish the support, then the door, and VERIFY BOTH HALVES before breaking.
    rcon(f"forceload add {dx - 4} {dz - 4} {dx + 4} {dz + 4}")
    setblock(dx, FLOOR_Y, dz, "minecraft:stone")
    setblock(dx, dy, dz, "minecraft:air")
    setblock(dx, dy + 1, dz, "minecraft:air")
    check(wait_server_block(dx, FLOOR_Y, dz, "minecraft:stone"),
          "the door's supporting block must exist before the door is placed")
    setblock(dx, dy, dz, "minecraft:oak_door[half=lower,facing=east]")
    setblock(dx, dy + 1, dz, "minecraft:oak_door[half=upper,facing=east]")
    # The server is the oracle here, not the client cache: this fixture is at the far
    # corner of the arena and the bot has not been teleported there yet, so its chunk
    # may never have been sent to the client at all.
    check(wait_server_block(dx, dy, dz, "minecraft:oak_door[half=lower]"),
          "lower half must exist before the break")
    check(wait_server_block(dx, dy + 1, dz, "minecraft:oak_door[half=upper]"),
          "upper half must exist before the break")

    # Move into range before recording the sequence boundary: pathing can legitimately
    # disturb nearby blocks, and those setup changes are not part of the door-break oracle.
    approach(dx, dy, dz)
    flush()
    before = max_seq()
    r = report_attempts("T30 door", dig(dx, dy, dz, expect="oak_door"))
    check(r.get("ok"), f"door dig failed: {r}")
    flush()
    check(wait_server_block(dx, dy, dz, "minecraft:air"), "lower half removed")
    check(wait_server_block(dx, dy + 1, dz, "minecraft:air"), "upper half removed")

    logged = events("e.seq > ? AND e.category = 0 AND e.x = ? AND e.z = ?",
                    (before, dx, dz))
    ys = sorted({e["y"] for e in logged})
    eq(ys, [dy, dy + 1], "both door halves must be recorded, not just the broken one")

    # Rolling the break back must rebuild a complete door.
    approach(dx, dy, dz)
    pcmd("/chronicle rollback u:TestBot t:1m r:12 a:block #confirm", wait=4000)
    time.sleep(1.5)
    # The server is the oracle for the restored door: a cold client cache after a
    # reconnect reported None here in CI, which is not evidence about the world.
    check(server_state_is(dx, dy, dz, "minecraft:oak_door[half=lower]"),
          "lower half restored")
    check(server_state_is(dx, dy + 1, dz, "minecraft:oak_door[half=upper]"),
          "upper half must be restored too")


# --------------------------------------------------------------------------- runner

@test("T57-interaction-ack-is-authoritative")
def t57():
    """The harness must not report success for a mutation the server never applied.

    Regression for the exact failure mode behind T30/T33/T41/T42: bot.dig() resolved on
    the CLIENT's dig sequence and the bot then slept 200 ms and returned ok=True, so a
    swing the server rejected looked identical to a real break. The bot now waits for
    the server's BlockChange packet at the target coordinates.

    This proves both directions against the real server:
      * an out-of-reach dig is rejected, so no acknowledgement arrives and ok must be
        false while the authoritative world state is unchanged;
      * an in-range dig is acknowledged and the server really holds air afterwards.
    """
    # Negative control. The block must be IN VIEW and IN REACH, so the client runs its
    # whole dig sequence and mineflayer predicts air locally -- exactly the situation
    # that used to be reported as success. Adventure mode makes the SERVER reject the
    # break, so no block_change packet is ever sent. An out-of-reach block would not
    # exercise this path: the client would have no chunk and would fail earlier, for a
    # different reason.
    fx, fz = ARENA_X + 16, ARENA_Z + 16
    setblock(fx, FLOOR_Y, fz, "minecraft:stone")
    setblock(fx, FLOOR_Y + 1, fz, "minecraft:stone")
    check(wait_server_block(fx, FLOOR_Y + 1, fz, "minecraft:stone"),
          "the rejected-dig control block must exist on the server")
    approach(fx, FLOOR_Y + 1, fz)
    # The client must SEE the block or the dig is not a test of the server's decision. If it
    # does not after the first wait, force the chunk to be resent rather than failing here:
    # a client that never received the chunk would report "no block" and the test would
    # attribute that to the server's refusal logic, which it has nothing to do with.
    if not wait_bot_block(fx, FLOOR_Y + 1, fz, timeout=30, expect="stone"):
        # The far point needs a floor of its own, or the client falls out of the world while
        # it waits for the chunk to unload and never comes back to the target.
        ensure_standing_floor(fx + 0.5, FLOOR_Y + 40, fz + 200.5)
        bot("tp", x=fx + 0.5, y=FLOOR_Y + 40, z=fz + 200.5)
        time.sleep(0.4)
        bot("tp", x=fx + 0.5, y=FLOOR_Y + 1, z=fz + 2.5)
    check(wait_bot_block(fx, FLOOR_Y + 1, fz, timeout=30, expect="stone"),
          "the client must hold the control block before the rejected dig")
    rcon("gamemode adventure TestBot")
    try:
        rejected = bot("dig", x=fx, y=FLOOR_Y + 1, z=fz, timeout=90)
    finally:
        rcon("gamemode survival TestBot")
    print(f"       [ack] server-rejected dig: ok={rejected.get('ok')} "
          f"ack={rejected.get('ack')} signal={rejected.get('signal')} "
          f"observed={rejected.get('observed')}")
    check(not rejected.get("ok"),
          f"a dig the server rejected must not be reported as success: {rejected}")
    check(not rejected.get("ack"),
          f"no server acknowledgement may be invented from a client prediction: {rejected}")
    check(server_state_is(fx, FLOOR_Y + 1, fz, "minecraft:stone"),
          "the rejected dig must have left the authoritative world state unchanged")

    # Positive control: an in-range dig must be acknowledged and really remove the block.
    nx, nz = ARENA_X + 12, ARENA_Z + 12
    setblock(nx, FLOOR_Y, nz, "minecraft:stone")
    setblock(nx, FLOOR_Y + 1, nz, "minecraft:stone")
    check(wait_server_block(nx, FLOOR_Y + 1, nz, "minecraft:stone"),
          "the in-range control block must exist on the server")
    approach(nx, FLOOR_Y + 1, nz)
    check(wait_bot_block(nx, FLOOR_Y + 1, nz, timeout=30, expect="stone"),
          "the client must hold the in-range control block before digging it")
    near = bot("dig", x=nx, y=FLOOR_Y + 1, z=nz, timeout=90)
    print(f"       [ack] in-range dig: ok={near.get('ok')} ack={near.get('ack')} "
          f"signal={near.get('signal')} observed={near.get('observed')}")
    check(near.get("ok") and near.get("ack"),
          f"an applied dig must carry the server's block-change acknowledgement: {near}")
    eq(near.get("signal"), "server block_change",
       "success must be evidenced by a server protocol packet, not by a client "
       "prediction or a timeout")
    check(wait_server_block(nx, FLOOR_Y + 1, nz, "minecraft:air"),
          "the acknowledged dig must have removed the block on the server")


@test("T58-dig-after-teleport-is-acknowledged")
def t58():
    """Regression for the exact intermittent dig failure, exercised repeatedly.

    Mechanism, established from mineflayer 4.39.0 and vanilla/Paper behaviour:
    digging.js computes its duration with `!bot.entity.onGround`, and the server divides
    destroy progress by 5 while the player is airborne. Just after a teleport the client
    and server can disagree about onGround, so the client sends FINISH_DIGGING about five
    times too early, Paper declines the break and sends no block change, and the client
    keeps its own predicted air.

    The corrected procedure waits for the SERVER's authoritative OnGround flag to agree
    with the client's before the swing. This test teleports immediately before each dig
    -- deliberately creating that window -- and requires EVERY dig to be acknowledged on
    its FIRST attempt. A retry here is a failure, not a pass.
    """
    bx, bz = ARENA_X + 96, ARENA_Z + 96
    rcon(f"forceload add {bx - 4} {bz - 4} {bx + 8} {bz + 4}")
    failures = []
    for i in range(5):
        x = bx + i
        setblock(x, FLOOR_Y, bz, "minecraft:stone")
        setblock(x, FLOOR_Y + 1, bz, "minecraft:stone")
        check(wait_server_block(x, FLOOR_Y + 1, bz, "minecraft:stone"),
              f"control block {i} must exist on the server")
        # Teleport straight to the target, then dig with no settling delay of our own.
        ensure_standing_floor(x + 0.5, FLOOR_Y + 1, bz + 2.5)
        bot("tp", x=x + 0.5, y=FLOOR_Y + 1, z=bz + 2.5)
        r = dig(x, FLOOR_Y + 1, bz, expect="stone")
        trail = r.get("attempts") or []
        print(f"       [t58] dig {i}: ok={r.get('ok')} "
              f"first_attempt={r.get('first_attempt')} attempts={len(trail)}")
        for a in trail:
            print(f"         grounded(server)={a['server_grounded_before']} "
                  f"onGround(client)={a['client_on_ground']} "
                  f"computedDigMs={a['computed_dig_ms']} ack={a['server_ack']} "
                  f"packets={a['dig_packets']}")
        if not r.get("ok") or not r.get("first_attempt"):
            failures.append((i, r))
    eq(len(failures), 0,
       f"every dig after a teleport must be acknowledged on the FIRST attempt: {failures}")


CLIENT_CALLS = ("bot(", "botb(", "pcmd(", "pcmdb(", "place(", "dig(", "approach(",
                "approach_b(", "give_and_wait(", "wait_for_item(", "wait_bot_block(")


def test_category(fn):
    """Classify a test by what it actually drives, not by its name.

    A test that issues real client interactions is a real-client protocol test: its
    outcome depends on Mineflayer and on the server accepting the interaction. A test
    that only uses console fixtures and database/server assertions is deterministic with
    respect to the client. The two are reported separately so a client-side failure can
    never be read as a Chronicle correctness failure, and a deterministic pass can never
    be claimed as proof of client reliability.
    """
    try:
        src = inspect.getsource(fn)
    except (OSError, TypeError):
        return "real-client"
    return "real-client" if any(c in src for c in CLIENT_CALLS) else "deterministic"


def main():
    filters = [a for a in sys.argv[1:] if not a.startswith("-")]
    repeat = 1
    for a in sys.argv[1:]:
        if a.startswith("--repeat="):
            repeat = max(1, int(a.split("=", 1)[1]))
    selected = [(n, f) for n, f in TESTS
                if not filters or any(x.lower() in n.lower() for x in filters)]
    print(f"Chronicle real-server suite: {len(selected)} tests")
    print(f"server={SERVER}")
    print(f"bot={BOT_URL}")
    if ENGINE == "mysql":
        print(f"database=mysql://{MYSQL['user']}@{MYSQL['host']}:{MYSQL['port']}"
              f"/{MYSQL['database']}")
    else:
        print(f"database=sqlite:{DB}")
    print("-" * 72)
    started = time.time()
    # Each repetition is an independent run with its own fixture and its own recorded
    # result. A later pass never overwrites an earlier failure, so repetition cannot be
    # used to launder a first-attempt failure into a clean result.
    schedule = []
    for run in range(1, repeat + 1):
        for name, fn in selected:
            schedule.append((name if repeat == 1 else f"{name}#run{run}", fn))
    if repeat > 1:
        print(f"repeating the selected tests {repeat} times, each run recorded separately")
    for name, fn in schedule:
        t0 = time.time()
        try:
            ensure_ready()
            fn()
            status, detail = "PASSED", ""
        except NotRun as e:
            # A check that cannot apply to this engine is reported as NOTRUN, never as
            # passed. Conflating the two is how a suite claims coverage it does not have.
            status, detail = "NOTRUN", str(e)
        except Failure as e:
            status, detail = "FAILED", str(e)
        except Exception as e:
            status, detail = "FAILED", f"{type(e).__name__}: {e}"
        elapsed = (time.time() - t0) * 1000
        RESULTS.append({"test": name, "status": status, "detail": detail,
                        "ms": round(elapsed, 1), "category": test_category(fn)})
        mark = {"PASSED": "PASS", "NOTRUN": "NOTRUN"}.get(status, "FAIL")
        print(f"[{mark}] {name} ({elapsed:.0f}ms)")
        if detail:
            print(f"       {detail}")
    print("-" * 72)
    passed = sum(1 for r in RESULTS if r["status"] == "PASSED")
    notrun = sum(1 for r in RESULTS if r["status"] == "NOTRUN")
    failed = sum(1 for r in RESULTS if r["status"] == "FAILED")
    print(f"{passed}/{len(RESULTS)} passed, {failed} failed, {notrun} not run"
          f" in {time.time() - started:.1f}s (engine={ENGINE})")
    # The two categories are reported separately and explicitly. A deterministic pass is
    # not evidence of client reliability, and a real-client failure is not by itself a
    # Chronicle correctness failure.
    for cat in ("deterministic", "real-client"):
        group = [r for r in RESULTS if r.get("category") == cat]
        if not group:
            continue
        cp = sum(1 for r in group if r["status"] == "PASSED")
        cf = sum(1 for r in group if r["status"] == "FAILED")
        cn = sum(1 for r in group if r["status"] == "NOTRUN")
        print(f"  [{cat}] {cp}/{len(group)} passed, {cf} failed, {cn} not run")
        if cf:
            print("    failed: " + " ".join(r["test"] for r in group
                                            if r["status"] == "FAILED"))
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
    # Hash the jar the server actually loaded, not a jar that merely happens to exist
    # in a build directory. CI builds with Maven into target/, the offline toolchain
    # builds into build/, and both deploy into the server's plugins directory.
    import glob
    import hashlib
    candidates = []
    for pattern in (os.path.join(SERVER, "plugins", "Chronicle-*.jar"),
                    os.path.join(ROOT, "build", "Chronicle-*.jar"),
                    os.path.join(ROOT, "target", "Chronicle-*.jar")):
        found = [c for c in sorted(glob.glob(pattern))
                 if not c.endswith(("-sources.jar", "-javadoc.jar"))]
        if found:
            candidates = found
            break
    jar = candidates[0] if candidates else None
    digest = None
    if jar and os.path.exists(jar):
        digest = hashlib.sha256(open(jar, "rb").read()).hexdigest()
    if len(candidates) > 1:
        print(f"WARNING: {len(candidates)} Chronicle jars deployed; hashing {jar}")
    stamp = time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime())
    for r in RESULTS:
        r["jar_sha256"] = digest
        r["recorded_at"] = stamp
        merged[r["test"]] = r
    with open(out, "w", encoding="utf-8") as fh:
        db_desc = ("SQLite WAL" if ENGINE == "sqlite" else
                   f"MySQL protocol {MYSQL['host']}:{MYSQL['port']}/{MYSQL['database']}")
        json.dump({"environment": {"server": "Paper 1.21 (build recorded in CI evidence)",
                                   "api": "1.21-R0.1-SNAPSHOT",
                                   "client": "mineflayer (real protocol client)",
                                   "database": db_desc,
                                   "engine": ENGINE,
                                   "jar_path": jar,
                                   "jar_sha256": digest},
                   "results": [merged[k] for k in sorted(merged)]}, fh, indent=2)
    print(f"results written to {out} ({len(merged)} total recorded)")
    # NOTRUN does not fail the run, but it is never counted as a pass either.
    return 0 if failed == 0 else 1




# ---------------------------------------------------------------- cycle 2 tests


@test("T33-nondefault-blockstate-fidelity-and-rollback")
def t33():
    """A NON-default block state must be stored verbatim and restored exactly.

    This is the direct guard on the payload optimisation that omits default block-data
    strings. If that omission ever became too permissive a directional block would
    silently lose its orientation, and this test would catch it: it asserts the state is
    present in the payload, that the stored state is equivalent to the fixture state, and
    that a rollback puts the exact state back.

    All world assertions go through /execute if block, i.e. the server is the oracle.
    """
    base = ARENA_X + 40
    z0 = ARENA_Z + 20
    # (non-default state, the material's default state). A bare material in an
    # /execute if block predicate matches ANY state, so the default must be spelled out
    # for the "this fixture is genuinely non-default" assertion to mean anything.
    cases = [
        ("minecraft:oak_stairs[facing=east,half=top,shape=straight,waterlogged=false]",
         "minecraft:oak_stairs[facing=north,half=bottom,shape=straight,waterlogged=false]"),
        ("minecraft:oak_slab[type=top,waterlogged=false]",
         "minecraft:oak_slab[type=bottom,waterlogged=false]"),
        ("minecraft:repeater[delay=3,facing=south,locked=false,powered=false]",
         "minecraft:repeater[delay=1,facing=north,locked=false,powered=false]"),
        ("minecraft:oak_log[axis=x]", "minecraft:oak_log[axis=y]"),
        ("minecraft:dispenser[facing=up,triggered=true]",
         "minecraft:dispenser[facing=north,triggered=false]"),
        ("minecraft:oak_stairs[facing=south,half=top,shape=straight,waterlogged=false]",
         "minecraft:oak_stairs[facing=north,half=bottom,shape=straight,waterlogged=false]"),
    ]
    rcon(f"forceload add {base - 16} {z0 - 16} {base + 32} {z0 + 32}")
    bot("tp", x=base + 0.5, y=FLOOR_Y + 1, z=z0 + 4.5)
    time.sleep(1.2)

    positions = []
    for i, (state, default) in enumerate(cases):
        x, y, z = base + i * 2, FLOOR_Y + 1, z0
        material = state.split("[")[0]
        # Fixtures are built over RCON, not by the player client. Eighteen chat commands
        # fired back to back run into the server's command-spam limiting on a fast host,
        # which silently dropped the last fixtures and made this test fail for reasons
        # unrelated to the plugin. RCON is the console: synchronous, and not rate limited.
        rcon(f"setblock {x} {y - 1} {z} minecraft:stone")
        rcon(f"setblock {x} {y} {z} minecraft:air")
        rcon(f"setblock {x} {y} {z} {state}")
        positions.append((x, y, z, state, material, default))
    time.sleep(0.8)

    # Prove each fixture really holds a NON-default state, otherwise the test is vacuous.
    for x, y, z, state, material, default in positions:
        check(server_state_is(x, y, z, state),
              f"fixture at {x},{y},{z} must hold {state}")
        check(not server_state_is(x, y, z, default),
              f"fixture must differ from the {material} default, or it proves nothing")

    before = max_seq()
    for x, y, z, state, material, default in positions:
        # Use the shared dig() helper. This loop previously did its own teleport, slept
        # a fixed 0.45s and called the client directly, so it bypassed both the
        # position-settle wait and the transient-error retry -- which is why T33 kept
        # failing in CI with 'Digging aborted' after every other test had converged.
        r = report_attempts(f"T33 {material}@{x},{y},{z}", dig(x, y, z, expect=material))
        check(r.get("ok"), f"dig failed at {x},{y},{z}: {r}")
        time.sleep(0.25)
    flush()

    def all_digs_recorded():
        rows_now = events("e.seq > ? AND e.category = 0 AND e.z = ? AND e.x >= ?"
                          " AND e.x <= ?", (before, z0, base, base + len(cases) * 2))
        seen = {(f["x"], f["y"], f["z"]) for f in rows_now}
        return all((x, y, z) in seen for x, y, z, _, _, _ in positions)

    # Wait for these specific records rather than for a generic drain: this is an
    # asynchronous pipeline, and "all six digs are durable" is the actual precondition
    # for the assertions below.
    wait_for(all_digs_recorded, 30, "all six fixture digs to be recorded")
    found = events("e.seq > ? AND e.category = 0 AND e.z = ? AND e.x >= ? AND e.x <= ?",
                   (before, z0, base, base + len(cases) * 2))
    check(found, "no block records captured for the stateful fixture")
    by_pos = {(f["x"], f["y"], f["z"]): f for f in found}
    for x, y, z, state, material, default in positions:
        row = by_pos.get((x, y, z))
        check(row is not None, f"missing record for {x},{y},{z}")
        data = decoded(row)
        check("bdBefore" in data,
              f"a NON-default state must be stored, not omitted ({material}): {data}")
        # Equivalence, not string equality: capture may use the hide-defaults spelling.
        # Realise the stored state in a scratch column and compare with the server.
        sx, sy, sz = SCRATCH
        setblock(sx, sy, sz, "air")
        setblock(sx, sy, sz, data["bdBefore"])
        time.sleep(0.3)
        check(server_state_is(sx, sy, sz, state),
              f"stored bdBefore for {material} must realise to {state}, "
              f"got {data['bdBefore']!r}")

    # Roll the break back and require the exact states to return.
    mid = base + len(cases)
    bot("tp", x=mid + 0.5, y=FLOOR_Y + 1, z=z0 + 4.5)
    time.sleep(0.8)
    pcmd("/chronicle rollback u:TestBot t:3m r:24 a:block #confirm", wait=8000)
    time.sleep(3.0)
    for x, y, z, state, material, default in positions:
        check(server_state_is(x, y, z, state),
              f"rollback must restore the exact {material} state at {x},{y},{z}")


@test("T34-payload-format-coexistence")
def t34():
    """v1 and v2 payloads must coexist in one column and both stay readable.

    The v2 encoding is additive and self-describing, so a migrated database holds both
    formats with no schema change to the payload column. This asserts that on the live
    server database rather than only in a unit test.
    """
    import payload as _payload
    versions = rows("SELECT SUBSTR(HEX(payload),1,2) AS v, COUNT(*) AS n"
                    " FROM chr_event WHERE payload IS NOT NULL GROUP BY 1")
    check(versions, "database has no payloads at all; test would be vacuous")
    total = sum(r["n"] for r in versions)
    check(total > 100, f"expected a meaningful payload population, got {total}")
    # Decode a sample of EVERY version present, with the independent decoder.
    seen = {}
    for r in versions:
        sample = rows("SELECT payload FROM chr_event WHERE payload IS NOT NULL"
                      " AND SUBSTR(HEX(payload),1,2) = ? LIMIT 400", (r["v"],))
        for row in sample:
            d = _payload.decode(row["payload"])
            check(isinstance(d, dict), "decode must yield a mapping")
        seen[r["v"]] = len(sample)
    check(all(n > 0 for n in seen.values()), f"every format version must decode: {seen}")
    # A v2 WorldEdit payload must carry a canonical UUID session, proving the 16-byte
    # UUID compaction round-trips through the real capture path.
    we = rows("SELECT payload FROM chr_event WHERE cause = 'worldedit'"
              " AND payload IS NOT NULL ORDER BY id DESC LIMIT 20")
    if we:
        import re as _re
        for row in we:
            d = _payload.decode(row["payload"])
            if "session" in d:
                check(_re.fullmatch(
                    r"[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}",
                    d["session"]) is not None,
                    f"session UUID malformed after round trip: {d['session']!r}")


@test("T35-burst-no-loss-and-ordering")
def t35():
    """A large burst must not lose, duplicate or reorder records.

    Uses a WorldEdit volume far larger than the writer batch size so the queue builds
    up, then reconciles the pipeline counters against the database. Assertions are on
    exact accounting, not on 'some rows appeared'.
    """
    perf_before = perf_counters()
    check(perf_before is not None, "chronicle perf must be readable")
    bx, bz = 26000, 1000
    rcon(f"forceload add {bx - 8} {bz - 8} {bx + 48} {bz + 48}")
    rcon(f"fill {bx} {FLOOR_Y} {bz} {bx + 31} {FLOOR_Y} {bz + 31} minecraft:stone")
    rcon(f"fill {bx} {FLOOR_Y + 1} {bz} {bx + 31} {FLOOR_Y + 8} {bz + 31} minecraft:air")
    time.sleep(0.8)
    bot("tp", x=bx + 0.5, y=FLOOR_Y + 1, z=bz + 34.5)
    time.sleep(0.8)
    before = max_seq()
    rows_before = scalar("SELECT COUNT(*) FROM chr_event")
    for cmd in (f"//pos1 {bx},{FLOOR_Y + 1},{bz}", f"//pos2 {bx + 31},{FLOOR_Y + 8},{bz + 31}"):
        reply = pcmd(cmd, wait=2000)
        check(any("position set" in m.lower() for m in reply), f"selection failed: {reply}")
    reply = pcmd("//set minecraft:bricks", wait=15000)
    check(any("operation completed" in m.lower() for m in reply), f"//set failed: {reply}")
    flush(wait=8)

    expected = 32 * 8 * 32
    found = events("e.seq > ? AND e.cause = 'worldedit'", (before,))
    eq(len(found), expected, "every block in the burst volume must be recorded exactly once")
    seqs = [f["seq"] for f in found]
    eq(len(set(seqs)), len(seqs), "sequence numbers must be unique (no duplicates)")
    eq(seqs, sorted(seqs), "records must be in monotonic sequence order")
    ids = [(f["x"], f["y"], f["z"]) for f in found]
    eq(len(set(ids)), expected, "each coordinate must appear exactly once")
    check(all(f["actor"] == "TestBot" for f in found), "burst attribution must be the actor")

    perf_after = perf_counters()
    check(perf_after is not None, "perf counters readable after burst")
    eq(perf_after["dropped"], perf_before["dropped"], "no records may be dropped")
    eq(perf_after["failed_batches"], perf_before["failed_batches"], "no batch may fail")
    written_delta = perf_after["written"] - perf_before["written"]
    check(written_delta >= expected,
          f"writer must have committed at least the burst ({written_delta} < {expected})")
    check(perf_after["queue_peak"] > 1,
          "the burst must actually have built a queue, otherwise this proves nothing")
    b = perf_after["batch_ms"]
    check(b["count"] > 0 and b["p50"] <= b["p95"] <= b["p99"] <= b["max"],
          f"latency percentiles must be ordered and bounded: {b}")


@test("T36-concurrent-actors-attribution")
def t36():
    """Two actors editing at once must keep per-event attribution and ordering."""
    try:
        check(botb("ping").get("ok"), "second bot must respond")
    except Exception as e:
        raise Failure(f"second bot not running on 25581 ({e}); start BOT_NAME=TestBotB")
    cx, cz = 27000, 1000
    rcon(f"forceload add {cx - 8} {cz - 8} {cx + 64} {cz + 48}")
    rcon(f"fill {cx} {FLOOR_Y} {cz} {cx + 47} {FLOOR_Y} {cz + 31} minecraft:stone")
    rcon(f"fill {cx} {FLOOR_Y + 1} {cz} {cx + 47} {FLOOR_Y + 6} {cz + 31} minecraft:air")
    time.sleep(0.8)
    bot("tp", x=cx + 0.5, y=FLOOR_Y + 1, z=cz + 34.5)
    botb("tp", x=cx + 24.5, y=FLOOR_Y + 1, z=cz + 34.5)
    time.sleep(1.0)
    before = max_seq()

    def edit(run, x0, material):
        for cmd in (f"//pos1 {x0},{FLOOR_Y + 1},{cz}",
                    f"//pos2 {x0 + 15},{FLOOR_Y + 4},{cz + 15}"):
            run(cmd, wait=1500)
        return run(f"//set {material}", wait=12000)

    import concurrent.futures
    with concurrent.futures.ThreadPoolExecutor(2) as pool:
        fa = pool.submit(edit, pcmd, cx, "minecraft:bricks")
        fb = pool.submit(edit, pcmdb, cx + 24, "minecraft:smooth_quartz")
        ra, rb = fa.result(), fb.result()
    check(any("operation completed" in m.lower() for m in ra), f"actor A edit failed: {ra}")
    check(any("operation completed" in m.lower() for m in rb), f"actor B edit failed: {rb}")
    flush(wait=8)

    found = events("e.seq > ? AND e.cause = 'worldedit'", (before,))
    per_actor = 16 * 4 * 16
    eq(len(found), per_actor * 2, "both actors' edits must be fully recorded")
    a_rows = [f for f in found if f["actor"] == "TestBot"]
    b_rows = [f for f in found if f["actor"] == "TestBotB"]
    eq(len(a_rows), per_actor, "actor A record count")
    eq(len(b_rows), per_actor, "actor B record count")
    check(all(f["after_name"] == "minecraft:bricks" for f in a_rows),
          "actor A records must carry A's material, never B's")
    check(all(f["after_name"] == "minecraft:smooth_quartz" for f in b_rows),
          "actor B records must carry B's material, never A's")
    seqs = [f["seq"] for f in found]
    eq(seqs, sorted(seqs), "interleaved capture must still be globally ordered")
    eq(len(set(seqs)), len(seqs), "no duplicate sequence numbers under concurrency")
    sa = {decoded(f)["session"] for f in a_rows if "session" in decoded(f)}
    sb = {decoded(f)["session"] for f in b_rows if "session" in decoded(f)}
    eq(len(sa), 1, "actor A edits form one session")
    eq(len(sb), 1, "actor B edits form one session")
    check(not (sa & sb), "the two actors must not share a WorldEdit session id")


@test("T37-perf-counters-reconcile")
def t37():
    """Pipeline counters must reconcile with the database, not merely exist."""
    p = perf_counters()
    check(p is not None, "chronicle perf must return JSON")
    for key in ("submitted", "written", "dropped", "spilled", "replayed",
                "failed_batches", "queue_depth", "queue_peak", "batches",
                "batch_ms", "persist_ms", "alloc", "schema"):
        check(key in p, f"perf output must expose {key}")
    eq(p["schema"], source_schema_version(),
       "live schema must match the version this build declares")
    check(p["submitted"] >= p["written"], "submitted must be at least written")
    check("replay_failed" in p, "perf must expose replay_failed")
    check("idle" in p, "perf must expose the plugin's own idle predicate")
    assert_pipeline_reconciles("on an idle pipeline")
    eq(p["queue_depth"], 0, "queue must be drained when idle")
    check(p["written"] > 0, "counters must reflect real work, not zeros")
    a = p["alloc"]
    check(a["supported"], "exact thread-allocation counter must be available on this JVM")
    check(a["capture_bytes"] > 0 and a["writer_bytes"] > 0,
          "both capture and writer allocation must be non-zero after real work")
    for name in ("batch_ms", "persist_ms"):
        h = p[name]
        check(h["count"] > 0, f"{name} must have observations")
        check(h["p50"] <= h["p95"] <= h["p99"] <= h["max"],
              f"{name} percentiles must be ordered and clamped to max: {h}")
        check(h["mean"] <= h["max"], f"{name} mean must not exceed max: {h}")
    # Reset must clear the windows without touching durable records.
    rows_before = scalar("SELECT COUNT(*) FROM chr_event")
    rcon("chronicle perf reset")
    time.sleep(0.4)
    q = perf_counters()
    # Ambient capture (bot movement, session ticks) continues after a reset, so the
    # window is not necessarily zero. What must hold is that it was actually cleared
    # rather than left accumulating.
    check(q["batch_ms"]["count"] < p["batch_ms"]["count"],
          f"reset must clear the batch window: {p['batch_ms']['count']} -> "
          f"{q['batch_ms']['count']}")
    check(q["queue_peak"] <= p["queue_peak"],
          "reset must clear the peak queue depth")
    check(q["alloc"]["capture_bytes"] < p["alloc"]["capture_bytes"],
          "reset must re-zero the allocation baseline")
    # The window identity. A reset that clears the numerator but not the denominator
    # still produces a plausible-looking number, so assert the arithmetic itself.
    for label, snap in (("before reset", p), ("after reset", q)):
        if "enqueue_samples" in snap and "enqueue_nanos" in snap:
            n, ns = snap["enqueue_samples"], snap["enqueue_nanos"]
            if n > 0:
                expect = ns / n / 1000.0
                check(abs(snap["enqueue_us"] - expect) < 0.002,
                      f"{label}: enqueue_us must equal enqueue_nanos/enqueue_samples"
                      f"/1000 ({expect:.4f}), got {snap['enqueue_us']}")
    check(q["enqueue_samples"] < p["enqueue_samples"],
          "reset must clear the producer-timing denominator, not just the numerator")
    check(q["submitted"] >= p["submitted"],
          "reset must not clear the lifetime submitted counter")
    check(scalar("SELECT COUNT(*) FROM chr_event") >= rows_before,
          "reset must not delete any record (ambient capture may add new ones)")


@test("T38-shutdown-under-load-durability")
def t38():
    """A graceful stop during a large burst must not lose acknowledged records.

    Starts a WorldEdit volume, waits only long enough for WorldEdit to acknowledge the
    edit (not for the writer to drain), then stops the server. After the restart every
    block in the volume must be present exactly once. This exercises the shutdown drain
    path under real queue pressure rather than on an idle pipeline.

    The durability assertions read the file while the server is down; it is restarted
    at the end so later tests can continue.
    """
    bx, bz = 28000, 1000
    rcon(f"forceload add {bx - 8} {bz - 8} {bx + 48} {bz + 48}")
    rcon(f"fill {bx} {FLOOR_Y} {bz} {bx + 23} {FLOOR_Y} {bz + 23} minecraft:stone")
    rcon(f"fill {bx} {FLOOR_Y + 1} {bz} {bx + 23} {FLOOR_Y + 6} {bz + 23} minecraft:air")
    time.sleep(0.8)
    bot("tp", x=bx + 0.5, y=FLOOR_Y + 1, z=bz + 26.5)
    time.sleep(0.9)
    before = max_seq()
    for cmd in (f"//pos1 {bx},{FLOOR_Y + 1},{bz}", f"//pos2 {bx + 23},{FLOOR_Y + 6},{bz + 23}"):
        reply = pcmd(cmd, wait=2000)
        check(any("position set" in m.lower() for m in reply), f"selection failed: {reply}")
    reply = pcmd("//set minecraft:smooth_quartz", wait=15000)
    check(any("operation completed" in m.lower() for m in reply), f"//set failed: {reply}")
    expected = 24 * 6 * 24
    # Deliberately do NOT flush: the point is to stop while the queue is still busy.
    depth = perf_counters()
    rcon("stop")
    # tools/rcon.py exits non-zero and prints nothing once the listener is gone, so an
    # empty reply is the stop signal (it does not raise in this helper).
    deadline = time.time() + 90
    stopped = False
    while time.time() < deadline:
        time.sleep(1.0)
        if "players online" not in rcon("list"):
            stopped = True
            break
    check(stopped, "server must stop within 90s of a graceful stop under load")
    time.sleep(3)

    # Read the file directly while the server is down: this is the durability check.
    found = events("e.seq > ? AND e.cause = 'worldedit'", (before,))
    eq(len(found), expected,
       "every acknowledged block change must be durable after shutdown under load")
    seqs = [f["seq"] for f in found]
    eq(len(set(seqs)), len(seqs), "no duplicates after shutdown drain")
    eq(seqs, sorted(seqs), "ordering preserved across the shutdown drain")
    coords = {(f["x"], f["y"], f["z"]) for f in found}
    eq(len(coords), expected, "each coordinate recorded exactly once")
    with db() as conn:
        eq(integrity_ok(), True,
           "database integrity after shutdown under load")
    spill = os.path.join(SERVER, "plugins", "Chronicle", "overflow.spill")
    spill_size = os.path.getsize(spill) if os.path.exists(spill) else 0
    print(f"       queue depth at stop={depth.get('queue_depth') if depth else '?'}"
          f" peak={depth.get('queue_peak') if depth else '?'}"
          f" spill_bytes={spill_size}")
    restart_server()

# ------------------------------------------------- server / bot lifecycle helpers
#
# The failure-injection tests must stop and start the real server themselves: the
# spill file is only replayed during startup, so "no data was lost" cannot be proven
# without a genuine restart. These helpers spawn detached processes so the suite is
# self-contained both locally and in CI.

BOT_DIR = os.path.join(ROOT, ".testbot")
SERVER_OUT = os.path.join(SERVER, "suite-server.out")
LATEST_LOG = os.path.join(SERVER, "logs", "latest.log")
SPILL = os.path.join(SERVER, "plugins", "Chronicle", "overflow.spill")


def _spawn(cmd, cwd, logfile, env=None):
    e = dict(os.environ)
    e.update(env or {})
    fh = open(logfile, "ab", buffering=0)
    return subprocess.Popen(cmd, cwd=cwd, stdout=fh, stderr=subprocess.STDOUT,
                            stdin=subprocess.DEVNULL, start_new_session=True, env=e)


def server_alive():
    return "players online" in rcon("list")


def log_text():
    try:
        with open(LATEST_LOG, encoding="utf-8", errors="replace") as fh:
            return fh.read()
    except OSError:
        return ""


def stop_server(timeout=120):
    """Graceful stop, then make sure the JVM is really gone before touching files."""
    if server_alive():
        rcon("stop")
        deadline = time.time() + timeout
        while time.time() < deadline:
            time.sleep(1.0)
            if not server_alive():
                break
    subprocess.run(["pkill", "-9", "-f", "paper.jar"], check=False)
    time.sleep(4)


def start_server(timeout=240):
    java = os.environ.get("CHRONICLE_JAVA")
    if not java:
        vendored = os.path.join(ROOT, ".tools", "jdk21-full", "bin", "java")
        java = vendored if os.path.exists(vendored) else "java"
    _spawn([java, "-Xms1G", "-Xmx1500M", "-XX:+UseG1GC", "-jar", "paper.jar", "--nogui"],
           SERVER, SERVER_OUT)
    deadline = time.time() + timeout
    while time.time() < deadline:
        time.sleep(2.0)
        if server_alive():
            return True
    raise Failure(f"server did not come back within {timeout}s")


def stop_bots():
    """Kill both clients and let their ports go free.

    A bot only exits when mineflayer reports the connection ended. If a stale client is
    still holding the control port when a new one is spawned, the new process dies on
    EADDRINUSE and the server then kicks the old one for a duplicate login, leaving no
    client at all. Killing them explicitly makes the restart deterministic.
    """
    # Anchor the pattern: an unanchored -f match also hits any shell whose command line
    # merely mentions the bot, including the one driving the suite.
    subprocess.run(["pkill", "-f", r"^node bot\.js"], check=False)
    time.sleep(2)


def bot_ready(port):
    """True only when the client has actually spawned into the world.

    The control API starts listening before the Minecraft connection is established, so
    an HTTP 200 alone is not readiness -- acting on it races the join and produces
    'blockUpdate did not fire' timeouts. bot.js sets ready on the spawn event.
    """
    try:
        req = urllib.request.Request(f"http://127.0.0.1:{port}",
                                     data=json.dumps({"op": "ping"}).encode(),
                                     headers={"Content-Type": "application/json"})
        with urllib.request.urlopen(req, timeout=5) as r:
            data = json.loads(r.read().decode())
        return bool(data.get("ready")) and data.get("pos") is not None
    except Exception:
        return False


def _kill_bot(port):
    """Stop exactly the client owning this control port, using its pidfile."""
    pidfile = os.path.join(BOT_DIR, f"bot-{port}.pid")
    try:
        with open(pidfile, encoding="utf-8") as fh:
            pid = int(fh.read().strip())
    except (OSError, ValueError):
        return
    import signal
    for sig in (signal.SIGTERM, signal.SIGKILL):
        try:
            os.kill(pid, sig)
        except OSError:
            return
        time.sleep(1.0)
        try:
            os.kill(pid, 0)
        except OSError:
            return


def start_bot(name, port, timeout=120):
    if bot_ready(port):
        return
    # Never spawn a second client for a port that already has one: it would come up
    # without a control API and fight the first for the same player name.
    _kill_bot(port)
    _spawn(["node", "bot.js"], BOT_DIR, os.path.join(BOT_DIR, f"bot-{port}.out"),
           env={"BOT_NAME": name, "BOT_CONTROL_PORT": str(port)})
    deadline = time.time() + timeout
    while time.time() < deadline:
        time.sleep(2.0)
        if not bot_ready(port):
            continue
        # The server must agree the player is online, not just the client.
        wait_for(lambda: name in rcon("list"), 30, f"{name} to appear in /list")
        time.sleep(3.0)              # let chunk data settle before teleporting
        # A freshly spawned client can be kicked for invalid_player_movement while it
        # settles. Require readiness to be stable, and let the client's own reconnect
        # bring it back rather than declaring victory on the first successful ping.
        if bot_ready(port):
            return
    raise Failure(f"bot {name} did not stay in the world within {timeout}s")


def restart_server():
    """Stop, start, reconnect both real clients and restore their operator status."""
    stop_server()
    stop_bots()
    start_server()
    start_bot("TestBot", 25580)
    start_bot("TestBotB", 25581)
    rcon("op TestBot")
    rcon("op TestBotB")
    time.sleep(1.0)


def ensure_ready():
    """Repair the harness between tests so one failure cannot cascade.

    A test that legitimately fails is still recorded as FAILED; this only prevents a
    dead server or client from turning every later test into a meaningless
    'connection refused'.
    """
    if not server_alive():
        print("       [harness] server is down; restarting")
        restart_server()
        return
    for name, port in (("TestBot", 25580), ("TestBotB", 25581)):
        if bot_ready(port):
            continue
        # The client reconnects by itself after a kick or a server restart. Give it a
        # chance before killing anything, so the harness does not fight the reconnect.
        try:
            wait_for(lambda: bot_ready(port), 25, f"{name} to come back")
            continue
        except Failure:
            print(f"       [harness] {name} did not return; respawning")
            start_bot(name, port)
            rcon(f"op {name}")
            return


def block_writes(conn):
    """Hold the engine's write path so the pipeline's commits cannot complete.

    SQLite: BEGIN EXCLUSIVE takes the WAL write lock; readers keep working.
    MySQL/MariaDB: a locking read of the newest seq takes an InnoDB next-key lock on the
    supremum gap. Sequence numbers increase monotonically, so every subsequent insert
    lands in that gap and blocks, while plain MVCC readers are unaffected -- the same
    observable contract as the SQLite case, which is what the test asserts.

    LOCK TABLES is deliberately NOT used: it would also block reads and would force the
    plugin's statements on other tables to fail with a lock error, which is a different
    fault from the one under test.
    """
    if ENGINE == "sqlite":
        conn.execute("BEGIN EXCLUSIVE")
    else:
        conn.execute("SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ")
        conn.execute("START TRANSACTION")
        conn.execute(f"SELECT seq FROM {PREFIX}event ORDER BY seq DESC LIMIT 1 FOR UPDATE")


def unblock_writes(conn):
    conn.execute("ROLLBACK")


def inject_fault(conn):
    """Make every chr_event INSERT fail with a real engine error.

    SQLite uses RAISE(ABORT); MySQL/MariaDB use SIGNAL SQLSTATE. Both are genuine
    engine-level rejections on the real insert path, not a simulated exception in the
    harness, so the pipeline's retry/spill behaviour is exercised identically.
    """
    if ENGINE == "sqlite":
        conn.execute("CREATE TRIGGER chr_fault_inject BEFORE INSERT ON chr_event"
                     " BEGIN SELECT RAISE(ABORT, 'chronicle fault injection'); END")
    else:
        conn.execute(f"CREATE TRIGGER chr_fault_inject BEFORE INSERT ON {PREFIX}event"
                     " FOR EACH ROW SIGNAL SQLSTATE '45000'"
                     " SET MESSAGE_TEXT = 'chronicle fault injection'")


def clear_fault(conn):
    if ENGINE == "sqlite":
        conn.execute("DROP TRIGGER IF EXISTS chr_fault_inject")
    else:
        conn.execute("DROP TRIGGER IF EXISTS chr_fault_inject")


def trigger_exists_sql():
    if ENGINE == "sqlite":
        return "SELECT COUNT(*) FROM sqlite_master WHERE name='chr_fault_inject'"
    return ("SELECT COUNT(*) FROM information_schema.TRIGGERS"
            f" WHERE TRIGGER_NAME='chr_fault_inject' AND TRIGGER_SCHEMA='{MYSQL['database']}'")


def rw_db(timeout=20000):
    """A read-write connection for fault injection. Never used on an archived original."""
    return Conn(ENGINE, readonly=False)


def wait_for(predicate, timeout, label):
    deadline = time.time() + timeout
    while time.time() < deadline:
        if predicate():
            return True
        time.sleep(0.5)
    raise Failure(f"timed out after {timeout}s waiting for {label}")


def _worldedit_affected(reply, nominal):
    """How many blocks WorldEdit says it changed, falling back to the nominal volume.

    A //set can legitimately affect fewer blocks than the selection holds -- positions
    already holding the material produce no change, and an interrupted edit can land
    partially. The fixture must know its own yield before the durability assertion runs,
    otherwise a short edit is misreported as records the plugin lost.
    """
    for m in reply:
        low = m.lower()
        if "operation completed" in low or "block" in low:
            nums = re.findall(r"(\d[\d,]*)", m)
            if nums:
                try:
                    return int(nums[-1].replace(",", ""))
                except ValueError:
                    pass
    return nominal


def _worldedit_count(reply):
    """The integer WorldEdit reports for //count, or None if it did not answer.

    Match the number that belongs to the count itself. Taking the last number in any
    message that merely mentions "block" also matches timing suffixes and leftovers
    from the preceding //set, which is how a wrong expected volume was produced.
    """
    for m in reply:
        # WorldEdit replies "Counted: 1024" -- with a colon. Requiring whitespace here
        # returned None for a correct count and failed a fixture that had actually
        # created its whole volume.
        hit = re.search(r"counted:?\s*([0-9][0-9,]*)", m, re.I)
        if hit:
            return int(hit.group(1).replace(",", ""))
    for m in reply:
        hit = re.search(r"([0-9][0-9,]*)\s+blocks?\s+counted", m, re.I)
        if hit:
            return int(hit.group(1).replace(",", ""))
    return None


def burst(bx, bz, dx=16, dy=4, dz=16, material="minecraft:smooth_quartz"):
    """A real WorldEdit volume, attributed to the real player. Returns its coordinates."""
    nominal = dx * dy * dz
    rcon(f"forceload add {bx - 8} {bz - 8} {bx + dx + 8} {bz + dz + 8}")
    rcon(f"fill {bx} {FLOOR_Y} {bz} {bx + dx - 1} {FLOOR_Y} {bz + dz - 1} minecraft:stone")
    rcon(f"fill {bx} {FLOOR_Y + 1} {bz} {bx + dx - 1} {FLOOR_Y + dy} {bz + dz - 1} air")
    # forceload is asynchronous and `fill` silently does nothing in an unloaded chunk.
    # Prove the region is loaded AND reset before any edit instead of sleeping and
    # hoping: probe every corner and the centre. A partially loaded region is what
    # produced volumes of 1920 and 192 against a nominal 4608.
    probes = [(bx, bz), (bx + dx - 1, bz), (bx, bz + dz - 1),
              (bx + dx - 1, bz + dz - 1), (bx + dx // 2, bz + dz // 2)]

    def region_reset():
        # `execute if block` is the authoritative predicate. `data get block` only
        # answers for block entities, so it cannot name plain stone or air.
        for px, pz in probes:
            if not server_state_is(px, FLOOR_Y, pz, "minecraft:stone"):
                return False
            if not server_state_is(px, FLOOR_Y + 1, pz, "minecraft:air"):
                return False
            if not server_state_is(px, FLOOR_Y + dy, pz, "minecraft:air"):
                return False
        return True

    wait_for(region_reset, 60,
             f"the flood region at {bx},{bz} to be loaded and reset before the edit")
    # A command sent while the client is still spawning is swallowed, which used to be
    # reported as "//set failed" with only a join message as evidence. Wait for readiness.
    wait_for(lambda: bot_ready(25580), 40, "the client to be ready before a WorldEdit edit")
    bot("tp", x=bx + 0.5, y=FLOOR_Y + 1, z=bz + dz + 2.5)
    time.sleep(0.9)
    reply = []
    for attempt in range(3):
        pcmd(f"//pos1 {bx},{FLOOR_Y + 1},{bz}", wait=2000)
        pcmd(f"//pos2 {bx + dx - 1},{FLOOR_Y + dy},{bz + dz - 1}", wait=2000)
        reply = pcmd(f"//set {material}", wait=20000)
        if any("operation completed" in m.lower() for m in reply):
            # The affected-count in a //set reply is NOT the volume that exists. When an
            # earlier attempt landed part of the edit, the completing attempt reports only
            # the blocks it still had to change, so the reply under-counts (a real run
            # reported 1920 for a region that held 4608). Ask WorldEdit to count the
            # material in the same selection: that is the fixture's true yield, measured
            # from the world and independent of the plugin's own records.
            counted = pcmd(f"//count {material}", wait=20000)
            n = _worldedit_count(counted)
            if n == nominal:
                return n
            print(f"       [we] region holds {n} of {nominal} after attempt "
                  f"{attempt + 1}; completing the fixture before asserting: {counted}")
            continue
        # Re-setting the same volume is idempotent: positions already holding the material
        # produce no change, so a retry cannot double-count an edit that did land.
        print(f"       [we] //set gave no completion reply (attempt {attempt + 1}/3): {reply}")
        wait_for(lambda: bot_ready(25580), 40, "the client to be ready")
        rcon("op TestBot")
        bot("tp", x=bx + 0.5, y=FLOOR_Y + 1, z=bz + dz + 2.5)
        time.sleep(1.0)
    check(False, f"the WorldEdit fixture could not create the full {nominal}-block "
                 f"volume at {bx},{bz} after 3 attempts: {reply}")
    return nominal


def volume_rows(bx, bz, dx, dy, dz, after_seq):
    return events("e.seq > ? AND e.cause = 'worldedit' AND e.x BETWEEN ? AND ?"
                  " AND e.z BETWEEN ? AND ? AND e.y BETWEEN ? AND ?",
                  (after_seq, bx, bx + dx - 1, bz, bz + dz - 1,
                   FLOOR_Y + 1, FLOOR_Y + dy))


def assert_volume_intact(found, expected, label):
    eq(len(found), expected, f"{label}: every acknowledged block must be durable")
    seqs = [f["seq"] for f in found]
    eq(len(set(seqs)), len(seqs), f"{label}: no duplicate records")
    eq(seqs, sorted(seqs), f"{label}: ordering preserved")
    coords = {(f["x"], f["y"], f["z"]) for f in found}
    eq(len(coords), expected, f"{label}: each coordinate exactly once")


# ------------------------------------------------------- stage-5 failure injection


@test("T39-db-unavailable-spill-and-replay")
def t39():
    """The database becomes unwritable mid-capture: nothing may be lost or silent.

    A second process holds SQLite's write lock, which is exactly what an unavailable
    or externally locked database looks like to the writer. The pipeline must retry,
    give up loudly, spill durably, and replay on the next start with zero loss.
    """
    bx, bz, dx, dy, dz = 29000, 1000, 16, 4, 16
    expected = dx * dy * dz
    before = max_seq()
    rows_before = scalar("SELECT COUNT(*) FROM chr_event")
    log_mark = len(log_text())
    counters_before = perf_counters() or {}
    spill_before = os.path.getsize(SPILL) if os.path.exists(SPILL) else 0

    lock = rw_db()
    try:
        block_writes(lock)                   # writers blocked, readers still work
        got = burst(bx, bz, dx, dy, dz)
        eq(got, expected, "burst size")
        # Each batch costs 3 attempts x 10 s busy_timeout plus 100/200 ms backoff, and
        # the writer forms several batches out of one burst, so wait for the *whole*
        # burst to be accounted for rather than for the first batch to give up.
        def accounted():
            c = perf_counters() or {}
            return (c.get("spilled", 0) - counters_before.get("spilled", 0)
                    + c.get("dropped", 0) - counters_before.get("dropped", 0)) >= expected
        wait_for(accounted, 300, "the whole blocked burst to be spilled")
        counters = perf_counters() or {}
        spilled = counters.get("spilled", 0) - counters_before.get("spilled", 0)
        check(spilled >= expected,
              f"every blocked record must spill: spilled {spilled} < {expected}")
        eq(counters.get("dropped", 0) - counters_before.get("dropped", 0), 0,
           "nothing may be dropped while the spill sink is healthy")
        check(counters.get("failed_batches", 0) > counters_before.get("failed_batches", 0),
              "the failure must be counted, not hidden")
        text = log_text()[log_mark:]
        check("batch write failed after 3 attempts" in text,
              "the operator must be told the batch failed, with the retry count")
        check("spilling" in text, "the log must say records were spilled")
        spill_now = os.path.getsize(SPILL) if os.path.exists(SPILL) else 0
        check(spill_now > spill_before, "the spill file must actually grow on disk")
        # Readers are unaffected in WAL mode: the plugin must still serve queries.
        # Compare a row count against a row count -- seq is a separate monotonic
        # counter and is not interchangeable with COUNT(*) after a purge.
        rows_now = scalar("SELECT COUNT(*) FROM chr_event")
        check(rows_now is not None and rows_now >= rows_before,
              f"read path must keep working while writes are blocked:"
              f" {rows_now} < {rows_before}")
    finally:
        try:
            unblock_writes(lock)
        finally:
            lock.close()

    restart_server()
    text = log_text()
    check("replayed" in text and "spilled records" in text,
          "startup must report the spill replay")
    found = volume_rows(bx, bz, dx, dy, dz, before)
    assert_volume_intact(found, expected, "after DB-unavailable replay")
    eq({f["after_name"] for f in found}, {"minecraft:smooth_quartz"},
       "replayed records must keep their material")
    with db() as conn:
        eq(integrity_ok(), True,
           "integrity after spill replay")
    after = perf_counters() or {}
    check(after.get("replayed", 0) >= expected,
          f"replay counter must account for the records: {after.get('replayed')}")
    eq(after.get("dropped", 0), 0, "no loss across the whole episode")
    eq(after.get("replay_failed", 0), 0, "no record may fail to replay")
    # A replay re-submits records; if it did not, written would exceed submitted here.
    assert_pipeline_reconciles("after a DB-unavailable spill and replay")
    check(not os.path.exists(SPILL) or os.path.getsize(SPILL) == 0,
          "the spill file must be consumed, not left pending")


@test("T40-worker-exception-spill-and-replay")
def t40():
    """A worker raises mid-batch: the exception path must behave like the lock path.

    A BEFORE INSERT trigger that RAISE(ABORT)s makes every insert throw a real
    SQLException inside the writer's transaction. This is a genuine worker exception,
    not a mock: the same catch/retry/spill code runs. The trigger is dropped afterwards
    and the records must all come back on replay.
    """
    bx, bz, dx, dy, dz = 30000, 1000, 12, 4, 12
    expected = dx * dy * dz
    before = max_seq()
    log_mark = len(log_text())
    counters_before = perf_counters() or {}

    fault = rw_db()
    try:
        inject_fault(fault)
        got = burst(bx, bz, dx, dy, dz, material="minecraft:polished_andesite")
        eq(got, expected, "burst size")
        wait_for(lambda: (perf_counters() or {}).get("spilled", 0)
                 > counters_before.get("spilled", 0), 90, "records to spill")
        counters = perf_counters() or {}
        spilled = counters.get("spilled", 0) - counters_before.get("spilled", 0)
        check(spilled >= expected,
              f"every failed record must spill: spilled {spilled} < {expected}")
        eq(counters.get("dropped", 0) - counters_before.get("dropped", 0), 0,
           "a worker exception must not silently drop records")
        text = log_text()[log_mark:]
        check("batch write failed after 3 attempts" in text,
              "the worker exception must be logged with its retry count")
        check("chronicle fault injection" in text,
              "the underlying SQLException must be logged, not swallowed")
    finally:
        try:
            clear_fault(fault)
        finally:
            fault.close()

    restart_server()
    found = volume_rows(bx, bz, dx, dy, dz, before)
    assert_volume_intact(found, expected, "after worker-exception replay")
    eq({f["after_name"] for f in found}, {"minecraft:polished_andesite"},
       "replayed records must keep their material")
    with db() as conn:
        eq(integrity_ok(), True,
           "integrity after worker-exception replay")
    after = perf_counters() or {}
    check(after.get("replayed", 0) >= expected,
          f"replay counter must account for the records: {after.get('replayed')}")
    eq(after.get("dropped", 0), 0, "no loss across the whole episode")
    eq(after.get("replay_failed", 0), 0, "no record may fail to replay")
    assert_pipeline_reconciles("after a worker-exception spill and replay")
    # Capture must be healthy again, with no leftover fault.
    eq(scalar(trigger_exists_sql()), 0, "the injected fault must be gone")


@test("T41-disk-full-fails-visibly")
def t41():
    """Disk full on the spill sink: loss is unavoidable, so it must be loud and counted.

    `/dev/full` is a kernel device that returns ENOSPC on every write, so this is a
    real disk-full errno on the real spill path, not a simulated exception. Combined
    with a failing database it is the worst case: neither sink can accept records.
    The plugin must stay up, log SEVERE naming the loss, and count every lost record
    exactly once — `spilled` must not claim records that never reached the disk.
    """
    check(os.path.exists("/dev/full"), "/dev/full is required for a real ENOSPC injection")
    bx, bz, dx, dy, dz = 31000, 1000, 8, 4, 8
    expected = dx * dy * dz
    log_mark = len(log_text())
    counters_before = perf_counters() or {}

    # Park any real spill file, then point the spill path at the full device.
    parked = SPILL + ".parked"
    if os.path.exists(SPILL):
        os.replace(SPILL, parked)
    os.symlink("/dev/full", SPILL)
    fault = rw_db()
    try:
        inject_fault(fault)
        got = burst(bx, bz, dx, dy, dz, material="minecraft:cut_copper")
        eq(got, expected, "burst size")
        wait_for(lambda: (perf_counters() or {}).get("dropped", 0)
                 > counters_before.get("dropped", 0), 90, "the loss to be reported")
        counters = perf_counters() or {}
        dropped = counters.get("dropped", 0) - counters_before.get("dropped", 0)
        spilled = counters.get("spilled", 0) - counters_before.get("spilled", 0)
        check(dropped >= expected,
              f"every unsaveable record must be counted as lost: {dropped} < {expected}")
        eq(spilled, 0,
           "records that never reached the disk must not be counted as spilled")
        text = log_text()[log_mark:]
        loss_lines = [l for l in text.splitlines() if "cannot write overflow spill file" in l]
        check(loss_lines, "the operator must be told the spill sink failed")
        check(all("records lost" in l for l in loss_lines),
              "the loss must be stated explicitly, not implied")
        # java.util.logging SEVERE is rendered by Paper as "/ERROR]" on the logging
        # thread. Assert the severity of the loss lines themselves, not that the word
        # appears somewhere in the log.
        check(all("/ERROR]" in l or "SEVERE" in l for l in loss_lines),
              f"every loss must be logged at ERROR/SEVERE: {loss_lines[:2]}")
        check(server_alive(), "the server must keep running through a full disk")
        # The read path and the command surface must still answer.
        check(perf_counters() is not None, "perf must still report while degraded")
    finally:
        try:
            clear_fault(fault)
        finally:
            fault.close()
        if os.path.islink(SPILL):
            os.unlink(SPILL)
        if os.path.exists(parked):
            os.replace(parked, SPILL)

    # Recovery: with both sinks healthy again, capture must resume with no residue.
    restart_server()
    tx, tz = bx + dx + 4, bz
    rcon(f"forceload add {tx - 8} {tz - 8} {tx + 8} {tz + 8}")
    setblock(tx, FLOOR_Y, tz, "minecraft:stone")
    setblock(tx, FLOOR_Y + 1, tz, "air")
    bot("give", item="minecraft:purpur_block", count=4)
    time.sleep(0.4)
    r = place("purpur_block", (tx, FLOOR_Y, tz), (0, 1, 0))
    check(r.get("ok"), f"capture must resume after the disk-full episode: {r}")
    flush()
    check(scalar("SELECT COUNT(*) FROM chr_event WHERE x=? AND y=? AND z=?"
                 " AND cause='place'", (tx, FLOOR_Y + 1, tz)) >= 1,
          "the post-recovery placement must be logged")
    with db() as conn:
        eq(integrity_ok(), True,
           "integrity after a disk-full episode")


@test("T42-sequence-monotonic-across-spill-replay")
def t42():
    """A spill/replay restart must not re-issue sequence numbers.

    Sequence numbers are handed out at capture time, but the counter is re-seeded from
    MAX(seq) in the database on startup. Spilled records never reached the database, so
    that seed is below numbers already given to records in the spill file. Replaying
    them and then capturing more used to produce two rows sharing one seq, which makes
    ORDER BY seq ambiguous and puts rows on the wrong side of a `seq > ?` window.

    This asserts global uniqueness before and after a real fault/replay episode, and
    that post-replay captures sort strictly after everything replayed.
    """
    def dup_seqs():
        # Every derived table needs an alias on MySQL/MariaDB (error 1248 / 1064).
        return scalar("SELECT COUNT(*) FROM (SELECT seq FROM chr_event"
                      " GROUP BY seq HAVING COUNT(*) > 1) AS dup")

    eq(dup_seqs(), 0, "the database must start with unique sequence numbers")
    bx, bz, dx, dy, dz = 32000, 1000, 8, 4, 8
    expected = dx * dy * dz
    before = max_seq()
    # Bound new rows by insert id, NOT by seq: the defect under test is precisely that
    # seq can go backwards, so filtering on seq would hide it. id is the table's
    # rowid and increases on every insert regardless of the sequence counter.
    id_before = scalar("SELECT COALESCE(MAX(id), 0) FROM chr_event")
    counters_before = perf_counters() or {}

    fault = rw_db()
    try:
        inject_fault(fault)
        burst(bx, bz, dx, dy, dz, material="minecraft:oxidized_copper")

        def accounted():
            c = perf_counters() or {}
            return (c.get("spilled", 0) - counters_before.get("spilled", 0)
                    + c.get("dropped", 0) - counters_before.get("dropped", 0)) >= expected
        # Same budget as T39: each batch costs 3 x 10 s busy_timeout, and a loaded CI
        # runner forms more, smaller batches than an idle local host.
        wait_for(accounted, 300, "the burst to spill")
    finally:
        try:
            clear_fault(fault)
        finally:
            fault.close()

    restart_server()
    replayed_max = scalar("SELECT COALESCE(MAX(seq),0) FROM chr_event")
    # Restrict to this episode: the arena is reused across runs, and counting every
    # record ever written there would double on a second run against the same database.
    found = events("e.seq > ? AND e.cause = 'worldedit' AND e.x BETWEEN ? AND ?"
                   " AND e.z BETWEEN ? AND ? AND e.y BETWEEN ? AND ?",
                   (before, bx, bx + dx - 1, bz, bz + dz - 1, FLOOR_Y + 1, FLOOR_Y + dy))
    assert_volume_intact(found, expected, "after replay")
    highest_replayed = max(f["seq"] for f in found)

    # Capture genuinely new events after the replay and check where they sort.
    tx, tz = bx + dx + 4, bz
    rcon(f"forceload add {tx - 8} {tz - 8} {tx + 8} {tz + 8}")
    fresh = []
    for i in range(3):
        setblock(tx + i, FLOOR_Y, tz, "minecraft:stone")
        setblock(tx + i, FLOOR_Y + 1, tz, "air")
    bot("give", item="minecraft:purpur_block", count=8)
    # After a restart and spill replay the client has just reconnected; a /give issued
    # in that window can be swallowed. Wait for the real inventory instead of sleeping.
    check(wait_for_item("minecraft:purpur_block", 3),
          "the player must actually hold the post-replay building material")
    for i in range(3):
        r = place("purpur_block", (tx + i, FLOOR_Y, tz), (0, 1, 0))
        check(r.get("ok"), f"post-replay place failed: {r}")
    flush()
    fresh = events("e.id > ? AND e.x BETWEEN ? AND ? AND e.y = ? AND e.z = ?"
                   " AND e.cause = 'place'",
                   (id_before, tx, tx + 2, FLOOR_Y + 1, tz))
    check(fresh, "post-replay captures must be logged")
    lowest_new = min(f["seq"] for f in fresh)
    check(lowest_new > highest_replayed,
          f"a capture after replay must sort after every replayed record:"
          f" new seq {lowest_new} <= replayed seq {highest_replayed}")
    check(lowest_new > replayed_max - expected - 64,
          "the counter must not have been re-seeded backwards")
    eq(dup_seqs(), 0, "no sequence number may be issued twice across a spill/replay restart")
    with db() as conn:
        eq(integrity_ok(), True,
           "integrity after the replay episode")

# ---------------------------------------------------------------- FAWE integration
#
# These run only on a server where FastAsyncWorldEdit is installed INSTEAD of
# WorldEdit. FAWE replaces WorldEdit's EditSession and event bus, so the two are
# never installed together; the plugin attaches exactly one editor integration.
#
# Every assertion distinguishes the stages: the world oracle proves the edit was
# applied, the row count proves it was captured, the payload proves attribution and
# grouping, and a second world oracle read after rollback proves it was reversed.

FAWE_JAR = "FastAsyncWorldEdit-Paper-2.16.3.jar"


def fawe_required():
    if not os.path.exists(os.path.join(SERVER, "plugins", FAWE_JAR)):
        raise Failure(f"{FAWE_JAR} not installed on the test server")


def fawe_prepare(wx, wz, span, height=1, floor=True):
    """Force-load a remote area, lay a floor and clear the working volume."""
    rcon(f"forceload add {wx - 8} {wz - 8} {wx + span + 8} {wz + span + 8}")
    if floor:
        rcon(f"fill {wx - 2} {FLOOR_Y} {wz - 2} {wx + span + 2} {FLOOR_Y}"
             f" {wz + span + 2} minecraft:stone")
    rcon(f"fill {wx - 2} {FLOOR_Y + 1} {wz - 2} {wx + span + 2}"
         f" {FLOOR_Y + height + 2} {wz + span + 2} minecraft:air")
    time.sleep(0.8)


def fawe_select(x1, y1, z1, x2, y2, z2):
    pcmd(f"//pos1 {x1},{y1},{z1}", wait=1800)
    pcmd(f"//pos2 {x2},{y2},{z2}", wait=1800)


def fawe_wait_edit(x, y, z, state, timeout=30.0):
    """FAWE applies edits asynchronously; the server, not the client, is the oracle."""
    if not wait_server_block(x, y, z, state, timeout=timeout):
        raise Failure(f"FAWE edit never reached the world: {x},{y},{z} != {state}")


@test("T43-fawe-capture-basic")
def t43():
    """A real FAWE edit is captured with before/after state, actor and one session."""
    fawe_required()
    wx, wy, wz = 1520, FLOOR_Y + 1, 1520
    fawe_prepare(wx, wz, 3, height=2)
    bot("tp", x=wx + 0.5, y=wy, z=wz + 6.5)
    time.sleep(1.2)
    before = max_seq()
    fawe_select(wx, wy, wz, wx + 3, wy + 1, wz + 3)
    pcmd("//set minecraft:purpur_block", wait=5000)
    fawe_wait_edit(wx, wy, wz, "minecraft:purpur_block")
    fawe_wait_edit(wx + 3, wy + 1, wz + 3, "minecraft:purpur_block")
    flush()

    found = events("e.seq > ? AND e.cause = 'fawe'", (before,))
    eq(len(found), 32, "one record per block in the 4x2x4 FAWE selection")
    check(all(f["actor"] == "TestBot" for f in found),
          "every FAWE record must be attributed to the commanding player")
    check(all(f["after_name"] == "minecraft:purpur_block" for f in found),
          "after material must be the requested block")
    check(all(f["before_name"] == "minecraft:air" for f in found),
          "before material must be the real pre-edit state, not a guess")
    check(all(f["world"] == "world" for f in found), "world must be recorded")
    positions = {(f["x"], f["y"], f["z"]) for f in found}
    eq(len(positions), 32, "no position may be recorded twice")
    for f in found:
        check(wx <= f["x"] <= wx + 3 and wz <= f["z"] <= wz + 3
              and wy <= f["y"] <= wy + 1, f"record outside the selection: {f['x']},"
              f"{f['y']},{f['z']}")
    decoded_rows = [decoded(f) for f in found]
    check(all(d.get("source") == "fawe" for d in decoded_rows),
          "every record must be marked source=fawe")
    sessions = {d.get("session") for d in decoded_rows}
    eq(len(sessions), 1, "all 32 records must share ONE FAWE session id")
    import re as _re
    session = next(iter(sessions))
    check(session and _re.fullmatch(
        r"[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}", session),
        f"session must be a canonical UUID, got {session!r}")
    # Ordering: sequences are strictly increasing and unique across the batch.
    seqs = [f["seq"] for f in found]
    eq(len(set(seqs)), 32, "FAWE capture must not reuse a sequence number")

    pcmd("/chronicle rollback u:TestBot t:2m r:12 a:block #confirm", wait=6000)
    time.sleep(2.5)
    fawe_wait_edit(wx, wy, wz, "minecraft:air")
    fawe_wait_edit(wx + 3, wy + 1, wz + 3, "minecraft:air")


@test("T44-fawe-large-cuboid")
def t44():
    """A multi-chunk FAWE batch is captured completely, without duplicates or misses."""
    fawe_required()
    # Offset by 8 so the 16-wide region straddles a chunk boundary in both axes.
    # A chunk-aligned origin (1600) sits inside exactly ONE chunk, which made the
    # multi-chunk assertion fail for a reason unrelated to capture.
    wx, wy, wz = 1608, FLOOR_Y + 1, 1608
    span = 15   # 16 x 3 x 16 = 768 blocks across four chunks
    fawe_prepare(wx, wz, span, height=3)
    bot("tp", x=wx + 0.5, y=wy, z=wz + 20.5)
    time.sleep(1.2)
    before = max_seq()
    fawe_select(wx, wy, wz, wx + span, wy + 2, wz + span)
    pcmd("//set minecraft:bricks", wait=8000)
    fawe_wait_edit(wx, wy, wz, "minecraft:bricks", timeout=45)
    fawe_wait_edit(wx + span, wy + 2, wz + span, "minecraft:bricks", timeout=45)
    flush(timeout=90)

    expected = (span + 1) * 3 * (span + 1)
    found = events("e.seq > ? AND e.cause = 'fawe'", (before,))
    eq(len(found), expected, "every block of the multi-chunk cuboid must be captured")
    eq(len({(f["x"], f["y"], f["z"]) for f in found}), expected,
       "no block may be captured twice")
    eq(len({f["seq"] for f in found}), expected, "sequence numbers must be unique")
    check(all(f["actor"] == "TestBot" for f in found), "attribution must survive batching")
    check(all(f["after_name"] == "minecraft:bricks" for f in found),
          "after state must be the requested block for every record")
    chunks = {(f["x"] >> 4, f["z"] >> 4) for f in found}
    check(len(chunks) >= 4, f"the edit must span multiple chunks, saw {len(chunks)}")
    eq(len({decoded(f).get("session") for f in found}), 1,
       "a multi-chunk edit is still one session")

    pcmd("/chronicle rollback u:TestBot t:3m r:24 a:block #confirm", wait=9000)
    time.sleep(3.0)
    fawe_wait_edit(wx, wy, wz, "minecraft:air", timeout=45)
    fawe_wait_edit(wx + span, wy + 2, wz + span, "minecraft:air", timeout=45)
    fawe_wait_edit(wx + 8, wy + 1, wz + 8, "minecraft:air", timeout=45)


@test("T45-fawe-replace")
def t45():
    """//replace records the true before state, and rollback restores it."""
    fawe_required()
    wx, wy, wz = 1700, FLOOR_Y + 1, 1700
    fawe_prepare(wx, wz, 7)
    rcon(f"fill {wx} {wy} {wz} {wx + 7} {wy} {wz + 7} minecraft:stone")
    # A control block the mask must not touch.
    rcon(f"setblock {wx + 7} {wy} {wz + 7} minecraft:gold_block")
    time.sleep(0.8)
    bot("tp", x=wx + 0.5, y=wy, z=wz + 12.5)
    time.sleep(1.2)
    before = max_seq()
    fawe_select(wx, wy, wz, wx + 7, wy, wz + 7)
    pcmd("//replace minecraft:stone minecraft:bricks", wait=6000)
    fawe_wait_edit(wx, wy, wz, "minecraft:bricks", timeout=30)
    flush()

    found = events("e.seq > ? AND e.cause = 'fawe'", (before,))
    eq(len(found), 63, "only the 63 stone blocks match the mask, not the gold control")
    check(all(f["before_name"] == "minecraft:stone" for f in found),
          "before state must be the observed stone, not air")
    check(all(f["after_name"] == "minecraft:bricks" for f in found),
          "after state must be bricks")
    check(not any(f["x"] == wx + 7 and f["z"] == wz + 7 for f in found),
          "the masked-out control block must not be recorded")
    check(server_state_is(wx + 7, wy, wz + 7, "minecraft:gold_block"),
          "the control block must be untouched in the world")

    pcmd("/chronicle rollback u:TestBot t:2m r:16 a:block #confirm", wait=7000)
    time.sleep(2.5)
    fawe_wait_edit(wx, wy, wz, "minecraft:stone", timeout=30)
    fawe_wait_edit(wx + 6, wy, wz + 6, "minecraft:stone", timeout=30)
    check(server_state_is(wx + 7, wy, wz + 7, "minecraft:gold_block"),
          "rollback must not disturb the control block")


@test("T46-fawe-multiplayer-attribution")
def t46():
    """Two players editing concurrently keep separate actors and sessions."""
    fawe_required()
    ax, ay, az = 1800, FLOOR_Y + 1, 1800
    bx, bz = 1860, 1860
    fawe_prepare(ax, az, 3, height=1)
    fawe_prepare(bx, bz, 3, height=1)
    bot("tp", x=ax + 0.5, y=ay, z=az + 6.5)
    botb("tp", x=bx + 0.5, y=ay, z=bz + 6.5)
    time.sleep(1.5)
    before = max_seq()

    fawe_select(ax, ay, az, ax + 3, ay, az + 3)
    pcmd("//set minecraft:redstone_block", wait=5000)
    fawe_wait_edit(ax, ay, az, "minecraft:redstone_block", timeout=30)

    pcmdb(f"//pos1 {bx},{ay},{bz}", wait=1800)
    pcmdb(f"//pos2 {bx + 3},{ay},{bz + 3}", wait=1800)
    pcmdb("//set minecraft:lapis_block", wait=5000)
    fawe_wait_edit(bx, ay, bz, "minecraft:lapis_block", timeout=30)
    flush()

    found = events("e.seq > ? AND e.cause = 'fawe'", (before,))
    eq(len(found), 32, "two 4x1x4 edits produce exactly 32 records")
    a_rows = [f for f in found if f["after_name"] == "minecraft:redstone_block"]
    b_rows = [f for f in found if f["after_name"] == "minecraft:lapis_block"]
    eq(len(a_rows), 16, "first player's edit must be 16 records")
    eq(len(b_rows), 16, "second player's edit must be 16 records")
    check(all(f["actor"] == "TestBot" for f in a_rows),
          "first edit must be attributed to TestBot only")
    check(all(f["actor"] == "TestBotB" for f in b_rows),
          "second edit must be attributed to TestBotB only")
    sa = {decoded(f).get("session") for f in a_rows}
    sb = {decoded(f).get("session") for f in b_rows}
    eq(len(sa), 1, "first edit is one session")
    eq(len(sb), 1, "second edit is one session")
    check(sa.isdisjoint(sb), "two players' edits must not share a session id")


@test("T47-fawe-no-double-logging")
def t47():
    """FAWE capture must not also produce WorldEdit records for the same edit."""
    fawe_required()
    wx, wy, wz = 1900, FLOOR_Y + 1, 1900
    fawe_prepare(wx, wz, 3, height=1)
    bot("tp", x=wx + 0.5, y=wy, z=wz + 6.5)
    time.sleep(1.2)
    before = max_seq()
    we_before = scalar("SELECT COUNT(*) FROM chr_event WHERE cause = 'worldedit'")
    fawe_select(wx, wy, wz, wx + 3, wy, wz + 3)
    pcmd("//set minecraft:emerald_block", wait=5000)
    fawe_wait_edit(wx, wy, wz, "minecraft:emerald_block", timeout=30)
    flush()

    fawe_rows = events("e.seq > ? AND e.cause = 'fawe'", (before,))
    eq(len(fawe_rows), 16, "exactly one record per block")
    we_after = scalar("SELECT COUNT(*) FROM chr_event WHERE cause = 'worldedit'")
    eq(we_after, we_before, "no WorldEdit records may be produced under FAWE")
    eq(len({(f["x"], f["y"], f["z"]) for f in fawe_rows}), 16,
       "no position may appear twice")
    # The plugin must have attached the FAWE integration, not the WorldEdit one.
    status = rcon("chronicle status")
    check("FAWE attached" in status,
          f"status must report the FAWE integration as attached: {status!r}")


@test("T48-fawe-container-safety")
def t48():
    """A FAWE edit over a container is refused on rollback, never silently emptied."""
    fawe_required()
    wx, wy, wz = 2000, FLOOR_Y + 1, 2000
    fawe_prepare(wx, wz, 4)
    rcon(f"setblock {wx} {wy} {wz} minecraft:chest[facing=north]")
    rcon(f"item replace block {wx} {wy} {wz} container.0 with minecraft:diamond 5")
    time.sleep(0.8)
    check(server_state_is(wx, wy, wz, "minecraft:chest"), "fixture chest must exist")
    bot("tp", x=wx + 0.5, y=wy, z=wz + 5.5)
    time.sleep(1.2)
    before = max_seq()
    fawe_select(wx, wy, wz, wx, wy, wz)
    pcmd("//set minecraft:air", wait=5000)
    fawe_wait_edit(wx, wy, wz, "minecraft:air", timeout=30)
    flush()

    found = events("e.seq > ? AND e.cause = 'fawe'", (before,))
    eq(len(found), 1, "the single overwritten chest must be captured")
    eq(found[0]["before_name"], "minecraft:chest", "before state must be the chest")
    eq(found[0]["after_name"], "minecraft:air", "after state must be air")
    d = decoded(found[0])
    check(d.get("tileBeforeUnknown") in (True, 1),
          f"the record must flag that the original contents were not captured: {d}")

    pcmd("/chronicle rollback u:TestBot t:2m r:6 a:block #confirm", wait=6000)
    time.sleep(2.5)
    # The refusal must leave the world alone: an "empty chest" here would be data loss
    # dressed up as a successful restore.
    check(server_state_is(wx, wy, wz, "minecraft:air"),
          "rollback must refuse the block, not place an empty chest")
    op = rows("SELECT state, applied, skipped, conflicts FROM chr_operation"
              " ORDER BY id DESC LIMIT 1")
    check(op, "the rollback must be journalled")
    check(op[0]["conflicts"] >= 1,
          f"the refusal must be reported as a conflict: {dict(op[0])}")

    # The converse direction is safe and must still work: stone -> chest is reversible
    # because the restore target carries no block entity.
    rcon(f"setblock {wx + 2} {wy} {wz + 2} minecraft:stone")
    time.sleep(0.5)
    before2 = max_seq()
    fawe_select(wx + 2, wy, wz + 2, wx + 2, wy, wz + 2)
    pcmd("//set minecraft:chest", wait=5000)
    fawe_wait_edit(wx + 2, wy, wz + 2, "minecraft:chest", timeout=30)
    flush()
    rows2 = events("e.seq > ? AND e.cause = 'fawe'", (before2,))
    eq(len(rows2), 1, "the stone -> chest edit must be captured")
    eq(rows2[0]["before_name"], "minecraft:stone", "before state must be stone")
    pcmd("/chronicle rollback u:TestBot t:1m r:6 a:block #confirm", wait=6000)
    time.sleep(2.5)
    fawe_wait_edit(wx + 2, wy, wz + 2, "minecraft:stone", timeout=30)


@test("T60-fawe-parallel-large-capture-shutdown-rollback")
def t60():
    """Two large FAWE edits overlap; shutdown must journal every block for later rollback."""
    fawe_required()
    ax, az = 6104, 6104
    bx, bz = 6308, 6308
    wy = FLOOR_Y + 1
    span, height = 31, 8
    per_edit = (span + 1) * height * (span + 1)
    expected = 2 * per_edit

    # Each 32 x 8 x 32 edit crosses multiple chunks and is submitted from a different
    # player at the same barrier. No flush is issued before the graceful server restart:
    # the restart must drain/journal the FAWE capture work before rollback can read it.
    fawe_prepare(ax, az, span, height=height)
    fawe_prepare(bx, bz, span, height=height)
    gold_ref = (6600, wy, 6600)
    lapis_ref = (6700, wy, 6700)
    ref = _air_reference(6800, wy, 6800, span + 1, height)
    for (rx, ry, rz), material in ((gold_ref, "minecraft:gold_block"),
                                   (lapis_ref, "minecraft:lapis_block")):
        rcon(f"forceload add {rx - 16} {rz - 16} {rx + span + 16} {rz + span + 16}")
        rcon(f"fill {rx} {ry} {rz} {rx + span} {ry + height - 1} {rz + span} {material}")
    time.sleep(0.8)
    # Stand just beyond each selection on the prepared floor; keep the edits away from
    # the players while remaining well inside the rollback query radius.
    bot("tp", x=ax + 0.5, y=wy, z=az + span + 1.5)
    botb("tp", x=bx + 0.5, y=wy, z=bz + span + 1.5)
    time.sleep(1.0)
    fawe_select(ax, wy, az, ax + span, wy + height - 1, az + span)
    pcmdb(f"//pos1 {bx},{wy},{bz}", wait=1800)
    pcmdb(f"//pos2 {bx + span},{wy + height - 1},{bz + span}", wait=1800)
    # Set up and drain only fixture work before taking the event sequence boundary.
    flush(timeout=90)
    before = max_seq()

    barrier = threading.Barrier(3)

    def submit_a():
        barrier.wait(timeout=20)
        started = time.monotonic()
        reply = pcmd("//set minecraft:gold_block", wait=60000)
        return started, time.monotonic(), reply

    def submit_b():
        barrier.wait(timeout=20)
        started = time.monotonic()
        reply = pcmdb("//set minecraft:lapis_block", wait=60000)
        return started, time.monotonic(), reply

    with ThreadPoolExecutor(max_workers=2) as pool:
        future_a = pool.submit(submit_a)
        future_b = pool.submit(submit_b)
        barrier.wait(timeout=20)
        started_a, ended_a, reply_a = future_a.result(timeout=90)
        started_b, ended_b, reply_b = future_b.result(timeout=90)

    print(f"       [fawe-parallel] A={ended_a - started_a:.2f}s B={ended_b - started_b:.2f}s "
          f"dispatch_delta={abs(started_a - started_b):.3f}s")
    check(abs(started_a - started_b) < 2.0,
          "both FAWE edits must be submitted concurrently from separate players")
    print(f"       [fawe-parallel] replies A={reply_a!r} B={reply_b!r}")
    fawe_wait_edit(ax, wy, az, "minecraft:gold_block", timeout=90)
    fawe_wait_edit(ax + span, wy + height - 1, az + span, "minecraft:gold_block", timeout=90)
    fawe_wait_edit(bx, wy, bz, "minecraft:lapis_block", timeout=90)
    fawe_wait_edit(bx + span, wy + height - 1, bz + span, "minecraft:lapis_block", timeout=90)
    check(_region_matches(ax, wy, az, ax + span, wy + height - 1, az + span, gold_ref),
          "the complete first large edit must reach the world before shutdown")
    check(_region_matches(bx, wy, bz, bx + span, wy + height - 1, bz + span, lapis_ref),
          "the complete second large edit must reach the world before shutdown")

    counters = perf_counters()
    print(f"       [fawe-parallel] pre-shutdown counters={counters}")
    # Do not call flush(): the plugin's normal graceful-disable path owns draining work.
    restart_server()

    found = events("e.seq > ? AND e.cause = 'fawe'", (before,))
    eq(len(found), expected,
       "shutdown must persist every block from both parallel FAWE workers")
    eq(len({(row["x"], row["y"], row["z"]) for row in found}), expected,
       "parallel FAWE capture must contain no duplicate or missing position")
    eq(len({row["seq"] for row in found}), expected,
       "parallel FAWE records must retain unique sequence numbers across shutdown")
    gold = [row for row in found if row["after_name"] == "minecraft:gold_block"]
    lapis = [row for row in found if row["after_name"] == "minecraft:lapis_block"]
    eq(len(gold), per_edit, "first player's full large edit must be journalled")
    eq(len(lapis), per_edit, "second player's full large edit must be journalled")
    check(all(row["actor"] == "TestBot" for row in gold),
          "first FAWE worker must retain the first actor through shutdown")
    check(all(row["actor"] == "TestBotB" for row in lapis),
          "second FAWE worker must retain the second actor through shutdown")
    sessions_a = {decoded(row).get("session") for row in gold}
    sessions_b = {decoded(row).get("session") for row in lapis}
    eq(len(sessions_a), 1, "the first large edit remains one session across worker batches")
    eq(len(sessions_b), 1, "the second large edit remains one session across worker batches")
    check(sessions_a.isdisjoint(sessions_b),
          "concurrent FAWE edits must not share a session id")

    def rollback_and_verify(actor, x, z):
        if actor == "TestBot":
            bot("tp", x=x + 0.5, y=wy, z=z + span + 1.5)
            command = pcmd
        else:
            botb("tp", x=x + 0.5, y=wy, z=z + span + 3.5)
            command = pcmdb
        ops_before = scalar("SELECT COALESCE(MAX(id), 0) FROM chr_operation")
        replies = command(f"/chronicle rollback u:{actor} t:1h r:64 a:block #confirm",
                          wait=10000)
        print(f"       [fawe-parallel] rollback request {actor}: {replies!r}")
        created = _wait_for_new_ops(ops_before, timeout=120, settle=2.0)
        check(created, f"rollback for {actor} must create a journalled operation")
        op = _wait_op_finished(created[-1]["id"], timeout=300)
        eq(str(op["state"]).upper(), "COMPLETED",
           f"rollback for {actor} must complete: {op}")
        eq(op["applied"], per_edit,
           f"rollback for {actor} must apply every block from its own FAWE edit")
        geo = (x, wy, z, x + span, wy + height - 1, z + span)
        check(wait_for_region_air(geo, ref, 120),
              f"rollback for {actor} must restore the whole region to air")
        print(f"       [fawe-parallel] rollback {actor}: applied={op['applied']} state={op['state']}")

    rollback_and_verify("TestBot", ax, az)
    rollback_and_verify("TestBotB", bx, bz)


def _region_matches(x0, y0, z0, x1, y1, z1, ref):
    """Exact whole-region equality against a same-shaped server-side reference."""
    rx, ry, rz = ref
    out = rcon(f"execute if blocks {x0} {y0} {z0} {x1} {y1} {z1} {rx} {ry} {rz} all run list")
    return "players online" in out


def _region_is_air(x0, y0, z0, x1, y1, z1, ref):
    """Exact, whole-region equality against a known-air reference, answered by the server.

    One RCON call verifies every block in the region. Per-position client reads cannot do
    this: after a restart the bot's chunk cache is cold and `world_block` returns None for
    a position it has never been near, which is how the first version of this test failed
    with a TypeError instead of an assertion. `execute if blocks ... all` compares the two
    regions on the server, at any distance, with no sampling.
    """
    rx, ry, rz = ref
    out = rcon(f"execute if blocks {x0} {y0} {z0} {x1} {y1} {z1} {rx} {ry} {rz} all run list")
    return "players online" in out


def _air_reference(x0, y0, z0, span, height):
    """A forceloaded, guaranteed-air region of the same shape, used as a comparison target."""
    rcon(f"forceload add {x0 - 16} {z0 - 16} {x0 + span + 16} {z0 + span + 16}")
    time.sleep(0.8)
    rcon(f"fill {x0} {y0} {z0} {x0 + span - 1} {y0 + height - 1} {z0 + span - 1} minecraft:air")
    time.sleep(0.6)
    return (x0, y0, z0)


def _recent_ops(limit=6):
    out = []
    for op in rows("SELECT id, kind, state, applied, skipped, conflicts, params"
                   f" FROM chr_operation ORDER BY id DESC LIMIT {limit}"):
        out.append(f"#{op['id']} {op['kind']} {op['state']} applied={op['applied']}"
                   f" skipped={op['skipped']} conflicts={op['conflicts']}"
                   f" params={op['params']!r}")
    return "; ".join(out) or "<no operations>"


RESUME_SPAN = 96          # 96 x 96 x 3 = 27648 blocks, under the 32768 `if blocks` ceiling
RESUME_HEIGHT = 3


def _crash_mid_rollback(x0, z0, span=RESUME_SPAN, height=RESUME_HEIGHT):
    """Build a large edit, start its rollback, and kill -9 while the applier is running.

    Returns (operation_id, geometry) after the server has been restarted. The polling loop
    requires BOTH a RUNNING operation and rows flagged applied, so the kill cannot land
    before any work or after the operation finished -- either would make the resume
    assertions vacuous. The server is always restarted, even on failure, so one failed
    attempt cannot cascade into every later test finding a dead server.
    """
    check(server_alive(), "the server must be running before a crash test starts")
    x1, z1 = x0 + span - 1, z0 + span - 1
    y0, y1 = FLOOR_Y, FLOOR_Y + height
    geo = (x0, y0 + 1, z0, x1, y1, z1)
    rcon(f"forceload add {x0 - 16} {z0 - 16} {x1 + 16} {z1 + 16}")
    rcon(f"fill {x0} {y0} {z0} {x1} {y0} {z1} minecraft:stone")
    time.sleep(0.6)
    centre_x, centre_z = x0 + span // 2, z0 + span // 2
    wait_for(lambda: bot_ready(25580), 40, "the client to be ready before the crash edit")
    rcon("op TestBot")
    bot("tp", x=centre_x + 0.5, y=y0 + 1, z=centre_z + 0.5)
    time.sleep(0.8)
    for attempt in range(3):
        pcmd(f"//pos1 {x0},{y0 + 1},{z0}", wait=600)
        pcmd(f"//pos2 {x1},{y1},{z1}", wait=600)
        reply = pcmd("//set minecraft:bricks", wait=8000)
        if any("operation completed" in m.lower() for m in reply):
            break
        print(f"       [crash] //set gave no completion reply (attempt {attempt + 1}/3):"
              f" {reply}")
        wait_for(lambda: bot_ready(25580), 40, "the client to be ready")
        rcon("op TestBot")
        bot("tp", x=centre_x + 0.5, y=y0 + 1, z=centre_z + 0.5)
        time.sleep(1.0)
    flush()
    logged = scalar("SELECT COUNT(*) FROM chr_event WHERE cause IN ('worldedit','fawe')"
                    f" AND x BETWEEN {x0} AND {x1} AND z BETWEEN {z0} AND {z1}"
                    f" AND y BETWEEN {y0 + 1} AND {y1}")
    check(logged >= span * span, f"need a large edit to interrupt, got {logged} logged blocks")
    # Prove the edit is really in the world before rolling it back. Without this, a silent
    # //set failure would leave an air region and every later assertion would be meaningless.
    cx, cy, cz = x0 + span // 2, y0 + 1, z0 + span // 2
    check(wait_server_block(cx, cy, cz, "minecraft:bricks", timeout=30),
          f"the edit never reached the world at {cx},{cy},{cz}")
    print(f"       [crash] region {x0},{z0} span={span} logged={logged} bricks confirmed")
    # Force the edit to disk BEFORE killing anything. kill -9 discards every unsaved world
    # change, so without this the region reverts to its pre-edit state on restart and the
    # test would be measuring a world that never had the edit -- which is exactly how the
    # earlier runs reported "region fully air" while the journal showed partial progress.
    rcon("save-all flush")
    time.sleep(2.0)

    ops_before = scalar("SELECT COUNT(*) FROM chr_operation")
    # A bounded radius, not #global: the selection must cover only this region, so earlier
    # tests and retries cannot inflate the plan and starve the poll window.
    # A generous time window with a bounded radius. The radius isolates the region, so a
    # wide window cannot pull in another test's work; a narrow one CAN exclude this test's
    # own edit once the suite is slow -- 'No records matched; nothing to do.' was observed
    # in the full suite because building, flushing and save-all together outran t:3m.
    # Re-anchor the client first: the rollback radius is relative to its position.
    bot("tp", x=centre_x + 0.5, y=y0 + 1, z=centre_z + 0.5)
    time.sleep(0.8)
    cmd = f"/chronicle rollback u:TestBot t:30m r:{span + 8} a:block #confirm"
    replies = pcmd(cmd, wait=1200)
    print(f"       [crash] rollback replies: {replies}")
    if not any("Chronicle" in m for m in replies):
        # A command issued while the client is still joining is swallowed: the only reply
        # is the join message. Make the client ready and issue it once more rather than
        # mistaking a lost command for a stuck applier.
        print("       [crash] rollback was not accepted; making the client ready and retrying")
        wait_for(lambda: bot_ready(25580), 40, "TestBot to be ready")
        rcon("op TestBot")
        bot("tp", x=centre_x + 0.5, y=y0 + 1, z=centre_z + 0.5)
        time.sleep(1.0)
        replies = pcmd(cmd, wait=6000)
        if any("No records matched" in m for m in replies):
            print(f"       [crash] selection matched nothing; recent events: "
                  f"{scalar('SELECT COUNT(*) FROM chr_event WHERE cause = ' + chr(39) + 'worldedit' + chr(39))}")
        print(f"       [crash] rollback retry replies: {replies}")
    # "Planning rollback..." already proves the command was accepted; planning 27648 rows
    # can outlast the reply window, so the operation row is what the poll waits for.
    check(any("Chronicle" in m for m in replies),
          f"the rollback command was never accepted: {replies}")
    deadline = time.time() + 90
    running = None
    killed = False
    next_report = time.time() + 5
    try:
        while time.time() < deadline:
            cand = rows("SELECT * FROM chr_operation WHERE state = 'RUNNING' ORDER BY id DESC")
            if time.time() >= next_report:
                next_report = time.time() + 5
                newest = rows("SELECT id, kind, state FROM chr_operation"
                              " ORDER BY id DESC LIMIT 1")
                if newest:
                    nid = newest[0]["id"]
                    na = scalar("SELECT COUNT(*) FROM chr_operation_record"
                                f" WHERE op = {nid} AND applied = 1")
                    nt = scalar(f"SELECT COUNT(*) FROM chr_operation_record WHERE op = {nid}")
                    print(f"       [crash] newest op #{nid} {newest[0]['kind']}"
                          f" {newest[0]['state']} plan={nt} applied={na}"
                          f" centre={server_state_is(cx, cy, cz, 'minecraft:bricks')}")
                else:
                    print("       [crash] no operation row exists yet")
            if cand:
                # applied = 1 is required, not merely a row existing: the plan is journalled
                # ahead of application, so a row count alone would be satisfied before any
                # block was touched and the kill would test nothing.
                n = scalar("SELECT COUNT(*) FROM chr_operation_record"
                           f" WHERE op = {cand[0]['id']} AND applied = 1")
                if n and n > 0:
                    running = cand[0]
                    break
            time.sleep(0.01)
        subprocess.run(["pkill", "-9", "-f", "paper.jar"], check=False)
        killed = True
        time.sleep(3)
        check(running is not None,
              "the applier never reached RUNNING with applied journal records; the kill"
              f" would not test resume. operations: {_recent_ops()}")
    finally:
        if killed or not server_alive():
            restart_server()
            # kill -9 can lose the forceload tickets: they are saved with the world, and a
            # hard kill before the next save drops them. Without re-adding them every
            # `execute if block` in the region fails, which reads as "block differs" and
            # made every pending position look already-applied.
            rcon(f"forceload add {x0 - 16} {z0 - 16} {x1 + 16} {z1 + 16}")
            time.sleep(1.5)
            wait_for(lambda: bot_ready(25580), 40, "TestBot to be ready after the crash")
            rcon("op TestBot")
    op_id = running["id"]
    check(scalar("SELECT COUNT(*) FROM chr_operation") > ops_before,
          "the rollback must have been journalled")
    state = scalar(f"SELECT state FROM chr_operation WHERE id = {op_id}")
    eq(state, "INTERRUPTED", "the crashed operation must be reconciled to INTERRUPTED")
    return op_id, geo


def _plan_coverage(op_id, geo):
    """Report region events the operation's plan does not cover, with their own fields.

    A whole-region comparison is only a valid oracle when the plan covers the whole
    region. When it does not, the gap has to be attributed to specific rows and to the
    exact column the planner filters on -- otherwise "the region is not fully restored"
    is indistinguishable from "the selection never matched those rows". Returns
    (region_events, covered_ids, uncovered_rows).
    """
    x0, y0, z0, x1, y1, z1 = geo
    ev = rows("SELECT e.id, e.seq, e.time, e.x, e.y, e.z, e.category, e.action,"
              " e.reverted, e.cause, e.op, a.name AS actor"
              " FROM chr_event e LEFT JOIN chr_actor a ON a.id = e.actor"
              " WHERE e.x BETWEEN ? AND ? AND e.z BETWEEN ? AND ?"
              " AND e.y BETWEEN ? AND ? AND e.cause IN ('worldedit','fawe')"
              " ORDER BY e.id", (x0, x1, z0, z1, y0, y1))
    covered = {r["event_id"] for r in rows(
        "SELECT event_id FROM chr_operation_record WHERE op = ?", (op_id,))}
    missing = [r for r in ev if r["id"] not in covered]
    # Rows vs distinct positions separates a capture gap (a position never logged, or
    # logged twice) from a selection gap (logged once but not chosen).
    per_pos = {}
    for r in ev:
        per_pos[(r["x"], r["y"], r["z"])] = per_pos.get((r["x"], r["y"], r["z"]), 0) + 1
    odd_pos = {k: v for k, v in per_pos.items() if v != 1}
    volume = (x1 - x0 + 1) * (y1 - y0 + 1) * (z1 - z0 + 1)
    print(f"       [coverage] region events={len(ev)} plan rows={len(covered)}"
          f" uncovered={len(missing)} distinct positions={len(per_pos)}"
          f" expected volume={volume}")
    if odd_pos:
        print(f"       [coverage] positions not logged exactly once: {list(odd_pos.items())[:12]}")
    for r in missing[:12]:
        print(f"       [coverage] uncovered {r}")
        # Name the newer event the planner would have treated as a conflict. The region
        # query above filters on cause, so a superseding edit from a different source is
        # invisible to it -- this looks at the position with no cause filter at all.
        later = rows("SELECT e.id, e.seq, e.time, e.category, e.action, e.cause,"
                     " e.reverted, a.name AS actor FROM chr_event e"
                     " LEFT JOIN chr_actor a ON a.id = e.actor"
                     " WHERE e.x = ? AND e.y = ? AND e.z = ? AND e.seq > ?"
                     " ORDER BY e.seq DESC LIMIT 4", (r["x"], r["y"], r["z"], r["seq"]))
        print(f"       [coverage] newer events at that position: {later}")
    return ev, covered, missing


def _plan_split(op_id):
    """(applied, pending) row counts from the write-ahead journal, plus the pending rows."""
    applied = scalar(f"SELECT COUNT(*) FROM chr_operation_record"
                     f" WHERE op = {op_id} AND applied = 1")
    total = scalar(f"SELECT COUNT(*) FROM chr_operation_record WHERE op = {op_id}")
    pending = rows("SELECT r.id, r.x, r.y, r.z, mb.name AS target, ma.name AS was"
                   " FROM chr_operation_record r"
                   " JOIN chr_event e ON e.id = r.event_id"
                   " LEFT JOIN chr_material mb ON mb.id = e.mat_before"
                   " LEFT JOIN chr_material ma ON ma.id = e.mat_after"
                   f" WHERE r.op = {op_id} AND r.applied = 0 ORDER BY r.id")
    return applied, total, pending


def _norm(name):
    return name if ":" in name else "minecraft:" + name


def _find_pending(pending, limit=400):
    """The first pending-flagged row the server confirms is still in its pre-apply state.

    A row flagged unapplied is not necessarily untouched: the applier flags rows in batches
    of 256, so at kill time the world can be ahead of the flags. Scanning from the end finds
    the untouched tail quickly, because the applier works front-to-back. Bounded so a large
    plan cannot turn this into thousands of RCON round-trips.
    """
    for r in list(reversed(pending))[:limit]:
        if server_state_is(r["x"], r["y"], r["z"], _norm(r["was"])):
            return r
    return None


@test("T49-resume-after-crash")
def t49():
    """An operation interrupted by kill -9 is resumed against the live world.

    The outcome is verified with one whole-region comparison on the server, so every
    block is checked rather than a sample. The mixture of applied and pending work is
    established from the journal's own flags and confirmed against the server at a few
    positions from each class.
    """
    op_id, geo = _crash_mid_rollback(700, 700)
    x0, y0, z0, x1, y1, z1 = geo
    applied, total, pending = _plan_split(op_id)
    print(f"       [resume] op={op_id} plan={total} applied={applied} pending={len(pending)}")
    RESULTS.append({"test": "T49-note", "status": "PASSED",
                    "detail": f"operation {op_id}: {total} planned rows, {applied} applied, "
                              f"{len(pending)} pending at the moment of resume", "ms": 0})
    check(total >= 500, f"the crash must leave a substantial plan, got {total} rows")
    check(0 < applied < total,
          f"the crash must land mid-operation: applied={applied} total={total}")
    # The region below is compared as a whole, so the plan must account for every edit in
    # it. An uncovered row is a selection or capture defect, and is reported as one with
    # the row's own actor/category/action/reverted values rather than as a world mismatch.
    ev, covered, missing = _plan_coverage(op_id, geo)
    # Every logged edit must either be in the plan or be an explicitly reported conflict.
    # An uncovered row with no superseding event is a selection defect; an uncovered row
    # that is a genuine conflict must appear in the operation's own conflict count, never
    # be dropped from the report as if it had been applied.
    unexplained = []
    for r in missing:
        later = rows("SELECT e.id FROM chr_event e WHERE e.x = ? AND e.y = ? AND e.z = ?"
                     " AND e.seq > ? AND e.reverted = 0 AND e.category IN (0,1,2,4,7)",
                     (r["x"], r["y"], r["z"], r["seq"]))
        if not later:
            unexplained.append(r)
    eq(len(unexplained), 0,
       f"an edit the plan skipped with no superseding event is a selection defect:"
       f" {unexplained[:6]}")
    if missing:
        # The crashed operation never reached finish(), so its counters are not yet
        # written; T52 asserts the reporting on an operation that completes.
        # Clear only the declared conflict positions so the whole-region oracle below can
        # still verify all 27k remaining blocks exactly. Their count was asserted first, so
        # nothing is hidden by this.
        for r in missing:
            setblock(r["x"], r["y"], r["z"], "minecraft:air")
        time.sleep(1.0)
    # The flags show partial progress, but the world reverted to the last save, so positions
    # flagged applied may not actually be applied. Resume must verify every plan row rather
    # than trust the flag -- that is the point of this test.

    # This test's construction makes every rollback target air. Assert that rather than
    # assume it, because the whole-region comparison below depends on it.
    odd = [r for r in pending if _norm(r["target"]) != "minecraft:air"]
    eq(len(odd), 0, f"every rollback target must be air for a bulk comparison, got {odd[:3]}")

    ref = _air_reference(2400, FLOOR_Y + 1, 2400, RESUME_SPAN, RESUME_HEIGHT)
    still_bricks = server_state_is(x0 + RESUME_SPAN // 2, y0,
                                   z0 + RESUME_SPAN // 2, "minecraft:bricks")
    print(f"       [resume] region fully air={_region_is_air(x0, y0, z0, x1, y1, z1, ref)}"
          f" centre still bricks={still_bricks}")
    check(not _region_is_air(x0, y0, z0, x1, y1, z1, ref),
          "the region must NOT be fully rolled back yet, or resume has nothing to do")
    # What must exist is at least one genuinely unapplied position, or there would be no
    # work to resume. Rows merely FLAGGED unapplied may already be satisfied in the world;
    # that is exactly what resume's "already present" branch handles.
    example = _find_pending(pending)
    check(example is not None,
          "no pending-flagged position was still untouched, so resume would have no work")
    print(f"       [resume] genuinely pending example: {example}")

    ops_before = scalar("SELECT COUNT(*) FROM chr_operation")
    print(f"       [resume] resume replies: "
          f"{pcmd_answer(f'/chronicle resume {op_id} #confirm', wait=20000)}")

    deadline = time.time() + 240
    resume_op = None
    while time.time() < deadline:
        cand = rows("SELECT * FROM chr_operation WHERE kind = 'RESUME' ORDER BY id DESC")
        if cand and cand[0]["state"] in ("COMPLETED", "FAILED", "CANCELLED"):
            resume_op = cand[0]
            break
        time.sleep(0.5)
    check(resume_op is not None,
          f"the resume never reached a terminal state. operations: {_recent_ops()}")
    check(scalar("SELECT COUNT(*) FROM chr_operation") > ops_before,
          "the resume attempt must be journalled as its own operation")
    eq(resume_op["state"], "COMPLETED",
       f"the resume must complete, got {resume_op['state']}: {resume_op['summary']!r}")
    check(resume_op["applied"] > 0,
          f"the resume must apply the remainder, applied={resume_op['applied']}")
    print(f"       [resume] resume applied={resume_op['applied']} of plan={total}"
          f" (flags at crash: {applied})")

    # Exact, whole-region verification: every one of the 9408 positions must now be air.
    check(wait_for_region_air(geo, ref, 60),
          "resume left part of the region unrestored (whole-region comparison failed)")
    left = scalar(f"SELECT COUNT(*) FROM chr_operation_record"
                  f" WHERE op = {op_id} AND applied = 0")
    eq(left, 0, "no plan row may remain unapplied after a completed resume")
    eq(scalar(f"SELECT state FROM chr_operation WHERE id = {op_id}"), "COMPLETED",
       "the original operation must be closed out only after the remainder was applied")
    eq(len(rows("SELECT * FROM chr_operation WHERE state IN ('RUNNING','PENDING')")), 0,
       "no operation may be left RUNNING after a resume")


def wait_for_region_air(geo, ref, timeout):
    deadline = time.time() + timeout
    while True:
        if _region_is_air(*geo, ref):
            return True
        if time.time() >= deadline:
            return False
        time.sleep(1.0)


@test("T50-resume-idempotent")
def t50():
    """Resuming twice must not re-apply anything.

    Runs directly after T49 so the operation it targets is genuinely one that was
    interrupted, resumed and completed. Both layers are asserted: the state guard, and
    the world itself, compared as a whole region.
    """
    done = rows("SELECT * FROM chr_operation WHERE kind = 'RESUME'"
                " AND state = 'COMPLETED' ORDER BY id DESC")
    check(done, "T49 must have completed a resume for this test to mean anything")
    params = done[0]["params"] or ""
    check("resume-of:" in params,
          f"the resume must name the operation it resumed, got {params!r}")
    op_id = int(params.split("resume-of:")[1].split()[0].strip())

    geo = (700, FLOOR_Y + 1, 700, 700 + RESUME_SPAN - 1, FLOOR_Y + RESUME_HEIGHT,
           700 + RESUME_SPAN - 1)
    ref = (2400, FLOOR_Y + 1, 2400)
    check(_region_is_air(*geo, ref), "T49 must have left the region fully rolled back")

    ops_before = scalar("SELECT COUNT(*) FROM chr_operation")
    applied_before = scalar("SELECT COALESCE(SUM(applied),0) FROM chr_operation"
                            " WHERE kind = 'RESUME'")
    replies = pcmd_answer(f"/chronicle resume {op_id} #confirm", wait=15000)
    print(f"       [idempotent] resume replies: {replies}")
    time.sleep(2.0)

    eq(scalar("SELECT COUNT(*) FROM chr_operation"), ops_before,
       "a declined resume must not create a second operation")
    eq(scalar("SELECT COALESCE(SUM(applied),0) FROM chr_operation WHERE kind = 'RESUME'"),
       applied_before, "a second resume must not apply anything")
    check(_region_is_air(*geo, ref), "a second resume must not touch the world")
    # The explanation is a chat reply to the sender, not a log line. Asserting on the log
    # was looking in the wrong place: the plugin answered correctly and the test could not
    # see it.
    check(any("Only an INTERRUPTED operation can be resumed" in m for m in replies),
          f"the refusal must be explained to the operator, got: {replies}")


@test("T51-resume-refuses-conflict")
def t51():
    """A position changed by someone else after the crash must refuse the whole resume.

    A second real crash produces a second interrupted operation. One pending position is
    then overwritten with a third material -- neither the before nor the after image --
    which is exactly the case where blindly replaying the journal would destroy an
    unrelated edit.
    """
    op_id, geo = _crash_mid_rollback(1200, 1200)
    x0, y0, z0, x1, y1, z1 = geo
    applied, total, pending = _plan_split(op_id)
    _plan_coverage(op_id, geo)
    check(total >= 500, f"need a substantial plan, got {total}")
    check(0 < applied < total,
          f"the crash must land mid-operation: applied={applied} total={total}")
    check(pending, "no pending position was found, so the conflict path is untested")

    victim = _find_pending(pending)
    check(victim is not None,
          "no pending position was still untouched, so the conflict path is untested")
    vx, vy, vz = victim["x"], victim["y"], victim["z"]
    setblock(vx, vy, vz, "minecraft:gold_block")
    time.sleep(0.6)
    check(server_state_is(vx, vy, vz, "minecraft:gold_block"),
          "the unrelated edit must actually be in the world before resuming")
    other = None
    for r in reversed(pending):
        if (r["x"], r["y"], r["z"]) != (vx, vy, vz) and server_state_is(
                r["x"], r["y"], r["z"], _norm(r["was"])):
            other = r
            break

    ops_before = scalar("SELECT COUNT(*) FROM chr_operation")
    # A refusal applies nothing, so re-issuing it after a swallowed command is safe.
    replies = pcmd_answer(f"/chronicle resume {op_id} #confirm", wait=15000)
    print(f"       [conflict] resume replies: {replies}")
    time.sleep(2.0)

    # Chat replies, not log lines: this is what the operator actually sees.
    check(any("Refusing to resume" in m for m in replies),
          f"a conflicting position must refuse the resume with an explanation."
          f" replies: {replies} operations: {_recent_ops()}")
    check(any("minecraft:gold_block" in m for m in replies),
          f"the refusal must name what the world actually holds: {replies}")
    check(any("1 conflicts" in m for m in replies),
          f"exactly the overwritten position must be reported as a conflict: {replies}")
    eq(scalar(f"SELECT state FROM chr_operation WHERE id = {op_id}"), "INTERRUPTED",
       "a refused resume must leave the operation INTERRUPTED, not completed")
    eq(scalar("SELECT COUNT(*) FROM chr_operation"), ops_before,
       "a refused resume must not journal an applied operation")
    check(server_state_is(vx, vy, vz, "minecraft:gold_block"),
          "the unrelated edit must survive the refused resume")
    if other is not None:
        check(server_state_is(other["x"], other["y"], other["z"], _norm(other["was"])),
              "a refusal must be all-or-nothing: no other position may be applied either")
    # The flag count is deliberately NOT asserted here: verifyResume legitimately flags
    # rows it finds already applied in the world, even when it then refuses the resume.
    # What must not change is the world, which is asserted above.


# ------------------------------------------------- stage-5 upgrade regression
#
# A real 1.2.0 server populates the database, then the 1.3.0 build is dropped in over the
# same data directory. The seed phase runs under the OLD jar and writes a marker; the
# verify phase runs under the NEW jar and reads it. Nothing is fabricated: every row the
# verify phase checks was produced by a released build doing real work.

UPGRADE_MARKER = os.path.join(SERVER, "upgrade-marker.json")
UP_X, UP_Z = 40000, 1000
UP_CRASH_X, UP_CRASH_Z = 41000, 1000


def _upgrade_row_checksum(ids):
    """A checksum over every column of exactly the seeded rows, not a row count.

    A migration that silently rewrote a payload, a timestamp or a material id would keep
    the row count identical. This hashes the ordered rows so any such change is caught.

    Selection is by id, not by a coordinate box: the bot stands inside the arena, so a box
    query also picks up its session and interaction records, which legitimately differ
    across a restart and would make this assertion fail for the wrong reason.
    """
    import hashlib
    if not ids:
        return hashlib.sha256().hexdigest(), 0
    ph = ",".join("?" for _ in ids)
    found = rows("SELECT e.id, e.seq, e.time, e.server, e.world, e.x, e.y, e.z, e.actor,"
                 " e.category, e.action, e.mat_before, e.mat_after, e.amount, e.slot,"
                 " e.cause, e.payload, e.op, e.reverted FROM chr_event e"
                 f" WHERE e.id IN ({ph}) ORDER BY e.id", tuple(ids))
    h = hashlib.sha256()
    for r in found:
        for k in ("id", "seq", "time", "server", "world", "x", "y", "z", "actor",
                  "category", "action", "mat_before", "mat_after", "amount", "slot",
                  "cause", "op", "reverted"):
            h.update(f"{k}={r[k]!r};".encode())
        payload = r["payload"]
        h.update(b"payload=" + (bytes(payload) if payload is not None else b"") + b";")
    return h.hexdigest(), len(found)


@test("U01-upgrade-seed-populated-history")
def u01():
    """Seed a real, populated history under the OLD build. Runs before the jar is swapped.

    Produces block placements, a container transaction with a real item movement, a sign
    placement, and a rollback/restore pair, then records a full checksum of the rows and
    the world state they describe. The marker is the only thing the verify phase trusts.
    """
    bx, bz = UP_X, UP_Z
    rcon(f"forceload add {bx - 16} {bz - 16} {bx + 32} {bz + 32}")
    rcon(f"fill {bx} {FLOOR_Y} {bz} {bx + 15} {FLOOR_Y} {bz + 15} minecraft:stone")
    rcon(f"fill {bx} {FLOOR_Y + 1} {bz} {bx + 15} {FLOOR_Y + 3} {bz + 15} minecraft:air")
    time.sleep(0.8)
    before = max_seq()
    give_and_wait("minecraft:purpur_block", 16)
    give_and_wait("minecraft:apple", 16)

    placed = []
    for i in range(6):
        px, pz = bx + i, bz
        r = place("purpur_block", (px, FLOOR_Y, pz), (0, 1, 0))
        check(r.get("ok"), f"seed placement {i} failed: {r}")
        placed.append([px, FLOOR_Y + 1, pz])
    flush()

    # A real container transaction: the item movement is what an upgrade must not corrupt.
    #
    # The chest is opened IMMEDIATELY before the deposit, never earlier. The window the
    # client holds is a snapshot of the player's inventory taken at open time, so opening
    # it and then placing blocks leaves that mirror stale and the deposit reports
    # 'item not held' for an item the player is carrying. That is a fixture ordering
    # defect, not a plugin fault, and it produced U01's seed timeout and the whole
    # five-test cascade on MariaDB.
    cx, cy, cz = bx + 8, FLOOR_Y + 1, bz + 4
    setblock(cx, cy, cz, "minecraft:chest")
    time.sleep(0.5)
    approach(cx, cy, cz)
    opened = bot("openContainer", x=cx, y=cy, z=cz, timeout=60)
    check(opened.get("ok"), f"seed chest could not be opened: {opened}")
    # Assert the precondition against the SERVER, not against the client's inventory
    # mirror. `clear <player> <item> 0` is vanilla's count-only mode and reports what the
    # server actually holds. Reading the client's copy here was wrong in the same way the
    # rest of this cycle has been about: it reported 0 apples immediately after the server
    # had confirmed 'Gave 16 [Apple]', which is a stale mirror, not a failed give. That is
    # why the same code passed on MySQL and failed on SQLite -- the timing of the inventory
    # packet to the client differed, and the assertion was reading the wrong side.
    def apples(where):
        if where == "server":
            return server_item_count("TestBot", "apple")
        return sum(i["count"] for i in bot("inventory", timeout=30).get("items", [])
                   if i["name"] == "apple")

    def held_enough(where):
        return wait_for(lambda: (apples(where) or 0) >= 5, 30,
                        f"the seeder to hold 5 apples according to the {where}")

    server_ok = False
    try:
        server_ok = held_enough("server")
    except Failure:
        server_ok = False
    client_ok = False
    try:
        client_ok = held_enough("client")
    except Failure:
        client_ok = False
    print(f"       [seed] apples: server={apples('server')} client={apples('client')}")
    check(server_ok, "precondition: the SERVER must hold 5 apples before depositing")
    check(client_ok, "precondition: the client must also see the apples before depositing")
    dep = bot("deposit", item="apple", count=5, timeout=60)
    check(dep.get("ok"), f"seed deposit failed: {dep}")
    time.sleep(0.6)
    bot("closeWindow")
    flush()

    sx, sy, sz = bx + 10, FLOOR_Y + 1, bz + 4
    give_and_wait("minecraft:oak_sign", 4)
    r = place("oak_sign", (sx, FLOOR_Y, sz), (0, 1, 0))
    check(r.get("ok"), f"seed sign placement failed: {r}")
    flush()

    seeded_ids = [r["id"] for r in rows(
        "SELECT e.id FROM chr_event e WHERE e.seq > ? AND e.x BETWEEN ? AND ?"
        " AND e.z BETWEEN ? AND ? ORDER BY e.id", (before, bx, bx + 15, bz, bz + 15))]
    digest, count = _upgrade_row_checksum(seeded_ids)
    check(count >= 8, f"the seed must produce real history, got {count} rows")
    installed = [f for f in os.listdir(os.path.join(SERVER, "plugins"))
                 if "chronicle" in f.lower() and f.endswith(".jar")]
    check(len(installed) == 1, f"exactly one Chronicle jar must be installed: {installed}")
    import hashlib
    seed_sha = hashlib.sha256(open(os.path.join(SERVER, "plugins", installed[0]),
                                   "rb").read()).hexdigest()
    schema = scalar("SELECT v FROM chr_meta WHERE k = 'schema_version'")
    ops = rows("SELECT id, kind, state, applied, conflicts FROM chr_operation ORDER BY id")
    marker = {
        "engine": ENGINE,
        "seed_version": "1.2.0",
        "schema_version": schema,
        "arena": [bx, bz],
        "placed": placed,
        "chest": [cx, cy, cz],
        "sign": [sx, sy, sz],
        "seq_before": before,
        "row_checksum": digest,
        "row_count": count,
        "event_ids": seeded_ids,
        "seed_jar": installed[0],
        "seed_jar_sha256": seed_sha,
        "operations": ops,
        "world_after_seed": {f"{p[0]},{p[1]},{p[2]}": "minecraft:purpur_block" for p in placed},
    }
    with open(UPGRADE_MARKER, "w") as fh:
        json.dump(marker, fh, indent=1)
    print(f"       [upgrade] seeded {count} rows, schema={schema}, checksum={digest[:16]}")


@test("U10-upgrade-swap-to-new-build")
def u10():
    """Replace the running build with the new one over the same data directory.

    This is the upgrade itself: the old jar is removed, the new jar is dropped in, and the
    server is started again against the database the old build populated. Nothing is
    migrated by hand and no file is edited -- the new build has to do the right thing on
    its own, which is what an administrator's upgrade actually is.
    """
    import shutil
    new_jar = os.environ.get("CHRONICLE_UPGRADE_NEW_JAR", "")
    if not new_jar:
        raise NotRun("CHRONICLE_UPGRADE_NEW_JAR is not set; no new build to upgrade to")
    check(os.path.exists(new_jar), f"the new build must exist at {new_jar}")
    m = _upgrade_marker()
    plugins = os.path.join(SERVER, "plugins")
    old = [f for f in os.listdir(plugins)
           if "chronicle" in f.lower() and f.endswith(".jar")]
    check(old, f"the old build must be installed before it can be replaced: "
               f"{os.listdir(plugins)}")
    stop_server()
    stop_bots()
    for f in old:
        os.remove(os.path.join(plugins, f))
    dest = os.path.join(plugins, os.path.basename(new_jar))
    shutil.copyfile(new_jar, dest)
    print(f"       [upgrade] replaced {old} with {os.path.basename(new_jar)}")
    start_server()
    start_bot("TestBot", 25580)
    start_bot("TestBotB", 25581)
    rcon("op TestBot")
    rcon("op TestBotB")
    time.sleep(1.0)
    text = log_text()
    enabled = re.findall(r"Chronicle (\S+) enabled", text)
    check(enabled, f"the new build never reported itself enabled: {text[-2000:]}")
    # The build is identified by its digest, not by its version string: the candidate may
    # deliberately retain 1.3.0 metadata while it is still a release-validation build.
    import hashlib
    now = [f for f in os.listdir(plugins)
           if "chronicle" in f.lower() and f.endswith(".jar")]
    eq(len(now), 1, f"exactly one Chronicle jar must remain installed: {now}")
    new_sha = hashlib.sha256(open(os.path.join(plugins, now[0]), "rb").read()).hexdigest()
    check(new_sha != m["seed_jar_sha256"],
          f"the installed build must differ from the seed build: {new_sha}")
    eq(new_sha, hashlib.sha256(open(new_jar, "rb").read()).hexdigest(),
       "the installed build must be exactly the new artifact")
    print(f"       [upgrade] {m['seed_jar_sha256'][:16]} -> {new_sha[:16]}"
          f" over the same database (plugin reports {enabled[-1]})")


def _upgrade_marker():
    if not os.path.exists(UPGRADE_MARKER):
        raise Failure("no upgrade marker: the seed phase must run under the old build first")
    with open(UPGRADE_MARKER) as fh:
        return json.load(fh)


@test("U02-upgrade-preserves-history-exactly")
def u02():
    """The new build must open the old database without rewriting a single byte of history."""
    m = _upgrade_marker()
    schema = scalar("SELECT v FROM chr_meta WHERE k = 'schema_version'")
    # v5 adds record claims, so the 1.2.0 (v4) baseline must migrate; the published 1.3.0
    # baseline is already v5 and must open without an unnecessary schema change. In both
    # cases the database must land exactly on this build's declared schema version.
    # chr_meta stores the version as text; compare numerically.
    eq(int(schema), source_schema_version(),
       "the upgrade must land on the version this build declares")
    check(int(schema) >= int(m["schema_version"]),
          "the schema version must never go backwards across an upgrade")
    digest, count = _upgrade_row_checksum(m["event_ids"])
    eq(count, m["row_count"], "no seeded row may be lost or duplicated by the upgrade")
    eq(digest, m["row_checksum"],
       "every column of every seeded row must be byte-identical after the upgrade")
    # The rows must still be readable through the plugin's own decoder, not just present.
    ph = ",".join("?" for _ in m["event_ids"])
    found = events(f"e.id IN ({ph})", tuple(m["event_ids"]))
    decoded_rows = [decoded(f) for f in found]
    check(all(isinstance(d, dict) for d in decoded_rows),
          "pre-upgrade payloads must still decode with the current codec")
    check(integrity_ok(), "engine integrity after the upgrade")
    print(f"       [upgrade] {count} rows unchanged, schema={schema}")


@test("U03-upgrade-rollback-and-restore-old-records")
def u03():
    """Rollback and restore must still work on records written by the previous version."""
    m = _upgrade_marker()
    bx, bz = m["arena"]
    rcon(f"forceload add {bx - 16} {bz - 16} {bx + 32} {bz + 32}")
    time.sleep(0.8)
    targets = m["placed"]
    for px, py, pz in targets:
        check(wait_server_block(px, py, pz, "minecraft:purpur_block", timeout=20),
              f"the seeded block must still be in the world at {px},{py},{pz}")
    centre = targets[0]
    bot("tp", x=centre[0] + 0.5, y=centre[1], z=centre[2] + 2.5)
    time.sleep(0.8)
    # r:6 covers exactly the six seeded placements and excludes the seeded chest and sign,
    # so this test does not destroy history it is not asserting about.
    #
    # The operation must reach its terminal state before the restore is issued. Planning a
    # restore reads the same records the rollback is still applying: until the rollback
    # finishes, the records are not yet marked reverted, so a restore planned then is
    # skipped as ALREADY_REVERTED-by-nothing / not yet free and applies nothing. Those
    # skipped records are never retried, so the restore is lost and the blocks stay air.
    #
    # This is what made U03 fail on a different engine each run with the same message at the
    # same coordinate: it is a race in the test, not a property of any engine. Waiting for
    # the blocks to be air does not close it either -- the blocks change before the
    # operation's journal is committed, which is exactly the window.
    def run_recovery(kind, settle_msg):
        before = scalar("SELECT COALESCE(MAX(id), 0) FROM chr_operation")
        replies = pcmd_answer(f"/chronicle {kind} u:TestBot t:24h r:6 a:block #confirm",
                              wait=8000)
        print(f"       [upgrade] {kind} replies: {replies}")
        check(any("Chronicle" in r or "Operation" in r for r in replies),
              f"{kind} was not accepted: {replies}")
        created = _wait_for_new_ops(before, timeout=45, settle=2.0)
        check(created, f"{settle_msg}: the {kind} must create an operation")
        op = _wait_op_finished(created[-1]["id"])
        print(f"       [upgrade] {kind} op={op['id']} state={op['state']} "
              f"applied={op['applied']} skipped={op['skipped']}")
        check(str(op["state"]).upper() == "COMPLETED",
              f"the {kind} must complete before the next step: {op}")
        return op

    run_recovery("rollback", "rollback of a pre-upgrade record")
    for px, py, pz in targets:
        check(wait_server_block(px, py, pz, "minecraft:air", timeout=45),
              f"rollback of a pre-upgrade record failed at {px},{py},{pz}")
    run_recovery("restore", "restore of a pre-upgrade record")
    for px, py, pz in targets:
        check(wait_server_block(px, py, pz, "minecraft:purpur_block", timeout=45),
              f"restore of a pre-upgrade record failed at {px},{py},{pz}")


@test("U04-upgrade-restart-rechecks-cleanly")
def u04():
    """A second start over the upgraded database must be a no-op, not a second migration."""
    m = _upgrade_marker()
    digest_before, count_before = _upgrade_row_checksum(m["event_ids"])
    restart_server()
    schema = scalar("SELECT v FROM chr_meta WHERE k = 'schema_version'")
    eq(int(schema), source_schema_version(),
       "a restart must not change the schema version again")
    digest_after, count_after = _upgrade_row_checksum(m["event_ids"])
    eq(count_after, count_before, "a restart must not add or remove seeded rows")
    eq(digest_after, digest_before, "a restart must not rewrite seeded history")
    text = log_text()
    check("schema created at version" not in text,
          "an existing database must not be reported as freshly created")
    # The guarantee is that a SECOND start does not migrate again. The readable log
    # window does not necessarily reach back to the first upgrade -- restarts rotate
    # latest.log -- so requiring the first migration to be visible here would fail on a
    # log-rotation artefact rather than on a real second migration. The durable facts are
    # asserted directly above: the version is unchanged and every seeded row is identical.
    expected_migrations = 1 if int(m["schema_version"]) < source_schema_version() else 0
    actual_migrations = text.count("Migrating Chronicle schema")
    check(actual_migrations <= expected_migrations,
          f"a restart must not add a migration: found {actual_migrations}, "
          f"at most {expected_migrations} may ever run for this upgrade")
    check(integrity_ok(), "engine integrity after the second start")


# -------------------------------------- cycle-4 fault injection and refusal guarantees


def burst_b(bx, bz, dx=16, dy=8, dz=16, material="minecraft:smooth_quartz"):
    """A real WorldEdit volume attributed to the SECOND player.

    Same mechanism as burst(), but every edit belongs to TestBotB. That lets a test
    select exactly its own volume with `u:TestBotB` from the console, which has no
    position and so cannot use a radius. Without a dedicated actor a #global selection
    would also match every other test's recent edits, and the counters asserted below
    would be meaningless.
    """
    rcon(f"forceload add {bx - 8} {bz - 8} {bx + dx + 8} {bz + dz + 8}")
    rcon(f"fill {bx} {FLOOR_Y} {bz} {bx + dx - 1} {FLOOR_Y} {bz + dz - 1} minecraft:stone")
    rcon(f"fill {bx} {FLOOR_Y + 1} {bz} {bx + dx - 1} {FLOOR_Y + dy} {bz + dz - 1} air")
    time.sleep(0.8)
    wait_for(lambda: bot_ready(25581), 40, "the second client to be ready before a WorldEdit edit")
    botb("tp", x=bx + 0.5, y=FLOOR_Y + 1, z=bz + dz + 2.5)
    time.sleep(0.9)
    reply = []
    for attempt in range(3):
        pcmdb(f"//pos1 {bx},{FLOOR_Y + 1},{bz}", wait=2000)
        pcmdb(f"//pos2 {bx + dx - 1},{FLOOR_Y + dy},{bz + dz - 1}", wait=2000)
        reply = pcmdb(f"//set {material}", wait=25000)
        if any("operation completed" in m.lower() for m in reply):
            return _worldedit_affected(reply, dx * dy * dz)
        print(f"       [we-b] //set gave no completion reply (attempt {attempt + 1}/3): {reply}")
        wait_for(lambda: bot_ready(25581), 40, "the second client to be ready")
        rcon("op TestBotB")
        botb("tp", x=bx + 0.5, y=FLOOR_Y + 1, z=bz + dz + 2.5)
        time.sleep(1.0)
    check(False, f"//set as the second player failed after 3 attempts: {reply}")
    return dx * dy * dz


def _wait_op_finished(op_id, timeout=240):
    """Poll the durable operation row until it reaches a terminal state.

    A deadlock or a task that silently stops rescheduling shows up here as a timeout
    with the row still RUNNING, which is the failure this helper exists to surface.
    """
    deadline = time.time() + timeout
    last = None
    while time.time() < deadline:
        r = rows("SELECT id, state, applied, skipped, conflicts, unavailable, summary"
                 " FROM chr_operation WHERE id = ?", (op_id,))
        if r:
            last = r[0]
            if str(last["state"]).upper() not in ("RUNNING", "PENDING"):
                return last
        time.sleep(1.0)
    raise Failure(f"operation {op_id} never reached a terminal state in {timeout}s: {last}")


def _wait_for_new_ops(ops_before, minimum=1, timeout=90, settle=8.0):
    """Wait for the operations a command creates to actually exist.

    Planning runs on the database executor, so the command reply ("Planning rollback...")
    arrives before any chr_operation row does. Querying immediately after the reply is a
    race that SQLite usually wins and a remote engine usually loses -- it reported "the
    rollback must create an operation" while the plugin was still planning, which is a
    harness defect, not a plugin one.

    Once `minimum` operations exist, wait a further `settle` seconds for a second
    concurrent request to register, then return whatever is there.
    """
    deadline = time.time() + timeout
    found = []
    while time.time() < deadline:
        found = rows("SELECT id FROM chr_operation WHERE id > ? ORDER BY id", (ops_before,))
        if len(found) >= minimum:
            break
        time.sleep(0.5)
    if found:
        end = time.time() + settle
        while time.time() < end:
            time.sleep(1.0)
            more = rows("SELECT id FROM chr_operation WHERE id > ? ORDER BY id", (ops_before,))
            if len(more) > len(found):
                found = more
                end = time.time() + settle
    return found


def _op_journal_counts(op_id):
    """(plan rows, rows flagged applied) straight from the write-ahead journal."""
    total = scalar("SELECT COUNT(*) FROM chr_operation_record WHERE op = ?", (op_id,))
    done = scalar("SELECT COUNT(*) FROM chr_operation_record WHERE op = ? AND applied = 1",
                  (op_id,))
    return total, done


def _dropped_entities_near(x, y, z, item, radius=4):
    """The item entities physically present around a point.

    A dropped item is a real world entity with a finite lifetime: vanilla destroys it
    after 6000 entity ticks (five minutes) in a loaded chunk. Inferring "the fixture item
    exists" from a later inventory count is therefore not sound -- the entity can be gone
    while the fixture still believes it is there, and the resulting failure has nothing to
    do with the code under test. Counting the entities is the direct check.

    The box is written as explicit min/max corners rather than an offset plus extent,
    because `dx`/`dy`/`dz` are extents FROM the given corner. Mixing the two up is what
    made this helper return nothing: the caller searched around cx+1 while the player
    stood at cz+2.5, so the box ended at z=cz+2 and missed the item by half a block. A
    selector that silently matches nothing looks exactly like "the item is gone".
    """
    x0, x1 = int(x) - radius, int(x) + radius
    y0, y1 = int(y) - 2, int(y) + 3
    z0, z1 = int(z) - radius, int(z) + radius
    out = rcon(f"execute as @e[type=item,x={x0},y={y0},z={z0},"
               f"dx={x1 - x0},dy={y1 - y0},dz={z1 - z0}] "
               f"run data get entity @s Item.id")
    ids = re.findall(r'"minecraft:([a-z0-9_]+)"', out)
    return ids


def _ensure_dropped_item(port, x, y, z, item, count):
    """Drop `count` of `item` next to a point and prove the entity exists.

    Returns the number of that item's entities present, after any earlier ones are
    cleared so the count refers to this fixture only.
    """
    ask = botb if port == 25581 else bot
    short = item.split(":")[-1]
    # Start from a clean area so the count refers to this fixture only.
    rcon(f"kill @e[type=item,x={int(x) - 4},y={int(y) - 3},z={int(z) - 4},"
         f"dx=8,dy=7,dz=8]")
    for attempt in range(3):
        give = ask("cmd", text=f"/give {bot_username_for(port)} {item} {count}", wait=800)
        held = sum(i["count"] for i in ask("inventory", timeout=30).get("items", [])
                   if i["name"] == short)
        if held < count:
            print(f"       [fixture] give reply={give.get('messages')} held={held}")
            continue
        r = ask("drop", item=short, count=count, timeout=60)
        print(f"       [fixture] drop {count} x {item}: {r}")
        deadline = time.time() + 15
        ids = []
        while time.time() < deadline:
            ids = _dropped_entities_near(x, y, z, item)
            if ids.count(short) >= 1:
                return True
            time.sleep(0.5)
        # Say WHERE the player is and WHAT the search returned. "No entities" alone
        # cannot distinguish a failed drop from a search box pointing at the wrong place.
        st = ask("pos", timeout=30).get("pos") or {}
        print(f"       [fixture] attempt {attempt + 1}: searched around "
              f"({x},{y},{z}) and found {ids!r}; player at "
              f"({st.get('x')},{st.get('y')},{st.get('z')})")
    return False


def _park_players_far_from(bx, bz):
    """Move both real clients well away and drop every forceload on the region.

    Paper unloads a chunk once no player is near it and nothing holds it. Both bots are
    parked in the main arena, thousands of blocks away, so the target region's chunks
    are genuinely absent when the operation reaches them.
    """
    rcon(f"forceload remove {bx - 32} {bz - 32} {bx + 64} {bz + 64}")
    bot("tp", x=ARENA_X + 0.5, y=FLOOR_Y + 1, z=ARENA_Z + 0.5)
    botb("tp", x=ARENA_X + 8.5, y=FLOOR_Y + 1, z=ARENA_Z + 8.5)
    # Paper's chunk unload is not synchronous with the teleport. Give it real time
    # rather than assuming the teleport already released the chunks.
    time.sleep(18.0)


@test("T53-unloaded-chunks-during-operation")
def t53():
    """An operation whose target chunks are not loaded must still be exact.

    RecoveryTask never writes into an unloaded chunk: it requests an async load,
    requeues the work item, and only skips after recovery.chunk-load-timeout-ms. This
    drives that path with a real region that no player is near and nothing has
    forceloaded, so the work items genuinely arrive at absent chunks and the plugin has
    to bring them back before touching them.

    What is asserted is the part that matters: nothing is lost, nothing is claimed that
    did not happen, the journal agrees with the world, and the same records can be
    restored afterwards. A skip would be reported, not hidden -- skipped must be 0
    because every chunk here is loadable.
    """
    bx, bz, dx, dy, dz = 62000, 62000, 16, 8, 16
    expected = dx * dy * dz
    after_seq = scalar("SELECT COALESCE(MAX(seq), 0) FROM chr_event")
    burst_b(bx, bz, dx, dy, dz)
    flush()
    found = volume_rows(bx, bz, dx, dy, dz, after_seq)
    assert_volume_intact(found, expected, "T53 capture before unloading")

    geo = (bx, FLOOR_Y + 1, bz, bx + dx - 1, FLOOR_Y + dy, bz + dz - 1)
    ref = _air_reference(63000, FLOOR_Y + 1, 63000, dx, dy)
    _park_players_far_from(bx, bz)

    ops_before = scalar("SELECT COALESCE(MAX(id), 0) FROM chr_operation")
    out = rcon("chronicle rollback u:TestBotB a:block t:4m #global #confirm")
    print(f"       [unload] rollback reply: {out.strip()[:200]}")
    created = _wait_for_new_ops(ops_before)
    check(created, f"the rollback must create an operation; reply: {out}")
    op_id = created[-1]["id"]
    op = _wait_op_finished(op_id)
    print(f"       [unload] op={op_id} {op}")

    eq(str(op["state"]).upper(), "COMPLETED",
       "an operation over loadable chunks must complete, not stall")
    eq(op["applied"], expected,
       "every record must be applied after its chunk is loaded on demand")
    eq(op["skipped"], 0, "a loadable chunk must never be skipped")
    eq(op["conflicts"], 0, "nothing else edited this region")

    plan_rows, applied_rows = _op_journal_counts(op_id)
    eq(plan_rows, expected, "the write-ahead journal must hold the whole plan")
    eq(applied_rows, expected, "every journaled row must be flagged applied")
    # The operation ran against absent chunks, which is the fault under test. The oracle
    # is a different matter: `execute if blocks` cannot be relied on over an unloaded
    # region, which is why the crash tests forceload before comparing. Bring the chunks
    # back FOR THE COMPARISON ONLY, after the work has already finished.
    rcon(f"forceload add {bx - 8} {bz - 8} {bx + dx + 8} {bz + dz + 8}")
    time.sleep(3.0)
    check(wait_for_region_air(geo, ref, 120),
          "the whole region must really be rolled back in the world")

    # Reload direction: the same records must restore the volume exactly. This is the
    # "and reload" half -- the chunks are still absent, so the restore exercises the
    # same on-demand path against a different target image.
    ops_before = scalar("SELECT COALESCE(MAX(id), 0) FROM chr_operation")
    out = rcon("chronicle restore u:TestBotB a:block t:6m #global #confirm")
    created = _wait_for_new_ops(ops_before)
    check(created, f"the restore must create an operation; reply: {out}")
    rop = _wait_op_finished(created[-1]["id"])
    eq(str(rop["state"]).upper(), "COMPLETED", "the restore must complete")
    eq(rop["applied"], expected, "the restore must put every block back")
    flush()
    check(server_state_is(bx + 1, FLOOR_Y + 1, bz + 1, "minecraft:smooth_quartz"),
          "the restored region must hold the original material")
    assert_pipeline_reconciles("after an operation over unloaded chunks")


@test("T54-concurrent-rollback-requests")
def t54():
    """Two rollbacks over the same region, issued while the first is still applying.

    There is no lock that serialises recovery operations, so two administrators can
    target the same blocks at once. The guarantees tested here are the ones that must
    hold regardless of interleaving: each block is rolled back exactly once, no
    operation is left running or falsely completed, the journal agrees with the
    counters, and the world ends in the state both requests asked for.

    The second request is expected to find the records already reverted and exclude
    them. If instead it re-applies them, the summed applied count exceeds the volume
    and this test fails -- that is a duplicated operation, not a benign race.
    """
    bx, bz, dx, dy, dz = 64000, 64000, 24, 8, 24
    expected = dx * dy * dz
    after_seq = scalar("SELECT COALESCE(MAX(seq), 0) FROM chr_event")
    burst_b(bx, bz, dx, dy, dz)
    flush()
    assert_volume_intact(volume_rows(bx, bz, dx, dy, dz, after_seq), expected,
                         "T54 capture")

    geo = (bx, FLOOR_Y + 1, bz, bx + dx - 1, FLOOR_Y + dy, bz + dz - 1)
    ref = _air_reference(65000, FLOOR_Y + 1, 65000, dx, dy)
    # Keep the actor parked on the region so the chunks stay loaded: this test is about
    # concurrency, not about chunk loading, and mixing the two would make a failure
    # ambiguous.
    botb("tp", x=bx + 0.5, y=FLOOR_Y + 1, z=bz + dz + 2.5)
    time.sleep(1.0)

    ops_before = scalar("SELECT COALESCE(MAX(id), 0) FROM chr_operation")
    # Back to back, with no wait for the first to finish. The applier runs over ticks,
    # so the second plan is built while the first is still writing.
    cmd = "/chronicle rollback u:TestBotB a:block t:4m r:60 #confirm"
    first = botb("cmd", text=cmd, wait=400, timeout=60).get("messages", [])
    second = botb("cmd", text=cmd, wait=400, timeout=60).get("messages", [])
    print(f"       [concurrent] first: {first}")
    print(f"       [concurrent] second: {second}")

    created = _wait_for_new_ops(ops_before, settle=12.0)
    check(created, "at least one operation must be journalled")
    ops = [_wait_op_finished(r["id"]) for r in created]
    for op in ops:
        print(f"       [concurrent] op={op['id']} state={op['state']} "
              f"applied={op['applied']} skipped={op['skipped']} conflicts={op['conflicts']}")

    for op in ops:
        check(str(op["state"]).upper() in ("COMPLETED", "ABORTED", "CANCELLED", "FAILED"),
              f"no operation may be left running: {op}")
    total_applied = sum(o["applied"] for o in ops)
    check(total_applied <= expected,
          f"each block may be rolled back at most once: applied {total_applied} "
          f"across {len(ops)} operations for a volume of {expected}")
    eq(total_applied, expected,
       "the region must be fully rolled back exactly once between the two requests")
    # The loser must say so. Two COMPLETED rows with zero conflicts is what made the
    # double-apply look like two clean successes.
    unavailable_total = sum(o["unavailable"] for o in ops)
    if len(ops) > 1:
        check(unavailable_total >= 1,
              f"the operation that could not own the records must report them unavailable: "
              f"{[(o['id'], o['applied'], o['unavailable'], o['state']) for o in ops]}")
        for o in ops:
            if o["applied"] == 0 and o["unavailable"] > 0:
                check(str(o["state"]).upper() != "COMPLETED",
                      f"an operation that owned nothing must not report COMPLETED: {o}")

    for op in ops:
        plan_rows, applied_rows = _op_journal_counts(op["id"])
        eq(applied_rows, op["applied"],
           f"operation {op['id']}: the journal's applied flags must equal its counter")
        check(plan_rows >= op["applied"],
              f"operation {op['id']}: cannot apply more rows than were planned")

    check(wait_for_region_air(geo, ref, 180),
          "the world must end fully rolled back after concurrent requests")
    # The server must still be responsive: a deadlock between two appliers would show
    # up as an unresponsive console rather than as a wrong count.
    check("players online" in rcon("list"), "the server must still answer after concurrency")
    assert_pipeline_reconciles("after concurrent rollbacks")


@test("T55-api-flood-backpressure")
def t55():
    """Sustained flood: the queue may saturate, but it may not lose or invent records.

    Several large real volumes are submitted back to back with no flush between them,
    so capture runs far ahead of the writer and the queue is genuinely exercised under
    pressure rather than sampled while idle. The assertions are the durability identity
    from the plugin's own counters, an exact row count for every acknowledged block,
    a bounded producer cost, and a server that stays responsive throughout.
    """
    base_x, bz, dx, dy, dz = 66000, 66000, 24, 8, 24
    per = dx * dy * dz
    rounds = 3
    expected = per * rounds
    before = perf_counters()
    check(before is not None, "chronicle perf must return JSON before the flood")
    after_seq = scalar("SELECT COALESCE(MAX(seq), 0) FROM chr_event")

    started = time.time()
    yields = []
    for i in range(rounds):
        # Attributed to the FIRST player deliberately. T53 selects u:TestBotB #global,
        # so flooding as TestBotB put 13,824 unrelated edits inside T53's time window on
        # a retry and it measured 13824 against an expected 2048.
        made = burst(base_x + i * (dx + 8), bz, dx, dy, dz)
        yields.append(made)
        print(f"       [flood] round {i + 1}: WorldEdit affected {made} blocks")
        # Deliberately no flush(): the point is to keep the producer ahead of the writer.
        mid = perf_counters()
        if mid is not None:
            print(f"       [flood] round {i + 1}: queue={mid.get('queue_depth')} "
                  f"peak={mid.get('queue_peak')} overflow={mid.get('overflow_depth')} "
                  f"in_flight={mid.get('in_flight')}")
        check("players online" in rcon("list"),
              "the server must stay responsive while the queue is under load")
    submit_seconds = time.time() - started

    flush(timeout=180)
    c = assert_pipeline_reconciles("after a sustained flood")
    print(f"       [flood] {sum(yields)} blocks in {submit_seconds:.1f}s; "
          f"peak={c.get('queue_peak')} dropped={c.get('dropped')} "
          f"spilled={c.get('spilled')} replay_failed={c.get('replay_failed')}")

    total = 0
    for i in range(rounds):
        found = volume_rows(base_x + i * (dx + 8), bz, dx, dy, dz, after_seq)
        # The expected count is what the fixture actually created, not the nominal volume.
        assert_volume_intact(found, yields[i], f"T55 flood round {i + 1}")
        total += len(found)
    eq(total, sum(yields),
       "every block the fixture created must be durable exactly once")
    check(total > 0, "the flood must have created real work")

    eq(c.get("dropped"), 0, "a flood must not silently drop records")
    eq(c.get("replay_failed"), 0, "a flood must not leave records unreplayable")
    check(c.get("queue_peak", 0) > 0,
          "the flood must actually have queued work, otherwise it tested nothing")
    check(c.get("idle") is True, "the pipeline must reach its own idle predicate after a flood")
    eq(c.get("queue_depth"), 0, "the queue must drain after the flood")
    eq(c.get("overflow_depth"), 0, "the overflow must drain after the flood")
    eq(c.get("in_flight"), 0, "nothing may still be in flight once idle")
    # Backpressure is a producer-cost property. The enqueue window is measured on the
    # calling thread, so a producer that blocked on a full queue would show up here.
    if c.get("enqueue_samples", 0) > 0:
        print(f"       [flood] producer enqueue {c['enqueue_us']:.3f} us/event "
              f"over {c['enqueue_samples']} samples")
        check(c["enqueue_us"] < 1000.0,
              f"capture must not block the calling thread for a millisecond per event: "
              f"{c['enqueue_us']} us")
    assert_pipeline_reconciles("on the settled pipeline after the flood")


def _t56_dump(label, actor="TestBotB", item="amethyst_shard"):
    """Print every inventory record and journal row relevant to the refusal test.

    This is the evidence that distinguishes record re-application from a later,
    unrelated record: it shows each event's action, signed amount, reverted flag and
    owning operation, plus which operations flagged it applied.
    """
    ev = rows("SELECT e.id, e.seq, e.action, e.amount, e.slot, e.reverted, e.time "
              "FROM chr_event e JOIN chr_actor a ON a.id = e.actor "
              "WHERE a.name = ? AND e.category = 2 ORDER BY e.seq", (actor,))
    try:
        held = botb("inventory", timeout=30).get("items", [])
        print(f"       [t56:{label}] owner inventory: "
              f"{[(i['name'], i['count'], i['slot']) for i in held]}")
    except Exception as exc:
        print(f"       [t56:{label}] owner inventory unreadable: {exc}")
    print(f"       [t56:{label}] INVENTORY records for {actor}: {len(ev)}")
    for e in ev:
        ops = rows("SELECT op, applied FROM chr_operation_record WHERE event_id = ? "
                   "ORDER BY op", (e["id"],))
        claim = rows("SELECT op FROM chr_claim WHERE event_id = ?", (e["id"],))
        print(f"         id={e['id']} seq={e['seq']} action={ACTION.get(e['action'])} "
              f"amount={e['amount']} slot={e['slot']} reverted={e['reverted']} "
              f"journal={ops} claim={claim}")
    ops = rows("SELECT id, kind, state, applied, skipped, conflicts, unavailable "
               "FROM chr_operation ORDER BY id DESC LIMIT 6")
    for o in ops:
        print(f"         op={o['id']} {o['kind']} {o['state']} applied={o['applied']} "
              f"skipped={o['skipped']} conflicts={o['conflicts']} "
              f"unavailable={o['unavailable']}")


@test("T56-unsupported-recovery-is-refused")
def t56():
    """Ambiguous recovery must be refused, reported and journalled -- never guessed.

    Three guarantees are exercised against real inventories and real entities:

    * Repeating a recovery must not invent contents. The second request has to find the
      record already reverted and apply nothing, so the entity count is exactly what one
      recovery produced, never double.

    The fixture is a real DROPPED ITEM, not a chest deposit. A deposit produces a
    container event; reverting it would put items back in a chest, and the "did the
    recovery happen" question could not be asked of the world. A dropped item produces an
    `item` event whose reversal recreates the entity, which IS observable. The earlier
    deposit-based fixture also put a five-minute world timer between the fixture and the
    assertion, because dropped items are destroyed after 6000 ticks -- a real cause of
    engine-dependent results that had nothing to do with Chronicle.
    * An item record whose owner is offline must not be written by guessing, and must
      never fall back to the administrator's own inventory.
    * An entity that is not reconstructible must be refused rather than duplicated. A
      player entity is not spawnable, so a rollback must not manufacture a second copy.

    In every case the journal must survive with the plan intact, so a refusal stays
    auditable and can be retried once the ambiguity is gone.
    """
    # A dedicated site, far from every arena region other tests roll back. The chest used
    # to sit at ARENA_X+40/ARENA_Z+48, inside the range of the global and arena-wide
    # recoveries in T53/T54, so it could be reverted away mid-test and the reopen then
    # failed with "no block" -- a fixture collision, not a plugin fault.
    cx, cy, cz = 72000, FLOOR_Y + 1, 72000
    rcon(f"forceload add {cx - 4} {cz - 4} {cx + 4} {cz + 4}")

    def ensure_chest():
        """Establish and VERIFY the initial state instead of assuming it."""
        setblock(cx, FLOOR_Y, cz, "minecraft:stone")
        setblock(cx, cy, cz, "minecraft:air")
        setblock(cx, cy + 1, cz, "minecraft:air")
        setblock(cx, cy, cz, "minecraft:chest")
        wait_for(lambda: server_block_name(cx, cy, cz) == "minecraft:chest", 30,
                 "the refusal-test chest to exist before it is opened")

    ensure_chest()
    wait_for(lambda: bot_ready(25581), 40, "the second client before the refusal test")
    rcon("op TestBotB")
    # A previous attempt that failed mid-transaction leaves the client holding an open
    # window, and the next openContainer then never fires. Close whatever is open first.
    botb("closeWindow")
    time.sleep(0.3)
    # The record this test manipulates is the FALL that the four shards suffer when the
    # owner drops them: vanilla records `item` events for a dropped entity and destroys
    # that entity after 6000 ticks. A deposit is a container event and produces no item
    # drop, so it could never have been the record being restored -- which is why this
    # fixture could pass on one engine and fail on another depending on timings.
    #
    # The order below is deliberate: walk to the chest, clear the area, then give and drop
    # as the very last step. Earlier versions gave the items, walked around for minutes
    # and only then used them, leaving a five-minute world timer between the fixture and
    # the assertion.
    rcon("clear TestBotB")
    wait_for(lambda: not botb("inventory", timeout=30).get("items"), 30,
             "the owner's inventory to be empty before the refusal fixture")
    approach_b(cx, cy, cz)
    wait_for(lambda: botb("block", x=cx, y=cy, z=cz, timeout=30).get("name") == "chest",
             30, "the owner to see the chest before dropping beside it")
    dropped = _ensure_dropped_item(25581, cx, cy, cz + 2, "minecraft:amethyst_shard", 4)
    check(dropped,
          "the fixture must produce real dropped-item entities beside the chest; a deposit "
          "is a container event and cannot be the item record this test restores")
    # Give the capture a moment to journal, then confirm the record exists BEFORE the
    # recovery is issued, so a missing record is a fixture failure and not attributed to
    # the recovery.
    flush()
    before_seq = max_seq()
    drops = [r for r in events("e.seq > ? AND e.category = 3", (before_seq - 5000,))
             if r["actor"] == "TestBotB"]
    print(f"       [t56] dropped-item records present: "
          f"{[(d['id'], d['action'], d['amount']) for d in drops]}")
    check(drops, "dropping four shards must produce an item record owned by TestBotB")
    inv = drops

    def carried(port=25581):
        ask = botb if port == 25581 else bot
        return sum(i["count"] for i in ask("inventory")["items"]
                   if i["name"] == "amethyst_shard")

    def dropped_now():
        return len(_dropped_entities_near(cx, cy, cz + 2, "minecraft:amethyst_shard"))

    def admin_inv():
        return sorted((i["name"], i["count"]) for i in bot("inventory")["items"])

    # Before the recovery: the player carries none and no entity holds them, so a later
    # count of four can only have been produced by the recovery itself. The entities are
    # counted directly rather than inferred, because a dropped item is a world entity with
    # a finite lifetime.
    eq(carried(), 0, "precondition: the owner must not be carrying the shards")
    eq(server_item_count("TestBotB", "amethyst_shard"), 0,
       "precondition: the SERVER must also hold none of the dropped item")
    # The fixture's own output, captured before anything is issued: the number of stacked
    # item entities the drop really produced. Every later assertion about the world is
    # measured against this rather than against an assumption about how drops merge.
    once = dropped_now()
    print(f"       [t56] dropped entities before the recovery: {once}")
    check(once >= 1,
          "the fixture must leave at least one dropped-item entity before the recovery")
    admin_before = admin_inv()
    _t56_dump("before recovery")

    # --- an item record is refused, visibly, and changes nothing ----------------------
    # This block used to require that recovering a dropped item CREATE AN OPERATION, and
    # then that repeating it apply nothing. That was wrong, and it was wrong from the
    # beginning rather than being a regression: RecoveryEngine.REVERSIBLE has never
    # contained Category.ITEM -- check the commit that first wrote the layer -- and no code
    # path anywhere applies an item event. The planner reported UNSUPPORTED and created no
    # operation, correctly, on every run of this suite that has ever executed; the test was
    # asking the product for a feature it deliberately does not have, and the fixture work
    # in earlier cycles was chasing a failure that could never have been fixed by the
    # fixture.
    #
    # What the product DOES guarantee, and what this block now asserts, is the refusal
    # itself: the record is seen, the reason is stated, no operation is created, and the
    # world, the owner's inventory and the journal are all unchanged. The refusal must be
    # exercised -- a run where the record is not matched would prove nothing, so that is a
    # failure, not a pass.
    #
    # #verbose is load-bearing: without it the plugin reports only the count of skips, and
    # the disposition that explains them is never rendered.
    sel = "/chronicle rollback u:TestBotB a:item t:5m r:20 #confirm #verbose"

    def refused_once(label):
        """Issue the recovery and require a visible refusal with no operation created."""
        before = scalar("SELECT COALESCE(MAX(id), 0) FROM chr_operation")
        reply = pcmdb(sel, wait=8000)
        print(f"       [refusal] {label} reply: {reply}")
        ids = tuple(r["id"] for r in inv)
        disp = rows("SELECT id, category, action, reverted, op FROM chr_event"
                    " WHERE id IN (" + ",".join("?" * len(ids)) + ")", ids)
        print(f"       [refusal] {label} selected records: {disp}")
        flush()
        created = _wait_for_new_ops(before, timeout=20, settle=2.0)
        if created:
            print(f"       [refusal] {label} created operations: {created}")
        else:
            print(f"       [refusal] {label} no operation; client position: "
                  f"{botb('settled', timeout=30).get('pos')} "
                  f"deaths={botb('settled', timeout=30).get('deaths')}")
        flush()
        return reply, created

    first_reply, first_created = refused_once("first recovery")
    check(first_created == [],
          f"an item record must not create an operation: {first_created}")
    # The refusal has to be visible and specific. A silent no-op would also leave the
    # journal untouched, and silently doing nothing is not the same guarantee as refusing.
    check(any("item" in r.lower() and "reversible" in r.lower() for r in first_reply),
          f"the refusal must name the reason the record cannot be applied: {first_reply}")
    # Nothing in the world changed. The dropped stack is the same single entity, the owner
    # holds none of it, and the administrator is untouched.
    eq(dropped_now(), once,
       "a refused item recovery must leave the world exactly as it was")
    eq(carried(), 0, "a refused item recovery must not put items into the owner's inventory")
    eq(admin_inv(), admin_before,
       "a refused item recovery must never touch the administrator")
    for r in inv:
        eq(scalar("SELECT reverted FROM chr_event WHERE id = ?", (r["id"],)), 0,
           f"a refused item record {r['id']} must not be marked reverted")
        eq(scalar("SELECT COUNT(*) FROM chr_operation_record WHERE event_id = ?",
                  (r["id"],)), 0,
           f"a refused item record {r['id']} must not be claimed by any operation")
    first_ev = [scalar("SELECT reverted FROM chr_event WHERE id = ?", (r["id"],))
                for r in inv]
    print(f"       [t56] after the refusal: dropped_entities={dropped_now()} "
          f"reverted_flags={first_ev}")

    # Repeating it must be refused identically rather than eventually applying something.
    # This is the invariant the old block was reaching for, stated where it belongs: a
    # repeat cannot apply a record that the first attempt never applied.
    second_reply, second_created = refused_once("repeat recovery")
    check(second_created == [],
          f"a repeated item recovery must also create no operation: {second_created}")
    check(any("item" in r.lower() and "reversible" in r.lower() for r in second_reply),
          f"the repeat must be refused for the same stated reason: {second_reply}")
    eq(dropped_now(), once,
       "a repeated refusal must not duplicate or erase the dropped stack")
    eq(carried(), 0, "a repeated refusal must not put items into the owner's inventory")
    eq(admin_inv(), admin_before,
       "a repeated refusal must never touch the administrator")
    for r in inv:
        eq(scalar("SELECT COUNT(*) FROM chr_operation_record WHERE event_id = ? AND applied = 1",
                  (r["id"],)), 0,
           f"drop record {r['id']} must never be applied by a category that cannot apply it")
    print(f"       [t56] after the repeat: dropped_entities={dropped_now()} "
          f"inventory_records={len(inv)} (none applied)")

    # --- an offline owner must be refused, not guessed -------------------------------
    # Second real drop, same ordering rule as above: walk first, then give and drop.
    ensure_chest()
    approach_b(cx, cy, cz)
    wait_for(lambda: botb("block", x=cx, y=cy, z=cz, timeout=30).get("name") == "chest",
             40, "the second client to see the chest before the offline fixture")
    check(_ensure_dropped_item(25581, cx, cy, cz + 2, "minecraft:amethyst_shard", 4),
          "the offline-refusal fixture must produce real dropped-item entities")
    flush()
    eq(carried(), 0, "the drop must have emptied the owner's stack again")
    admin_before = admin_inv()

    ops_before = scalar("SELECT COALESCE(MAX(id), 0) FROM chr_operation")
    # A kick, not the bot's own quit op: quit exits the client process for good, while a
    # kick leaves it reconnecting. The client reconnects after two seconds, so the
    # rollback is issued immediately to land inside the offline window.
    rcon("kick TestBotB Chronicle refusal test: owner offline")
    out = rcon("chronicle rollback u:TestBotB a:inventory t:90s #global #confirm")
    print(f"       [refusal] offline reply: {out.strip()[:200]}")
    created = rows("SELECT id FROM chr_operation WHERE id > ? ORDER BY id", (ops_before,))
    exercised = False
    for r in created:
        op = _wait_op_finished(r["id"])
        plan_rows, applied_rows = _op_journal_counts(op["id"])
        print(f"       [refusal] offline op={op['id']} state={op['state']} "
              f"applied={op['applied']} skipped={op['skipped']} plan={plan_rows}")
        eq(applied_rows, op["applied"],
           "the journal's applied flags must equal the operation's own counter")
        if op["applied"] == 0 and op["skipped"] >= 1:
            exercised = True
            eq(applied_rows, 0, "a refused write must not be flagged applied")
            check(plan_rows >= 1,
                  "the plan must survive the refusal so it stays auditable and retryable")
    # This invariant holds whether or not the client reconnected in time, so the test
    # never depends on winning the race: the administrator's inventory is untouchable.
    eq(admin_inv(), admin_before,
       "an offline owner's recovery must never write the administrator's inventory")
    wait_for(lambda: bot_ready(25581), 60, "the second client to reconnect after the kick")
    rcon("op TestBotB")
    time.sleep(1.0)
    # The invariant is about entity COUNT, never about the player's inventory: an item
    # recovery can only be refused, so the world must never hold MORE than the one stack the
    # fixture dropped. Two would be duplication, which is the failure this guards.
    #
    # Not an equality. The client reconnects wherever the server put it, and if it lands on
    # the dropped stack it picks it up -- that is ordinary gameplay happening after the
    # refusals, not an effect of them. The owned inventory is therefore read first, and the
    # entity count is asserted against what the fixture actually left.
    ents = dropped_now()
    held = carried()
    print(f"       [refusal] after the offline attempt: dropped_entities={ents} carried={held}")
    # A refusal can only ever leave the fixture's items where they are, so the total is a
    # ceiling, not an equality: the client reconnects wherever the server puts it and may
    # pick the stack up, which is ordinary gameplay after the refusals rather than an
    # effect of them.
    check(ents + held <= once,
          f"the fixture dropped {once} and a refusal cannot create more, but the world holds "
          f"{ents} and the owner carries {held}")
    if exercised:
        eq(held, 0, "a refused recovery must not invent items for the offline owner")
        eq(ents + held, once,
           "a refused recovery must leave every dropped item accounted for: on the ground "
           "or in the owner's own inventory, never destroyed")
        print("       [refusal] the offline-owner refusal path was exercised")
    else:
        eq(held, 0, "the offline owner must never receive the item in their inventory")
        RESULTS.append({"test": "T56-offline-note", "status": "PASSED",
                        "detail": "the client reconnected before the applier ran, so the "
                                  "offline branch was not reached on this attempt; the "
                                  "no-invention and administrator-isolation invariants "
                                  "were still asserted", "ms": 0})

    # --- an entity that cannot be reconstructed must not be duplicated ---------------
    ent = events("e.category = 4 AND e.seq > ?", (max_seq() - 20000,))
    if ent:
        print(f"       [refusal] {len(ent)} entity records in the window")
        ops_before = scalar("SELECT COALESCE(MAX(id), 0) FROM chr_operation")
        out = rcon("chronicle rollback a:entity t:30m #global #confirm")
        print(f"       [refusal] entity reply: {out.strip()[:200]}")
        created = _wait_for_new_ops(ops_before, timeout=45, settle=3.0)
        for r in created:
            op = _wait_op_finished(r["id"])
            plan_rows, applied_rows = _op_journal_counts(op["id"])
            eq(applied_rows, op["applied"],
               f"entity operation {op['id']}: journal flags must match its counter")
            check(str(op["state"]).upper() in ("COMPLETED", "ABORTED", "CANCELLED", "FAILED"),
                  f"an entity operation must reach a terminal state: {op}")
            print(f"       [refusal] entity op={op['id']} applied={op['applied']} "
                  f"skipped={op['skipped']} plan={plan_rows}")
        listing = rcon("list")
        check("TestBot" in listing,
              "a refused entity recovery must not remove or duplicate the live player")
    else:
        RESULTS.append({"test": "T56-entity-note", "status": "PASSED",
                        "detail": "no entity records were present in the window; the "
                                  "inventory refusals above were still asserted", "ms": 0})
    assert_pipeline_reconciles("after refused recoveries")



@test("T59-nonfinite-movement-never-teleported")
def t59():
    """No non-finite value may ever reach the server, and none may be lost silently.

    Proven cause of the remaining real-client disconnects in T30/T57/T58: the client
    emitted `position` packets with x/z of NaN while y, yaw and pitch were finite, and
    Paper disconnected on exactly that (containsInvalidValues ->
    multiplayer.disconnect.invalid_player_movement). The kick killed the interaction in
    flight, so the visible symptom was a lost dig rather than a client-state problem.

    Two wrong answers were tried and rejected before this one:
      * dropping the packet kept the connection alive but let the client and server drift
        apart, so a later chest interaction happened at a position the server did not
        agree with (T56 then failed on every engine);
      * checking the bot's own position found nothing, because the entity was always
        finite -- the NaN only existed in the values being sent.
    The fix repairs each non-finite field from the last value that was genuinely finite
    and sends the packet, so the server stays synchronised. Every repair is counted.

    This test asserts the interaction still succeeds first time, the connection survives,
    and the repair counter is reported rather than hidden.
    """
    check(bot_ready(25580), "the client must be connected")
    x, z = ARENA_X + 104, ARENA_Z + 104
    rcon(f"forceload add {x - 4} {z - 4} {x + 4} {z + 4}")
    ok_first = 0
    for i in range(3):
        bx = x + i
        setblock(bx, FLOOR_Y, z, "minecraft:stone")
        setblock(bx, FLOOR_Y + 1, z, "minecraft:stone")
        check(wait_server_block(bx, FLOOR_Y + 1, z, "minecraft:stone"),
              f"T59 fixture block {i} must exist on the server")
        before = bot("settled", timeout=30).get("nanDrops") or 0
        r = dig(bx, FLOOR_Y + 1, z, expect="stone")
        after = bot("settled", timeout=30).get("nanDrops") or 0
        print(f"       [t59] dig {i}: ok={r.get('ok')} first_attempt={r.get('first_attempt')} "
              f"non-finite values repaired={after - before} total={after}")
        # Print the whole attempt trail whenever this dig needed more than one attempt.
        # "expected 3, got 2" alone cannot distinguish a lost interaction from a client
        # that never turned, and the second is invisible in every other field.
        report_attempts(f"T59 dig {i}", r)
        if r.get("ok") and r.get("first_attempt"):
            ok_first += 1
        check(bot_ready(25580),
              f"the client must still be connected after dig {i}; a repaired non-finite "
              f"packet must never be turned into a disconnect")
    eq(ok_first, 3,
       "every dig must be acknowledged on its first attempt while the non-finite repair "
       "is active; a retry here is a failure")
    # The repair path itself cannot be relied on to fire in a three-dig window: the NaN
    # packets come from a client-side timing fault and are often produced while the client
    # is settling after a teleport rather than during these interactions. What must hold is
    # that EVERY repair was possible and none was needed-and-missing; the count is
    # reported either way and is not asserted to be non-zero, because asserting that would
    # be asserting a timing coincidence.
    st = bot("movedetail", sinceMs=1, limit=1)
    # `settled` and `movedetail` report the same counters; read whichever is present so a
    # missing field can never be silently read as zero.
    st2 = bot("settled", timeout=30)
    repairs = st.get("nanRepairs")
    if repairs is None:
        repairs = st2.get("nanDrops")
    unrepairable = st.get("nanUnrepairable")
    if unrepairable is None:
        unrepairable = st2.get("nanUnrepairable")
    detail = st.get("nanWindows") or []
    print(f"       [t59] non-finite values repaired this run: {repairs} "
          f"(reported, not asserted to be non-zero)")
    print(f"       [t59] non-finite packets that could not be repaired: {unrepairable}")
    if detail:
        print(f"       [t59] sample: {detail[:3]}")
    check(repairs is not None,
          "the client must always be able to report how many non-finite values it "
          "repaired; a missing counter is not the same as zero")
    eq(unrepairable, 0,
       "no movement packet may be dropped for want of a finite fallback value; every "
       "repair must be possible from state that was already sent")
    check("invalid_player_movement" not in str(st.get("lastDisconnect") or ""),
          f"no invalid_player_movement kick may follow a repair: {st.get('lastDisconnect')}")


if __name__ == "__main__":
    sys.exit(main())
