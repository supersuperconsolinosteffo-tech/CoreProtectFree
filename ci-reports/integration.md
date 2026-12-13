## Provenance

```
commit=c030e18ce3cde75c948ace80557412cf947c9400
run_id=49098194624
workflow=Integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-13T11:15:42Z
```
# Real-server integration evidence

Run: 49098194624  Commit: c030e18ce3cde75c948ace80557412cf947c9400
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5366ms)
[PASS] T02-block-break-capture (2592ms)
[PASS] T03-blockstate-fidelity (3327ms)
[PASS] T04-rollback-basic (9441ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10190ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17176ms)
[PASS] T08-container-transactions (6251ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (15921ms)
[PASS] T11-sign-text (3504ms)
[PASS] T12-multiblock-door (4227ms)
[PASS] T13-integrity-verify (3047ms)
[PASS] T14-checkpoint-roundtrip (15930ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3594ms)
[PASS] T19-inventory-restore (2151ms)
[PASS] T21-multi-click-no-double-count (4164ms)
[PASS] T22-worldedit-integration (16898ms)
[PASS] T24-hash-chain-tamper-detection (9520ms)
[PASS] T25-overwrite-permission-gate (3772ms)
[PASS] T26-purge-safety (6046ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (51977ms)
[PASS] T29-recovery-after-crash (9737ms)
[PASS] T32-undo-inventory-owner-not-requester (21478ms)
[PASS] T31-version-subcommand (62ms)
[PASS] T30-multiblock-partner-capture (14735ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24906ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47051ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57380ms)
[PASS] T34-payload-format-coexistence (23ms)
[PASS] T35-burst-no-loss-and-ordering (35522ms)
[PASS] T36-concurrent-actors-attribution (32259ms)
[PASS] T37-perf-counters-reconcile (504ms)
       queue depth at stop=0 peak=2341 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55374ms)
[PASS] T39-db-unavailable-spill-and-replay (153238ms)
[PASS] T40-worker-exception-spill-and-replay (79442ms)
[PASS] T41-disk-full-fails-visibly (80079ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82294ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14848/27648 processed, 14848 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (83742ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17069ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (79253ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (80963ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 20 started (4608 changes queued).', '[Chronicle] Operation 20 finished: aborted. 0 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 20', '[Chronicle] 4608 record(s) were not applied: they are owned by operation 19, which is applying them now. Nothing was overwritten.']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51530ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3947 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3947 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3947 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.7s; peak=3947 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.464 us/event over 26958 samples
[PASS] T55-api-flood-backpressure (145204ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(114827, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5308 seq=5308 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=114826 seq=114826 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #114827 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 114827, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #114827 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 114827, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
[PASS] T56-unsupported-recovery-is-refused (92998ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48107ms)
------------------------------------------------------------------------
55/55 passed, 0 failed, 0 not run in 1500.0s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 36/36 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (55 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-13T10_28_21_145Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec 13 10:28 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[10:28:36 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[10:28:38 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1666ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[10:28:46 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:28:51 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:28:52 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[10:28:52 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[10:28:52 INFO]: [Chronicle] WorldEdit integration attached.
[10:28:52 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 349ms (backend=sqlite, server-id=server-1, locale=en_US)
[10:31:01 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[10:31:03 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
[11:11:42 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[11:11:58 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[11:12:01 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[11:12:01 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[11:12:02 INFO]: [Chronicle] WorldEdit integration attached.
[11:12:02 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 389ms (backend=sqlite, server-id=server-1, locale=en_US)
[11:12:25 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:12:25 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 255 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:12:38 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:13:04 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[11:13:04 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[11:13:21 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[11:13:24 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[11:13:24 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[11:13:24 INFO]: [Chronicle] [Chronicle] replayed 257 spilled records; archive kept at overflow.spill.replayed-1797160404974
[11:13:24 INFO]: [Chronicle] Recovered 257 records from the overflow spill file.
[11:13:25 INFO]: [Chronicle] WorldEdit integration attached.
[11:13:25 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 390ms (backend=sqlite, server-id=server-1, locale=en_US)
[11:14:51 INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[11:14:51 INFO]: [Rcon: Kicked TestBotB: Chronicle refusal test: owner offline]
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[11:13:24] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 257 spilled records; archive kept at overflow.spill.replayed-1797160404974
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
@@{"id":86,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":"purpur_block","eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7553,"serverAck":true,"serverObserved":"air"}}
@@{"id":87,"ok":true,"count":0,"moves":[],"now":{"x":405.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797160525411,"dir":"out","confirmId":110}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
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
@@{"id":96,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":"purpur_block","eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":1},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7530,"serverAck":true,"serverObserved":"air"}}
@@{"id":97,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797160534234,"dir":"out","confirmId":111}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":98,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"deaths":0,"lastDeath":null,"lastDisconnect":null}
@@{"id":99,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":100,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797160534234,"dir":"out","confirmId":111}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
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
@@{"id":34,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
@@{"id":35,"ok":true,"items":[]}
@@{"id":36,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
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
[11:13:27] [Server thread/INFO]: TestBot joined the game
[11:13:27] [Server thread/INFO]: TestBot[/127.0.0.1:51316] logged in with entity id 160 at ([world]32000.5, -60.0, 1010.5)
[11:13:32] [Server thread/INFO]: TestBotB joined the game
[11:13:32] [Server thread/INFO]: TestBotB[/127.0.0.1:43388] logged in with entity id 162 at ([world]72000.5, -59.0, 72002.5)
[11:14:51] [Server thread/INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[11:14:51] [Server thread/INFO]: TestBotB left the game
[11:14:53] [Server thread/INFO]: TestBotB joined the game
[11:14:53] [Server thread/INFO]: TestBotB[/127.0.0.1:39150] logged in with entity id 180 at ([world]72000.5, -59.0, 72002.5)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (14780ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (24947ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run1 (47152ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (57151ms)
[PASS] T41-disk-full-fails-visibly#run1 (80130ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (84156ms)
[PASS] T56-unsupported-recovery-is-refused#run1 (71652ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (48068ms)
[PASS] T30-multiblock-partner-capture#run2 (15002ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (24943ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run2 (47103ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (57237ms)
[PASS] T41-disk-full-fails-visibly#run2 (82278ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (84167ms)
[PASS] T56-unsupported-recovery-is-refused#run2 (71219ms)
[PASS] T59-nonfinite-movement-never-teleported#run2 (48004ms)
[PASS] T30-multiblock-partner-capture#run3 (14743ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run3 (24904ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run3 (47102ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run3 (57426ms)
[PASS] T41-disk-full-fails-visibly#run3 (82316ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (84515ms)
[PASS] T56-unsupported-recovery-is-refused#run3 (71226ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48115ms)
30/30 passed, 0 failed, 0 not run in 1288.4s (engine=sqlite)
  [real-client] 24/24 passed, 0 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (5366ms)
[PASS] T02-block-break-capture (2592ms)
[PASS] T03-blockstate-fidelity (3327ms)
[PASS] T04-rollback-basic (9441ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10190ms)
[PASS] T52-conflict-skip-is-reported (17176ms)
[PASS] T08-container-transactions (6251ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (15921ms)
[PASS] T11-sign-text (3504ms)
[PASS] T12-multiblock-door (4227ms)
[PASS] T13-integrity-verify (3047ms)
[PASS] T14-checkpoint-roundtrip (15930ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3594ms)
[PASS] T19-inventory-restore (2151ms)
[PASS] T21-multi-click-no-double-count (4164ms)
[PASS] T22-worldedit-integration (16898ms)
[PASS] T24-hash-chain-tamper-detection (9520ms)
[PASS] T25-overwrite-permission-gate (3772ms)
[PASS] T26-purge-safety (6046ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (51977ms)
[PASS] T29-recovery-after-crash (9737ms)
[PASS] T32-undo-inventory-owner-not-requester (21478ms)
[PASS] T31-version-subcommand (62ms)
[PASS] T30-multiblock-partner-capture (14735ms)
[PASS] T57-interaction-ack-is-authoritative (24906ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47051ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57380ms)
[PASS] T34-payload-format-coexistence (23ms)
[PASS] T35-burst-no-loss-and-ordering (35522ms)
[PASS] T36-concurrent-actors-attribution (32259ms)
[PASS] T37-perf-counters-reconcile (504ms)
[PASS] T38-shutdown-under-load-durability (55374ms)
[PASS] T39-db-unavailable-spill-and-replay (153238ms)
[PASS] T40-worker-exception-spill-and-replay (79442ms)
[PASS] T41-disk-full-fails-visibly (80079ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82294ms)
[PASS] T49-resume-after-crash (83742ms)
[PASS] T50-resume-idempotent (17069ms)
[PASS] T51-resume-refuses-conflict (79253ms)
[PASS] T53-unloaded-chunks-during-operation (80963ms)
[PASS] T54-concurrent-rollback-requests (51530ms)
[PASS] T55-api-flood-backpressure (145204ms)
[PASS] T56-unsupported-recovery-is-refused (92998ms)
[PASS] T59-nonfinite-movement-never-teleported (48107ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 74,
  "failed": [],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
