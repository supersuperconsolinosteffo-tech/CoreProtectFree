# Database end-to-end world evidence

Run: 47078951708  Commit: 38fa811d55a952599ac490ad9295f81b80c92a9e
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 48 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6251ms)
[PASS] T02-block-break-capture (2474ms)
[PASS] T03-blockstate-fidelity (4287ms)
[PASS] T04-rollback-basic (10356ms)
[PASS] T05-restore-basic (6523ms)
[PASS] T07-conflict-skip-policy (11040ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18361ms)
[PASS] T08-container-transactions (5935ms)
[PASS] T09-lookup-filters (22ms)
[PASS] T10-undo-journal (16862ms)
[PASS] T11-sign-text (4383ms)
[PASS] T12-multiblock-door (3313ms)
[PASS] T13-integrity-verify (3045ms)
[PASS] T14-checkpoint-roundtrip (15898ms)
[PASS] T15-permission-separation (3260ms)
[PASS] T16-dashboard-security (18ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3571ms)
[PASS] T19-inventory-restore (2147ms)
[PASS] T21-multi-click-no-double-count (5151ms)
[PASS] T22-worldedit-integration (16667ms)
[PASS] T24-hash-chain-tamper-detection (9405ms)
[PASS] T25-overwrite-permission-gate (3770ms)
[PASS] T26-purge-safety (6052ms)
[PASS] T27-unbounded-query-refusal (2019ms)
[PASS] T28-crash-recovery (53546ms)
[PASS] T29-recovery-after-crash (16892ms)
[PASS] T32-undo-inventory-owner-not-requester (29094ms)
[PASS] T31-version-subcommand (561ms)
[PASS] T30-multiblock-partner-capture (15310ms)
       [ack] server-rejected dig: ok=False ack=False signal=client disconnected before acknowledgement observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (17346ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (56654ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35646ms)
[PASS] T36-concurrent-actors-attribution (32373ms)
[PASS] T37-perf-counters-reconcile (494ms)
       queue depth at stop=0 peak=3455 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55414ms)
[PASS] T39-db-unavailable-spill-and-replay (150720ms)
[PASS] T40-worker-exception-spill-and-replay (75364ms)
[PASS] T41-disk-full-fails-visibly (81915ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (101388ms)
       post-replay place failed: {'id': 46, 'ok': False, 'ack': False, 'observed': 'air', 'signal': 'no server block_change packet', 'placeError': 'Event blockUpdate:(32012, -59, 1000) did not fire within timeout of 5000ms', 'error': 'Event blockUpdate:(32012, -59, 1000) did not fire within timeout of 5000ms'}
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (93182ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17070ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (184488ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77427ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (59191ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4476 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4476 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4530 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.7s; peak=4530 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.455 us/event over 27149 samples
[PASS] T55-api-flood-backpressure (145163ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5557 seq=5557 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=115471 seq=110968 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5557 seq=5557 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=115471 seq=110968 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5557 seq=5557 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=115471 seq=110968 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 8 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=23 applied=8 skipped=7 plan=15
[PASS] T56-unsupported-recovery-is-refused (107535ms)
------------------------------------------------------------------------
51/52 passed, 1 failed, 0 not run in 1567.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
retrying failed tests: T42
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T42-sequence-monotonic-across-spill-replay (85680ms)
------------------------------------------------------------------------
1/1 passed, 0 failed, 0 not run in 85.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
```

## Plugin attachment

```
[09:45:08 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[09:45:09 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1395ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:45:14 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[09:45:15 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@33857853]
[09:45:15 INFO]: [WorldEdit] Default configuration file written: config.yml
[09:45:15 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:45:15 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[09:45:19 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:45:20 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[09:45:20 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[09:45:20 INFO]: [Chronicle] WorldEdit integration attached.
[09:45:20 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 566ms (backend=mysql, server-id=server-1, locale=en_US)
[09:47:38 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[09:47:41 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[09:49:07] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:01:18] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:01:43] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[10:02:03] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[10:03:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:05:08] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:12:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:12:17] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:12:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:12:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:12:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:12:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:12:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:12:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[10:12:41] [RCON Client /127.0.0.1 #174/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[10:32:54] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[10:32:54] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[10:32:54] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[10:32:54] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 09:44 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6251ms)
[PASS] T02-block-break-capture (2474ms)
[PASS] T03-blockstate-fidelity (4287ms)
[PASS] T04-rollback-basic (10356ms)
[PASS] T05-restore-basic (6523ms)
[PASS] T07-conflict-skip-policy (11040ms)
[PASS] T52-conflict-skip-is-reported (18361ms)
[PASS] T08-container-transactions (5935ms)
[PASS] T09-lookup-filters (22ms)
[PASS] T10-undo-journal (16862ms)
[PASS] T11-sign-text (4383ms)
[PASS] T12-multiblock-door (3313ms)
[PASS] T13-integrity-verify (3045ms)
[PASS] T14-checkpoint-roundtrip (15898ms)
[PASS] T15-permission-separation (3260ms)
[PASS] T16-dashboard-security (18ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3571ms)
[PASS] T19-inventory-restore (2147ms)
[PASS] T21-multi-click-no-double-count (5151ms)
[PASS] T22-worldedit-integration (16667ms)
[PASS] T24-hash-chain-tamper-detection (9405ms)
[PASS] T25-overwrite-permission-gate (3770ms)
[PASS] T26-purge-safety (6052ms)
[PASS] T27-unbounded-query-refusal (2019ms)
[PASS] T28-crash-recovery (53546ms)
[PASS] T29-recovery-after-crash (16892ms)
[PASS] T32-undo-inventory-owner-not-requester (29094ms)
[PASS] T31-version-subcommand (561ms)
[PASS] T30-multiblock-partner-capture (15310ms)
[PASS] T57-interaction-ack-is-authoritative (17346ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (56654ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35646ms)
[PASS] T36-concurrent-actors-attribution (32373ms)
[PASS] T37-perf-counters-reconcile (494ms)
[PASS] T38-shutdown-under-load-durability (55414ms)
[PASS] T39-db-unavailable-spill-and-replay (150720ms)
[PASS] T40-worker-exception-spill-and-replay (75364ms)
[PASS] T41-disk-full-fails-visibly (81915ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (101388ms)
[PASS] T49-resume-after-crash (93182ms)
[PASS] T50-resume-idempotent (17070ms)
[PASS] T51-resume-refuses-conflict (184488ms)
[PASS] T53-unloaded-chunks-during-operation (77427ms)
[PASS] T54-concurrent-rollback-requests (59191ms)
[PASS] T55-api-flood-backpressure (145163ms)
[PASS] T56-unsupported-recovery-is-refused (107535ms)
retrying failed tests: T42
[PASS] T42-sequence-monotonic-across-spill-replay (85680ms)
```

## Machine-readable results

```json
{
  "total": 66,
  "passed": 56,
  "failed": [
    "T30-multiblock-partner-capture#run2",
    "T33-nondefault-blockstate-fidelity-and-rollback#run1",
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T41-disk-full-fails-visibly#run1",
    "T41-disk-full-fails-visibly#run3",
    "T42-sequence-monotonic-across-spill-replay#run1",
    "T42-sequence-monotonic-across-spill-replay#run3",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run1",
    "T57-interaction-ack-is-authoritative#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
