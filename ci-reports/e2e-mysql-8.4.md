# Database end-to-end world evidence

Run: 46999513190  Commit: d3f407f6b0f65d0fcdf3530d59c6f13e4f5e6d0f
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6618ms)
[PASS] T02-block-break-capture (2697ms)
[PASS] T03-blockstate-fidelity (4478ms)
[PASS] T04-rollback-basic (10550ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11266ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19226ms)
[PASS] T08-container-transactions (5949ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (17107ms)
[PASS] T11-sign-text (4612ms)
[PASS] T12-multiblock-door (3544ms)
[PASS] T13-integrity-verify (3053ms)
[PASS] T14-checkpoint-roundtrip (15916ms)
[PASS] T15-permission-separation (3268ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3578ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (5187ms)
[PASS] T22-worldedit-integration (16922ms)
[PASS] T24-hash-chain-tamper-detection (9616ms)
[PASS] T25-overwrite-permission-gate (3770ms)
[PASS] T26-purge-safety (6056ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (55901ms)
[PASS] T29-recovery-after-crash (10852ms)
[PASS] T32-undo-inventory-owner-not-requester (21390ms)
[PASS] T31-version-subcommand (64ms)
[FAIL] T30-multiblock-partner-capture (75221ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 79, 'ok': True}}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58047ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35762ms)
[PASS] T36-concurrent-actors-attribution (32395ms)
[PASS] T37-perf-counters-reconcile (506ms)
       queue depth at stop=0 peak=2850 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57616ms)
[PASS] T39-db-unavailable-spill-and-replay (155039ms)
[PASS] T40-worker-exception-spill-and-replay (77547ms)
[PASS] T41-disk-full-fails-visibly (83796ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87053ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32512, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (200632ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T50-resume-idempotent (17072ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87808 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (140367ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76064ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (55221ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4607 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4607 overflow=0 in_flight=0
       [we] region holds 1920 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 1920']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] 13824 blocks in 207.6s; peak=4607 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.753 us/event over 27301 samples
[PASS] T55-api-flood-backpressure (216034ms)
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5325 seq=5325 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119575 seq=115387 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=20 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5325 seq=5325 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119575 seq=115387 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5325 seq=5325 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119575 seq=115387 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 28 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=61 skipped=28 plan=89
[PASS] T56-unsupported-recovery-is-refused (103816ms)
------------------------------------------------------------------------
50/51 passed, 1 failed, 0 not run in 1724.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T30
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (14831ms)
------------------------------------------------------------------------
1/1 passed, 0 failed, 0 not run in 14.8s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[00:00:56 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[00:00:58 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1832ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:01:04 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[00:01:05 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@58143276]
[00:01:05 INFO]: [WorldEdit] Default configuration file written: config.yml
[00:01:05 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:01:05 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[00:01:11 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:01:11 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[00:01:11 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[00:01:11 INFO]: [Chronicle] WorldEdit integration attached.
[00:01:11 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 571ms (backend=mysql, server-id=server-1, locale=en_US)
[00:03:33 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[00:03:35 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[00:05:05] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:17:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:19:54] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[00:20:14] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[00:21:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:22:34] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:15:59] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:15:59] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:00] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:16:13] [RCON Client /127.0.0.1 #34/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[00:16:30] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:16:30] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:16:30] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:16:30] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:17:42] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:17:42] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:17:42] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:17:42] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:17:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:19:57] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3253ms or 65 ticks behind
[00:20:17] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3158ms or 63 ticks behind
[00:21:21] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[00:21:21] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[00:21:21] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[00:21:21] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[00:21:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[00:22:38] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3176ms or 63 ticks behind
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
[PASS] T01-block-place-capture (6618ms)
[PASS] T02-block-break-capture (2697ms)
[PASS] T03-blockstate-fidelity (4478ms)
[PASS] T04-rollback-basic (10550ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11266ms)
[PASS] T52-conflict-skip-is-reported (19226ms)
[PASS] T08-container-transactions (5949ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (17107ms)
[PASS] T11-sign-text (4612ms)
[PASS] T12-multiblock-door (3544ms)
[PASS] T13-integrity-verify (3053ms)
[PASS] T14-checkpoint-roundtrip (15916ms)
[PASS] T15-permission-separation (3268ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3578ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (5187ms)
[PASS] T22-worldedit-integration (16922ms)
[PASS] T24-hash-chain-tamper-detection (9616ms)
[PASS] T25-overwrite-permission-gate (3770ms)
[PASS] T26-purge-safety (6056ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (55901ms)
[PASS] T29-recovery-after-crash (10852ms)
[PASS] T32-undo-inventory-owner-not-requester (21390ms)
[PASS] T31-version-subcommand (64ms)
[FAIL] T30-multiblock-partner-capture (75221ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58047ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35762ms)
[PASS] T36-concurrent-actors-attribution (32395ms)
[PASS] T37-perf-counters-reconcile (506ms)
[PASS] T38-shutdown-under-load-durability (57616ms)
[PASS] T39-db-unavailable-spill-and-replay (155039ms)
[PASS] T40-worker-exception-spill-and-replay (77547ms)
[PASS] T41-disk-full-fails-visibly (83796ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87053ms)
[PASS] T49-resume-after-crash (200632ms)
[PASS] T50-resume-idempotent (17072ms)
[PASS] T51-resume-refuses-conflict (140367ms)
[PASS] T53-unloaded-chunks-during-operation (76064ms)
[PASS] T54-concurrent-rollback-requests (55221ms)
[PASS] T55-api-flood-backpressure (216034ms)
[PASS] T56-unsupported-recovery-is-refused (103816ms)
retrying failed tests: T30
[PASS] T30-multiblock-partner-capture (14831ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 47,
  "failed": [],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
