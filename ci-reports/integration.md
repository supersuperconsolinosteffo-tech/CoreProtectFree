# Real-server integration evidence

Run: 46703186639  Commit: de09bf5247ee39ef32b4e190b9b1427903d8055e
Paper: 1.21 build 130

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13043ms)
[PASS] T02-block-break-capture (2685ms)
[PASS] T03-blockstate-fidelity (4496ms)
[PASS] T04-rollback-basic (10588ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (11319ms)
[PASS] T08-container-transactions (7410ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (17095ms)
[PASS] T11-sign-text (4648ms)
[PASS] T12-multiblock-door (3528ms)
[PASS] T13-integrity-verify (3059ms)
[PASS] T14-checkpoint-roundtrip (15939ms)
[PASS] T15-permission-separation (3291ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3612ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (5174ms)
[PASS] T22-worldedit-integration (16743ms)
[PASS] T24-hash-chain-tamper-detection (9662ms)
[PASS] T25-overwrite-permission-gate (3783ms)
[PASS] T26-purge-safety (6055ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (64423ms)
[PASS] T29-recovery-after-crash (17212ms)
[PASS] T32-undo-inventory-owner-not-requester (21379ms)
[PASS] T31-version-subcommand (75ms)
[FAIL] T30-multiblock-partner-capture (60886ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 67, 'ok': True}}
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (89161ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 137, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35631ms)
[PASS] T36-concurrent-actors-attribution (32425ms)
[PASS] T37-perf-counters-reconcile (517ms)
       queue depth at stop=0 peak=1959 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (65201ms)
[PASS] T39-db-unavailable-spill-and-replay (162569ms)
[PASS] T40-worker-exception-spill-and-replay (67329ms)
[FAIL] T41-disk-full-fails-visibly (77299ms)
       capture must resume after the disk-full episode: {'id': 45, 'ok': False, 'error': 'item not in inventory: purpur_block'}
[PASS] T42-sequence-monotonic-across-spill-replay (77315ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=11 plan=27648 applied=512 pending=27136
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32507, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 11 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 12, applying 27648 verified change(s) from operation 11.', '[Chronicle] Progress: 14080/27648 processed, 14080 applied, 0 skipped.']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (136901ms)
       [idempotent] resume replies: ['Operation 11 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 11 to inspect it.']
[PASS] T50-resume-idempotent (7088ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [conflict] resume replies: ['Operation 13 (INTERRUPTED): 27645 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87801 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 13.']
[PASS] T51-resume-refuses-conflict (171606ms)
------------------------------------------------------------------------
42/45 passed in 1240.0s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T30 T33 T41
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (15013ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (72185ms)
[PASS] T41-disk-full-fails-visibly (74311ms)
------------------------------------------------------------------------
3/3 passed in 161.5s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T17_27_51_440Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 8s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 17:27 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[17:28:14 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:28:17 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3074ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:28:28 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:28:39 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:28:39 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:28:39 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[17:28:39 INFO]: [Chronicle] WorldEdit integration attached.
[17:28:39 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 575ms (backend=sqlite, server-id=server-1, locale=en_US)
[17:30:45 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[17:30:48 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:322) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:294) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:322) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:294) ~[Chronicle-1.2.0.jar:?]
[17:51:28 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[17:51:28 ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:330) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:294) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:322) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:294) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:322) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:294) ~[Chronicle-1.2.0.jar:?]
[17:51:34 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[17:51:34 ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:330) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:294) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:322) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:294) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:322) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:294) ~[Chronicle-1.2.0.jar:?]
[17:51:36 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[17:51:36 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:51:58 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:52:04 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:52:04 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:52:04 INFO]: [Chronicle] WorldEdit integration attached.
[17:52:04 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 878ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
```

## Bot client logs

```
--- .testbot/bot.out ---
@@{"id":2,"ok":true,"ready":true,"pos":{"x":-8.5,"y":-60,"z":-3.5}}
[bot] CHAT [Rcon: Marked 49 chunks in minecraft:overworld from [17, 17] to [23, 23] to be force loaded]
[bot] CHAT [Rcon: Gamerule doMobSpawning is now set to: false]
[bot] CHAT [Rcon: The difficulty has been set to Peaceful]
[bot] CHAT [Rcon: Successfully filled 1089 block(s)]
[bot] CHAT [Rcon: Successfully filled 1089 block(s)]
[bot] CHAT Set own game mode to Creative Mode
@@{"id":3,"ok":true}
[bot] CHAT Teleported TestBot to 300.500000, -59.000000, 300.500000
@@{"id":4,"ok":true,"pos":{"x":300.5,"y":-59,"z":300.5}}
[bot] CHAT Gave 8 [Oak Planks] to TestBot
@@{"id":5,"ok":true}
[bot] CHAT Teleported TestBot to 302.500000, -59.000000, 304.500000
@@{"id":6,"ok":true,"pos":{"x":302.5,"y":-59,"z":304.5}}
@@{"id":7,"ok":true,"pos":{"x":302.5,"y":-59,"z":304.5},"health":20,"food":20}
@@{"id":8,"ok":true,"name":"air"}
@@{"id":9,"ok":true}
@@{"id":10,"ok":true,"name":"oak_planks"}
@@{"id":11,"ok":true,"ready":true,"pos":{"x":302.5,"y":-59,"z":304.5}}
[bot] CHAT [Rcon: Changed the block at 304, -59, 302]
[bot] CHAT Teleported TestBot to 304.500000, -59.000000, 304.500000
@@{"id":12,"ok":true,"pos":{"x":304.5,"y":-59,"z":304.5}}
@@{"id":13,"ok":true,"pos":{"x":304.5,"y":-59,"z":304.5},"health":20,"food":20}
@@{"id":14,"ok":true,"name":"bricks"}
@@{"id":15,"ok":true}
--- .testbot/bot-b.out ---
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (-3.5, -60, 8.5)
[bot] CHAT TestBot joined the game
@@{"id":1,"ok":true,"ready":true,"pos":{"x":-3.5,"y":-60,"z":8.5}}
[bot] CHAT [Rcon: Made TestBotB a server operator]
@@{"id":2,"ok":true,"ready":true,"pos":{"x":-3.5,"y":-60,"z":8.5}}
[bot] CHAT [Rcon: Marked 49 chunks in minecraft:overworld from [17, 17] to [23, 23] to be force loaded]
[bot] CHAT [Rcon: Gamerule doMobSpawning is now set to: false]
[bot] CHAT [Rcon: The difficulty has been set to Peaceful]
[bot] CHAT [Rcon: Successfully filled 1089 block(s)]
[bot] CHAT [Rcon: Successfully filled 1089 block(s)]
[bot] CHAT [TestBot: Set own game mode to Creative Mode]
[bot] CHAT [TestBot: Teleported TestBot to 300.500000, -59.000000, 300.500000]
[bot] CHAT [TestBot: Gave 8 [Oak Planks] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 302.500000, -59.000000, 304.500000]
@@{"id":3,"ok":true,"ready":true,"pos":{"x":-3.5,"y":-60,"z":8.5}}
[bot] CHAT [Rcon: Changed the block at 304, -59, 302]
[bot] CHAT [TestBot: Teleported TestBot to 304.500000, -59.000000, 304.500000]
--- .testbot/bot-25580.out ---
PartialReadError: Read error for undefined : Missing characters in string, found size is 108271 expected size was 114625
    at new ExtendableError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:63:13)
    at new PartialReadError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:70:5)
    at Object.string (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:106:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBot joined the game
@@{"id":1,"ok":true,"ready":false,"pos":{"x":31000.5,"y":-60,"z":1010.5}}
[bot] spawned at (31000.5, -60, 1010.5)
@@{"id":2,"ok":true,"ready":true,"pos":{"x":31000.5,"y":-60,"z":1010.5}}
@@{"id":3,"ok":true,"ready":true,"pos":{"x":31000.5,"y":-60,"z":1010.5}}
[bot] CHAT TestBotB joined the game
[bot] CHAT [Rcon: Changed the block at 31012, -60, 1000]
[bot] CHAT Gave 4 [Purpur Block] to TestBot
@@{"id":4,"ok":true}
[bot] CHAT Teleported TestBot to 31012.500000, -59.000000, 1002.500000
@@{"id":5,"ok":true,"pos":{"x":31012.5,"y":-60,"z":1002.5}}
@@{"id":6,"ok":true,"pos":{"x":31012.5,"y":-60,"z":1002.5},"health":20,"food":20}
@@{"id":7,"ok":true,"name":"air"}
@@{"id":8,"ok":true}
--- .testbot/bot-25581.out ---
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
[bot] control API on 25581
[bot] login as TestBotB
PartialReadError: Read error for undefined : Missing characters in string, found size is 108271 expected size was 114625
    at new ExtendableError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:63:13)
    at new PartialReadError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:70:5)
    at Object.string (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:106:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (27024.753601729393, -60, 1034.8068600386237)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.753601729393,"y":-60,"z":1034.8068600386237}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.753601729393,"y":-60,"z":1034.8068600386237}}
