## Provenance

```
commit=39cf55bbdf71d0586e17eb410c73b8922470d829
run_id=49095611496
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-13T10:50:27Z
```
# Database end-to-end world evidence

Run: 49095611496  Commit: 39cf55bbdf71d0586e17eb410c73b8922470d829
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11818ms)
[PASS] T02-block-break-capture (2637ms)
[PASS] T03-blockstate-fidelity (3349ms)
[PASS] T04-rollback-basic (9990ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10212ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16942ms)
[PASS] T08-container-transactions (6544ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15977ms)
[PASS] T11-sign-text (3530ms)
[PASS] T12-multiblock-door (3494ms)
[PASS] T13-integrity-verify (3060ms)
[PASS] T14-checkpoint-roundtrip (15930ms)
[PASS] T15-permission-separation (3285ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3599ms)
[PASS] T19-inventory-restore (2157ms)
[PASS] T21-multi-click-no-double-count (4192ms)
[PASS] T22-worldedit-integration (16172ms)
[PASS] T24-hash-chain-tamper-detection (9529ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56133ms)
[PASS] T29-recovery-after-crash (16137ms)
[PASS] T32-undo-inventory-owner-not-requester (21521ms)
[PASS] T31-version-subcommand (74ms)
[PASS] T30-multiblock-partner-capture (14809ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24992ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47303ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57459ms)
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35767ms)
[PASS] T36-concurrent-actors-attribution (32460ms)
[PASS] T37-perf-counters-reconcile (514ms)
       queue depth at stop=0 peak=3412 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57690ms)
[PASS] T39-db-unavailable-spill-and-replay (155425ms)
[PASS] T40-worker-exception-spill-and-replay (79586ms)
[PASS] T41-disk-full-fails-visibly (82590ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (92163ms)
       post-replay place failed: {'id': 9, 'ok': False, 'ack': False, 'observed': 'air', 'signal': 'no server block_change packet', 'placeError': 'Server refused to place purpur_block at (32012, -59, 1000): the block is still air', 'error': 'Server refused to place purpur_block at (32012, -59, 1000): the block is still air', 'verified': False}
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (94372ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17088ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (91090ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (82096ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57316ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=1 peak=4412 overflow=0 in_flight=1
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.9s; peak=4607 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.569 us/event over 26718 samples
[PASS] T55-api-flood-backpressure (145493ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(120587, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5532 seq=5532 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=120586 seq=116080 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #120587 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 120587, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #120587 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 120587, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 300}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 1 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=1 skipped=0 plan=1
[PASS] T56-unsupported-recovery-is-refused (96184ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48088ms)
------------------------------------------------------------------------
53/54 passed, 1 failed, 0 not run in 1567.3s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 35/36 passed, 1 failed, 0 not run
    failed: T42-sequence-monotonic-across-spill-replay
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
retrying failed tests: T42
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T42-sequence-monotonic-across-spill-replay (86755ms)
------------------------------------------------------------------------
1/1 passed, 0 failed, 0 not run in 86.8s (engine=mysql)
  [real-client] 1/1 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[10:00:13 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[10:00:15 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1838ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[10:00:21 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[10:00:23 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1cbbb72]
[10:00:23 INFO]: [WorldEdit] Default configuration file written: config.yml
[10:00:23 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:00:23 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[10:00:29 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:00:30 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[10:00:30 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[10:00:30 INFO]: [Chronicle] WorldEdit integration attached.
[10:00:30 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 606ms (backend=mysql, server-id=server-1, locale=en_US)
[10:02:50 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[10:02:53 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[10:04:22] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:17:30] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:17:46] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[10:18:07] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[10:19:22] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:19:38] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:27:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:27:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:27:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:27:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:27:36] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:27:36] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:27:39] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:27:40] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:27:51] [RCON Client /127.0.0.1 #202/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:22:15] [Server thread/WARN]: TestBot moved too quickly! 65700.0,1.0,65726.0
[10:23:01] [Server thread/WARN]: TestBot moved too quickly! 32.0,1.0,0.0
[10:23:01] [Server thread/WARN]: TestBot moved too quickly! 32.0,1.0,0.0
[10:23:01] [Server thread/WARN]: TestBot moved too quickly! 32.0,1.0,0.0
[10:23:47] [Server thread/WARN]: TestBot moved too quickly! 32.0,1.0,0.0
[10:23:47] [Server thread/WARN]: TestBot moved too quickly! 32.0,1.0,0.0
[10:23:47] [Server thread/WARN]: TestBot moved too quickly! 32.0,1.0,0.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:24:40] [Server thread/WARN]: TestBotB moved too quickly! 8000.0,1.0,7976.0
[10:26:09] [Server thread/INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[10:26:37] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:27:05] [Server thread/WARN]: TestBot moved too quickly! 31594.0,0.0,604.0
[10:27:50] [Server thread/INFO]: TestBot lost connection: Server closed
[10:27:50] [Server thread/INFO]: TestBotB lost connection: Server closed
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[10:50:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 13 09:59 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (11818ms)
[PASS] T02-block-break-capture (2637ms)
[PASS] T03-blockstate-fidelity (3349ms)
[PASS] T04-rollback-basic (9990ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (10212ms)
[PASS] T52-conflict-skip-is-reported (16942ms)
[PASS] T08-container-transactions (6544ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15977ms)
[PASS] T11-sign-text (3530ms)
[PASS] T12-multiblock-door (3494ms)
[PASS] T13-integrity-verify (3060ms)
[PASS] T14-checkpoint-roundtrip (15930ms)
[PASS] T15-permission-separation (3285ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3599ms)
[PASS] T19-inventory-restore (2157ms)
[PASS] T21-multi-click-no-double-count (4192ms)
[PASS] T22-worldedit-integration (16172ms)
[PASS] T24-hash-chain-tamper-detection (9529ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56133ms)
[PASS] T29-recovery-after-crash (16137ms)
[PASS] T32-undo-inventory-owner-not-requester (21521ms)
[PASS] T31-version-subcommand (74ms)
[PASS] T30-multiblock-partner-capture (14809ms)
[PASS] T57-interaction-ack-is-authoritative (24992ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47303ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57459ms)
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35767ms)
[PASS] T36-concurrent-actors-attribution (32460ms)
[PASS] T37-perf-counters-reconcile (514ms)
[PASS] T38-shutdown-under-load-durability (57690ms)
[PASS] T39-db-unavailable-spill-and-replay (155425ms)
[PASS] T40-worker-exception-spill-and-replay (79586ms)
[PASS] T41-disk-full-fails-visibly (82590ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (92163ms)
[PASS] T49-resume-after-crash (94372ms)
[PASS] T50-resume-idempotent (17088ms)
[PASS] T51-resume-refuses-conflict (91090ms)
[PASS] T53-unloaded-chunks-during-operation (82096ms)
[PASS] T54-concurrent-rollback-requests (57316ms)
[PASS] T55-api-flood-backpressure (145493ms)
[PASS] T56-unsupported-recovery-is-refused (96184ms)
[PASS] T59-nonfinite-movement-never-teleported (48088ms)
retrying failed tests: T42
[PASS] T42-sequence-monotonic-across-spill-replay (86755ms)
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
