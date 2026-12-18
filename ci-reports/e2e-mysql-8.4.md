## Provenance

```
commit=c4729fcee0f3c21487f80b050d2864af4c11c7fa
run_id=50182115253
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-18T00:13:34Z
```
# Database end-to-end world evidence

Run: 50182115253  Commit: c4729fcee0f3c21487f80b050d2864af4c11c7fa
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5504ms)
[PASS] T02-block-break-capture (2596ms)
[PASS] T03-blockstate-fidelity (3370ms)
[PASS] T04-rollback-basic (9444ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10172ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16949ms)
[PASS] T08-container-transactions (6266ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15923ms)
[PASS] T11-sign-text (3482ms)
[PASS] T12-multiblock-door (3474ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15915ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3588ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (4172ms)
[PASS] T22-worldedit-integration (16168ms)
[PASS] T24-hash-chain-tamper-detection (9543ms)
[PASS] T25-overwrite-permission-gate (3772ms)
[PASS] T26-purge-safety (6808ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (55849ms)
[PASS] T29-recovery-after-crash (16001ms)
[PASS] T32-undo-inventory-owner-not-requester (21484ms)
[FAIL] T31-version-subcommand (45ms)
       version must report the plugin version
[FAIL] T30-multiblock-partner-capture (8165ms)
       both door halves must be recorded, not just the broken one: expected [-59, -58], got [-61, -59, -58]
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24980ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47201ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57233ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35689ms)
[PASS] T36-concurrent-actors-attribution (32388ms)
[PASS] T37-perf-counters-reconcile (499ms)
       queue depth at stop=0 peak=3332 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55496ms)
[PASS] T39-db-unavailable-spill-and-replay (153382ms)
[PASS] T40-worker-exception-spill-and-replay (77311ms)
[PASS] T41-disk-full-fails-visibly (80337ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82851ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (88124ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17082ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (83515ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (82139ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (56466ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.7s; peak=4607 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.415 us/event over 26788 samples
[PASS] T55-api-flood-backpressure (145361ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(120276, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5626 seq=5626 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=120275 seq=115772 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #120276 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 120276, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #120276 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 120276, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 300}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 1 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=21 applied=1 skipped=0 plan=1
[PASS] T56-unsupported-recovery-is-refused (99682ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (47982ms)
------------------------------------------------------------------------
52/54 passed, 2 failed, 0 not run in 1523.5s (engine=mysql)
  [deterministic] 13/14 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
  [real-client] 35/36 passed, 1 failed, 0 not run
    failed: T30-multiblock-partner-capture
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
retrying failed tests: T30 T31
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T31-version-subcommand (43ms)
       version must report the plugin version
[PASS] T30-multiblock-partner-capture (15001ms)
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 15.0s (engine=mysql)
  [deterministic] 0/1 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
  [real-client] 1/1 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[23:25:42 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.3.0.jar'...
[23:25:44 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.3.0.jar' in 1673ms.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[23:25:49 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[23:25:50 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@56c2855]
[23:25:50 INFO]: [WorldEdit] Default configuration file written: config.yml
[23:25:50 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[23:25:50 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[23:25:56 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[23:25:57 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[23:25:57 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[23:25:57 INFO]: [Chronicle] WorldEdit integration attached.
[23:25:57 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 540ms (backend=mysql, server-id=server-1, locale=en_US)
[23:28:10 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[23:28:12 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[23:29:40] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:42:18] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:42:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[23:42:55] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[23:44:03] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:44:18] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:52] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[00:08:52] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 255 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[00:08:54] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[00:09:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[00:09:47] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:09:47] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:09:47] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:09:47] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:10:03] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[00:10:12] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:10:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 255 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
```


## Server-side disconnects and movement diagnostics

```
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:08:46] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:09:31] [Server thread/INFO]: TestBot lost connection: Server closed
[00:09:31] [Server thread/INFO]: TestBotB lost connection: Server closed
[00:10:03] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[00:10:52] [Server thread/INFO]: TestBot lost connection: Server closed
[00:10:52] [Server thread/INFO]: TestBotB lost connection: Server closed
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
[00:13:07] [Server thread/WARN]: TestBot moved too quickly! 0.0,-29.19347388999099,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 17 23:25 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5504ms)
[PASS] T02-block-break-capture (2596ms)
[PASS] T03-blockstate-fidelity (3370ms)
[PASS] T04-rollback-basic (9444ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10172ms)
[PASS] T52-conflict-skip-is-reported (16949ms)
[PASS] T08-container-transactions (6266ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15923ms)
[PASS] T11-sign-text (3482ms)
[PASS] T12-multiblock-door (3474ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15915ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3588ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (4172ms)
[PASS] T22-worldedit-integration (16168ms)
[PASS] T24-hash-chain-tamper-detection (9543ms)
[PASS] T25-overwrite-permission-gate (3772ms)
[PASS] T26-purge-safety (6808ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (55849ms)
[PASS] T29-recovery-after-crash (16001ms)
[PASS] T32-undo-inventory-owner-not-requester (21484ms)
[FAIL] T31-version-subcommand (45ms)
[FAIL] T30-multiblock-partner-capture (8165ms)
[PASS] T57-interaction-ack-is-authoritative (24980ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47201ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57233ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35689ms)
[PASS] T36-concurrent-actors-attribution (32388ms)
[PASS] T37-perf-counters-reconcile (499ms)
[PASS] T38-shutdown-under-load-durability (55496ms)
[PASS] T39-db-unavailable-spill-and-replay (153382ms)
[PASS] T40-worker-exception-spill-and-replay (77311ms)
[PASS] T41-disk-full-fails-visibly (80337ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82851ms)
[PASS] T49-resume-after-crash (88124ms)
[PASS] T50-resume-idempotent (17082ms)
[PASS] T51-resume-refuses-conflict (83515ms)
[PASS] T53-unloaded-chunks-during-operation (82139ms)
[PASS] T54-concurrent-rollback-requests (56466ms)
[PASS] T55-api-flood-backpressure (145361ms)
[PASS] T56-unsupported-recovery-is-refused (99682ms)
[PASS] T59-nonfinite-movement-never-teleported (47982ms)
retrying failed tests: T30 T31
[FAIL] T31-version-subcommand (43ms)
[PASS] T30-multiblock-partner-capture (15001ms)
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
    "d502bea7051028bee4e35fc2c58073aa4465468000a757cd75d346d4efc024dc"
  ]
}
```
