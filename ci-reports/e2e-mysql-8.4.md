# Database end-to-end world evidence

Run: 46937605011  Commit: 4dd8620efe75210032909a66fa495e7b4dffd9bd
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12843ms)
[PASS] T02-block-break-capture (2700ms)
[PASS] T03-blockstate-fidelity (4490ms)
[PASS] T04-rollback-basic (10591ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (11276ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19218ms)
[PASS] T08-container-transactions (5933ms)
[PASS] T09-lookup-filters (31ms)
[PASS] T10-undo-journal (17093ms)
[PASS] T11-sign-text (4644ms)
[PASS] T12-multiblock-door (3530ms)
[PASS] T13-integrity-verify (3058ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3586ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (5173ms)
[PASS] T22-worldedit-integration (17165ms)
[PASS] T24-hash-chain-tamper-detection (9615ms)
[PASS] T25-overwrite-permission-gate (3778ms)
[PASS] T26-purge-safety (6059ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (56014ms)
[PASS] T29-recovery-after-crash (17211ms)
[PASS] T32-undo-inventory-owner-not-requester (21385ms)
[PASS] T31-version-subcommand (66ms)
[PASS] T30-multiblock-partner-capture (14658ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (118546ms)
       dig failed at 350,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 135, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (35729ms)
[PASS] T36-concurrent-actors-attribution (32421ms)
[PASS] T37-perf-counters-reconcile (516ms)
       queue depth at stop=0 peak=3408 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55478ms)
[PASS] T39-db-unavailable-spill-and-replay (155321ms)
[PASS] T40-worker-exception-spill-and-replay (60255ms)
[PASS] T41-disk-full-fails-visibly (61778ms)
[PASS] T42-sequence-monotonic-across-spill-replay (69450ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32507, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (148114ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17074ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87803 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (174552ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0'}
[PASS] T53-unloaded-chunks-during-operation (84201ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
[FAIL] T54-concurrent-rollback-requests (56921ms)
       each block may be rolled back at most once: applied 9216 across 2 operations for a volume of 4608
       [flood] round 1: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=5603 overflow=0 in_flight=0
       [flood] 13824 blocks in 79.3s; peak=5603 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (86726ms)
       T55 flood round 3: every acknowledged block must be durable: expected 4608, got 192
[FAIL] T56-unsupported-recovery-is-refused (25924ms)
       one recovery must restore exactly the recorded amount: expected 4, got 0
------------------------------------------------------------------------
46/50 passed, 4 failed, 0 not run in 1463.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T33 T54 T55 T56
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (87220ms)
       dig failed at 346,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 187, 'ok': False, 'error': 'no block'}}
       [concurrent] first: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=20 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=21 state=COMPLETED applied=4608 skipped=0 conflicts=0
[FAIL] T54-concurrent-rollback-requests (50877ms)
       each block may be rolled back at most once: applied 9216 across 2 operations for a volume of 4608
       [flood] round 1: queue=0 peak=5603 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=5603 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=5603 overflow=0 in_flight=0
       [flood] 13824 blocks in 79.2s; peak=5603 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.408 us/event over 44570 samples
[PASS] T55-api-flood-backpressure (82857ms)
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 16 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=24 applied=22 skipped=11 plan=33
[PASS] T56-unsupported-recovery-is-refused (46256ms)
------------------------------------------------------------------------
3/5 passed, 2 failed, 0 not run in 267.2s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[18:17:01 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[18:17:03 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1931ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:17:09 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[18:17:11 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@58143276]
[18:17:11 INFO]: [WorldEdit] Default configuration file written: config.yml
[18:17:11 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:17:11 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[18:17:17 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:17:17 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[18:17:17 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[18:17:17 INFO]: [Chronicle] WorldEdit integration attached.
[18:17:17 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 662ms (backend=mysql, server-id=server-1, locale=en_US)
[18:19:45 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[18:19:48 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[18:21:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:33:06] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:34:21] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[18:34:42] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[18:35:55] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:37:36] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:31:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:31:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:31:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:31:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:31:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:31:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:31:33] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[18:31:49] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[18:31:49] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[18:31:49] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[18:31:49] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[18:33:04] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[18:33:04] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[18:33:04] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[18:33:04] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[18:33:06] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:34:27] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5087ms or 101 ticks behind
[18:34:47] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5173ms or 103 ticks behind
[18:35:53] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[18:35:53] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[18:35:53] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[18:35:53] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[18:35:55] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:37:41] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5020ms or 100 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 18:16 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12843ms)
[PASS] T02-block-break-capture (2700ms)
[PASS] T03-blockstate-fidelity (4490ms)
[PASS] T04-rollback-basic (10591ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (11276ms)
[PASS] T52-conflict-skip-is-reported (19218ms)
[PASS] T08-container-transactions (5933ms)
[PASS] T09-lookup-filters (31ms)
[PASS] T10-undo-journal (17093ms)
[PASS] T11-sign-text (4644ms)
[PASS] T12-multiblock-door (3530ms)
[PASS] T13-integrity-verify (3058ms)
[PASS] T14-checkpoint-roundtrip (15921ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3586ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (5173ms)
[PASS] T22-worldedit-integration (17165ms)
[PASS] T24-hash-chain-tamper-detection (9615ms)
[PASS] T25-overwrite-permission-gate (3778ms)
[PASS] T26-purge-safety (6059ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (56014ms)
[PASS] T29-recovery-after-crash (17211ms)
[PASS] T32-undo-inventory-owner-not-requester (21385ms)
[PASS] T31-version-subcommand (66ms)
[PASS] T30-multiblock-partner-capture (14658ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (118546ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (35729ms)
[PASS] T36-concurrent-actors-attribution (32421ms)
[PASS] T37-perf-counters-reconcile (516ms)
[PASS] T38-shutdown-under-load-durability (55478ms)
[PASS] T39-db-unavailable-spill-and-replay (155321ms)
[PASS] T40-worker-exception-spill-and-replay (60255ms)
[PASS] T41-disk-full-fails-visibly (61778ms)
[PASS] T42-sequence-monotonic-across-spill-replay (69450ms)
[PASS] T49-resume-after-crash (148114ms)
[PASS] T50-resume-idempotent (17074ms)
[PASS] T51-resume-refuses-conflict (174552ms)
[PASS] T53-unloaded-chunks-during-operation (84201ms)
[FAIL] T54-concurrent-rollback-requests (56921ms)
[FAIL] T55-api-flood-backpressure (86726ms)
[FAIL] T56-unsupported-recovery-is-refused (25924ms)
retrying failed tests: T33 T54 T55 T56
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (87220ms)
[FAIL] T54-concurrent-rollback-requests (50877ms)
[PASS] T55-api-flood-backpressure (82857ms)
[PASS] T56-unsupported-recovery-is-refused (46256ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 45,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback",
    "T54-concurrent-rollback-requests"
  ],
  "jar_sha256": [
    "0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a"
  ]
}
```
