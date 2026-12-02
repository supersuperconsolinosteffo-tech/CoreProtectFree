# Database end-to-end world evidence

Run: 46929537554  Commit: 48c299a3e025fd5d5411df9c9ef8d1c5815e9ec3
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6473ms)
[PASS] T02-block-break-capture (2683ms)
[PASS] T03-blockstate-fidelity (4481ms)
[PASS] T04-rollback-basic (10848ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (11267ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19471ms)
[PASS] T08-container-transactions (5928ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (17096ms)
[PASS] T11-sign-text (4608ms)
[PASS] T12-multiblock-door (3484ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3271ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3576ms)
[PASS] T19-inventory-restore (2152ms)
[PASS] T21-multi-click-no-double-count (5169ms)
[PASS] T22-worldedit-integration (18662ms)
[PASS] T24-hash-chain-tamper-detection (9628ms)
[PASS] T25-overwrite-permission-gate (3771ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (55920ms)
[PASS] T29-recovery-after-crash (10828ms)
[PASS] T32-undo-inventory-owner-not-requester (21369ms)
[PASS] T31-version-subcommand (64ms)
[FAIL] T30-multiblock-partner-capture (46086ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 78, 'ok': False, 'error': 'no block'}}
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (57035ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 132, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35679ms)
[PASS] T36-concurrent-actors-attribution (32434ms)
[PASS] T37-perf-counters-reconcile (508ms)
       queue depth at stop=0 peak=2955 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55572ms)
[PASS] T39-db-unavailable-spill-and-replay (153025ms)
[PASS] T40-worker-exception-spill-and-replay (58000ms)
[PASS] T41-disk-full-fails-visibly (62231ms)
[PASS] T42-sequence-monotonic-across-spill-replay (69421ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #11 UNDO COMPLETED plan=1 applied=1 centre=True
       [resume] op=12 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32506, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (163598ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.']
[PASS] T50-resume-idempotent (17079ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87802 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.']
[PASS] T51-resume-refuses-conflict (181876ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
[FAIL] T53-unloaded-chunks-during-operation (54043ms)
       the rollback must create an operation; reply: [Chronicle] Planning rollback...
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
[FAIL] T54-concurrent-rollback-requests (39087ms)
       at least one operation must be journalled
       [flood] round 1: queue=0 peak=4108 overflow=0 in_flight=0
       [we-b] //set gave no completion reply (attempt 1/3): []
       [flood] round 2: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=6021 overflow=0 in_flight=0
       [flood] 13824 blocks in 101.6s; peak=6021 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.547 us/event over 27987 samples
[PASS] T55-api-flood-backpressure (109044ms)
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 6 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
[PASS] T56-unsupported-recovery-is-refused (30825ms)
------------------------------------------------------------------------
47/51 passed, 4 failed, 0 not run in 1420.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T30 T33 T53 T54
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T30-multiblock-partner-capture (23592ms)
       both door halves must be recorded, not just the broken one: expected [-59, -58], got [-62, -61, -59, -58]
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (117698ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 232, 'ok': False, 'error': 'no block'}}
       [unload] rollback reply: [Chronicle] Planning rollback...
[FAIL] T53-unloaded-chunks-during-operation (53430ms)
       the rollback must create an operation; reply: [Chronicle] Planning rollback...
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
[FAIL] T54-concurrent-rollback-requests (42544ms)
       at least one operation must be journalled
------------------------------------------------------------------------
0/4 passed, 4 failed, 0 not run in 237.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[16:54:31 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:54:33 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1924ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:54:38 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:54:40 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@45286b6f]
[16:54:40 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:54:40 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:54:40 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:54:46 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:54:46 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[16:54:46 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:54:46 INFO]: [Chronicle] WorldEdit integration attached.
[16:54:46 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 549ms (backend=mysql, server-id=server-1, locale=en_US)
[16:57:08 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:57:11 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[16:58:42] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:09:49] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:11:21] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[17:11:41] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[17:12:48] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:14:43] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:08:09] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:08:10] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:08:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:08:12] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:08:12] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:08:14] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:08:16] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[17:08:33] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:08:33] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:08:33] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:08:33] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:09:47] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:09:47] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:09:47] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:09:47] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:09:49] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:11:24] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3178ms or 63 ticks behind
[17:11:45] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3372ms or 67 ticks behind
[17:12:46] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:12:46] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:12:46] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:12:46] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:12:48] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:14:46] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3167ms or 63 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 16:54 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6473ms)
[PASS] T02-block-break-capture (2683ms)
[PASS] T03-blockstate-fidelity (4481ms)
[PASS] T04-rollback-basic (10848ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (11267ms)
[PASS] T52-conflict-skip-is-reported (19471ms)
[PASS] T08-container-transactions (5928ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (17096ms)
[PASS] T11-sign-text (4608ms)
[PASS] T12-multiblock-door (3484ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3271ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3576ms)
[PASS] T19-inventory-restore (2152ms)
[PASS] T21-multi-click-no-double-count (5169ms)
[PASS] T22-worldedit-integration (18662ms)
[PASS] T24-hash-chain-tamper-detection (9628ms)
[PASS] T25-overwrite-permission-gate (3771ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (55920ms)
[PASS] T29-recovery-after-crash (10828ms)
[PASS] T32-undo-inventory-owner-not-requester (21369ms)
[PASS] T31-version-subcommand (64ms)
[FAIL] T30-multiblock-partner-capture (46086ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (57035ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35679ms)
[PASS] T36-concurrent-actors-attribution (32434ms)
[PASS] T37-perf-counters-reconcile (508ms)
[PASS] T38-shutdown-under-load-durability (55572ms)
[PASS] T39-db-unavailable-spill-and-replay (153025ms)
[PASS] T40-worker-exception-spill-and-replay (58000ms)
[PASS] T41-disk-full-fails-visibly (62231ms)
[PASS] T42-sequence-monotonic-across-spill-replay (69421ms)
[PASS] T49-resume-after-crash (163598ms)
[PASS] T50-resume-idempotent (17079ms)
[PASS] T51-resume-refuses-conflict (181876ms)
[FAIL] T53-unloaded-chunks-during-operation (54043ms)
[FAIL] T54-concurrent-rollback-requests (39087ms)
[PASS] T55-api-flood-backpressure (109044ms)
[PASS] T56-unsupported-recovery-is-refused (30825ms)
retrying failed tests: T30 T33 T53 T54
[FAIL] T30-multiblock-partner-capture (23592ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (117698ms)
[FAIL] T53-unloaded-chunks-during-operation (53430ms)
[FAIL] T54-concurrent-rollback-requests (42544ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 43,
  "failed": [
    "T30-multiblock-partner-capture",
    "T33-nondefault-blockstate-fidelity-and-rollback",
    "T53-unloaded-chunks-during-operation",
    "T54-concurrent-rollback-requests"
  ],
  "jar_sha256": [
    "39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525"
  ]
}
```
