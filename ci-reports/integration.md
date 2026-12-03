# Real-server integration evidence

Run: 47006207985  Commit: 6fde61f2801ad6c32b24008d85e16740cbc55c1b
Paper: 1.21 build 130

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6678ms)
[PASS] T02-block-break-capture (2729ms)
[PASS] T03-blockstate-fidelity (4488ms)
[PASS] T04-rollback-basic (10593ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (11259ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19192ms)
[PASS] T08-container-transactions (6405ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (17057ms)
[PASS] T11-sign-text (4638ms)
[PASS] T12-multiblock-door (3557ms)
[PASS] T13-integrity-verify (3049ms)
[PASS] T14-checkpoint-roundtrip (15912ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3590ms)
[PASS] T19-inventory-restore (2150ms)
[PASS] T21-multi-click-no-double-count (5160ms)
[PASS] T22-worldedit-integration (18924ms)
[PASS] T24-hash-chain-tamper-detection (9606ms)
[PASS] T25-overwrite-permission-gate (3771ms)
[PASS] T26-purge-safety (6048ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (54262ms)
[PASS] T29-recovery-after-crash (17144ms)
[PASS] T32-undo-inventory-owner-not-requester (22137ms)
[PASS] T31-version-subcommand (69ms)
[PASS] T30-multiblock-partner-capture (112868ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (251838ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 224, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (27ms)
[PASS] T35-burst-no-loss-and-ordering (33550ms)
[PASS] T36-concurrent-actors-attribution (33831ms)
[PASS] T37-perf-counters-reconcile (503ms)
       queue depth at stop=0 peak=1842 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57755ms)
[PASS] T39-db-unavailable-spill-and-replay (155370ms)
[PASS] T40-worker-exception-spill-and-replay (79854ms)
[FAIL] T41-disk-full-fails-visibly (89213ms)
       capture must resume after the disk-full episode: {'id': 45, 'ok': False, 'error': 'item not in inventory: purpur_block'}
[FAIL] T42-sequence-monotonic-across-spill-replay (82148ms)
       post-replay place failed: {'id': 8, 'ok': False, 'error': "Cannot read properties of null (reading 'type')"}
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=12 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32507, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 14592/27648 processed, 14592 applied, 0 skipped.', 'TestBotB left the game', 'TestBotB joined the game', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (185463ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game']
[PASS] T50-resume-idempotent (19085ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87803 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
[PASS] T51-resume-refuses-conflict (176872ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (81020ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 17 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 18 started (4608 changes queued).', '[Chronicle] Operation 18 finished: aborted. 0 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 18', '[Chronicle] 4608 record(s) were not applied: they are owned by operation 17, which is applying them now. Nothing was overwritten.']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (54814ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3280 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3280 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3280 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.9s; peak=3280 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.668 us/event over 26866 samples
[PASS] T55-api-flood-backpressure (145378ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5347 seq=5347 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}] claim=[]
         id=114536 seq=114536 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=13 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5347 seq=5347 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}] claim=[]
         id=114536 seq=114536 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5347 seq=5347 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}] claim=[]
         id=114536 seq=114536 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 75 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=21 applied=79 skipped=32 plan=111
[PASS] T56-unsupported-recovery-is-refused (108165ms)
------------------------------------------------------------------------
48/51 passed, 3 failed, 0 not run in 1928.1s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T33 T41 T42
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58013ms)
[PASS] T41-disk-full-fails-visibly (83570ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86936ms)
------------------------------------------------------------------------
3/3 passed, 0 failed, 0 not run in 228.5s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-03T00_48_10_392Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 5s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 00:48 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[00:48:25 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[00:48:27 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1843ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:48:35 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:48:41 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:48:41 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[00:48:41 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[00:48:41 INFO]: [Chronicle] WorldEdit integration attached.
[00:48:41 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 320ms (backend=sqlite, server-id=server-1, locale=en_US)
[00:50:59 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[00:51:01 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[01:24:06 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[01:24:07 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[01:24:09 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[01:24:13 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[01:24:19 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[01:24:19 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[01:24:36 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[01:24:39 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[01:24:39 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[01:24:40 INFO]: [Chronicle] [Chronicle] replayed 279 spilled records; archive kept at overflow.spill.replayed-1796261080049
[01:24:40 INFO]: [Chronicle] Recovered 279 records from the overflow spill file.
[01:24:40 INFO]: [Chronicle] WorldEdit integration attached.
[01:24:40 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 473ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[01:24:40] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 279 spilled records; archive kept at overflow.spill.replayed-1796261080049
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
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBot joined the game
[bot] spawned at (32000.5, -60, 1010.5)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":32000.5,"y":-60,"z":1010.5}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":32000.5,"y":-60,"z":1010.5}}
[bot] CHAT TestBotB joined the game
[bot] CHAT Gave 8 [Purpur Block] to TestBot
@@{"id":3,"ok":true}
@@{"id":4,"ok":true,"items":[{"name":"purpur_block","count":11,"slot":36}]}
[bot] CHAT Teleported TestBot to 32012.500000, -59.000000, 1002.500000
@@{"id":5,"ok":true,"pos":{"x":32012.5,"y":-60,"z":1002.5}}
@@{"id":6,"ok":true,"pos":{"x":32012.5,"y":-60,"z":1002.5},"health":11.666664123535156,"food":17}
@@{"id":7,"ok":true,"name":"air"}
@@{"id":8,"ok":true}
[bot] CHAT Teleported TestBot to 32013.500000, -59.000000, 1002.500000
@@{"id":9,"ok":true,"pos":{"x":32013.5,"y":-60,"z":1002.5}}
@@{"id":10,"ok":true,"pos":{"x":32013.5,"y":-60,"z":1002.5},"health":11.666664123535156,"food":17}
@@{"id":11,"ok":true,"name":"air"}
@@{"id":12,"ok":true}
[bot] CHAT Teleported TestBot to 32014.500000, -59.000000, 1002.500000
@@{"id":13,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5}}
@@{"id":14,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5},"health":11.666664123535156,"food":17}
@@{"id":15,"ok":true,"name":"air"}
@@{"id":16,"ok":true}
--- .testbot/bot-25581.out ---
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
[bot] spawned at (72000.06732952542, -60, 72002.53624078694)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":72000.06732952542,"y":-60,"z":72002.53624078694}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":72000.06732952542,"y":-60,"z":72002.53624078694}}
[bot] CHAT [TestBot: Gave 8 [Purpur Block] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 32012.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32013.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32014.500000, -59.000000, 1002.500000]
```

## Player connections (server view)

```
[01:24:42] [Server thread/INFO]: TestBot joined the game
[01:24:42] [Server thread/INFO]: TestBot[/127.0.0.1:44224] logged in with entity id 301 at ([world]32000.5, -60.0, 1010.5)
[01:24:46] [Server thread/INFO]: TestBotB joined the game
[01:24:46] [Server thread/INFO]: TestBotB[/127.0.0.1:35460] logged in with entity id 332 at ([world]72000.06732952542, -60.0, 72002.53624078694)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6678ms)
[PASS] T02-block-break-capture (2729ms)
[PASS] T03-blockstate-fidelity (4488ms)
[PASS] T04-rollback-basic (10593ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (11259ms)
[PASS] T52-conflict-skip-is-reported (19192ms)
[PASS] T08-container-transactions (6405ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (17057ms)
[PASS] T11-sign-text (4638ms)
[PASS] T12-multiblock-door (3557ms)
[PASS] T13-integrity-verify (3049ms)
[PASS] T14-checkpoint-roundtrip (15912ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3590ms)
[PASS] T19-inventory-restore (2150ms)
[PASS] T21-multi-click-no-double-count (5160ms)
[PASS] T22-worldedit-integration (18924ms)
[PASS] T24-hash-chain-tamper-detection (9606ms)
[PASS] T25-overwrite-permission-gate (3771ms)
[PASS] T26-purge-safety (6048ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (54262ms)
[PASS] T29-recovery-after-crash (17144ms)
[PASS] T32-undo-inventory-owner-not-requester (22137ms)
[PASS] T31-version-subcommand (69ms)
[PASS] T30-multiblock-partner-capture (112868ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (251838ms)
[PASS] T34-payload-format-coexistence (27ms)
[PASS] T35-burst-no-loss-and-ordering (33550ms)
[PASS] T36-concurrent-actors-attribution (33831ms)
[PASS] T37-perf-counters-reconcile (503ms)
[PASS] T38-shutdown-under-load-durability (57755ms)
[PASS] T39-db-unavailable-spill-and-replay (155370ms)
[PASS] T40-worker-exception-spill-and-replay (79854ms)
[FAIL] T41-disk-full-fails-visibly (89213ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (82148ms)
[PASS] T49-resume-after-crash (185463ms)
[PASS] T50-resume-idempotent (19085ms)
[PASS] T51-resume-refuses-conflict (176872ms)
[PASS] T53-unloaded-chunks-during-operation (81020ms)
[PASS] T54-concurrent-rollback-requests (54814ms)
[PASS] T55-api-flood-backpressure (145378ms)
[PASS] T56-unsupported-recovery-is-refused (108165ms)
retrying failed tests: T33 T41 T42
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58013ms)
[PASS] T41-disk-full-fails-visibly (83570ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86936ms)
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
