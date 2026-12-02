# Real-server integration evidence

Run: 46990080964  Commit: 89288072f059d99c0125a165bb197934b2f4f5c9
Paper: 1.21 build 130

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7374ms)
[PASS] T02-block-break-capture (2755ms)
[PASS] T03-blockstate-fidelity (4518ms)
[PASS] T04-rollback-basic (10579ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11558ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19301ms)
[PASS] T08-container-transactions (5941ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (17099ms)
[PASS] T11-sign-text (4595ms)
[PASS] T12-multiblock-door (3622ms)
[PASS] T13-integrity-verify (3059ms)
[PASS] T14-checkpoint-roundtrip (15939ms)
[PASS] T15-permission-separation (3286ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3613ms)
[PASS] T19-inventory-restore (2161ms)
[PASS] T21-multi-click-no-double-count (5155ms)
[PASS] T22-worldedit-integration (16197ms)
[PASS] T24-hash-chain-tamper-detection (9638ms)
[PASS] T25-overwrite-permission-gate (3788ms)
[PASS] T26-purge-safety (6073ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (61546ms)
[PASS] T29-recovery-after-crash (17205ms)
[PASS] T32-undo-inventory-owner-not-requester (21412ms)
[PASS] T31-version-subcommand (85ms)
[PASS] T30-multiblock-partner-capture (14783ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (147699ms)
[PASS] T34-payload-format-coexistence (36ms)
[PASS] T35-burst-no-loss-and-ordering (35644ms)
[PASS] T36-concurrent-actors-attribution (32416ms)
[PASS] T37-perf-counters-reconcile (532ms)
       queue depth at stop=0 peak=1746 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62290ms)
       [we] region holds None of 1024 after attempt 1; completing the fixture before asserting: ['Counted: 1024']
       [we] region holds None of 1024 after attempt 2; completing the fixture before asserting: ['Counted: 1024', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 1024 after attempt 3; completing the fixture before asserting: ['Counted: 1024']
[FAIL] T39-db-unavailable-spill-and-replay (134526ms)
       the WorldEdit fixture could not create the full 1024-block volume at 29000,1000 after 3 attempts: ['Operation completed (1024 blocks affected).']
       [we] region holds None of 576 after attempt 1; completing the fixture before asserting: ['Counted: 576']
       [we] region holds None of 576 after attempt 2; completing the fixture before asserting: ['Counted: 576']
       [we] region holds None of 576 after attempt 3; completing the fixture before asserting: ['Counted: 576', 'TestBot joined the game']
[FAIL] T40-worker-exception-spill-and-replay (134701ms)
       the WorldEdit fixture could not create the full 576-block volume at 30000,1000 after 3 attempts: ['Operation completed (576 blocks affected).']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256']
       [we] region holds None of 256 after attempt 2; completing the fixture before asserting: ['Counted: 256']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256']
[FAIL] T41-disk-full-fails-visibly (134129ms)
       the WorldEdit fixture could not create the full 256-block volume at 31000,1000 after 3 attempts: ['Operation completed (256 blocks affected).', 'TestBotB joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot was slain by Zombie', 'TestBot joined the game', 'TestBot joined the game', 'TestBotB was slain by Zombie', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 256 after attempt 2; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
[FAIL] T42-sequence-monotonic-across-spill-replay (134113ms)
       the WorldEdit fixture could not create the full 256-block volume at 32000,1000 after 3 attempts: ['Operation completed (256 blocks affected).', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot was slain by Zombie', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [resume] op=14 plan=27648 applied=13824 pending=13824
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', 'TestBotB was slain by Zombie', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 13824)
[PASS] T49-resume-after-crash (142160ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T50-resume-idempotent (18101ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB was slain by Zombie', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (182749ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (81233ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (55919ms)
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 4608']
       [we] region holds None of 4608 after attempt 2; completing the fixture before asserting: ['Counted: 4608']
       [we] region holds None of 4608 after attempt 3; completing the fixture before asserting: ['Counted: 4608']
[FAIL] T55-api-flood-backpressure (134265ms)
       the WorldEdit fixture could not create the full 4608-block volume at 66000,66000 after 3 attempts: ['Operation completed (4608 blocks affected).']
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=6208 seq=6208 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=103134 seq=103462 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=6208 seq=6208 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=103134 seq=103462 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=6208 seq=6208 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=103134 seq=103462 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 3 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=23 applied=8 skipped=12 plan=20
[PASS] T56-unsupported-recovery-is-refused (95796ms)
------------------------------------------------------------------------
46/51 passed, 5 failed, 0 not run in 1806.2s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T39 T40 T41 T42 T55
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [we] region holds None of 1024 after attempt 1; completing the fixture before asserting: ['Counted: 1024']
       [we] region holds None of 1024 after attempt 2; completing the fixture before asserting: ['Counted: 1024']
       [we] region holds None of 1024 after attempt 3; completing the fixture before asserting: ['Counted: 1024']
[FAIL] T39-db-unavailable-spill-and-replay (134065ms)
       the WorldEdit fixture could not create the full 1024-block volume at 29000,1000 after 3 attempts: ['Operation completed (1024 blocks affected).', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 576 after attempt 1; completing the fixture before asserting: ['Counted: 576']
       [we] region holds None of 576 after attempt 2; completing the fixture before asserting: ['Counted: 576', 'TestBot joined the game']
       [we] region holds None of 576 after attempt 3; completing the fixture before asserting: ['Counted: 576', 'TestBotB left the game', 'TestBotB joined the game']
[FAIL] T40-worker-exception-spill-and-replay (134017ms)
       the WorldEdit fixture could not create the full 576-block volume at 30000,1000 after 3 attempts: ['Operation completed (576 blocks affected).']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256', 'TestBotB left the game', 'TestBotB joined the game']
       [we] region holds None of 256 after attempt 2; completing the fixture before asserting: ['Counted: 256', 'TestBot joined the game']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256']
[FAIL] T41-disk-full-fails-visibly (134032ms)
       the WorldEdit fixture could not create the full 256-block volume at 31000,1000 after 3 attempts: ['Operation completed (256 blocks affected).']
       [we] region holds None of 256 after attempt 1; completing the fixture before asserting: ['Counted: 256', 'TestBot joined the game']
       [we] //set gave no completion reply (attempt 2/3): ['TestBot joined the game']
       [we] region holds None of 256 after attempt 3; completing the fixture before asserting: ['Counted: 256', 'TestBot joined the game', 'TestBot joined the game']
[FAIL] T42-sequence-monotonic-across-spill-replay (115690ms)
       the WorldEdit fixture could not create the full 256-block volume at 32000,1000 after 3 attempts: ['Operation completed (256 blocks affected).', 'TestBot joined the game', 'TestBot joined the game']
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 4608', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [we] region holds None of 4608 after attempt 2; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB was blown up by Creeper', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
       [we] //set gave no completion reply (attempt 3/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
[FAIL] T55-api-flood-backpressure (115702ms)
       the WorldEdit fixture could not create the full 4608-block volume at 66000,66000 after 3 attempts: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
------------------------------------------------------------------------
0/5 passed, 5 failed, 0 not run in 633.5s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T22_58_04_863Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  2 22:58 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[22:58:23 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:58:25 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2232ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:58:36 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:58:45 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:58:45 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:58:45 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[22:58:45 INFO]: [Chronicle] WorldEdit integration attached.
[22:58:45 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 492ms (backend=sqlite, server-id=server-1, locale=en_US)
[23:01:03 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[23:01:06 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[23:37:37 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[23:37:40 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[23:37:42 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[23:37:45 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[23:37:49 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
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
[23:36:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:36:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:36:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:36:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:36:48] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:06] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:17] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:17] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:24] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:37] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:40] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:42] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:45] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[23:37:49] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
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
[bot] spawned at (-2.0209081092086203, -59.80871966603674, 2.131647905557952)
[bot] CHAT TestBotB left the game
[bot] CHAT TestBotB joined the game
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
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
[bot] spawned at (-1.928652025226048, -59.80871966603674, 1.9160078175656263)
[bot] CHAT TestBotB left the game
@@{"id":144,"ok":true,"messages":["TestBot joined the game","TestBotB left the game","TestBotB joined the game","TestBot joined the game","TestBotB left the game","TestBotB joined the game","TestBot joined the game","TestBotB left the game","TestBotB joined the game","TestBot joined the game","TestBotB left the game"]}
@@{"id":145,"ok":true,"ready":true,"pos":{"x":-1.9286520252260477,"y":-60,"z":1.9160078175656263}}
[bot] CHAT Teleported TestBot to 66000.500000, -59.000000, 66026.500000
[bot] CHAT TestBotB joined the game
@@{"id":146,"ok":true,"pos":{"x":66000.5,"y":-60,"z":66026.5}}
--- .testbot/bot-25581.out ---
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (-0.18657902922582148, -59.80871966603674, 11.185628410124124)
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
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
[bot] spawned at (-0.07919261480477705, -59.80871966603674, 11.308737242576553)
```

## Player connections (server view)

```
[23:39:27] [Server thread/INFO]: TestBot joined the game
[23:39:27] [Server thread/INFO]: TestBot[/127.0.0.1:49782] logged in with entity id 4217 at ([world]-1.8314816551133641, -59.80871966603674, 2.3295011581737426)
[23:39:28] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[23:39:28] [Server thread/INFO]: TestBotB left the game
[23:39:30] [Server thread/INFO]: TestBotB joined the game
[23:39:30] [Server thread/INFO]: TestBotB[/127.0.0.1:49788] logged in with entity id 4219 at ([world]-0.39306720523226807, -59.80871966603674, 11.070162907909816)
[23:39:30] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[23:39:30] [Server thread/INFO]: TestBot left the game
[23:39:32] [Server thread/INFO]: TestBot joined the game
[23:39:32] [Server thread/INFO]: TestBot[/127.0.0.1:49804] logged in with entity id 4221 at ([world]-2.0397038692386738, -59.80871966603674, 2.3295011581737426)
[23:39:33] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[23:39:33] [Server thread/INFO]: TestBotB left the game
[23:39:35] [Server thread/INFO]: TestBotB joined the game
[23:39:35] [Server thread/INFO]: TestBotB[/127.0.0.1:49810] logged in with entity id 4222 at ([world]-0.2600009385681623, -59.80871966603674, 10.94864320110971)
[23:39:36] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[23:39:36] [Server thread/INFO]: TestBot left the game
[23:39:38] [Server thread/INFO]: TestBot joined the game
[23:39:38] [Server thread/INFO]: TestBot[/127.0.0.1:56458] logged in with entity id 4224 at ([world]-2.0209081092086203, -59.80871966603674, 2.131647905557952)
[23:39:39] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[23:39:39] [Server thread/INFO]: TestBotB left the game
[23:39:41] [Server thread/INFO]: TestBotB joined the game
[23:39:41] [Server thread/INFO]: TestBotB[/127.0.0.1:56468] logged in with entity id 4227 at ([world]-0.18657902922582148, -59.80871966603674, 11.185628410124124)
[23:39:42] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[23:39:42] [Server thread/INFO]: TestBot left the game
[23:39:44] [Server thread/INFO]: TestBot joined the game
[23:39:44] [Server thread/INFO]: TestBot[/127.0.0.1:56478] logged in with entity id 4234 at ([world]-1.928652025226048, -59.80871966603674, 1.9160078175656263)
[23:39:44] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[23:39:44] [Server thread/INFO]: TestBotB left the game
[23:39:46] [Server thread/INFO]: TestBotB joined the game
[23:39:46] [Server thread/INFO]: TestBotB[/127.0.0.1:56488] logged in with entity id 4310 at ([world]-0.07919261480477705, -59.80871966603674, 11.308737242576553)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (7374ms)
[PASS] T02-block-break-capture (2755ms)
[PASS] T03-blockstate-fidelity (4518ms)
[PASS] T04-rollback-basic (10579ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11558ms)
[PASS] T52-conflict-skip-is-reported (19301ms)
[PASS] T08-container-transactions (5941ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (17099ms)
[PASS] T11-sign-text (4595ms)
[PASS] T12-multiblock-door (3622ms)
[PASS] T13-integrity-verify (3059ms)
[PASS] T14-checkpoint-roundtrip (15939ms)
[PASS] T15-permission-separation (3286ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3613ms)
[PASS] T19-inventory-restore (2161ms)
[PASS] T21-multi-click-no-double-count (5155ms)
[PASS] T22-worldedit-integration (16197ms)
[PASS] T24-hash-chain-tamper-detection (9638ms)
[PASS] T25-overwrite-permission-gate (3788ms)
[PASS] T26-purge-safety (6073ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (61546ms)
[PASS] T29-recovery-after-crash (17205ms)
[PASS] T32-undo-inventory-owner-not-requester (21412ms)
[PASS] T31-version-subcommand (85ms)
[PASS] T30-multiblock-partner-capture (14783ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (147699ms)
[PASS] T34-payload-format-coexistence (36ms)
[PASS] T35-burst-no-loss-and-ordering (35644ms)
[PASS] T36-concurrent-actors-attribution (32416ms)
[PASS] T37-perf-counters-reconcile (532ms)
[PASS] T38-shutdown-under-load-durability (62290ms)
[FAIL] T39-db-unavailable-spill-and-replay (134526ms)
[FAIL] T40-worker-exception-spill-and-replay (134701ms)
[FAIL] T41-disk-full-fails-visibly (134129ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (134113ms)
[PASS] T49-resume-after-crash (142160ms)
[PASS] T50-resume-idempotent (18101ms)
[PASS] T51-resume-refuses-conflict (182749ms)
[PASS] T53-unloaded-chunks-during-operation (81233ms)
[PASS] T54-concurrent-rollback-requests (55919ms)
[FAIL] T55-api-flood-backpressure (134265ms)
[PASS] T56-unsupported-recovery-is-refused (95796ms)
retrying failed tests: T39 T40 T41 T42 T55
[FAIL] T39-db-unavailable-spill-and-replay (134065ms)
[FAIL] T40-worker-exception-spill-and-replay (134017ms)
[FAIL] T41-disk-full-fails-visibly (134032ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (115690ms)
[FAIL] T55-api-flood-backpressure (115702ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 42,
  "failed": [
    "T39-db-unavailable-spill-and-replay",
    "T40-worker-exception-spill-and-replay",
    "T41-disk-full-fails-visibly",
    "T42-sequence-monotonic-across-spill-replay",
    "T55-api-flood-backpressure"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
