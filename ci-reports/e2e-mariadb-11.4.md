# Database end-to-end world evidence

Run: 46937605011  Commit: 4dd8620efe75210032909a66fa495e7b4dffd9bd
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6770ms)
[PASS] T02-block-break-capture (2730ms)
[PASS] T03-blockstate-fidelity (4561ms)
[PASS] T04-rollback-basic (10618ms)
[PASS] T05-restore-basic (6538ms)
[PASS] T07-conflict-skip-policy (11327ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19344ms)
[PASS] T08-container-transactions (5954ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17130ms)
[PASS] T11-sign-text (4665ms)
[PASS] T12-multiblock-door (3585ms)
[PASS] T13-integrity-verify (3074ms)
[PASS] T14-checkpoint-roundtrip (15957ms)
[PASS] T15-permission-separation (3300ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3636ms)
[PASS] T19-inventory-restore (2178ms)
[PASS] T21-multi-click-no-double-count (5171ms)
[PASS] T22-worldedit-integration (16485ms)
[PASS] T24-hash-chain-tamper-detection (9722ms)
[PASS] T25-overwrite-permission-gate (3795ms)
[PASS] T26-purge-safety (6071ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (64320ms)
[PASS] T29-recovery-after-crash (13735ms)
[PASS] T32-undo-inventory-owner-not-requester (21432ms)
[PASS] T31-version-subcommand (99ms)
[FAIL] T30-multiblock-partner-capture (82127ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 117, 'ok': True}}
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (78358ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 170, 'ok': False, 'error': 'Digging aborted'}}
[PASS] T34-payload-format-coexistence (42ms)
[PASS] T35-burst-no-loss-and-ordering (35903ms)
[PASS] T36-concurrent-actors-attribution (32608ms)
[PASS] T37-perf-counters-reconcile (551ms)
       queue depth at stop=0 peak=3005 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62403ms)
[PASS] T39-db-unavailable-spill-and-replay (160137ms)
[PASS] T40-worker-exception-spill-and-replay (64849ms)
[PASS] T41-disk-full-fails-visibly (68784ms)
[PASS] T42-sequence-monotonic-across-spill-replay (72835ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #11 UNDO COMPLETED plan=1 applied=1 centre=True
       [resume] op=12 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32506, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 12544/27648 processed, 12544 applied, 0 skipped.', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (150145ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.']
