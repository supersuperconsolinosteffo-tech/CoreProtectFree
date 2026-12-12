## Provenance

```
commit=e9356faf758d3ded69d219c2bd75753f9c89200d
run_id=48986621543
workflow=Integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T15:28:17Z
```
# Real-server integration evidence

Run: 48986621543  Commit: e9356faf758d3ded69d219c2bd75753f9c89200d
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5444ms)
[PASS] T02-block-break-capture (2610ms)
[PASS] T03-blockstate-fidelity (3352ms)
[PASS] T04-rollback-basic (9449ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10186ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16875ms)
[PASS] T08-container-transactions (6261ms)
[PASS] T09-lookup-filters (22ms)
[PASS] T10-undo-journal (15927ms)
[PASS] T11-sign-text (3950ms)
[PASS] T12-multiblock-door (3436ms)
[PASS] T13-integrity-verify (3047ms)
[PASS] T14-checkpoint-roundtrip (15909ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3580ms)
[PASS] T19-inventory-restore (2148ms)
[PASS] T21-multi-click-no-double-count (4164ms)
[PASS] T22-worldedit-integration (17402ms)
[PASS] T24-hash-chain-tamper-detection (9530ms)
[PASS] T25-overwrite-permission-gate (3774ms)
[PASS] T26-purge-safety (6049ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (52124ms)
[PASS] T29-recovery-after-crash (16007ms)
[PASS] T32-undo-inventory-owner-not-requester (27689ms)
[PASS] T31-version-subcommand (63ms)
[PASS] T30-multiblock-partner-capture (14774ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24961ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47049ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57099ms)
[PASS] T34-payload-format-coexistence (24ms)
[PASS] T35-burst-no-loss-and-ordering (35535ms)
[PASS] T36-concurrent-actors-attribution (32296ms)
[PASS] T37-perf-counters-reconcile (506ms)
       queue depth at stop=0 peak=1845 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55469ms)
