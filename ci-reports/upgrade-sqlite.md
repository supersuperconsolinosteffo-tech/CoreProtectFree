# Upgrade regression evidence (1.2.0 -> current)

Run: 47697885651  Commit: 836dd6db5f5e27ec94bfaba3161e8626f4a8dc07
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[FAIL] U01-upgrade-seed-populated-history (58824ms)
       precondition: the seeder must hold 5 apples before depositing, holds 0
[FAIL] U10-upgrade-swap-to-new-build (23ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U02-upgrade-preserves-history-exactly (21ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U03-upgrade-rollback-and-restore-old-records (22ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U04-upgrade-restart-rechecks-cleanly (20ms)
       no upgrade marker: the seed phase must run under the old build first
------------------------------------------------------------------------
0/5 passed, 5 failed, 0 not run in 58.9s (engine=sqlite)
  [deterministic] 0/2 passed, 2 failed, 0 not run
    failed: U02-upgrade-preserves-history-exactly U04-upgrade-restart-rechecks-cleanly
  [real-client] 0/3 passed, 3 failed, 0 not run
    failed: U01-upgrade-seed-populated-history U10-upgrade-swap-to-new-build U03-upgrade-rollback-and-restore-old-records
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13237711 Dec  6 20:29 .testserver/plugins/chronicle-old.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 20:29 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:30:18] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:30:23] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:30:23] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:30:23] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[20:30:23] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:30:23] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 301ms (backend=sqlite, server-id=server-1, locale=en_US)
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
[bot] CHAT TestBot was slain by Slime
[bot] CHAT [Rcon: Changed the block at 40008, -59, 1004]
[bot] CHAT Teleported TestBot to 40008.500000, -59.000000, 1006.500000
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
[bot] CHAT TestBot was slain by Slime
[bot] CHAT [Rcon: Changed the block at 40008, -59, 1004]
[bot] CHAT [TestBot: Teleported TestBot to 40008.500000, -59.000000, 1006.500000]
```

## Errors and warnings

```
```
