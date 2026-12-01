# Database end-to-end world evidence

Run: 46748157863  Commit: 8f6f0e831b48bef21be528a06124052627488177
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7067ms)
[PASS] T02-block-break-capture (2713ms)
[PASS] T03-blockstate-fidelity (4628ms)
[PASS] T04-rollback-basic (10637ms)
[PASS] T05-restore-basic (6539ms)
[PASS] T07-conflict-skip-policy (11347ms)
[PASS] T08-container-transactions (7521ms)
[PASS] T09-lookup-filters (38ms)
[PASS] T10-undo-journal (17112ms)
[PASS] T11-sign-text (4724ms)
[PASS] T12-multiblock-door (3621ms)
[PASS] T13-integrity-verify (3085ms)
[PASS] T14-checkpoint-roundtrip (15974ms)
[PASS] T15-permission-separation (3327ms)
[PASS] T16-dashboard-security (33ms)
[PASS] T17-i18n-completeness (40ms)
[PASS] T18-italian-locale-live (3673ms)
[PASS] T19-inventory-restore (2179ms)
[PASS] T21-multi-click-no-double-count (5164ms)
[PASS] T22-worldedit-integration (16310ms)
[PASS] T24-hash-chain-tamper-detection (9694ms)
[PASS] T25-overwrite-permission-gate (3806ms)
[PASS] T26-purge-safety (6077ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (75478ms)
[PASS] T29-recovery-after-crash (17592ms)
[PASS] T32-undo-inventory-owner-not-requester (21486ms)
[PASS] T31-version-subcommand (108ms)
[PASS] T30-multiblock-partner-capture (14871ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (48170ms)
       dig failed at 342,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 101, 'ok': False, 'error': 'Digging aborted'}}
[PASS] T34-payload-format-coexistence (46ms)
[PASS] T35-burst-no-loss-and-ordering (36151ms)
[PASS] T36-concurrent-actors-attribution (32969ms)
[PASS] T37-perf-counters-reconcile (536ms)
       queue depth at stop=0 peak=2461 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (74858ms)