[bot] CHAT [Rcon: Changed the block at 31012, -60, 1000]
[bot] CHAT [TestBot: Gave 4 [Purpur Block] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 31012.500000, -59.000000, 1002.500000]
```

## Player connections (server view)

```
[17:52:06] [Server thread/INFO]: TestBot joined the game
[17:52:07] [Server thread/INFO]: TestBot[/127.0.0.1:44812] logged in with entity id 248 at ([world]31000.5, -60.0, 1010.5)
[17:52:13] [Server thread/INFO]: TestBotB joined the game
[17:52:13] [Server thread/INFO]: TestBotB[/127.0.0.1:59976] logged in with entity id 278 at ([world]27024.753601729393, -60.0, 1034.8068600386237)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (13043ms)
[PASS] T02-block-break-capture (2685ms)
[PASS] T03-blockstate-fidelity (4496ms)
[PASS] T04-rollback-basic (10588ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (11319ms)
[PASS] T08-container-transactions (7410ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (17095ms)
[PASS] T11-sign-text (4648ms)
[PASS] T12-multiblock-door (3528ms)
[PASS] T13-integrity-verify (3059ms)
[PASS] T14-checkpoint-roundtrip (15939ms)
[PASS] T15-permission-separation (3291ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3612ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (5174ms)
[PASS] T22-worldedit-integration (16743ms)
[PASS] T24-hash-chain-tamper-detection (9662ms)
[PASS] T25-overwrite-permission-gate (3783ms)
[PASS] T26-purge-safety (6055ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (64423ms)
[PASS] T29-recovery-after-crash (17212ms)
[PASS] T32-undo-inventory-owner-not-requester (21379ms)
[PASS] T31-version-subcommand (75ms)
[FAIL] T30-multiblock-partner-capture (60886ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (89161ms)
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35631ms)
[PASS] T36-concurrent-actors-attribution (32425ms)
[PASS] T37-perf-counters-reconcile (517ms)
[PASS] T38-shutdown-under-load-durability (65201ms)
[PASS] T39-db-unavailable-spill-and-replay (162569ms)
[PASS] T40-worker-exception-spill-and-replay (67329ms)
[FAIL] T41-disk-full-fails-visibly (77299ms)
[PASS] T42-sequence-monotonic-across-spill-replay (77315ms)
[PASS] T49-resume-after-crash (136901ms)
[PASS] T50-resume-idempotent (7088ms)
[PASS] T51-resume-refuses-conflict (171606ms)
retrying failed tests: T30 T33 T41
[PASS] T30-multiblock-partner-capture (15013ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (72185ms)
[PASS] T41-disk-full-fails-visibly (74311ms)
```

## Machine-readable results

```json
no results file
```
