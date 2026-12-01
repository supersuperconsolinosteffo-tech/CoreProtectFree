# Database end-to-end world evidence

Run: 46748157863  Commit: 8f6f0e831b48bef21be528a06124052627488177
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7241ms)
[PASS] T02-block-break-capture (2746ms)
[PASS] T03-blockstate-fidelity (5144ms)
[PASS] T04-rollback-basic (10639ms)
[PASS] T05-restore-basic (6570ms)
[PASS] T07-conflict-skip-policy (11429ms)
[PASS] T08-container-transactions (7553ms)
[PASS] T09-lookup-filters (42ms)
[PASS] T10-undo-journal (17154ms)
[PASS] T11-sign-text (4748ms)
[PASS] T12-multiblock-door (3635ms)
[PASS] T13-integrity-verify (3102ms)
[PASS] T14-checkpoint-roundtrip (16013ms)
[PASS] T15-permission-separation (3330ms)
[PASS] T16-dashboard-security (33ms)
[PASS] T17-i18n-completeness (42ms)
[PASS] T18-italian-locale-live (3662ms)
[PASS] T19-inventory-restore (2943ms)
[PASS] T21-multi-click-no-double-count (5192ms)
[PASS] T22-worldedit-integration (18564ms)
[PASS] T24-hash-chain-tamper-detection (10704ms)
[PASS] T25-overwrite-permission-gate (3815ms)
[PASS] T26-purge-safety (6086ms)
[PASS] T27-unbounded-query-refusal (2042ms)
[PASS] T28-crash-recovery (81492ms)
[PASS] T29-recovery-after-crash (17517ms)
[PASS] T32-undo-inventory-owner-not-requester (23407ms)
[PASS] T31-version-subcommand (131ms)
[PASS] T30-multiblock-partner-capture (14913ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (99023ms)
[PASS] T34-payload-format-coexistence (49ms)
[PASS] T35-burst-no-loss-and-ordering (36179ms)
[PASS] T36-concurrent-actors-attribution (33027ms)
[PASS] T37-perf-counters-reconcile (554ms)
[FAIL] T38-shutdown-under-load-durability (6660ms)
       selection failed: ['TestBot joined the game']
[FAIL] T39-db-unavailable-spill-and-replay (27252ms)
       //set failed: ['TestBot joined the game', 'TestBotB joined the game']
[PASS] T40-worker-exception-spill-and-replay (87211ms)
[PASS] T41-disk-full-fails-visibly (102539ms)
[PASS] T42-sequence-monotonic-across-spill-replay (99864ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #11 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #11 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #11 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=12 plan=27647 applied=512 pending=27135
       [coverage] region events=27648 plan rows=27647 uncovered=1 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 33897, 'seq': 34544, 'time': 1796161108317, 'x': 752, 'y': -58, 'z': 709, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
[FAIL] T49-resume-after-crash (107877ms)
       the rollback plan must cover every logged edit in the region; uncovered rows: [{'id': 33897, 'seq': 34544, 'time': 1796161108317, 'x': 752, 'y': -58, 'z': 709, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}]: expected 0, got 1
[FAIL] T50-resume-idempotent (85ms)
       T49 must have completed a resume for this test to mean anything
[FAIL] T51-resume-refuses-conflict (14028ms)
       need a large edit to interrupt, got 0 logged blocks
------------------------------------------------------------------------
40/45 passed, 5 failed, 0 not run in 904.2s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T38 T39 T49 T50 T51
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       queue depth at stop=0 peak=1655 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (78467ms)
[PASS] T39-db-unavailable-spill-and-replay (175969ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', '[Chronicle] No records matched; nothing to do.']
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
[FAIL] T49-resume-after-crash (162070ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796159325111 w:world r:104 a:[block]'; #11 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796160517893 w:world r:24 a:[block]'; #10 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796160544455 w:world r:12 a:[block]'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796160458811 w:world a:[inventory]'; #8 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796160506131 w:world r:12 a:[block]'; #7 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796160309580 a:[block]'
[FAIL] T50-resume-idempotent (72ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [crash] newest op #12 ROLLBACK INTERRUPTED plan=27647 applied=512 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [cmd] no answer to '/chronicle resume 13 #confirm' (attempt 1/3); retrying
       [cmd] no answer to '/chronicle resume 13 #confirm' (attempt 2/3); retrying
       [cmd] no answer to '/chronicle resume 13 #confirm' (attempt 3/3); retrying
       [conflict] resume replies: []
[FAIL] T51-resume-refuses-conflict (148126ms)
       a conflicting position must refuse the resume with an explanation. replies: [] operations: #13 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796159863551 w:world r:104 a:[block]'; #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796159325111 w:world r:104 a:[block]'; #11 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796160517893 w:world r:24 a:[block]'; #10 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796160544455 w:world r:12 a:[block]'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796160458811 w:world a:[inventory]'; #8 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796160506131 w:world r:12 a:[block]'
------------------------------------------------------------------------
2/5 passed, 3 failed, 0 not run in 564.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Plugin attachment

```
[21:24:16 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:24:19 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3590ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:24:33 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:24:37 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@15911d3a]
[21:24:37 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:24:37 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:24:37 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:24:52 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:24:52 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[21:24:52 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[21:24:53 INFO]: [Chronicle] WorldEdit integration attached.
[21:24:53 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1197ms (backend=mysql, server-id=server-1, locale=en_US)
[21:26:59 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:27:02 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[21:29:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:39:48] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:48:47] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:49:09] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[21:49:20] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:313)
[21:49:20] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:290)
[21:49:22] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[21:49:32] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:313)
[21:49:32] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:290)
[21:49:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[21:49:46] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:313)
[21:49:46] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:290)
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:37:10] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[21:37:42] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:37:42] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:37:42] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:37:42] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:38:29] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 2684ms or 53 ticks behind
[21:39:44] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:39:44] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:39:44] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:39:44] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:39:48] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:40:47] [RCON Client /127.0.0.1 #21/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[21:41:21] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:41:21] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:41:21] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:41:21] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:42:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: Lock wait timeout exceeded; try restarting transaction
Caused by: java.sql.BatchUpdateException: Lock wait timeout exceeded; try restarting transaction
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: com.mysql.cj.jdbc.exceptions.MySQLTransactionRollbackException: Lock wait timeout exceeded; try restarting transaction
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:115) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:42:44] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 500 records to disk
dev.chronicle.storage.StorageException: write failed: Lock wait timeout exceeded; try restarting transaction
Caused by: java.sql.BatchUpdateException: Lock wait timeout exceeded; try restarting transaction
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: com.mysql.cj.jdbc.exceptions.MySQLTransactionRollbackException: Lock wait timeout exceeded; try restarting transaction
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:115) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:43:14] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 500 records to disk
dev.chronicle.storage.StorageException: write failed: Lock wait timeout exceeded; try restarting transaction
Caused by: java.sql.BatchUpdateException: Lock wait timeout exceeded; try restarting transaction
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: com.mysql.cj.jdbc.exceptions.MySQLTransactionRollbackException: Lock wait timeout exceeded; try restarting transaction
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:115) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:43:44] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 233 records to disk
dev.chronicle.storage.StorageException: write failed: Lock wait timeout exceeded; try restarting transaction
Caused by: java.sql.BatchUpdateException: Lock wait timeout exceeded; try restarting transaction
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: com.mysql.cj.jdbc.exceptions.MySQLTransactionRollbackException: Lock wait timeout exceeded; try restarting transaction
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:115) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:43:46] [RCON Client /127.0.0.1 #195/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[21:44:17] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:44:17] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:44:17] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:44:17] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:46:59] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:46:59] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:46:59] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:46:59] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:47:27] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 2858ms or 57 ticks behind
[21:48:42] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:48:42] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:48:42] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:48:42] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:48:47] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:49:21] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 10858ms or 217 ticks behind
[21:49:46] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 10134ms or 202 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 21:23 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (7241ms)
[PASS] T02-block-break-capture (2746ms)
[PASS] T03-blockstate-fidelity (5144ms)
[PASS] T04-rollback-basic (10639ms)
[PASS] T05-restore-basic (6570ms)
[PASS] T07-conflict-skip-policy (11429ms)
[PASS] T08-container-transactions (7553ms)
[PASS] T09-lookup-filters (42ms)
[PASS] T10-undo-journal (17154ms)
[PASS] T11-sign-text (4748ms)
[PASS] T12-multiblock-door (3635ms)
[PASS] T13-integrity-verify (3102ms)
[PASS] T14-checkpoint-roundtrip (16013ms)
[PASS] T15-permission-separation (3330ms)
[PASS] T16-dashboard-security (33ms)
[PASS] T17-i18n-completeness (42ms)
[PASS] T18-italian-locale-live (3662ms)
[PASS] T19-inventory-restore (2943ms)
[PASS] T21-multi-click-no-double-count (5192ms)
[PASS] T22-worldedit-integration (18564ms)
[PASS] T24-hash-chain-tamper-detection (10704ms)
[PASS] T25-overwrite-permission-gate (3815ms)
[PASS] T26-purge-safety (6086ms)
[PASS] T27-unbounded-query-refusal (2042ms)
[PASS] T28-crash-recovery (81492ms)
[PASS] T29-recovery-after-crash (17517ms)
[PASS] T32-undo-inventory-owner-not-requester (23407ms)
[PASS] T31-version-subcommand (131ms)
[PASS] T30-multiblock-partner-capture (14913ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (99023ms)
[PASS] T34-payload-format-coexistence (49ms)
[PASS] T35-burst-no-loss-and-ordering (36179ms)
[PASS] T36-concurrent-actors-attribution (33027ms)
[PASS] T37-perf-counters-reconcile (554ms)
[FAIL] T38-shutdown-under-load-durability (6660ms)
[FAIL] T39-db-unavailable-spill-and-replay (27252ms)
[PASS] T40-worker-exception-spill-and-replay (87211ms)
[PASS] T41-disk-full-fails-visibly (102539ms)
[PASS] T42-sequence-monotonic-across-spill-replay (99864ms)
[FAIL] T49-resume-after-crash (107877ms)
[FAIL] T50-resume-idempotent (85ms)
[FAIL] T51-resume-refuses-conflict (14028ms)
retrying failed tests: T38 T39 T49 T50 T51
[PASS] T38-shutdown-under-load-durability (78467ms)
[PASS] T39-db-unavailable-spill-and-replay (175969ms)
[FAIL] T49-resume-after-crash (162070ms)
[FAIL] T50-resume-idempotent (72ms)
[FAIL] T51-resume-refuses-conflict (148126ms)
```

## Machine-readable results

```json
{
  "total": 42,
  "passed": 39,
  "failed": [
    "T49-resume-after-crash",
    "T50-resume-idempotent",
    "T51-resume-refuses-conflict"
  ],
  "jar_sha256": [
    "6cd352aa7c4f24cc532b65d06fd0642a6a68f2c0df1ac4b51028e497abb7ef06"
  ]
}
```