[PASS] T39-db-unavailable-spill-and-replay (153308ms)
[PASS] T40-worker-exception-spill-and-replay (77246ms)
[PASS] T41-disk-full-fails-visibly (80169ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82608ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14848/27648 processed, 14848 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (81729ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17078ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (77165ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (81098ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4352 to apply, 256 other skips', '[Chronicle]   block: 4608', '[Chronicle] Operation 20 started (4352 changes queued).', '[Chronicle] Operation 20 finished: aborted. 0 applied, 256 skipped, 0 conflicts. Reverse it with /chronicle undo 20', '[Chronicle] 4352 record(s) were not applied: they are owned by operation 19, which is applying them now. Nothing was overwritten.']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=256 conflicts=0
[PASS] T54-concurrent-rollback-requests (54577ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3176 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3176 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3745 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.8s; peak=3745 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.491 us/event over 26962 samples
[PASS] T55-api-flood-backpressure (145228ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(115708, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5786 seq=5786 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=115707 seq=115707 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=256 conflicts=0 unavailable=4352
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #115708 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 115708, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 115708 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0 lastDeath=None
[FAIL] T56-unsupported-recovery-is-refused (86262ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48027ms)
------------------------------------------------------------------------
52/53 passed, 1 failed, 0 not run in 1503.1s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 35/36 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 46, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(115708, 4, -4), (116090, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5786 seq=5786 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=115707 seq=115707 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=116089 seq=116089 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=256 conflicts=0 unavailable=4352
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] #116090 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] #115708 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 115708, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 116090, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 115708 (x=72000 z=72002): [{'id': 115834, 'seq': 115834, 'category': 0, 'action': 2, 'reverted': 0, 'cause': 'fade', 'actor': '#decay', 'y': -61, 'z': 72002}, {'id': 116089, 'seq': 116089, 'category': 2, 'action': 4, 'reverted': 0, 'cause': 'click:left', 'actor': 'TestBotB', 'y': -59, 'z': 72002}, {'id': 116090, 'seq': 116090, 'category': 3, 'action': 4, 'reverted': 0, 'cause': 'drop', 'actor': 'TestBotB', 'y': -58, 'z': 72002}]
       [refusal] first recovery later events at same x/z as 116090 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0 lastDeath=None
[FAIL] T56-unsupported-recovery-is-refused (73922ms)
       the first inventory recovery must create an operation; nothing was journalled
------------------------------------------------------------------------
0/1 passed, 1 failed, 0 not run in 73.9s (engine=sqlite)
  [real-client] 0/1 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-12T14_39_41_524Z-debug-0.log
npm warn EBADENGINE Unsupported engine {
npm warn EBADENGINE   package: 'mineflayer@4.39.0',
npm warn EBADENGINE   required: { node: '>=22' },
npm warn EBADENGINE   current: { node: 'v20.20.2', npm: '10.8.2' }
npm warn EBADENGINE }
npm warn EBADENGINE Unsupported engine {
npm warn EBADENGINE   package: 'minecraft-protocol@1.68.0',
npm warn EBADENGINE   required: { node: '>=22' },
npm warn EBADENGINE   current: { node: 'v20.20.2', npm: '10.8.2' }
npm warn EBADENGINE }
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 91 packages in 4s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 14:39 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[14:39:54 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[14:39:56 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1772ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:40:03 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:40:09 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:40:09 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[14:40:09 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[14:40:09 INFO]: [Chronicle] WorldEdit integration attached.
[14:40:09 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 307ms (backend=sqlite, server-id=server-1, locale=en_US)
[14:42:17 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[14:42:20 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[15:24:03 ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:348) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:340) ~[Chronicle-1.2.0.jar:?]
		at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:340) ~[Chronicle-1.2.0.jar:?]
			at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.2.0.jar:?]
[15:24:17 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[15:24:17 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:24:32 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:24:36 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:24:36 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:24:36 INFO]: [Chronicle] WorldEdit integration attached.
[15:24:36 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 326ms (backend=sqlite, server-id=server-1, locale=en_US)
[15:25:00 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[15:25:00 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 255 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[15:25:39 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[15:25:39 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:25:55 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:25:58 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:25:58 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:25:58 INFO]: [Chronicle] [Chronicle] replayed 256 spilled records; archive kept at overflow.spill.replayed-1797089158627
[15:25:58 INFO]: [Chronicle] Recovered 256 records from the overflow spill file.
[15:25:58 INFO]: [Chronicle] WorldEdit integration attached.
[15:25:58 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 463ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[15:25:58] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 256 spilled records; archive kept at overflow.spill.replayed-1797089158627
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
@@{"id":76,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":77,"ok":true,"name":"stone"}
@@{"id":78,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 405.500000, -59.000000, 406.500000
@@{"id":79,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
@@{"id":80,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5},"health":20,"food":20}
@@{"id":81,"ok":true,"name":"stone"}
@@{"id":82,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":"purpur_block","eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7506,"serverAck":true,"serverObserved":"air"}}
@@{"id":83,"ok":true,"count":0,"moves":[],"now":{"x":405.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797089280446,"dir":"out","confirmId":33}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":84,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":85,"ok":true,"ready":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":86,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":87,"ok":true,"name":"stone"}
@@{"id":88,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":89,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":90,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":20,"food":20}
@@{"id":91,"ok":true,"name":"stone"}
@@{"id":92,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":"purpur_block","eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7550,"serverAck":true,"serverObserved":"air"}}
@@{"id":93,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797089289201,"dir":"out","confirmId":34}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":94,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":95,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":96,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797089289201,"dir":"out","confirmId":34}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":97,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
--- .testbot/bot-25581.out ---
@@{"id":9,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":0,"pitch":-0.5105088062083416,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":10,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":11,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":12,"ok":true,"ms":302}
@@{"id":13,"ok":true,"items":[]}
@@{"id":14,"ok":true,"items":[]}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 0 to apply, 1 other skips
[bot] CHAT [Chronicle]   item: 1
[bot] CHAT [Chronicle] #117011 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible
[bot] CHAT [Chronicle] Records matched but none can be applied. Use #verbose to see why.
@@{"id":15,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 0 to apply, 1 other skips","[Chronicle]   item: 1","[Chronicle] #117011 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible","[Chronicle] Records matched but none can be applied. Use #verbose to see why."]}
@@{"id":16,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":0,"pitch":-0.5105088062083416,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":17,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":0,"pitch":-0.5105088062083416,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":18,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":0,"pitch":-0.5105088062083416,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":19,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
```

## Player connections (server view)

```
[15:25:59] [Server thread/INFO]: TestBot joined the game
[15:26:00] [Server thread/INFO]: TestBot[/127.0.0.1:48350] logged in with entity id 156 at ([world]32000.5, -60.0, 1010.5)
[15:26:04] [Server thread/INFO]: TestBotB joined the game
[15:26:04] [Server thread/INFO]: TestBotB[/127.0.0.1:48362] logged in with entity id 158 at ([world]72000.5, -59.0, 72002.5)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (14981ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (24911ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run1 (47045ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (57036ms)
[PASS] T41-disk-full-fails-visibly#run1 (80097ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (84200ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (73943ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (47969ms)
[PASS] T30-multiblock-partner-capture#run2 (14738ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (24906ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run2 (47050ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (57158ms)
[PASS] T41-disk-full-fails-visibly#run2 (80318ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (82158ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (73959ms)
[PASS] T59-nonfinite-movement-never-teleported#run2 (47972ms)
[PASS] T30-multiblock-partner-capture#run3 (14999ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run3 (24898ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run3 (47051ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run3 (57231ms)
[PASS] T41-disk-full-fails-visibly#run3 (82559ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (82176ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (73976ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48044ms)
21/24 passed, 3 failed, 0 not run in 1289.4s (engine=sqlite)
  [real-client] 21/24 passed, 3 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (5444ms)
[PASS] T02-block-break-capture (2610ms)
[PASS] T03-blockstate-fidelity (3352ms)
[PASS] T04-rollback-basic (9449ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10186ms)
[PASS] T52-conflict-skip-is-reported (16875ms)
[PASS] T08-container-transactions (6261ms)
[PASS] T09-lookup-filters (22ms)
[PASS] T10-undo-journal (15927ms)
[PASS] T11-sign-text (3950ms)
[PASS] T12-multiblock-door (3436ms)
[PASS] T13-integrity-verify (3047ms)
[PASS] T14-checkpoint-roundtrip (15909ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3580ms)
[PASS] T19-inventory-restore (2148ms)
[PASS] T21-multi-click-no-double-count (4164ms)
[PASS] T22-worldedit-integration (17402ms)
[PASS] T24-hash-chain-tamper-detection (9530ms)
[PASS] T25-overwrite-permission-gate (3774ms)
[PASS] T26-purge-safety (6049ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (52124ms)
[PASS] T29-recovery-after-crash (16007ms)
[PASS] T32-undo-inventory-owner-not-requester (27689ms)
[PASS] T31-version-subcommand (63ms)
[PASS] T30-multiblock-partner-capture (14774ms)
[PASS] T57-interaction-ack-is-authoritative (24961ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47049ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57099ms)
[PASS] T34-payload-format-coexistence (24ms)
[PASS] T35-burst-no-loss-and-ordering (35535ms)
[PASS] T36-concurrent-actors-attribution (32296ms)
[PASS] T37-perf-counters-reconcile (506ms)
[PASS] T38-shutdown-under-load-durability (55469ms)
[PASS] T39-db-unavailable-spill-and-replay (153308ms)
[PASS] T40-worker-exception-spill-and-replay (77246ms)
[PASS] T41-disk-full-fails-visibly (80169ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82608ms)
[PASS] T49-resume-after-crash (81729ms)
[PASS] T50-resume-idempotent (17078ms)
[PASS] T51-resume-refuses-conflict (77165ms)
[PASS] T53-unloaded-chunks-during-operation (81098ms)
[PASS] T54-concurrent-rollback-requests (54577ms)
[PASS] T55-api-flood-backpressure (145228ms)
[FAIL] T56-unsupported-recovery-is-refused (86262ms)
[PASS] T59-nonfinite-movement-never-teleported (48027ms)
retrying failed tests: T56
[FAIL] T56-unsupported-recovery-is-refused (73922ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 70,
  "failed": [
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