[PASS] T50-resume-idempotent (17109ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87802 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (173895ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0'}
[PASS] T53-unloaded-chunks-during-operation (78427ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
[FAIL] T54-concurrent-rollback-requests (58000ms)
       each block may be rolled back at most once: applied 9216 across 2 operations for a volume of 4608
       [flood] round 1: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=5144 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=5270 overflow=0 in_flight=0
       [flood] 13824 blocks in 79.5s; peak=5270 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.082 us/event over 29194 samples
[PASS] T55-api-flood-backpressure (87334ms)
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 3 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=21 applied=16 skipped=19 plan=35
[PASS] T56-unsupported-recovery-is-refused (49119ms)
------------------------------------------------------------------------
48/51 passed, 3 failed, 0 not run in 1537.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T30 T33 T54
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T30-multiblock-partner-capture (13255ms)
       both door halves must be recorded, not just the broken one: expected [-59, -58], got [-62, -61, -59, -58]
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (277407ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 382, 'ok': False, 'error': 'no block'}}
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=22 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=23 state=COMPLETED applied=4608 skipped=0 conflicts=0
[FAIL] T54-concurrent-rollback-requests (52287ms)
       each block may be rolled back at most once: applied 9216 across 2 operations for a volume of 4608
------------------------------------------------------------------------
0/3 passed, 3 failed, 0 not run in 343.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[18:16:49 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[18:16:51 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2325ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:17:00 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[18:17:02 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d594c36]
[18:17:02 INFO]: [WorldEdit] Default configuration file written: config.yml
[18:17:02 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:17:02 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[18:17:10 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:17:11 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[18:17:11 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[18:17:11 INFO]: [Chronicle] WorldEdit integration attached.
[18:17:11 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 714ms (backend=mysql, server-id=server-1, locale=en_US)
[18:19:33 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[18:19:36 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[18:21:14] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:34:03] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:35:11] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[18:35:31] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[18:36:54] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:38:25] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:32:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:32:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:32:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:32:12] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:32:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:32:13] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[18:32:16] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[18:32:36] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[18:32:36] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[18:32:36] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[18:32:36] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[18:32:38] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: e20ab5bf-c236-4f60-a4aa-1ed778571c33, mapped to Horse['Horse'/54, uuid='e20ab5bf-c236-4f60-a4aa-1ed778571c33', l='ServerLevel[world]', x=372.89, y=-60.00, z=314.41, cpos=[23, 19], tl=9037, v=true], can't add Horse['Horse'/55, uuid='e20ab5bf-c236-4f60-a4aa-1ed778571c33', l='ServerLevel[world]', x=366.70, y=-60.00, z=312.16, cpos=[22, 19], tl=8259, v=false]
[18:32:39] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 3e126e27-0e65-4b9c-b5b8-5e7d38ae1e0c, mapped to Slime['Slime'/119, uuid='3e126e27-0e65-4b9c-b5b8-5e7d38ae1e0c', l='ServerLevel[world]', x=27009.95, y=-60.00, z=1070.22, cpos=[1688, 66], tl=766, v=true], can't add Slime['Slime'/161, uuid='3e126e27-0e65-4b9c-b5b8-5e7d38ae1e0c', l='ServerLevel[world]', x=27006.11, y=-60.00, z=1078.09, cpos=[1687, 67], tl=1470, v=false]
[18:34:00] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[18:34:00] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[18:34:00] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[18:34:00] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[18:34:03] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:35:19] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 7624ms or 152 ticks behind
[18:35:38] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4805ms or 96 ticks behind
[18:36:51] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[18:36:51] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[18:36:51] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[18:36:51] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[18:36:54] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:38:33] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 7554ms or 151 ticks behind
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
[PASS] T01-block-place-capture (6770ms)
[PASS] T02-block-break-capture (2730ms)
[PASS] T03-blockstate-fidelity (4561ms)
[PASS] T04-rollback-basic (10618ms)
[PASS] T05-restore-basic (6538ms)
[PASS] T07-conflict-skip-policy (11327ms)
[PASS] T52-conflict-skip-is-reported (19344ms)
[PASS] T08-container-transactions (5954ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17130ms)
[PASS] T11-sign-text (4665ms)
[PASS] T12-multiblock-door (3585ms)
[PASS] T13-integrity-verify (3074ms)
[PASS] T14-checkpoint-roundtrip (15957ms)
[PASS] T15-permission-separation (3300ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3636ms)
[PASS] T19-inventory-restore (2178ms)
[PASS] T21-multi-click-no-double-count (5171ms)
[PASS] T22-worldedit-integration (16485ms)
[PASS] T24-hash-chain-tamper-detection (9722ms)
[PASS] T25-overwrite-permission-gate (3795ms)
[PASS] T26-purge-safety (6071ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (64320ms)
[PASS] T29-recovery-after-crash (13735ms)
[PASS] T32-undo-inventory-owner-not-requester (21432ms)
[PASS] T31-version-subcommand (99ms)
[FAIL] T30-multiblock-partner-capture (82127ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (78358ms)
[PASS] T34-payload-format-coexistence (42ms)
[PASS] T35-burst-no-loss-and-ordering (35903ms)
[PASS] T36-concurrent-actors-attribution (32608ms)
[PASS] T37-perf-counters-reconcile (551ms)
[PASS] T38-shutdown-under-load-durability (62403ms)
[PASS] T39-db-unavailable-spill-and-replay (160137ms)
[PASS] T40-worker-exception-spill-and-replay (64849ms)
[PASS] T41-disk-full-fails-visibly (68784ms)
[PASS] T42-sequence-monotonic-across-spill-replay (72835ms)
[PASS] T49-resume-after-crash (150145ms)
[PASS] T50-resume-idempotent (17109ms)
[PASS] T51-resume-refuses-conflict (173895ms)
[PASS] T53-unloaded-chunks-during-operation (78427ms)
[FAIL] T54-concurrent-rollback-requests (58000ms)
[PASS] T55-api-flood-backpressure (87334ms)
[PASS] T56-unsupported-recovery-is-refused (49119ms)
retrying failed tests: T30 T33 T54
[FAIL] T30-multiblock-partner-capture (13255ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (277407ms)
[FAIL] T54-concurrent-rollback-requests (52287ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 44,
  "failed": [
    "T30-multiblock-partner-capture",
    "T33-nondefault-blockstate-fidelity-and-rollback",
    "T54-concurrent-rollback-requests"
  ],
  "jar_sha256": [
    "0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a"
  ]
}
```
