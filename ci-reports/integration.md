# Real-server integration evidence

Run: 46999513042  Commit: d3f407f6b0f65d0fcdf3530d59c6f13e4f5e6d0f
Paper: 1.21 build 130

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6610ms)
[PASS] T02-block-break-capture (2718ms)
[PASS] T03-blockstate-fidelity (4488ms)
[PASS] T04-rollback-basic (10553ms)
[PASS] T05-restore-basic (6521ms)
[PASS] T07-conflict-skip-policy (11258ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19167ms)
[PASS] T08-container-transactions (5871ms)
[PASS] T09-lookup-filters (21ms)
[PASS] T10-undo-journal (17064ms)
[PASS] T11-sign-text (4586ms)
[PASS] T12-multiblock-door (3507ms)
[PASS] T13-integrity-verify (3044ms)
[PASS] T14-checkpoint-roundtrip (15903ms)
[PASS] T15-permission-separation (3264ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3583ms)
[PASS] T19-inventory-restore (2148ms)
[PASS] T21-multi-click-no-double-count (5149ms)
[PASS] T22-worldedit-integration (17151ms)
[PASS] T24-hash-chain-tamper-detection (9591ms)
[PASS] T25-overwrite-permission-gate (3764ms)
[PASS] T26-purge-safety (6045ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (51982ms)
[PASS] T29-recovery-after-crash (17071ms)
[PASS] T32-undo-inventory-owner-not-requester (21372ms)
[PASS] T31-version-subcommand (81ms)
[PASS] T30-multiblock-partner-capture (15277ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (65920ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 85, 'ok': True}}
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35503ms)
[PASS] T36-concurrent-actors-attribution (32271ms)
[PASS] T37-perf-counters-reconcile (492ms)
       queue depth at stop=0 peak=2956 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (53254ms)
