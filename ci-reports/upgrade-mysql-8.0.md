# Upgrade regression evidence (1.2.0 -> current)

Run: 47697885651  Commit: 836dd6db5f5e27ec94bfaba3161e8626f4a8dc07
Paper: 1.21 build 130
Engine: MySQL 8.0.46

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 231 rows, schema=4, checksum=f639cff07cdb0f9f
[PASS] U01-upgrade-seed-populated-history (155786ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (39701ms)
       [upgrade] 231 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (53ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18792ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (35348ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 249.7s (engine=mysql)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  6 20:34 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 20:30 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:30:53] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:30:59] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:31:01] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[20:31:01] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[20:31:01] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:31:01] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1398ms (backend=mysql, server-id=server-1, locale=en_US)
[20:34:11] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:34:11] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:34:30] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:34:37] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:34:37] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[20:34:37] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[20:34:37] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[20:34:38] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:34:38] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 543ms (backend=mysql, server-id=server-1, locale=en_US)
[20:35:09] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:35:09] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:35:27] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:35:31] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:35:31] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[20:35:31] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:35:31] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 454ms (backend=mysql, server-id=server-1, locale=en_US)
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
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT Gave 4 [Oak Sign] to TestBot
[bot] CHAT Teleported TestBot to 40010.500000, -59.000000, 1006.500000
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBot was slain by Slime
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
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT [TestBot: Gave 4 [Oak Sign] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 40010.500000, -59.000000, 1006.500000]
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBot was slain by Slime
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
