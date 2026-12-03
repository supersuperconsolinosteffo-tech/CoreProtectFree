# Real-server integration evidence

Run: 47066273712  Commit: acfe28cb96f3d25a2f803f232b8fff257a322609
Paper: 1.21 build 130

```
Chronicle real-server suite: 48 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6382ms)
[PASS] T02-block-break-capture (2531ms)
[PASS] T03-blockstate-fidelity (4295ms)
[PASS] T04-rollback-basic (10389ms)
[PASS] T05-restore-basic (6524ms)
[PASS] T07-conflict-skip-policy (11067ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18394ms)
[PASS] T08-container-transactions (5902ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (16915ms)
[PASS] T11-sign-text (4400ms)
[PASS] T12-multiblock-door (3332ms)
[PASS] T13-integrity-verify (3049ms)
[PASS] T14-checkpoint-roundtrip (15920ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3585ms)
[PASS] T19-inventory-restore (2150ms)
[PASS] T21-multi-click-no-double-count (5138ms)
[PASS] T22-worldedit-integration (18908ms)
[PASS] T24-hash-chain-tamper-detection (9417ms)
[PASS] T25-overwrite-permission-gate (3774ms)
[PASS] T26-purge-safety (6051ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (54224ms)
[PASS] T29-recovery-after-crash (10653ms)
[PASS] T32-undo-inventory-owner-not-requester (22121ms)
[PASS] T31-version-subcommand (69ms)
       [interaction] T30 door: 1 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_door observed=oak_door server_removed=False err=no server block_change packet
[FAIL] T30-multiblock-partner-capture (23705ms)
       door dig failed: {'id': 31, 'ok': False, 'ack': False, 'before': 'oak_door', 'observed': 'oak_door', 'signal': 'no server block_change packet', 'digError': None, 'error': 'no server block_change packet', 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'oak_door', 'client_observed': 'oak_door', 'client_error': 'no server block_change packet', 'server_removed': False}], 'first_attempt': False}
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (56956ms)
       [interaction] T33 minecraft:dispenser@348,-59,320: 1 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=dispenser observed=dispenser server_removed=False err=no server block_change packet
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (114991ms)
       dig failed at 348,-59,320: {'id': 119, 'ok': False, 'ack': False, 'before': 'dispenser', 'observed': 'dispenser', 'signal': 'no server block_change packet', 'digError': None, 'error': 'no server block_change packet', 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'dispenser', 'client_observed': 'dispenser', 'client_error': 'no server block_change packet', 'server_removed': False}], 'first_attempt': False}
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35575ms)
[PASS] T36-concurrent-actors-attribution (32308ms)
[PASS] T37-perf-counters-reconcile (502ms)
       queue depth at stop=0 peak=1585 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57536ms)
[PASS] T39-db-unavailable-spill-and-replay (155250ms)
[PASS] T40-worker-exception-spill-and-replay (79391ms)
[PASS] T41-disk-full-fails-visibly (83742ms)
[PASS] T42-sequence-monotonic-across-spill-replay (85957ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=12 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32506, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 14592/27648 processed, 14592 applied, 0 skipped.', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (151508ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.', 'TestBot joined the game']
[PASS] T50-resume-idempotent (17079ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87802 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (157034ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75424ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 17 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 18 started (4608 changes queued).', '[Chronicle] Operation 18 finished: aborted. 0 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 18', '[Chronicle] 4608 record(s) were not applied: they are owned by operation 17, which is applying them now. Nothing was overwritten.']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (54789ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3463 overflow=0 in_flight=0
       [we] region holds 10752 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 10752', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4682 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4682 overflow=0 in_flight=0
       [flood] 13824 blocks in 181.8s; peak=4682 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.679 us/event over 28325 samples
[PASS] T55-api-flood-backpressure (188807ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5461 seq=5461 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=114232 seq=114232 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=13 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5461 seq=5461 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=114232 seq=114232 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5461 seq=5461 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=114232 seq=114232 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] offline op=20 state=COMPLETED applied=0 skipped=1 plan=1
       [refusal] the offline-owner refusal path was exercised
       [refusal] 7 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=21 applied=11 skipped=10 plan=21
[PASS] T56-unsupported-recovery-is-refused (106116ms)
------------------------------------------------------------------------
49/51 passed, 2 failed, 0 not run in 1727.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T30 T33
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (14659ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58453ms)
------------------------------------------------------------------------
2/2 passed, 0 failed, 0 not run in 73.1s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-03T08_30_16_267Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  3 08:30 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[08:30:30 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[08:30:32 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1836ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[08:30:39 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[08:30:46 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[08:30:46 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[08:30:46 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[08:30:46 INFO]: [Chronicle] WorldEdit integration attached.
[08:30:46 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 290ms (backend=sqlite, server-id=server-1, locale=en_US)
[08:33:01 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[08:33:03 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
[09:17:37 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[09:17:38 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[09:17:38 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 255 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[09:17:39 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[09:18:17 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[09:18:17 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:18:34 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:18:37 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:18:38 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[09:18:38 INFO]: [Chronicle] [Chronicle] replayed 258 spilled records; archive kept at overflow.spill.replayed-1796289518123
[09:18:38 INFO]: [Chronicle] Recovered 258 records from the overflow spill file.
[09:18:38 INFO]: [Chronicle] WorldEdit integration attached.
[09:18:38 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 467ms (backend=sqlite, server-id=server-1, locale=en_US)
[09:20:26 INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[09:20:26 INFO]: [Rcon: Kicked TestBotB: Chronicle refusal test: owner offline]
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[09:18:38] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 258 spilled records; archive kept at overflow.spill.replayed-1796289518123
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
[bot] spawned at (32014.28370740479, -59.72481598955059, 1002.4697330913613)
[bot] CHAT TestBotB left the game
[bot] CHAT TestBotB joined the game
[bot] CHAT [Rcon: Found 4 matching item(s) on player TestBotB]
@@{"id":19,"ok":true,"items":[{"name":"purpur_block","count":24,"slot":36}]}
[bot] CHAT [Rcon: Changed the block at 72000, -59, 72000]
[bot] CHAT [Rcon: Changed the block at 72000, -59, 72000]
[bot] CHAT [TestBotB: Teleported TestBotB to 72000.500000, -59.000000, 72002.500000]
@@{"id":20,"ok":true,"items":[{"name":"purpur_block","count":24,"slot":36}]}
[bot] CHAT TestBotB left the game
[bot] CHAT [Rcon: Kicked TestBotB: Chronicle refusal test: owner offline]
@@{"id":21,"ok":true,"items":[{"name":"purpur_block","count":24,"slot":36}]}
[bot] CHAT TestBotB joined the game
--- .testbot/bot-25581.out ---
@@{"id":26,"ok":true}
@@{"id":27,"ok":true,"items":[]}
[bot] KICKED {"type":"string","value":"Chronicle refusal test: owner offline"}
[bot] END socketClosed
@@{"id":28,"ok":true,"ready":false,"pos":{"x":72000.5,"y":-60,"z":72002.5}}
@@{"id":29,"ok":true,"ready":false,"pos":{"x":72000.5,"y":-60,"z":72002.5}}
@@{"id":30,"ok":true,"ready":false,"pos":{"x":72000.5,"y":-60,"z":72002.5}}
@@{"id":31,"ok":true,"ready":false,"pos":{"x":72000.5,"y":-60,"z":72002.5}}
[bot] login as TestBotB
@@{"id":32,"ok":true,"ready":false,"pos":{"x":0,"y":0,"z":0}}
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
[bot] spawned at (72000.5, -60, 72002.5)
@@{"id":33,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-60,"z":72002.5}}
@@{"id":34,"ok":true,"items":[]}
```