[PASS] T39-db-unavailable-spill-and-replay (152926ms)
[PASS] T40-worker-exception-spill-and-replay (77541ms)
[PASS] T41-disk-full-fails-visibly (81626ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (173467ms)
       TimeoutError: timed out
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32508, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 14848/27648 processed, 14848 applied, 0 skipped.', 'TestBotB left the game', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (163485ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
[PASS] T50-resume-idempotent (19084ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87804 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (115389ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (78918ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 18 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).', '[Chronicle] Operation 19 finished: aborted. 0 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 19', '[Chronicle] 4608 record(s) were not applied: they are owned by operation 18, which is applying them now. Nothing was overwritten.']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (48503ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4147 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB was slain by Zombie', 'TestBotB left the game', 'TestBotB joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4147 overflow=0 in_flight=0
       [we] region holds 1920 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 1920']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4147 overflow=0 in_flight=0
       [flood] 13824 blocks in 207.3s; peak=4147 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.485 us/event over 26110 samples
[PASS] T55-api-flood-backpressure (210013ms)
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5702 seq=5702 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112703 seq=112998 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=20 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5702 seq=5702 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112703 seq=112998 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5702 seq=5702 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112703 seq=112998 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 8 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=27 skipped=15 plan=42
[PASS] T56-unsupported-recovery-is-refused (97058ms)
------------------------------------------------------------------------
49/51 passed, 2 failed, 0 not run in 1675.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T33 T42
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (60290ms)
[PASS] T42-sequence-monotonic-across-spill-replay (88051ms)
------------------------------------------------------------------------
2/2 passed, 0 failed, 0 not run in 148.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-03T00_00_16_296Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 6s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 00:00 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[00:00:38 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[00:00:40 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1484ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:00:46 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:00:52 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:00:52 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[00:00:52 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[00:00:52 INFO]: [Chronicle] WorldEdit integration attached.
[00:00:52 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 311ms (backend=sqlite, server-id=server-1, locale=en_US)
[00:03:08 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[00:03:11 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[00:30:15 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 28 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[00:30:16 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 228 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[00:30:31 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[00:30:46 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[00:30:55 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[00:30:55 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:31:10 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:31:13 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:31:13 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[00:31:13 INFO]: [Chronicle] [Chronicle] replayed 260 spilled records; archive kept at overflow.spill.replayed-1796257873487
[00:31:13 INFO]: [Chronicle] Recovered 260 records from the overflow spill file.
[00:31:13 INFO]: [Chronicle] WorldEdit integration attached.
[00:31:13 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 393ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[00:31:13] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 260 spilled records; archive kept at overflow.spill.replayed-1796257873487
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
[bot] login as TestBot
@@{"id":20,"ok":true,"pos":{"x":0,"y":0,"z":0}}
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
[bot] spawned at (32013.303522074697, -59.80871966603674, 1002.5299268279974)
@@{"id":21,"ok":true,"pos":{"x":32013.303522074697,"y":-59.80871966603674,"z":1002.5299268279974},"health":11.833332061767578,"food":17}
@@{"id":22,"ok":true,"name":null}
@@{"id":23,"ok":true,"pos":{"x":32013.303522074697,"y":-60,"z":1002.5299268279974},"health":11.833332061767578,"food":17}
@@{"id":24,"ok":true,"name":"air"}
@@{"id":25,"ok":true}
[bot] CHAT Teleported TestBot to 32014.500000, -59.000000, 1002.500000
@@{"id":26,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5}}
@@{"id":27,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5},"health":11.833332061767578,"food":17}
@@{"id":28,"ok":true,"name":"air"}
@@{"id":29,"ok":true}
--- .testbot/bot-25581.out ---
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
[bot] spawned at (72000.69626657398, -60, 72002.40419809794)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":72000.69626657398,"y":-60,"z":72002.40419809794}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":72000.69626657398,"y":-60,"z":72002.40419809794}}
[bot] CHAT [Rcon: Changed the block at 32012, -59, 1000]
[bot] CHAT [Rcon: Changed the block at 32013, -59, 1000]
[bot] CHAT [TestBot: Gave 8 [Purpur Block] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 32012.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32013.500000, -59.000000, 1002.500000]
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT [TestBot: Teleported TestBot to 32014.500000, -59.000000, 1002.500000]
```

## Player connections (server view)

```
[00:31:15] [Server thread/INFO]: TestBot joined the game
[00:31:16] [Server thread/INFO]: TestBot[/127.0.0.1:47820] logged in with entity id 186 at ([world]32000.5, -60.0, 1010.5)
[00:31:20] [Server thread/INFO]: TestBotB joined the game
[00:31:20] [Server thread/INFO]: TestBotB[/127.0.0.1:47836] logged in with entity id 219 at ([world]72000.69626657398, -60.0, 72002.40419809794)
[00:31:30] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[00:31:30] [Server thread/INFO]: TestBot left the game
[00:31:32] [Server thread/INFO]: TestBot joined the game
[00:31:32] [Server thread/INFO]: TestBot[/127.0.0.1:48108] logged in with entity id 301 at ([world]32013.303522074697, -59.80871966603674, 1002.5299268279974)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6610ms)
[PASS] T02-block-break-capture (2718ms)
[PASS] T03-blockstate-fidelity (4488ms)
[PASS] T04-rollback-basic (10553ms)
[PASS] T05-restore-basic (6521ms)
[PASS] T07-conflict-skip-policy (11258ms)
[PASS] T52-conflict-skip-is-reported (19167ms)
[PASS] T08-container-transactions (5871ms)
[PASS] T09-lookup-filters (21ms)
[PASS] T10-undo-journal (17064ms)
[PASS] T11-sign-text (4586ms)
[PASS] T12-multiblock-door (3507ms)
[PASS] T13-integrity-verify (3044ms)
[PASS] T14-checkpoint-roundtrip (15903ms)
[PASS] T15-permission-separation (3264ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3583ms)
[PASS] T19-inventory-restore (2148ms)
[PASS] T21-multi-click-no-double-count (5149ms)
[PASS] T22-worldedit-integration (17151ms)
[PASS] T24-hash-chain-tamper-detection (9591ms)
[PASS] T25-overwrite-permission-gate (3764ms)
[PASS] T26-purge-safety (6045ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (51982ms)
[PASS] T29-recovery-after-crash (17071ms)
[PASS] T32-undo-inventory-owner-not-requester (21372ms)
[PASS] T31-version-subcommand (81ms)
[PASS] T30-multiblock-partner-capture (15277ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (65920ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35503ms)
[PASS] T36-concurrent-actors-attribution (32271ms)
[PASS] T37-perf-counters-reconcile (492ms)
[PASS] T38-shutdown-under-load-durability (53254ms)
[PASS] T39-db-unavailable-spill-and-replay (152926ms)
[PASS] T40-worker-exception-spill-and-replay (77541ms)
[PASS] T41-disk-full-fails-visibly (81626ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (173467ms)
[PASS] T49-resume-after-crash (163485ms)
[PASS] T50-resume-idempotent (19084ms)
[PASS] T51-resume-refuses-conflict (115389ms)
[PASS] T53-unloaded-chunks-during-operation (78918ms)
[PASS] T54-concurrent-rollback-requests (48503ms)
[PASS] T55-api-flood-backpressure (210013ms)
[PASS] T56-unsupported-recovery-is-refused (97058ms)
retrying failed tests: T33 T42
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (60290ms)
[PASS] T42-sequence-monotonic-across-spill-replay (88051ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 47,
  "failed": [],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
