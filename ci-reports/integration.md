# Real-server integration evidence

Run: 46983455207  Commit: 7b4959a98bfa0956d7dc6f38105d1d04e8ffff8c
Paper: 1.21 build 130

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6475ms)
[PASS] T02-block-break-capture (2709ms)
[PASS] T03-blockstate-fidelity (4457ms)
[PASS] T04-rollback-basic (10549ms)
[PASS] T05-restore-basic (6524ms)
[PASS] T07-conflict-skip-policy (11262ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19224ms)
[PASS] T08-container-transactions (5923ms)
[PASS] T09-lookup-filters (22ms)
[PASS] T10-undo-journal (17062ms)
[PASS] T11-sign-text (4594ms)
[PASS] T12-multiblock-door (3516ms)
[PASS] T13-integrity-verify (3046ms)
[PASS] T14-checkpoint-roundtrip (15907ms)
[PASS] T15-permission-separation (3271ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (24ms)
[PASS] T18-italian-locale-live (3578ms)
[PASS] T19-inventory-restore (2150ms)
[PASS] T21-multi-click-no-double-count (5138ms)
[PASS] T22-worldedit-integration (16395ms)
[PASS] T24-hash-chain-tamper-detection (9612ms)
[PASS] T25-overwrite-permission-gate (3771ms)
[PASS] T26-purge-safety (6050ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (52134ms)
[PASS] T29-recovery-after-crash (17128ms)
[PASS] T32-undo-inventory-owner-not-requester (33903ms)
[PASS] T31-version-subcommand (62ms)
[PASS] T30-multiblock-partner-capture (14685ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (110309ms)
[PASS] T34-payload-format-coexistence (22ms)
[PASS] T35-burst-no-loss-and-ordering (35518ms)
[PASS] T36-concurrent-actors-attribution (32287ms)
[PASS] T37-perf-counters-reconcile (494ms)
       queue depth at stop=0 peak=1955 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55506ms)
[FAIL] T39-db-unavailable-spill-and-replay (60703ms)
       timed out after 60s waiting for the flood region at 29000,1000 to be loaded and reset before the edit
[FAIL] T40-worker-exception-spill-and-replay (60395ms)
       timed out after 60s waiting for the flood region at 30000,1000 to be loaded and reset before the edit
[FAIL] T41-disk-full-fails-visibly (60209ms)
       timed out after 60s waiting for the flood region at 31000,1000 to be loaded and reset before the edit
[FAIL] T42-sequence-monotonic-across-spill-replay (60191ms)
       timed out after 60s waiting for the flood region at 32000,1000 to be loaded and reset before the edit
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [resume] op=13 plan=27648 applied=21248 pending=6400
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 14848/27648 processed, 14848 applied, 0 skipped.', 'TestBotB left the game', 'TestBotB joined the game', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14', 'TestBot joined the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 21248)
[PASS] T49-resume-after-crash (245778ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBotB left the game', 'TestBotB joined the game', 'TestBotB left the game', 'TestBot joined the game']
[PASS] T50-resume-idempotent (17069ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (142156ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75105ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 18 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4096 to apply, 512 other skips', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4096 changes queued).', '[Chronicle] Operation 19 finished: aborted. 0 applied, 512 skipped, 0 conflicts. Reverse it with /chronicle undo 19', '[Chronicle] 4096 record(s) were not applied: they are owned by operation 18, which is applying them now. Nothing was overwritten.']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=512 conflicts=0
[PASS] T54-concurrent-rollback-requests (54036ms)
[FAIL] T55-api-flood-backpressure (61018ms)
       timed out after 60s waiting for the flood region at 66000,66000 to be loaded and reset before the edit
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5783 seq=5783 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}] claim=[]
         id=97967 seq=98064 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=512 conflicts=0 unavailable=4096
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=20 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5783 seq=5783 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}] claim=[]
         id=97967 seq=98064 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=512 conflicts=0 unavailable=4096
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5783 seq=5783 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}] claim=[]
         id=97967 seq=98064 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=512 conflicts=0 unavailable=4096
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=0 client=0 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (85028ms)
       the SERVER must still hold exactly what one recovery produced; a repeat must neither duplicate nor erase the owner's items: expected 4, got 0
------------------------------------------------------------------------
44/50 passed, 6 failed, 0 not run in 1437.0s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T39 T40 T41 T42 T55 T56
Chronicle real-server suite: 6 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[FAIL] T39-db-unavailable-spill-and-replay (60371ms)
       timed out after 60s waiting for the flood region at 29000,1000 to be loaded and reset before the edit