[PASS] T39-db-unavailable-spill-and-replay (169797ms)
[PASS] T40-worker-exception-spill-and-replay (75001ms)
[PASS] T41-disk-full-fails-visibly (85697ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92124ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #11 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #11 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #12 ROLLBACK RUNNING plan=27642 applied=0 centre=True
       [resume] op=12 plan=27642 applied=768 pending=26874
       [coverage] region events=27648 plan rows=27642 uncovered=6 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 32300, 'seq': 28287, 'time': 1796161198766, 'x': 703, 'y': -59, 'z': 760, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 42090, 'seq': 38077, 'time': 1796161199035, 'x': 716, 'y': -59, 'z': 705, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 42451, 'seq': 38438, 'time': 1796161199048, 'x': 716, 'y': -59, 'z': 706, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 45496, 'seq': 41483, 'time': 1796161199149, 'x': 706, 'y': -59, 'z': 713, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 50264, 'seq': 46251, 'time': 1796161199243, 'x': 705, 'y': -59, 'z': 711, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 51663, 'seq': 47650, 'time': 1796161199274, 'x': 706, 'y': -59, 'z': 714, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
[FAIL] T49-resume-after-crash (103636ms)
       the rollback plan must cover every logged edit in the region; uncovered rows: [{'id': 32300, 'seq': 28287, 'time': 1796161198766, 'x': 703, 'y': -59, 'z': 760, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 42090, 'seq': 38077, 'time': 1796161199035, 'x': 716, 'y': -59, 'z': 705, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 42451, 'seq': 38438, 'time': 1796161199048, 'x': 716, 'y': -59, 'z': 706, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 45496, 'seq': 41483, 'time': 1796161199149, 'x': 706, 'y': -59, 'z': 713, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 50264, 'seq': 46251, 'time': 1796161199243, 'x': 705, 'y': -59, 'z': 711, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 51663, 'seq': 47650, 'time': 1796161199274, 'x': 706, 'y': -59, 'z': 714, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}]: expected 0, got 6
[FAIL] T50-resume-idempotent (63ms)
       T49 must have completed a resume for this test to mean anything
[FAIL] T51-resume-refuses-conflict (20450ms)
       need a large edit to interrupt, got 0 logged blocks
------------------------------------------------------------------------
41/45 passed, 4 failed, 0 not run in 1016.4s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T33 T49 T50 T51
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (60279ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=26873 applied=512 pending=26361
       [coverage] region events=27648 plan rows=26873 uncovered=775 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 32300, 'seq': 28287, 'time': 1796161198766, 'x': 703, 'y': -59, 'z': 760, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 42090, 'seq': 38077, 'time': 1796161199035, 'x': 716, 'y': -59, 'z': 705, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 42320, 'seq': 38307, 'time': 1796161199043, 'x': 748, 'y': -59, 'z': 748, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 42451, 'seq': 38438, 'time': 1796161199048, 'x': 716, 'y': -59, 'z': 706, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 45496, 'seq': 41483, 'time': 1796161199149, 'x': 706, 'y': -59, 'z': 713, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 50264, 'seq': 46251, 'time': 1796161199243, 'x': 705, 'y': -59, 'z': 711, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 51663, 'seq': 47650, 'time': 1796161199274, 'x': 706, 'y': -59, 'z': 714, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 56303, 'seq': 52290, 'time': 1796161199367, 'x': 781, 'y': -57, 'z': 706, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 56304, 'seq': 52291, 'time': 1796161199367, 'x': 783, 'y': -59, 'z': 711, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 56305, 'seq': 52292, 'time': 1796161199367, 'x': 786, 'y': -59, 'z': 746, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 56306, 'seq': 52293, 'time': 1796161199367, 'x': 788, 'y': -58, 'z': 706, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 56307, 'seq': 52294, 'time': 1796161199367, 'x': 783, 'y': -57, 'z': 751, 'category': 0, 'action': 0, 'reverted': 1, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
[FAIL] T49-resume-after-crash (97313ms)
       the rollback plan must cover every logged edit in the region; uncovered rows: [{'id': 32300, 'seq': 28287, 'time': 1796161198766, 'x': 703, 'y': -59, 'z': 760, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 42090, 'seq': 38077, 'time': 1796161199035, 'x': 716, 'y': -59, 'z': 705, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 42320, 'seq': 38307, 'time': 1796161199043, 'x': 748, 'y': -59, 'z': 748, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 42451, 'seq': 38438, 'time': 1796161199048, 'x': 716, 'y': -59, 'z': 706, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 45496, 'seq': 41483, 'time': 1796161199149, 'x': 706, 'y': -59, 'z': 713, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}, {'id': 50264, 'seq': 46251, 'time': 1796161199243, 'x': 705, 'y': -59, 'z': 711, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}]: expected 0, got 775
[FAIL] T50-resume-idempotent (44ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 ROLLBACK INTERRUPTED plan=26873 applied=512 centre=True
       [crash] newest op #14 ROLLBACK INTERRUPTED plan=26873 applied=512 centre=True
       [coverage] region events=27648 plan rows=27645 uncovered=3 distinct positions=27648 expected volume=27648
       [coverage] uncovered {'id': 66467, 'seq': 62454, 'time': 1796161479819, 'x': 1266, 'y': -59, 'z': 1211, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 66577, 'seq': 62564, 'time': 1796161479830, 'x': 1266, 'y': -59, 'z': 1212, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [coverage] uncovered {'id': 77705, 'seq': 73692, 'time': 1796161480150, 'x': 1224, 'y': -59, 'z': 1238, 'category': 0, 'action': 0, 'reverted': 0, 'cause': 'worldedit', 'op': -1, 'actor': 'TestBot'}
       [cmd] no answer to '/chronicle resume 15 #confirm' (attempt 1/3); retrying
       [cmd] no answer to '/chronicle resume 15 #confirm' (attempt 2/3); retrying
       [cmd] no answer to '/chronicle resume 15 #confirm' (attempt 3/3); retrying
       [conflict] resume replies: []
[FAIL] T51-resume-refuses-conflict (130763ms)
       a conflicting position must refuse the resume with an explanation. replies: [] operations: #15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796159696539 w:world r:104 a:[block]'; #14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796159598418 w:world r:104 a:[block]'; #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796161187015 w:world r:24 a:[block]'; #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796159420597 w:world r:104 a:[block]'; #11 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796160512700 w:world r:12 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'
------------------------------------------------------------------------
2/5 passed, 3 failed, 0 not run in 288.4s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Plugin attachment

```
[21:24:01 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:24:04 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3805ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:24:17 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:24:20 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@600e3192]
[21:24:20 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:24:20 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:24:20 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:24:33 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:24:33 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[21:24:33 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[21:24:34 INFO]: [Chronicle] WorldEdit integration attached.
[21:24:34 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 779ms (backend=mysql, server-id=server-1, locale=en_US)
[21:26:39 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:26:42 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[21:28:30] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:41:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:44:15] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:45:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:46:11] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
[21:46:24] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
[21:46:34] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:38:46] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 4 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:38:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:38:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 5 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:38:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:38:48] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:38:49] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[21:39:17] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:39:17] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:39:17] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:39:17] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:39:21] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 5e142813-5f6d-4c3c-b8d8-b362876b4a94, mapped to Pig['Pig'/15, uuid='5e142813-5f6d-4c3c-b8d8-b362876b4a94', l='ServerLevel[world]', x=27011.35, y=-60.00, z=982.65, cpos=[1688, 61], tl=128, v=true], can't add Pig['Pig'/32, uuid='5e142813-5f6d-4c3c-b8d8-b362876b4a94', l='ServerLevel[world]', x=27002.83, y=-60.00, z=973.83, cpos=[1687, 60], tl=961, v=false]
[21:39:21] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: d8da3f49-3a49-4f84-ac4c-d5eb6754322a, mapped to Chicken['Chicken'/33, uuid='d8da3f49-3a49-4f84-ac4c-d5eb6754322a', l='ServerLevel[world]', x=27071.88, y=-60.00, z=1051.49, cpos=[1691, 65], tl=1146, v=true], can't add Chicken['Chicken'/35, uuid='d8da3f49-3a49-4f84-ac4c-d5eb6754322a', l='ServerLevel[world]', x=27075.89, y=-60.00, z=1051.20, cpos=[1692, 65], tl=528, v=false]
[21:39:21] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: cce5b155-a33f-4574-982d-36fd96f73b3a, mapped to Chicken['Chicken'/48, uuid='cce5b155-a33f-4574-982d-36fd96f73b3a', l='ServerLevel[world]', x=27981.45, y=-60.00, z=982.97, cpos=[1748, 61], tl=459, v=true], can't add Chicken['Chicken'/50, uuid='cce5b155-a33f-4574-982d-36fd96f73b3a', l='ServerLevel[world]', x=27984.13, y=-60.00, z=984.38, cpos=[1749, 61], tl=128, v=false]
[21:39:21] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 67c7ac18-f2e5-4d36-80ff-c2d6d1581322, mapped to Sheep['Sheep'/40, uuid='67c7ac18-f2e5-4d36-80ff-c2d6d1581322', l='ServerLevel[world]', x=27986.97, y=-60.00, z=997.38, cpos=[1749, 62], tl=128, v=true], can't add Sheep['Sheep'/52, uuid='67c7ac18-f2e5-4d36-80ff-c2d6d1581322', l='ServerLevel[world]', x=27984.00, y=-60.00, z=994.99, cpos=[1748, 62], tl=209, v=false]
[21:41:12] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:41:12] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:41:12] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:41:12] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:41:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:44:10] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:44:10] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:44:10] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:44:10] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:44:15] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:45:46] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:45:46] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:45:46] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:45:46] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:45:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:46:21] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 9611ms or 192 ticks behind
[21:46:43] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 6757ms or 135 ticks behind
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
[PASS] T01-block-place-capture (7067ms)
[PASS] T02-block-break-capture (2713ms)
[PASS] T03-blockstate-fidelity (4628ms)
[PASS] T04-rollback-basic (10637ms)
[PASS] T05-restore-basic (6539ms)
[PASS] T07-conflict-skip-policy (11347ms)
[PASS] T08-container-transactions (7521ms)
[PASS] T09-lookup-filters (38ms)
[PASS] T10-undo-journal (17112ms)
[PASS] T11-sign-text (4724ms)
[PASS] T12-multiblock-door (3621ms)
[PASS] T13-integrity-verify (3085ms)
[PASS] T14-checkpoint-roundtrip (15974ms)
[PASS] T15-permission-separation (3327ms)
[PASS] T16-dashboard-security (33ms)
[PASS] T17-i18n-completeness (40ms)
[PASS] T18-italian-locale-live (3673ms)
[PASS] T19-inventory-restore (2179ms)
[PASS] T21-multi-click-no-double-count (5164ms)
[PASS] T22-worldedit-integration (16310ms)
[PASS] T24-hash-chain-tamper-detection (9694ms)
[PASS] T25-overwrite-permission-gate (3806ms)
[PASS] T26-purge-safety (6077ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (75478ms)
[PASS] T29-recovery-after-crash (17592ms)
[PASS] T32-undo-inventory-owner-not-requester (21486ms)
[PASS] T31-version-subcommand (108ms)
[PASS] T30-multiblock-partner-capture (14871ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (48170ms)
[PASS] T34-payload-format-coexistence (46ms)
[PASS] T35-burst-no-loss-and-ordering (36151ms)
[PASS] T36-concurrent-actors-attribution (32969ms)
[PASS] T37-perf-counters-reconcile (536ms)
[PASS] T38-shutdown-under-load-durability (74858ms)
[PASS] T39-db-unavailable-spill-and-replay (169797ms)
[PASS] T40-worker-exception-spill-and-replay (75001ms)
[PASS] T41-disk-full-fails-visibly (85697ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92124ms)
[FAIL] T49-resume-after-crash (103636ms)
[FAIL] T50-resume-idempotent (63ms)
[FAIL] T51-resume-refuses-conflict (20450ms)
retrying failed tests: T33 T49 T50 T51
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (60279ms)
[FAIL] T49-resume-after-crash (97313ms)
[FAIL] T50-resume-idempotent (44ms)
[FAIL] T51-resume-refuses-conflict (130763ms)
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
