# Database end-to-end world evidence

Run: 47006207928  Commit: 6fde61f2801ad6c32b24008d85e16740cbc55c1b
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12879ms)
[PASS] T02-block-break-capture (2993ms)
[PASS] T03-blockstate-fidelity (4509ms)
[PASS] T04-rollback-basic (11096ms)
[PASS] T05-restore-basic (6539ms)
[PASS] T07-conflict-skip-policy (11296ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19219ms)
[PASS] T08-container-transactions (6927ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (17100ms)
[PASS] T11-sign-text (4643ms)
[PASS] T12-multiblock-door (3534ms)
[PASS] T13-integrity-verify (3057ms)
[PASS] T14-checkpoint-roundtrip (15926ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3592ms)
[PASS] T19-inventory-restore (2158ms)
[PASS] T21-multi-click-no-double-count (5180ms)
[PASS] T22-worldedit-integration (17710ms)
[PASS] T24-hash-chain-tamper-detection (9638ms)
[PASS] T25-overwrite-permission-gate (3803ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (59285ms)
[PASS] T29-recovery-after-crash (17192ms)
[PASS] T32-undo-inventory-owner-not-requester (28730ms)
[PASS] T31-version-subcommand (71ms)
[FAIL] T30-multiblock-partner-capture (75243ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 79, 'ok': False, 'error': 'Digging aborted'}}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57974ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35976ms)
[PASS] T36-concurrent-actors-attribution (32700ms)
[PASS] T37-perf-counters-reconcile (520ms)
       queue depth at stop=0 peak=2954 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57726ms)
[PASS] T39-db-unavailable-spill-and-replay (158008ms)
[PASS] T40-worker-exception-spill-and-replay (81870ms)
[PASS] T41-disk-full-fails-visibly (84446ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87463ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32510, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (168715ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17092ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87806 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBotB left the game']
[PASS] T51-resume-refuses-conflict (181288ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (82720ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', 'TestBot left the game']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51203ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4391 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4391 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4391 overflow=0 in_flight=0
       [flood] 13824 blocks in 164.2s; peak=4391 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.647 us/event over 26567 samples
[PASS] T55-api-flood-backpressure (165535ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5814 seq=5814 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119198 seq=114695 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=20 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5814 seq=5814 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119198 seq=114695 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5814 seq=5814 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119198 seq=114695 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 20, 'applied': 1}] claim=[]
         op=20 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 8 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=10 skipped=8 plan=18
[PASS] T56-unsupported-recovery-is-refused (97092ms)
------------------------------------------------------------------------
50/51 passed, 1 failed, 0 not run in 1714.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T30
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (14910ms)
------------------------------------------------------------------------
1/1 passed, 0 failed, 0 not run in 14.9s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[00:49:08 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[00:49:10 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1998ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:49:17 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[00:49:19 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@5c7945e5]
[00:49:19 INFO]: [WorldEdit] Default configuration file written: config.yml
[00:49:19 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:49:19 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[00:49:25 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:49:26 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[00:49:26 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[00:49:26 INFO]: [Chronicle] WorldEdit integration attached.
[00:49:26 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1318ms (backend=mysql, server-id=server-1, locale=en_US)
[00:51:57 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[00:51:59 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[00:53:33] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:06:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:08:13] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[01:08:33] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[01:09:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:11:34] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:04:56] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:04:56] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:05:00] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:05:00] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:05:02] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:05:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[01:05:04] [RCON Client /127.0.0.1 #34/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[01:05:21] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[01:05:21] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[01:05:21] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[01:05:21] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[01:06:39] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[01:06:39] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[01:06:39] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[01:06:39] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[01:06:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:08:20] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 6572ms or 131 ticks behind
[01:08:40] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4801ms or 96 ticks behind
[01:09:48] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[01:09:48] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[01:09:48] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[01:09:48] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[01:09:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[01:11:41] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 6692ms or 133 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 00:48 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12879ms)
[PASS] T02-block-break-capture (2993ms)
[PASS] T03-blockstate-fidelity (4509ms)
[PASS] T04-rollback-basic (11096ms)
[PASS] T05-restore-basic (6539ms)
[PASS] T07-conflict-skip-policy (11296ms)
[PASS] T52-conflict-skip-is-reported (19219ms)
[PASS] T08-container-transactions (6927ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (17100ms)
[PASS] T11-sign-text (4643ms)
[PASS] T12-multiblock-door (3534ms)
[PASS] T13-integrity-verify (3057ms)
[PASS] T14-checkpoint-roundtrip (15926ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3592ms)
[PASS] T19-inventory-restore (2158ms)
[PASS] T21-multi-click-no-double-count (5180ms)
[PASS] T22-worldedit-integration (17710ms)
[PASS] T24-hash-chain-tamper-detection (9638ms)
[PASS] T25-overwrite-permission-gate (3803ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (59285ms)
[PASS] T29-recovery-after-crash (17192ms)
[PASS] T32-undo-inventory-owner-not-requester (28730ms)
[PASS] T31-version-subcommand (71ms)
[FAIL] T30-multiblock-partner-capture (75243ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57974ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35976ms)
[PASS] T36-concurrent-actors-attribution (32700ms)
[PASS] T37-perf-counters-reconcile (520ms)
[PASS] T38-shutdown-under-load-durability (57726ms)
[PASS] T39-db-unavailable-spill-and-replay (158008ms)
[PASS] T40-worker-exception-spill-and-replay (81870ms)
[PASS] T41-disk-full-fails-visibly (84446ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87463ms)
[PASS] T49-resume-after-crash (168715ms)
[PASS] T50-resume-idempotent (17092ms)
[PASS] T51-resume-refuses-conflict (181288ms)
[PASS] T53-unloaded-chunks-during-operation (82720ms)
[PASS] T54-concurrent-rollback-requests (51203ms)
[PASS] T55-api-flood-backpressure (165535ms)
[PASS] T56-unsupported-recovery-is-refused (97092ms)
retrying failed tests: T30
[PASS] T30-multiblock-partner-capture (14910ms)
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
