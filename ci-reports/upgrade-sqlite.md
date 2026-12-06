# Upgrade regression evidence (1.2.0 -> current)

Run: 47694727689  Commit: d44373d77c7f07acef0d4262a59c38a81b98d6fa
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 229 rows, schema=4, checksum=81f4a730b4b9ab3b
[PASS] U01-upgrade-seed-populated-history (154998ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (44115ms)
       [upgrade] 229 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (46ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18774ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (41918ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 259.9s (engine=sqlite)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  6 20:03 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 19:59 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:00:03] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:00:12] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:00:12] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:00:12] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[20:00:12] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:00:12] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 425ms (backend=sqlite, server-id=server-1, locale=en_US)
[20:03:21] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:03:21] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:03:43] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:03:51] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:03:51] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:03:51] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[20:03:51] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[20:03:52] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:03:52] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 588ms (backend=sqlite, server-id=server-1, locale=en_US)
[20:04:24] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:04:24] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:04:44] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:04:53] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:04:53] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:04:53] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:04:53] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 368ms (backend=sqlite, server-id=server-1, locale=en_US)
```


## Client chat during the run

```
--- .testbot/bot.out
[bot] CHAT TestBot joined the game
[bot] CHAT [Rcon: Made TestBot a server operator]
[bot] CHAT [Rcon: Made TestBotB a server operator]
[bot] CHAT [Rcon: Marked 16 chunks in minecraft:overworld from [2499, 61] to [2502, 64] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 256 block(s)]
[bot] CHAT Gave 16 [Purpur Block] to TestBot
[bot] CHAT Gave 16 [Apple] to TestBot
[bot] CHAT Teleported TestBot to 40000.500000, -59.000000, 1002.500000
[bot] CHAT Teleported TestBot to 40001.500000, -59.000000, 1002.500000
[bot] CHAT Teleported TestBot to 40002.500000, -59.000000, 1002.500000
[bot] CHAT Teleported TestBot to 40003.500000, -59.000000, 1002.500000
[bot] CHAT Teleported TestBot to 40004.500000, -59.000000, 1002.500000
[bot] CHAT Teleported TestBot to 40005.500000, -59.000000, 1002.500000
[bot] CHAT [Rcon: Changed the block at 40008, -59, 1004]
[bot] CHAT Teleported TestBot to 40008.500000, -59.000000, 1006.500000
[bot] CHAT Gave 4 [Oak Sign] to TestBot
[bot] CHAT Teleported TestBot to 40010.500000, -59.000000, 1006.500000
[bot] CHAT [Rcon: Stopping the server]
[bot] CHAT TestBotB left the game
[bot] KICKED {"type":"string","value":"Server closed"}
[bot] END socketClosed
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
--- .testbot/bot-b.out
[bot] CHAT TestBotB joined the game
[bot] CHAT TestBot joined the game
[bot] CHAT [Rcon: Made TestBotB a server operator]
[bot] CHAT [Rcon: Marked 16 chunks in minecraft:overworld from [2499, 61] to [2502, 64] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 256 block(s)]
[bot] CHAT [TestBot: Gave 16 [Purpur Block] to TestBot]
[bot] CHAT [TestBot: Gave 16 [Apple] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 40000.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 40001.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 40002.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 40003.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 40004.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 40005.500000, -59.000000, 1002.500000]
[bot] CHAT [Rcon: Changed the block at 40008, -59, 1004]
[bot] CHAT [TestBot: Teleported TestBot to 40008.500000, -59.000000, 1006.500000]
[bot] CHAT [TestBot: Gave 4 [Oak Sign] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 40010.500000, -59.000000, 1006.500000]
[bot] CHAT [Rcon: Stopping the server]
[bot] KICKED {"type":"string","value":"Server closed"}
[bot] END socketClosed
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
