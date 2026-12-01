# Real-server integration evidence

Run: 46754107130  Commit: e58c70fd2d4a088f6af468fb4659db4d2115f7a6
Paper: 1.21 build 130

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6691ms)
[PASS] T02-block-break-capture (2699ms)
[PASS] T03-blockstate-fidelity (4558ms)
[PASS] T04-rollback-basic (10579ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11268ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply', '[Chronicle]   block: 1', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 3']
[FAIL] T52-conflict-skip-is-reported (13568ms)
       a conflicting position must not be overwritten by the default SKIP policy
[PASS] T08-container-transactions (6429ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (17099ms)
[PASS] T11-sign-text (4651ms)
[PASS] T12-multiblock-door (3503ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3599ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5186ms)
[PASS] T22-worldedit-integration (16220ms)
[PASS] T24-hash-chain-tamper-detection (9620ms)
[PASS] T25-overwrite-permission-gate (3796ms)
[PASS] T26-purge-safety (6056ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (61479ms)
[PASS] T29-recovery-after-crash (17301ms)
[PASS] T32-undo-inventory-owner-not-requester (21402ms)
[PASS] T31-version-subcommand (74ms)
[FAIL] T30-multiblock-partner-capture (38774ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 59, 'ok': False, 'error': 'Digging aborted'}}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (72629ms)
[PASS] T34-payload-format-coexistence (1030ms)
[PASS] T35-burst-no-loss-and-ordering (35659ms)
[PASS] T36-concurrent-actors-attribution (32410ms)
[PASS] T37-perf-counters-reconcile (506ms)
       queue depth at stop=1 peak=2515 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62587ms)
