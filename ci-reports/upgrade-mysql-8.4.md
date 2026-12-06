# Upgrade regression evidence (1.2.0 -> current)

Run: 47694727689  Commit: d44373d77c7f07acef0d4262a59c38a81b98d6fa
Paper: 1.21 build 130
Engine: MySQL 8.4.13

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 227 rows, schema=4, checksum=576ef3a9d120c80b
[PASS] U01-upgrade-seed-populated-history (154501ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (35337ms)
       [upgrade] 227 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (41ms)
[FAIL] U03-upgrade-rollback-and-restore-old-records (63836ms)
       restore of a pre-upgrade record failed at 40000,-59,1000
[PASS] U04-upgrade-restart-rechecks-cleanly (31076ms)
------------------------------------------------------------------------
4/5 passed, 1 failed, 0 not run in 284.8s (engine=mysql)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 2/3 passed, 1 failed, 0 not run
    failed: U03-upgrade-rollback-and-restore-old-records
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
[20:00:11] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:00:17] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:00:17] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[20:00:17] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[20:00:17] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:00:17] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 535ms (backend=mysql, server-id=server-1, locale=en_US)
[20:03:23] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:03:23] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:03:40] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:03:44] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:03:44] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[20:03:44] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[20:03:44] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[20:03:44] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:03:44] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 439ms (backend=mysql, server-id=server-1, locale=en_US)
[20:05:02] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:05:02] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:05:18] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:05:20] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:05:21] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[20:05:21] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:05:21] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 373ms (backend=mysql, server-id=server-1, locale=en_US)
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
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT [Rcon: Changed the block at 40008, -59, 1004]
[bot] CHAT Teleported TestBot to 40008.500000, -59.000000, 1006.500000
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT Gave 4 [Oak Sign] to TestBot
[bot] CHAT Teleported TestBot to 40010.500000, -59.000000, 1006.500000
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT [Rcon: Stopping the server]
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
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT [Rcon: Changed the block at 40008, -59, 1004]
[bot] CHAT [TestBot: Teleported TestBot to 40008.500000, -59.000000, 1006.500000]
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT [TestBot: Gave 4 [Oak Sign] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 40010.500000, -59.000000, 1006.500000]
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT [Rcon: Stopping the server]
[bot] CHAT TestBot left the game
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
```