[FAIL] T40-worker-exception-spill-and-replay (60333ms)
       timed out after 60s waiting for the flood region at 30000,1000 to be loaded and reset before the edit
[FAIL] T41-disk-full-fails-visibly (60279ms)
       timed out after 60s waiting for the flood region at 31000,1000 to be loaded and reset before the edit
[FAIL] T42-sequence-monotonic-across-spill-replay (61317ms)
       timed out after 60s waiting for the flood region at 32000,1000 to be loaded and reset before the edit
[FAIL] T55-api-flood-backpressure (60793ms)
       timed out after 60s waiting for the flood region at 66000,66000 to be loaded and reset before the edit
[FAIL] T56-unsupported-recovery-is-refused (3407ms)
       bot B could not open the chest: {'id': 48, 'ok': False, 'error': 'no block'}
------------------------------------------------------------------------
0/6 passed, 6 failed, 0 not run in 306.5s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T22_18_51_551Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 4s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 22:18 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[22:19:05 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:19:07 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1733ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:19:14 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:19:19 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:19:19 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:19:19 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[22:19:19 INFO]: [Chronicle] WorldEdit integration attached.
[22:19:19 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 286ms (backend=sqlite, server-id=server-1, locale=en_US)
[22:21:35 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:21:37 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:47:34 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:47:35 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:47:36 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:47:37 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:47:38 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[22:47:10] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:18] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:24] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:33] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:36] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:37] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[22:47:38] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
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
[bot] CHAT TestBotB left the game
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
@@{"id":48,"ok":true,"ready":false,"pos":{"x":null,"y":-60,"z":null}}
@@{"id":49,"ok":true,"ready":false,"pos":{"x":null,"y":-60,"z":null}}
@@{"id":50,"ok":true,"ready":false,"pos":{"x":null,"y":-60,"z":null}}
[bot] login as TestBot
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
[bot] spawned at (4.608858062336727, -59.72481598955059, -6.755674630337165)
@@{"id":51,"ok":true,"ready":true,"pos":{"x":4.608858062336727,"y":-59.72481598955059,"z":-6.755674630337165}}
[bot] CHAT [Rcon: Changed the block at 72000, -59, 72000]
[bot] CHAT [Rcon: Changed the block at 72000, -59, 72000]
[bot] CHAT [TestBotB: Gave 4 [Amethyst Shard] to TestBotB]
[bot] CHAT TestBotB left the game
--- .testbot/bot-25581.out ---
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
[bot] spawned at (-2.5, -60, -0.5)
[bot] CHAT TestBot joined the game
@@{"id":43,"ok":true,"ready":true,"pos":{"x":-2.5,"y":-60,"z":-0.5}}
[bot] CHAT [Rcon: Changed the block at 72000, -59, 72000]
[bot] CHAT [Rcon: Changed the block at 72000, -59, 72000]
@@{"id":44,"ok":true,"ready":true,"pos":{"x":-2.5,"y":-60,"z":-0.5}}
@@{"id":45,"ok":true}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":46,"ok":true}
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
@@{"id":47,"ok":true,"pos":{"x":null,"y":-60,"z":null}}
@@{"id":48,"ok":false,"error":"no block"}
```

## Player connections (server view)

```
[22:48:24] [Server thread/INFO]: TestBotB joined the game
[22:48:24] [Server thread/INFO]: TestBotB[/127.0.0.1:52048] logged in with entity id 3412 at ([world]-2.9298441292098327, -59.72481598955059, 4.455520660986775)
[22:48:25] [Server thread/INFO]: TestBot joined the game
[22:48:25] [Server thread/INFO]: TestBot[/127.0.0.1:52056] logged in with entity id 3413 at ([world]4.592712476698703, -59.72481598955059, -6.697744707050653)
[22:48:27] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[22:48:27] [Server thread/INFO]: TestBotB left the game
[22:48:29] [Server thread/INFO]: TestBotB joined the game
[22:48:29] [Server thread/INFO]: TestBotB[/127.0.0.1:45586] logged in with entity id 3415 at ([world]-2.887665273967971, -59.72481598955059, 4.669809057015684)
[22:48:29] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:48:29] [Server thread/INFO]: TestBot left the game
[22:48:31] [Server thread/INFO]: TestBot joined the game
[22:48:31] [Server thread/INFO]: TestBot[/127.0.0.1:45600] logged in with entity id 3416 at ([world]4.811100288135616, -59.72481598955059, -6.697744707050653)
[22:48:32] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[22:48:32] [Server thread/INFO]: TestBotB left the game
[22:48:34] [Server thread/INFO]: TestBotB joined the game
[22:48:34] [Server thread/INFO]: TestBotB[/127.0.0.1:45614] logged in with entity id 3421 at ([world]-2.680586283845029, -59.72481598955059, 4.7392126905792)
[22:48:34] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:48:34] [Server thread/INFO]: TestBot left the game
[22:48:36] [Server thread/INFO]: TestBot joined the game
[22:48:36] [Server thread/INFO]: TestBot[/127.0.0.1:37322] logged in with entity id 3422 at ([world]4.633601459543164, -59.72481598955059, -6.575924270455736)
[22:48:37] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[22:48:37] [Server thread/INFO]: TestBotB left the game
[22:48:39] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[22:48:39] [Server thread/INFO]: TestBot left the game
[22:48:39] [Server thread/INFO]: TestBotB joined the game
[22:48:39] [Server thread/INFO]: TestBotB[/127.0.0.1:37338] logged in with entity id 3427 at ([world]-2.5, -60.0, -0.5)
[22:48:41] [Server thread/INFO]: TestBot joined the game
[22:48:41] [Server thread/INFO]: TestBot[/127.0.0.1:37340] logged in with entity id 3428 at ([world]4.608858062336727, -59.72481598955059, -6.755674630337165)
[22:48:42] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[22:48:42] [Server thread/INFO]: TestBotB left the game
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6475ms)
[PASS] T02-block-break-capture (2709ms)
[PASS] T03-blockstate-fidelity (4457ms)
[PASS] T04-rollback-basic (10549ms)
[PASS] T05-restore-basic (6524ms)
[PASS] T07-conflict-skip-policy (11262ms)
[PASS] T52-conflict-skip-is-reported (19224ms)
[PASS] T08-container-transactions (5923ms)
[PASS] T09-lookup-filters (22ms)
[PASS] T10-undo-journal (17062ms)
[PASS] T11-sign-text (4594ms)
[PASS] T12-multiblock-door (3516ms)
[PASS] T13-integrity-verify (3046ms)
[PASS] T14-checkpoint-roundtrip (15907ms)
[PASS] T15-permission-separation (3271ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (24ms)
[PASS] T18-italian-locale-live (3578ms)
[PASS] T19-inventory-restore (2150ms)
[PASS] T21-multi-click-no-double-count (5138ms)
[PASS] T22-worldedit-integration (16395ms)
[PASS] T24-hash-chain-tamper-detection (9612ms)
[PASS] T25-overwrite-permission-gate (3771ms)
[PASS] T26-purge-safety (6050ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (52134ms)
[PASS] T29-recovery-after-crash (17128ms)
[PASS] T32-undo-inventory-owner-not-requester (33903ms)
[PASS] T31-version-subcommand (62ms)
[PASS] T30-multiblock-partner-capture (14685ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (110309ms)
[PASS] T34-payload-format-coexistence (22ms)
[PASS] T35-burst-no-loss-and-ordering (35518ms)
[PASS] T36-concurrent-actors-attribution (32287ms)
[PASS] T37-perf-counters-reconcile (494ms)
[PASS] T38-shutdown-under-load-durability (55506ms)
[FAIL] T39-db-unavailable-spill-and-replay (60703ms)
[FAIL] T40-worker-exception-spill-and-replay (60395ms)
[FAIL] T41-disk-full-fails-visibly (60209ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (60191ms)
[PASS] T49-resume-after-crash (245778ms)
[PASS] T50-resume-idempotent (17069ms)
[PASS] T51-resume-refuses-conflict (142156ms)
[PASS] T53-unloaded-chunks-during-operation (75105ms)
[PASS] T54-concurrent-rollback-requests (54036ms)
[FAIL] T55-api-flood-backpressure (61018ms)
[FAIL] T56-unsupported-recovery-is-refused (85028ms)
retrying failed tests: T39 T40 T41 T42 T55 T56
[FAIL] T39-db-unavailable-spill-and-replay (60371ms)
[FAIL] T40-worker-exception-spill-and-replay (60333ms)
[FAIL] T41-disk-full-fails-visibly (60279ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (61317ms)
[FAIL] T55-api-flood-backpressure (60793ms)
[FAIL] T56-unsupported-recovery-is-refused (3407ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 41,
  "failed": [
    "T39-db-unavailable-spill-and-replay",
    "T40-worker-exception-spill-and-replay",
    "T41-disk-full-fails-visibly",
    "T42-sequence-monotonic-across-spill-replay",
    "T55-api-flood-backpressure",
    "T56-unsupported-recovery-is-refused"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