[PASS] T39-db-unavailable-spill-and-replay (160769ms)
[PASS] T40-worker-exception-spill-and-replay (66992ms)
[PASS] T41-disk-full-fails-visibly (73350ms)
[PASS] T42-sequence-monotonic-across-spill-replay (77174ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [resume] op=13 plan=27647 applied=18432 pending=9215
       [coverage] region events=27648 plan rows=27647 uncovered=1 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 34515, 'seq': 34849, 'time': 1796163080162, 'x': 733, 'y': -59, 'z': 709, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 51676, 'seq': 52010, 'time': 1796163080483, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32512, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27647 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27647 verified change(s) from operation 13.', '[Chronicle] Progress: 14848/27647 processed, 14848 applied, 0 skipped.']
       [resume] resume applied=27647 of plan=27647 (flags at crash: 18432)
[PASS] T49-resume-after-crash (164584ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27647 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (7119ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27644 uncovered=4 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 83041, 'seq': 83375, 'time': 1796163251736, 'x': 1290, 'y': -59, 'z': 1252, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 85745, 'seq': 86079, 'time': 1796163252087, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 83325, 'seq': 83659, 'time': 1796163251737, 'x': 1291, 'y': -59, 'z': 1257, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 85743, 'seq': 86077, 'time': 1796163252079, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 84230, 'seq': 84564, 'time': 1796163251746, 'x': 1284, 'y': -59, 'z': 1262, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 85744, 'seq': 86078, 'time': 1796163252083, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [coverage] uncovered {'id': 85028, 'seq': 85362, 'time': 1796163251753, 'x': 1282, 'y': -59, 'z': 1263, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] newer events at that position: [{'id': 85991, 'seq': 86325, 'time': 1796163252874, 'category': 4, 'action': 7, 'cause': 'split', 'reverted': 0, 'actor': '#transform'}, {'id': 85944, 'seq': 86278, 'time': 1796163252477, 'category': 4, 'action': 6, 'cause': 'suffocation', 'reverted': 0, 'actor': '#suffocation'}]
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27643 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87803 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (169166ms)
------------------------------------------------------------------------
44/46 passed, 2 failed, 0 not run in 1221.6s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T30 T52
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply', '[Chronicle]   block: 1', '[Chronicle] Operation 16 started (1 changes queued).', '[Chronicle] Operation 16 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 16']
[FAIL] T52-conflict-skip-is-reported (15953ms)
       a conflicting position must not be overwritten by the default SKIP policy
[PASS] T30-multiblock-partner-capture (15194ms)
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 31.1s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T21_55_33_261Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 7s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 21:55 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[21:55:52 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:55:55 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2543ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:56:05 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:56:12 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:56:13 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:56:13 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[21:56:13 INFO]: [Chronicle] WorldEdit integration attached.
[21:56:13 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 597ms (backend=sqlite, server-id=server-1, locale=en_US)
[21:58:24 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:58:27 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:10:25 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:10:25 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:10:26 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:10:26 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:10:46 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:10:51 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:10:52 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:10:52 INFO]: [Chronicle] [Chronicle] replayed 332 spilled records; archive kept at overflow.spill.replayed-1796163052368
[22:10:52 INFO]: [Chronicle] Recovered 332 records from the overflow spill file.
[22:10:52 INFO]: [Chronicle] WorldEdit integration attached.
[22:10:52 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 853ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:12:08 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:12:13 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:12:13 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:12:13 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:12:13 INFO]: [Chronicle] WorldEdit integration attached.
[22:12:13 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 482ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:14:55 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:14:59 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:15:00 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:15:00 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:15:00 INFO]: [Chronicle] WorldEdit integration attached.
[22:15:00 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 846ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
```

## Bot client logs

```
--- .testbot/bot.out ---
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
--- .testbot/bot-b.out ---
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
--- .testbot/bot-25580.out ---
[bot] CHAT [Chronicle] Operation 16 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 16
@@{"id":50,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 1 to apply","[Chronicle]   block: 1","[Chronicle] Operation 16 started (1 changes queued).","[Chronicle] Operation 16 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 16"]}
@@{"id":51,"ok":true,"ready":true,"pos":{"x":326.5,"y":-60,"z":322.5}}
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -58, 372]
[bot] CHAT Teleported TestBot to 372.500000, -59.000000, 374.500000
@@{"id":52,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5}}
@@{"id":53,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5},"health":20,"food":20}
@@{"id":54,"ok":true,"name":"oak_door"}
[bot] CHAT Teleported TestBot to 372.500000, -59.000000, 374.500000
@@{"id":55,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5}}
@@{"id":56,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5},"health":20,"food":20}
@@{"id":57,"ok":true,"name":"oak_door"}
@@{"id":58,"ok":true}
[bot] CHAT Teleported TestBot to 372.500000, -59.000000, 374.500000
@@{"id":59,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5}}
@@{"id":60,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5},"health":20,"food":20}
@@{"id":61,"ok":true,"name":"air"}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 2 to apply
[bot] CHAT [Chronicle]   block: 2
[bot] CHAT [Chronicle] Operation 17 started (2 changes queued).
[bot] CHAT [Chronicle] Operation 17 finished: completed. 2 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 17
@@{"id":62,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 2 to apply","[Chronicle]   block: 2","[Chronicle] Operation 17 started (2 changes queued).","[Chronicle] Operation 17 finished: completed. 2 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 17"]}
--- .testbot/bot-25581.out ---
    at Object.string (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:106:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (27024.339946956665, -60, 1034.2732553843896)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.339946956665,"y":-60,"z":1034.2732553843896}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.339946956665,"y":-60,"z":1034.2732553843896}}
