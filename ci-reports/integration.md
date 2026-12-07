## Provenance

```
commit=845ecf3841e830a2d1e92b0cf4d419ad3668a608
run_id=47790760765
workflow=Integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-07T10:24:25Z
```
# Real-server integration evidence

Run: 47790760765  Commit: 845ecf3841e830a2d1e92b0cf4d419ad3668a608
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5778ms)
[PASS] T02-block-break-capture (2661ms)
[PASS] T03-blockstate-fidelity (3448ms)
[PASS] T04-rollback-basic (9478ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (10267ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17012ms)
[PASS] T08-container-transactions (6311ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15984ms)
[PASS] T11-sign-text (3554ms)
[PASS] T12-multiblock-door (3576ms)
[PASS] T13-integrity-verify (3061ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3292ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3615ms)
[PASS] T19-inventory-restore (2165ms)
[PASS] T21-multi-click-no-double-count (4202ms)
[PASS] T22-worldedit-integration (16214ms)
[PASS] T24-hash-chain-tamper-detection (9574ms)
[PASS] T25-overwrite-permission-gate (3792ms)
[PASS] T26-purge-safety (6563ms)
[PASS] T27-unbounded-query-refusal (2052ms)
[PASS] T28-crash-recovery (61670ms)
[PASS] T29-recovery-after-crash (9930ms)
[PASS] T32-undo-inventory-owner-not-requester (21578ms)
[PASS] T31-version-subcommand (101ms)
[PASS] T30-multiblock-partner-capture (15225ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25044ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47652ms)
       [interaction] T33 minecraft:repeater@344,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 6.5, 'y': -60, 'z': -2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1796636299118, 'dir': 'in', 'teleportId': 155, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636299118, 'dir': 'out', 'confirmId': 155}, {'atMs': 1796636303637, 'dir': 'in', 'teleportId': 156, 'x': 344.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636303637, 'dir': 'out', 'confirmId': 156}, {'atMs': 1796636310985, 'dir': 'in', 'teleportId': 157, 'x': 6.5, 'y': -60, 'z': -2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636310985, 'dir': 'out', 'confirmId': 157}]
            last moves: [{'atMs': 1796636314510, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796636315509, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1796636316510, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796636317510, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796636318511, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}]
         #2 client_ok=True server_ack=True signal=server block_change before=repeater observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=0 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 1}]
            clientPos={'x': 344.5, 'y': -59, 'z': 322.5} now={'x': 344.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=1 ms yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1796636336575, 'dir': 'out', 'confirmId': 324}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (90932ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35717ms)
[PASS] T36-concurrent-actors-attribution (32378ms)
[PASS] T37-perf-counters-reconcile (534ms)
       queue depth at stop=0 peak=2633 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62524ms)