## Player connections (server view)

```
[09:18:40] [Server thread/INFO]: TestBot joined the game
[09:18:40] [Server thread/INFO]: TestBot[/127.0.0.1:48704] logged in with entity id 226 at ([world]32000.5, -60.0, 1010.5)
[09:18:45] [Server thread/INFO]: TestBotB joined the game
[09:18:45] [Server thread/INFO]: TestBotB[/127.0.0.1:48710] logged in with entity id 231 at ([world]72000.69261266298, -60.0, 72002.39704887295)
[09:19:21] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[09:19:21] [Server thread/INFO]: TestBot left the game
[09:19:23] [Server thread/INFO]: TestBot joined the game
[09:19:23] [Server thread/INFO]: TestBot[/127.0.0.1:49560] logged in with entity id 357 at ([world]32014.28370740479, -59.72481598955059, 1002.4697330913613)
[09:19:39] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[09:19:39] [Server thread/INFO]: TestBotB left the game
[09:19:42] [Server thread/INFO]: TestBotB joined the game
[09:19:42] [Server thread/INFO]: TestBotB[/127.0.0.1:36362] logged in with entity id 435 at ([world]72000.30827296236, -59.72481598955059, 72002.60459118288)
[09:20:26] [Server thread/INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[09:20:26] [Server thread/INFO]: TestBotB left the game
[09:20:28] [Server thread/INFO]: TestBotB joined the game
[09:20:28] [Server thread/INFO]: TestBotB[/127.0.0.1:38970] logged in with entity id 568 at ([world]72000.5, -60.0, 72002.5)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
       [interaction] T30 door: 1 attempt(s)
[FAIL] T30-multiblock-partner-capture#run1 (23707ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=stone
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (24860ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (128447ms)
[PASS] T41-disk-full-fails-visibly#run1 (83283ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (86305ms)
[PASS] T56-unsupported-recovery-is-refused#run1 (95070ms)
[PASS] T30-multiblock-partner-capture#run2 (14622ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (24886ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (70271ms)
[PASS] T41-disk-full-fails-visibly#run2 (83430ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (86290ms)
[PASS] T56-unsupported-recovery-is-refused#run2 (95186ms)
[PASS] T30-multiblock-partner-capture#run3 (14652ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run3 (24881ms)
       [interaction] T33 minecraft:oak_log@346,-59,320: 1 attempt(s)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback#run3 (43958ms)
[PASS] T41-disk-full-fails-visibly#run3 (82506ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (86264ms)
[PASS] T56-unsupported-recovery-is-refused#run3 (95274ms)
19/21 passed, 2 failed, 0 not run in 1163.9s (engine=sqlite)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6382ms)
[PASS] T02-block-break-capture (2531ms)
[PASS] T03-blockstate-fidelity (4295ms)
[PASS] T04-rollback-basic (10389ms)
[PASS] T05-restore-basic (6524ms)
[PASS] T07-conflict-skip-policy (11067ms)
[PASS] T52-conflict-skip-is-reported (18394ms)
[PASS] T08-container-transactions (5902ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (16915ms)
[PASS] T11-sign-text (4400ms)
[PASS] T12-multiblock-door (3332ms)
[PASS] T13-integrity-verify (3049ms)
[PASS] T14-checkpoint-roundtrip (15920ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3585ms)
[PASS] T19-inventory-restore (2150ms)
[PASS] T21-multi-click-no-double-count (5138ms)
[PASS] T22-worldedit-integration (18908ms)
[PASS] T24-hash-chain-tamper-detection (9417ms)
[PASS] T25-overwrite-permission-gate (3774ms)
[PASS] T26-purge-safety (6051ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (54224ms)
[PASS] T29-recovery-after-crash (10653ms)
[PASS] T32-undo-inventory-owner-not-requester (22121ms)
[PASS] T31-version-subcommand (69ms)
[FAIL] T30-multiblock-partner-capture (23705ms)
[PASS] T57-interaction-ack-is-authoritative (56956ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (114991ms)
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35575ms)
[PASS] T36-concurrent-actors-attribution (32308ms)
[PASS] T37-perf-counters-reconcile (502ms)
[PASS] T38-shutdown-under-load-durability (57536ms)
[PASS] T39-db-unavailable-spill-and-replay (155250ms)
[PASS] T40-worker-exception-spill-and-replay (79391ms)
[PASS] T41-disk-full-fails-visibly (83742ms)
[PASS] T42-sequence-monotonic-across-spill-replay (85957ms)
[PASS] T49-resume-after-crash (151508ms)
[PASS] T50-resume-idempotent (17079ms)
[PASS] T51-resume-refuses-conflict (157034ms)
[PASS] T53-unloaded-chunks-during-operation (75424ms)
[PASS] T54-concurrent-rollback-requests (54789ms)
[PASS] T55-api-flood-backpressure (188807ms)
[PASS] T56-unsupported-recovery-is-refused (106116ms)
retrying failed tests: T30 T33
[PASS] T30-multiblock-partner-capture (14659ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58453ms)
```

## Machine-readable results

```json
{
  "total": 66,
  "passed": 64,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T33-nondefault-blockstate-fidelity-and-rollback#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