[bot] CHAT [Rcon: Changed the block at 1212, -57, 1200]
@@{"id":3,"ok":true,"ready":true,"pos":{"x":27024.339946956665,"y":-60,"z":1034.2732553843896}}
[bot] CHAT [Rcon: Changed the block at 326, -60, 320]
[bot] CHAT [TestBot: Gave 8 [Red Wool] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 326.500000, -59.000000, 322.500000]
[bot] CHAT [Rcon: Changed the block at 326, -59, 320]
@@{"id":4,"ok":true,"ready":true,"pos":{"x":27024.339946956665,"y":-60,"z":1034.2732553843896}}
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -58, 372]
[bot] CHAT [TestBot: Teleported TestBot to 372.500000, -59.000000, 374.500000]
[bot] CHAT [TestBot: Teleported TestBot to 372.500000, -59.000000, 374.500000]
[bot] CHAT [TestBot: Teleported TestBot to 372.500000, -59.000000, 374.500000]
```

## Player connections (server view)

```
[22:16:02] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:16:02] [Server thread/INFO]: TestBot left the game
[22:16:04] [Server thread/INFO]: TestBot joined the game
[22:16:04] [Server thread/INFO]: TestBot[/127.0.0.1:44804] logged in with entity id 269 at ([world]1248.5, -59.0, 1248.5)
[22:16:07] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:16:07] [Server thread/INFO]: TestBot left the game
[22:16:09] [Server thread/INFO]: TestBot joined the game
[22:16:09] [Server thread/INFO]: TestBot[/127.0.0.1:40068] logged in with entity id 274 at ([world]1248.5, -59.0, 1248.5)
[22:16:12] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:16:12] [Server thread/INFO]: TestBot left the game
[22:16:14] [Server thread/INFO]: TestBot joined the game
[22:16:14] [Server thread/INFO]: TestBot[/127.0.0.1:40074] logged in with entity id 276 at ([world]1248.5, -59.0, 1248.5)
[22:16:17] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:16:17] [Server thread/INFO]: TestBot left the game
[22:16:19] [Server thread/INFO]: TestBot joined the game
[22:16:19] [Server thread/INFO]: TestBot[/127.0.0.1:55756] logged in with entity id 279 at ([world]1248.5, -59.0, 1248.5)
[22:16:22] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:16:22] [Server thread/INFO]: TestBot left the game
[22:16:24] [Server thread/INFO]: TestBot joined the game
[22:16:24] [Server thread/INFO]: TestBot[/127.0.0.1:55766] logged in with entity id 285 at ([world]1248.5, -59.0, 1248.5)
[22:16:28] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:16:28] [Server thread/INFO]: TestBot left the game
[22:16:30] [Server thread/INFO]: TestBot joined the game
[22:16:30] [Server thread/INFO]: TestBot[/127.0.0.1:40108] logged in with entity id 288 at ([world]1248.5, -59.0, 1248.5)
[22:16:33] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:16:33] [Server thread/INFO]: TestBot left the game
[22:16:35] [Server thread/INFO]: TestBot joined the game
[22:16:35] [Server thread/INFO]: TestBot[/127.0.0.1:40118] logged in with entity id 291 at ([world]-8.5, -60.0, 9.5)
[22:16:40] [Server thread/INFO]: TestBotB joined the game
[22:16:40] [Server thread/INFO]: TestBotB[/127.0.0.1:45154] logged in with entity id 311 at ([world]27024.339946956665, -60.0, 1034.2732553843896)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6691ms)
[PASS] T02-block-break-capture (2699ms)
[PASS] T03-blockstate-fidelity (4558ms)
[PASS] T04-rollback-basic (10579ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11268ms)
[FAIL] T52-conflict-skip-is-reported (13568ms)
[PASS] T08-container-transactions (6429ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (17099ms)
[PASS] T11-sign-text (4651ms)
[PASS] T12-multiblock-door (3503ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3599ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5186ms)
[PASS] T22-worldedit-integration (16220ms)
[PASS] T24-hash-chain-tamper-detection (9620ms)
[PASS] T25-overwrite-permission-gate (3796ms)
[PASS] T26-purge-safety (6056ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (61479ms)
[PASS] T29-recovery-after-crash (17301ms)
[PASS] T32-undo-inventory-owner-not-requester (21402ms)
[PASS] T31-version-subcommand (74ms)
[FAIL] T30-multiblock-partner-capture (38774ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (72629ms)
[PASS] T34-payload-format-coexistence (1030ms)
[PASS] T35-burst-no-loss-and-ordering (35659ms)
[PASS] T36-concurrent-actors-attribution (32410ms)
[PASS] T37-perf-counters-reconcile (506ms)
[PASS] T38-shutdown-under-load-durability (62587ms)
[PASS] T39-db-unavailable-spill-and-replay (160769ms)
[PASS] T40-worker-exception-spill-and-replay (66992ms)
[PASS] T41-disk-full-fails-visibly (73350ms)
[PASS] T42-sequence-monotonic-across-spill-replay (77174ms)
[PASS] T49-resume-after-crash (164584ms)
[PASS] T50-resume-idempotent (7119ms)
[PASS] T51-resume-refuses-conflict (169166ms)
retrying failed tests: T30 T52
[FAIL] T52-conflict-skip-is-reported (15953ms)
[PASS] T30-multiblock-partner-capture (15194ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 42,
  "failed": [
    "T52-conflict-skip-is-reported"
  ],
  "jar_sha256": [
    "fd9bf93fc9bd675ba4061086c5e80236aa75d71007a1c8a105eb8d3c3ab59f5e"
  ]
}
```