[PASS] T39-db-unavailable-spill-and-replay (159896ms)
[PASS] T40-worker-exception-spill-and-replay (84479ms)
[PASS] T41-disk-full-fails-visibly (90131ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89386ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14080/27648 processed, 14080 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (85678ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17106ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (84311ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75548ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50957ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3501 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3501 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3903 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.4s; peak=3903 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.701 us/event over 21829 samples
[PASS] T55-api-flood-backpressure (139632ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [fixture] give reply=['Gave 4 [Amethyst Shard] to TestBotB', 'TestBotB was slain by Zombie'] held=0
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 36, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (35410ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (186649ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1657.7s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 34/36 passed, 2 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T59
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 47, 'ok': True, 'ms': 302}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 51, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 55, 'ok': True, 'ms': 300}
[FAIL] T56-unsupported-recovery-is-refused (50871ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48356ms)
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 99.2s (engine=sqlite)
  [real-client] 1/2 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-07T09_31_32_651Z-debug-0.log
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

added 91 packages in 6s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  7 09:31 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[09:31:50 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[09:31:53 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2278ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:32:03 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:32:12 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:32:12 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[09:32:12 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[09:32:12 INFO]: [Chronicle] WorldEdit integration attached.
[09:32:12 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 407ms (backend=sqlite, server-id=server-1, locale=en_US)
[09:34:21 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[09:34:24 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
[10:20:56 INFO]: [Chronicle] WorldEdit integration attached.
[10:20:56 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 676ms (backend=sqlite, server-id=server-1, locale=en_US)
[10:21:20 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[10:21:21 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 255 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[10:21:27 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[10:21:36 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[10:22:00 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[10:22:00 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[10:22:20 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:22:25 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:22:25 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[10:22:25 INFO]: [Chronicle] [Chronicle] replayed 258 spilled records; archive kept at overflow.spill.replayed-1796638945944
[10:22:25 INFO]: [Chronicle] Recovered 258 records from the overflow spill file.
[10:22:26 INFO]: [Chronicle] WorldEdit integration attached.
[10:22:26 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 799ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[10:22:25] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 258 spilled records; archive kept at overflow.spill.replayed-1796638945944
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
@@{"id":76,"ok":true,"name":"stone"}
@@{"id":77,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 405.500000, -59.000000, 406.500000
@@{"id":78,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
@@{"id":79,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5},"health":19.499998092651367,"food":19}
@@{"id":80,"ok":true,"name":"stone"}
@@{"id":81,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7523,"serverAck":true,"serverObserved":"air"}}
@@{"id":82,"ok":true,"count":0,"moves":[],"now":{"x":405.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796639047887,"dir":"out","confirmId":65}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":83,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":84,"ok":true,"ready":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":85,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":86,"ok":true,"name":"stone"}
@@{"id":87,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":88,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":89,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":20,"food":17}
@@{"id":90,"ok":true,"name":"stone"}
[bot] CHAT TestBotB was slain by Zombie
@@{"id":91,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":1},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7509,"serverAck":true,"serverObserved":"air"}}
@@{"id":92,"ok":true,"count":0,"moves":[],"now":{"x":408.43721568890453,"y":-60,"z":405.4728298006773,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796639056750,"dir":"out","confirmId":66}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":93,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":408.43721568890453,"y":-60,"z":405.4728298006773},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":94,"ok":true,"ready":true,"pos":{"x":408.43721568890453,"y":-60,"z":405.4728298006773}}
@@{"id":95,"ok":true,"count":0,"moves":[],"now":{"x":408.43721568890453,"y":-60,"z":405.4728298006773,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796639056750,"dir":"out","confirmId":66}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":96,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":408.43721568890453,"y":-60,"z":405.4728298006773},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
--- .testbot/bot-25581.out ---
@@{"id":16,"ok":true,"ms":300}
[bot] CHAT TestBotB was slain by Zombie
@@{"id":17,"ok":true,"username":"TestBotB","onGround":false,"pos":{"x":-7.319081846843985,"y":-59.533652496278286,"z":-9.36992567417408},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":18,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":19,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":20,"ok":true,"ms":300}
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBot was slain by Zombie
@@{"id":21,"ok":true,"ready":true,"pos":{"x":-0.5,"y":-63,"z":1.5}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT TestBotB was blown up by Creeper
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
[bot] CHAT TestBotB was slain by Zombie
```

## Player connections (server view)

```
[10:22:30] [Server thread/INFO]: TestBot joined the game
[10:22:30] [Server thread/INFO]: TestBot[/127.0.0.1:44856] logged in with entity id 275 at ([world]9.5, -62.0, 8.5)
[10:22:34] [Server thread/INFO]: TestBotB joined the game
[10:22:34] [Server thread/INFO]: TestBotB[/127.0.0.1:33918] logged in with entity id 289 at ([world]6.819093821226568, -60.0, 2.8606382477969725)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (15001ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (25086ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run1 (50449ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (58042ms)
[PASS] T41-disk-full-fails-visibly#run1 (87817ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (89936ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (50966ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (48416ms)
[FAIL] T30-multiblock-partner-capture#run2 (23046ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (25048ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run2 (47757ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (58155ms)
[PASS] T41-disk-full-fails-visibly#run2 (90262ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (91781ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (50886ms)
[FAIL] T59-nonfinite-movement-never-teleported#run2 (80871ms)
[PASS] T30-multiblock-partner-capture#run3 (14945ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run3 (25104ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run3 (80247ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run3 (58297ms)
[PASS] T41-disk-full-fails-visibly#run3 (90059ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (91926ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (51051ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48338ms)
18/24 passed, 6 failed, 0 not run in 1353.5s (engine=sqlite)
  [real-client] 18/24 passed, 6 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (5778ms)
[PASS] T02-block-break-capture (2661ms)
[PASS] T03-blockstate-fidelity (3448ms)
[PASS] T04-rollback-basic (9478ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (10267ms)
[PASS] T52-conflict-skip-is-reported (17012ms)
[PASS] T08-container-transactions (6311ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15984ms)
[PASS] T11-sign-text (3554ms)
[PASS] T12-multiblock-door (3576ms)
[PASS] T13-integrity-verify (3061ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3292ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3615ms)
[PASS] T19-inventory-restore (2165ms)
[PASS] T21-multi-click-no-double-count (4202ms)
[PASS] T22-worldedit-integration (16214ms)
[PASS] T24-hash-chain-tamper-detection (9574ms)
[PASS] T25-overwrite-permission-gate (3792ms)
[PASS] T26-purge-safety (6563ms)
[PASS] T27-unbounded-query-refusal (2052ms)
[PASS] T28-crash-recovery (61670ms)
[PASS] T29-recovery-after-crash (9930ms)
[PASS] T32-undo-inventory-owner-not-requester (21578ms)
[PASS] T31-version-subcommand (101ms)
[PASS] T30-multiblock-partner-capture (15225ms)
[PASS] T57-interaction-ack-is-authoritative (25044ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47652ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (90932ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35717ms)
[PASS] T36-concurrent-actors-attribution (32378ms)
[PASS] T37-perf-counters-reconcile (534ms)
[PASS] T38-shutdown-under-load-durability (62524ms)
[PASS] T39-db-unavailable-spill-and-replay (159896ms)
[PASS] T40-worker-exception-spill-and-replay (84479ms)
[PASS] T41-disk-full-fails-visibly (90131ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89386ms)
[PASS] T49-resume-after-crash (85678ms)
[PASS] T50-resume-idempotent (17106ms)
[PASS] T51-resume-refuses-conflict (84311ms)
[PASS] T53-unloaded-chunks-during-operation (75548ms)
[PASS] T54-concurrent-rollback-requests (50957ms)
[PASS] T55-api-flood-backpressure (139632ms)
[FAIL] T56-unsupported-recovery-is-refused (35410ms)
[FAIL] T59-nonfinite-movement-never-teleported (186649ms)
retrying failed tests: T56 T59
[FAIL] T56-unsupported-recovery-is-refused (50871ms)
[PASS] T59-nonfinite-movement-never-teleported (48356ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 67,
  "failed": [
    "T30-multiblock-partner-capture#run2",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
