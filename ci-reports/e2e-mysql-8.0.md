# Database end-to-end world evidence

Run: 46999513190  Commit: d3f407f6b0f65d0fcdf3530d59c6f13e4f5e6d0f
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6861ms)
[PASS] T02-block-break-capture (2765ms)
[PASS] T03-blockstate-fidelity (4552ms)
[PASS] T04-rollback-basic (10635ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11321ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19297ms)
[PASS] T08-container-transactions (5943ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17132ms)
[PASS] T11-sign-text (4656ms)
[PASS] T12-multiblock-door (3605ms)
[PASS] T13-integrity-verify (3067ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3293ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3615ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5176ms)
[PASS] T22-worldedit-integration (17228ms)
[PASS] T24-hash-chain-tamper-detection (9671ms)
[PASS] T25-overwrite-permission-gate (3794ms)
[PASS] T26-purge-safety (6070ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (64735ms)
[PASS] T29-recovery-after-crash (11019ms)
[PASS] T32-undo-inventory-owner-not-requester (23010ms)
[PASS] T31-version-subcommand (1605ms)
[PASS] T30-multiblock-partner-capture (15204ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (87119ms)
[PASS] T34-payload-format-coexistence (46ms)
[PASS] T35-burst-no-loss-and-ordering (35983ms)
[PASS] T36-concurrent-actors-attribution (32624ms)
[PASS] T37-perf-counters-reconcile (543ms)
       queue depth at stop=0 peak=2852 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62424ms)
[PASS] T39-db-unavailable-spill-and-replay (160258ms)
[PASS] T40-worker-exception-spill-and-replay (86847ms)
[PASS] T41-disk-full-fails-visibly (92151ms)
[PASS] T42-sequence-monotonic-across-spill-replay (94248ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 11776/27648 processed, 11776 applied, 0 skipped.', '[Chronicle] Progress: 27392/27648 processed, 27392 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (152013ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17107ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (179696ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77429ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58788ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4045 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4582 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.4s; peak=4582 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.697 us/event over 26186 samples
[PASS] T55-api-flood-backpressure (142309ms)
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5374 seq=5374 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=117926 seq=113420 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5374 seq=5374 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=117926 seq=113420 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=0 client=0
[FAIL] T56-unsupported-recovery-is-refused (24754ms)
       the SERVER must hold exactly the four recorded items after one recovery: expected 4, got 0
------------------------------------------------------------------------
49/50 passed, 1 failed, 0 not run in 1585.4s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T56
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T56-unsupported-recovery-is-refused (2519ms)
       bot B could not open the chest: {'id': 36, 'ok': False, 'error': 'no block'}
------------------------------------------------------------------------
0/1 passed, 1 failed, 0 not run in 2.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
```

## Plugin attachment

```
[00:01:00 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[00:01:02 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2376ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:01:10 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[00:01:13 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d594c36]
[00:01:13 INFO]: [WorldEdit] Default configuration file written: config.yml
[00:01:13 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:01:13 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[00:01:22 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:01:23 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[00:01:23 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[00:01:23 INFO]: [Chronicle] WorldEdit integration attached.
[00:01:23 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 980ms (backend=mysql, server-id=server-1, locale=en_US)
[00:03:46 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[00:03:49 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[00:05:28] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:18:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:19:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[00:19:45] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.executeResume(RecoveryEngine.java:460)
[00:19:45] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.command.ChronicleCommand.lambda$resume$19(ChronicleCommand.java:588)
[00:19:45] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.command.ChronicleCommand.lambda$resume$20(ChronicleCommand.java:539)
[00:19:45] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
[00:19:56] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[00:21:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:22:55] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:33] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:37] [RCON Client /127.0.0.1 #34/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[00:16:59] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:16:59] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:16:59] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:16:59] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:18:28] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:18:28] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:18:28] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:18:28] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:18:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:19:45] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9946ms or 198 ticks behind
[00:20:06] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 5401ms or 108 ticks behind
[00:21:19] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:21:19] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:21:19] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:21:19] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:21:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:23:05] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9789ms or 195 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 00:00 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6861ms)
[PASS] T02-block-break-capture (2765ms)
[PASS] T03-blockstate-fidelity (4552ms)
[PASS] T04-rollback-basic (10635ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11321ms)
[PASS] T52-conflict-skip-is-reported (19297ms)
[PASS] T08-container-transactions (5943ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17132ms)
[PASS] T11-sign-text (4656ms)
[PASS] T12-multiblock-door (3605ms)
[PASS] T13-integrity-verify (3067ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3293ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3615ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5176ms)
[PASS] T22-worldedit-integration (17228ms)
[PASS] T24-hash-chain-tamper-detection (9671ms)
[PASS] T25-overwrite-permission-gate (3794ms)
[PASS] T26-purge-safety (6070ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (64735ms)
[PASS] T29-recovery-after-crash (11019ms)
[PASS] T32-undo-inventory-owner-not-requester (23010ms)
[PASS] T31-version-subcommand (1605ms)
[PASS] T30-multiblock-partner-capture (15204ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (87119ms)
[PASS] T34-payload-format-coexistence (46ms)
[PASS] T35-burst-no-loss-and-ordering (35983ms)
[PASS] T36-concurrent-actors-attribution (32624ms)
[PASS] T37-perf-counters-reconcile (543ms)
[PASS] T38-shutdown-under-load-durability (62424ms)
[PASS] T39-db-unavailable-spill-and-replay (160258ms)
[PASS] T40-worker-exception-spill-and-replay (86847ms)
[PASS] T41-disk-full-fails-visibly (92151ms)
[PASS] T42-sequence-monotonic-across-spill-replay (94248ms)
[PASS] T49-resume-after-crash (152013ms)
[PASS] T50-resume-idempotent (17107ms)
[PASS] T51-resume-refuses-conflict (179696ms)
[PASS] T53-unloaded-chunks-during-operation (77429ms)
[PASS] T54-concurrent-rollback-requests (58788ms)
[PASS] T55-api-flood-backpressure (142309ms)
[FAIL] T56-unsupported-recovery-is-refused (24754ms)
retrying failed tests: T56
[FAIL] T56-unsupported-recovery-is-refused (2519ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 46,
  "failed": [
    "T56-unsupported-recovery-is-refused"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
