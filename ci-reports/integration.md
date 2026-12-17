## Provenance

```
commit=c4bf37a6dcc8223e0f70a5304dfc920aefa91473
run_id=50177889507
workflow=Integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-17T23:46:01Z
```
# Real-server integration evidence

Run: 50177889507  Commit: c4bf37a6dcc8223e0f70a5304dfc920aefa91473
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11972ms)
[PASS] T02-block-break-capture (2704ms)
[PASS] T03-blockstate-fidelity (3407ms)
[PASS] T04-rollback-basic (9521ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (10259ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17000ms)
[PASS] T08-container-transactions (6357ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (15977ms)
[PASS] T11-sign-text (3538ms)
[PASS] T12-multiblock-door (3565ms)
[PASS] T13-integrity-verify (3060ms)
[PASS] T14-checkpoint-roundtrip (15941ms)
[PASS] T15-permission-separation (3284ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (33ms)
[PASS] T18-italian-locale-live (3611ms)
[PASS] T19-inventory-restore (2161ms)
[PASS] T21-multi-click-no-double-count (4199ms)
[PASS] T22-worldedit-integration (16991ms)
[PASS] T24-hash-chain-tamper-detection (9601ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6063ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (61397ms)
[PASS] T29-recovery-after-crash (16263ms)
[PASS] T32-undo-inventory-owner-not-requester (22321ms)
[FAIL] T31-version-subcommand (57ms)
       version must report the plugin version
[PASS] T30-multiblock-partner-capture (15226ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25077ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47602ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57917ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35684ms)
[PASS] T36-concurrent-actors-attribution (32422ms)
[PASS] T37-perf-counters-reconcile (530ms)
       queue depth at stop=0 peak=2082 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62329ms)
[PASS] T39-db-unavailable-spill-and-replay (159555ms)
[PASS] T40-worker-exception-spill-and-replay (84473ms)
[PASS] T41-disk-full-fails-visibly (90995ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89092ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14592/27648 processed, 14592 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (90958ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17094ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (85599ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (81267ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (55935ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3891 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3932 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3932 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.3s; peak=3932 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.178 us/event over 26941 samples
[PASS] T55-api-flood-backpressure (145781ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(115793, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5754 seq=5754 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=115792 seq=116114 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #115793 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 115793, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #115793 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 115793, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 300}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
[PASS] T56-unsupported-recovery-is-refused (83958ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48281ms)
------------------------------------------------------------------------
54/55 passed, 1 failed, 0 not run in 1571.5s (engine=sqlite)
  [deterministic] 13/14 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
  [real-client] 36/36 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (55 total recorded)
retrying failed tests: T31
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[FAIL] T31-version-subcommand (61ms)
       version must report the plugin version
------------------------------------------------------------------------
0/1 passed, 1 failed, 0 not run in 0.1s (engine=sqlite)
  [deterministic] 0/1 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (55 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-17T22_56_31_569Z-debug-0.log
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

added 91 packages in 7s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 17 22:56 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[22:56:53 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.3.0.jar'...
[22:56:55 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.3.0.jar' in 2217ms.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[22:57:06 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[22:57:14 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[22:57:15 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:57:15 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[22:57:15 INFO]: [Chronicle] WorldEdit integration attached.
[22:57:15 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 490ms (backend=sqlite, server-id=server-1, locale=en_US)
[22:59:30 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:59:33 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.3.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:348) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.3.0.jar:?]
		at Chronicle-1.3.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:340) ~[Chronicle-1.3.0.jar:?]
		at Chronicle-1.3.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.3.0.jar:?]
			at Chronicle-1.3.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:340) ~[Chronicle-1.3.0.jar:?]
			at Chronicle-1.3.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:312) ~[Chronicle-1.3.0.jar:?]
[23:41:48 INFO]: [Chronicle] Disabling Chronicle v1.3.0
[23:41:48 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[23:42:08 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[23:42:14 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[23:42:14 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[23:42:14 INFO]: [Chronicle] WorldEdit integration attached.
[23:42:14 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 696ms (backend=sqlite, server-id=server-1, locale=en_US)
[23:42:38 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.3.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.3.0.jar:?]
[23:42:39 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 255 records to disk
	at Chronicle-1.3.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.3.0.jar:?]
	at Chronicle-1.3.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.3.0.jar:?]
[23:43:18 INFO]: [Chronicle] Disabling Chronicle v1.3.0
[23:43:18 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[23:43:38 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[23:43:43 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[23:43:44 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[23:43:44 INFO]: [Chronicle] [Chronicle] replayed 256 spilled records; archive kept at overflow.spill.replayed-1797551024170
[23:43:44 INFO]: [Chronicle] Recovered 256 records from the overflow spill file.
[23:43:44 INFO]: [Chronicle] WorldEdit integration attached.
[23:43:44 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 666ms (backend=sqlite, server-id=server-1, locale=en_US)
[23:45:09 INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[23:45:09 INFO]: [Rcon: Kicked TestBotB: Chronicle refusal test: owner offline]
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[23:43:44] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 256 spilled records; archive kept at overflow.spill.replayed-1797551024170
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
@@{"id":80,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":81,"ok":true,"name":"stone"}
@@{"id":82,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 405.500000, -59.000000, 406.500000
@@{"id":83,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
@@{"id":84,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5},"health":20,"food":20}
@@{"id":85,"ok":true,"name":"stone"}
@@{"id":86,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":1,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":"purpur_block","eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7524,"serverAck":true,"serverObserved":"air"}}
@@{"id":87,"ok":true,"count":0,"moves":[],"now":{"x":405.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797551144308,"dir":"out","confirmId":105}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":88,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":89,"ok":true,"ready":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":90,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":91,"ok":true,"name":"stone"}
@@{"id":92,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":93,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":94,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":20,"food":20}
@@{"id":95,"ok":true,"name":"stone"}
@@{"id":96,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":"purpur_block","eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7526,"serverAck":true,"serverObserved":"air"}}
@@{"id":97,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797551153157,"dir":"out","confirmId":106}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":98,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":99,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":100,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797551153157,"dir":"out","confirmId":106}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":101,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
--- .testbot/bot-25581.out ---
[bot] login as TestBotB
PartialReadError: Read error for undefined : Missing characters in string, found size is 108271 expected size was 114153
    at new ExtendableError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:63:13)
    at new PartialReadError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:70:5)
    at Object.string (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:107:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:891:65)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:893:11)
    at Object.ArmorTrimMaterial (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:898:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:503:55)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:506:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:518:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:720:9)
[bot] CHAT TestBotB joined the game
[bot] spawned at (72000.5, -59, 72002.5)
@@{"id":35,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
@@{"id":36,"ok":true,"items":[]}
@@{"id":37,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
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
[23:43:45] [Server thread/INFO]: TestBot joined the game
[23:43:46] [Server thread/INFO]: TestBot[/127.0.0.1:57262] logged in with entity id 153 at ([world]32000.5, -60.0, 1010.5)
[23:43:50] [Server thread/INFO]: TestBotB joined the game
[23:43:50] [Server thread/INFO]: TestBotB[/127.0.0.1:43024] logged in with entity id 157 at ([world]72000.5, -59.0, 72002.5)
[23:45:09] [Server thread/INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[23:45:09] [Server thread/INFO]: TestBotB left the game
[23:45:11] [Server thread/INFO]: TestBotB joined the game
[23:45:11] [Server thread/INFO]: TestBotB[/127.0.0.1:51884] logged in with entity id 177 at ([world]72000.5, -59.0, 72002.5)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (15204ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (25014ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run1 (47451ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (57777ms)
[PASS] T41-disk-full-fails-visibly#run1 (87443ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (89550ms)
[PASS] T56-unsupported-recovery-is-refused#run1 (71398ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (48233ms)
[PASS] T30-multiblock-partner-capture#run2 (15190ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (25009ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run2 (47549ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (57828ms)
[PASS] T41-disk-full-fails-visibly#run2 (89910ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (89715ms)
[PASS] T56-unsupported-recovery-is-refused#run2 (71705ms)
[PASS] T59-nonfinite-movement-never-teleported#run2 (48420ms)
[PASS] T30-multiblock-partner-capture#run3 (14941ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run3 (25077ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run3 (47578ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run3 (57950ms)
[PASS] T41-disk-full-fails-visibly#run3 (89836ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (89718ms)
[PASS] T56-unsupported-recovery-is-refused#run3 (71665ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48290ms)
29/29 passed, 0 failed, 0 not run in 1332.5s (engine=sqlite)
  [real-client] 24/24 passed, 0 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (11972ms)
[PASS] T02-block-break-capture (2704ms)
[PASS] T03-blockstate-fidelity (3407ms)
[PASS] T04-rollback-basic (9521ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (10259ms)
[PASS] T52-conflict-skip-is-reported (17000ms)
[PASS] T08-container-transactions (6357ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (15977ms)
[PASS] T11-sign-text (3538ms)
[PASS] T12-multiblock-door (3565ms)
[PASS] T13-integrity-verify (3060ms)
[PASS] T14-checkpoint-roundtrip (15941ms)
[PASS] T15-permission-separation (3284ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (33ms)
[PASS] T18-italian-locale-live (3611ms)
[PASS] T19-inventory-restore (2161ms)
[PASS] T21-multi-click-no-double-count (4199ms)
[PASS] T22-worldedit-integration (16991ms)
[PASS] T24-hash-chain-tamper-detection (9601ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6063ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (61397ms)
[PASS] T29-recovery-after-crash (16263ms)
[PASS] T32-undo-inventory-owner-not-requester (22321ms)
[FAIL] T31-version-subcommand (57ms)
[PASS] T30-multiblock-partner-capture (15226ms)
[PASS] T57-interaction-ack-is-authoritative (25077ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47602ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57917ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35684ms)
[PASS] T36-concurrent-actors-attribution (32422ms)
[PASS] T37-perf-counters-reconcile (530ms)
[PASS] T38-shutdown-under-load-durability (62329ms)
[PASS] T39-db-unavailable-spill-and-replay (159555ms)
[PASS] T40-worker-exception-spill-and-replay (84473ms)
[PASS] T41-disk-full-fails-visibly (90995ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89092ms)
[PASS] T49-resume-after-crash (90958ms)
[PASS] T50-resume-idempotent (17094ms)
[PASS] T51-resume-refuses-conflict (85599ms)
[PASS] T53-unloaded-chunks-during-operation (81267ms)
[PASS] T54-concurrent-rollback-requests (55935ms)
[PASS] T55-api-flood-backpressure (145781ms)
[PASS] T56-unsupported-recovery-is-refused (83958ms)
[PASS] T59-nonfinite-movement-never-teleported (48281ms)
retrying failed tests: T31
[FAIL] T31-version-subcommand (61ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 73,
  "failed": [
    "T31-version-subcommand"
  ],
  "jar_sha256": [
    "4bd932a165d7fc453fc509f57f16f26e0e46362012cdd2ef45e77fb083ecae28"
  ]
}
```
