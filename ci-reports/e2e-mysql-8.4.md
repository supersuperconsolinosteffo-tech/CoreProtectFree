## Provenance

```
commit=11f6c470d1b6d9ba2094b82fbe6833188f0f9b76
run_id=47795996644
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-07T10:56:58Z
```
# Database end-to-end world evidence

Run: 47795996644  Commit: 11f6c470d1b6d9ba2094b82fbe6833188f0f9b76
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11620ms)
[PASS] T02-block-break-capture (3358ms)
[PASS] T03-blockstate-fidelity (3334ms)
[PASS] T04-rollback-basic (9449ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10145ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17622ms)
[PASS] T08-container-transactions (6275ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15960ms)
[PASS] T11-sign-text (3488ms)
[PASS] T12-multiblock-door (3455ms)
[PASS] T13-integrity-verify (3052ms)
[PASS] T14-checkpoint-roundtrip (15907ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3579ms)
[PASS] T19-inventory-restore (2153ms)
[PASS] T21-multi-click-no-double-count (4172ms)
[PASS] T22-worldedit-integration (16152ms)
[PASS] T24-hash-chain-tamper-detection (9534ms)
[PASS] T25-overwrite-permission-gate (3768ms)
[PASS] T26-purge-safety (6048ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (54061ms)
[PASS] T29-recovery-after-crash (16000ms)
[PASS] T32-undo-inventory-owner-not-requester (33790ms)
[PASS] T31-version-subcommand (61ms)
[PASS] T30-multiblock-partner-capture (14975ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24906ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47052ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57137ms)
[PASS] T34-payload-format-coexistence (27ms)
[PASS] T35-burst-no-loss-and-ordering (35642ms)
[PASS] T36-concurrent-actors-attribution (32350ms)
[PASS] T37-perf-counters-reconcile (501ms)
       queue depth at stop=0 peak=3247 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55492ms)
[PASS] T39-db-unavailable-spill-and-replay (153255ms)
[PASS] T40-worker-exception-spill-and-replay (79240ms)
[PASS] T41-disk-full-fails-visibly (82688ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82921ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13056/27648 processed, 13056 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (86413ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Zombie']
[PASS] T50-resume-idempotent (17071ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (77828ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75721ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50564ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4438 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4438 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4438 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.7s; peak=4438 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.827 us/event over 21935 samples
[PASS] T55-api-flood-backpressure (138981ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 300}
[FAIL] T56-unsupported-recovery-is-refused (50048ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (87457ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1515.2s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 34/36 passed, 2 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T59
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 48, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 52, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 56, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (49933ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (47942ms)
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 97.9s (engine=mysql)
  [real-client] 1/2 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[10:03:18 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[10:03:19 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1730ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[10:03:25 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[10:03:27 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[10:03:27 INFO]: [WorldEdit] Default configuration file written: config.yml
[10:03:27 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:03:27 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[10:03:32 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:03:32 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[10:03:32 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[10:03:32 INFO]: [Chronicle] WorldEdit integration attached.
[10:03:32 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 557ms (backend=mysql, server-id=server-1, locale=en_US)
[10:05:52 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[10:05:55 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[10:07:22] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:20:20] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:20:36] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[10:20:56] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[10:22:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:22:14] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
[10:33:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:33:51] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:33:54] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:33:57] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:34:01] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:34:01] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```


## Server-side disconnects and movement diagnostics

```
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:33:17] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:34:03] [Server thread/INFO]: TestBot lost connection: Server closed
[10:34:03] [Server thread/INFO]: TestBotB lost connection: Server closed
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:39] [Server thread/WARN]: TestBot moved too quickly! 404.0,41.0,595.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[10:56:40] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  7 10:03 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (11620ms)
[PASS] T02-block-break-capture (3358ms)
[PASS] T03-blockstate-fidelity (3334ms)
[PASS] T04-rollback-basic (9449ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10145ms)
[PASS] T52-conflict-skip-is-reported (17622ms)
[PASS] T08-container-transactions (6275ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15960ms)
[PASS] T11-sign-text (3488ms)
[PASS] T12-multiblock-door (3455ms)
[PASS] T13-integrity-verify (3052ms)
[PASS] T14-checkpoint-roundtrip (15907ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3579ms)
[PASS] T19-inventory-restore (2153ms)
[PASS] T21-multi-click-no-double-count (4172ms)
[PASS] T22-worldedit-integration (16152ms)
[PASS] T24-hash-chain-tamper-detection (9534ms)
[PASS] T25-overwrite-permission-gate (3768ms)
[PASS] T26-purge-safety (6048ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (54061ms)
[PASS] T29-recovery-after-crash (16000ms)
[PASS] T32-undo-inventory-owner-not-requester (33790ms)
[PASS] T31-version-subcommand (61ms)
[PASS] T30-multiblock-partner-capture (14975ms)
[PASS] T57-interaction-ack-is-authoritative (24906ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47052ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57137ms)
[PASS] T34-payload-format-coexistence (27ms)
[PASS] T35-burst-no-loss-and-ordering (35642ms)
[PASS] T36-concurrent-actors-attribution (32350ms)
[PASS] T37-perf-counters-reconcile (501ms)
[PASS] T38-shutdown-under-load-durability (55492ms)
[PASS] T39-db-unavailable-spill-and-replay (153255ms)
[PASS] T40-worker-exception-spill-and-replay (79240ms)
[PASS] T41-disk-full-fails-visibly (82688ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82921ms)
[PASS] T49-resume-after-crash (86413ms)
[PASS] T50-resume-idempotent (17071ms)
[PASS] T51-resume-refuses-conflict (77828ms)
[PASS] T53-unloaded-chunks-during-operation (75721ms)
[PASS] T54-concurrent-rollback-requests (50564ms)
[PASS] T55-api-flood-backpressure (138981ms)
[FAIL] T56-unsupported-recovery-is-refused (50048ms)
[FAIL] T59-nonfinite-movement-never-teleported (87457ms)
retrying failed tests: T56 T59
[FAIL] T56-unsupported-recovery-is-refused (49933ms)
[PASS] T59-nonfinite-movement-never-teleported (47942ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 67,
  "failed": [
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported",
    "T59-nonfinite-movement-never-teleported#run2",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
