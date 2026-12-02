# Database end-to-end world evidence

Run: 46924347864  Commit: 0387bebee39615bb6e8400ce3fa7e0378af5270a
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6840ms)
[PASS] T02-block-break-capture (2739ms)
[PASS] T03-blockstate-fidelity (4521ms)
[PASS] T04-rollback-basic (10580ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11316ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19282ms)
[PASS] T08-container-transactions (5982ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17122ms)
[PASS] T11-sign-text (4698ms)
[PASS] T12-multiblock-door (3573ms)
[PASS] T13-integrity-verify (3064ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3294ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2178ms)
[PASS] T21-multi-click-no-double-count (5217ms)
[PASS] T22-worldedit-integration (17721ms)
[PASS] T24-hash-chain-tamper-detection (9675ms)
[PASS] T25-overwrite-permission-gate (3793ms)
[PASS] T26-purge-safety (6065ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (64167ms)
[PASS] T29-recovery-after-crash (17443ms)
[PASS] T32-undo-inventory-owner-not-requester (27761ms)
[PASS] T31-version-subcommand (91ms)
[PASS] T30-multiblock-partner-capture (15711ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (59912ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 109, 'ok': True}}
[PASS] T34-payload-format-coexistence (41ms)
[PASS] T35-burst-no-loss-and-ordering (35929ms)
[PASS] T36-concurrent-actors-attribution (34588ms)
[PASS] T37-perf-counters-reconcile (557ms)
       queue depth at stop=0 peak=2889 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62835ms)
[PASS] T39-db-unavailable-spill-and-replay (161961ms)
[PASS] T40-worker-exception-spill-and-replay (64680ms)
[PASS] T41-disk-full-fails-visibly (69243ms)
[PASS] T42-sequence-monotonic-across-spill-replay (72435ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #13 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [resume] op=13 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32508, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (161701ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17107ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87804 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (182769ms)
------------------------------------------------------------------------
45/46 passed, 1 failed, 0 not run in 1214.8s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T33
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (158337ms)
------------------------------------------------------------------------
1/1 passed, 0 failed, 0 not run in 158.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Plugin attachment

```
[16:20:16 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:20:18 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2230ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:20:26 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[16:20:29 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d594c36]
[16:20:29 INFO]: [WorldEdit] Default configuration file written: config.yml
[16:20:29 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:20:29 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[16:20:37 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:20:37 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[16:20:37 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:20:37 INFO]: [Chronicle] WorldEdit integration attached.
[16:20:37 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 755ms (backend=mysql, server-id=server-1, locale=en_US)
[16:22:59 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:23:02 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[16:24:40] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:36:21] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:37:38] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[16:37:59] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[16:39:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:41:01] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[16:34:32] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[16:34:53] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[16:34:53] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[16:34:53] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[16:34:53] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[16:34:54] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 0d0d2e4e-ce2d-4c77-a696-e94f8a13df6d, mapped to Chicken['Chicken'/2, uuid='0d0d2e4e-ce2d-4c77-a696-e94f8a13df6d', l='ServerLevel[world]', x=13.93, y=-60.00, z=20.93, cpos=[0, 1], tl=7668, v=true], can't add Chicken['Chicken'/4, uuid='0d0d2e4e-ce2d-4c77-a696-e94f8a13df6d', l='ServerLevel[world]', x=22.13, y=-60.00, z=29.13, cpos=[1, 1], tl=6810, v=false]
[16:34:54] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: be505e15-bdad-4a12-b983-84be2cf1be8f, mapped to Chicken['Chicken'/3, uuid='be505e15-bdad-4a12-b983-84be2cf1be8f', l='ServerLevel[world]', x=29.87, y=-60.00, z=31.79, cpos=[1, 1], tl=6810, v=true], can't add Chicken['Chicken'/9, uuid='be505e15-bdad-4a12-b983-84be2cf1be8f', l='ServerLevel[world]', x=32.06, y=-60.00, z=28.95, cpos=[2, 1], tl=6857, v=false]
[16:35:04] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 8af3d034-df71-437b-a37c-10c8738608a7, mapped to Slime['Slime'/132, uuid='8af3d034-df71-437b-a37c-10c8738608a7', l='ServerLevel[world]', x=27013.95, y=-60.00, z=1085.10, cpos=[1688, 67], tl=458, v=true], can't add Slime['Slime'/229, uuid='8af3d034-df71-437b-a37c-10c8738608a7', l='ServerLevel[world]', x=27011.98, y=-60.00, z=1088.29, cpos=[1688, 68], tl=1078, v=false]
[16:35:04] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 1b638140-a480-4800-a6d8-c86331ca2e9f, mapped to Slime['Slime'/223, uuid='1b638140-a480-4800-a6d8-c86331ca2e9f', l='ServerLevel[world]', x=27026.30, y=-60.00, z=1100.98, cpos=[1689, 68], tl=1808, v=true], can't add Slime['Slime'/230, uuid='1b638140-a480-4800-a6d8-c86331ca2e9f', l='ServerLevel[world]', x=27022.06, y=-60.00, z=1100.04, cpos=[1688, 68], tl=1190, v=false]
[16:36:18] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[16:36:18] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[16:36:18] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[16:36:18] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[16:36:21] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:37:48] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8911ms or 178 ticks behind
[16:38:07] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4948ms or 98 ticks behind
[16:39:21] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[16:39:21] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[16:39:21] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[16:39:21] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[16:39:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:41:10] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 8879ms or 177 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 16:19 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6840ms)
[PASS] T02-block-break-capture (2739ms)
[PASS] T03-blockstate-fidelity (4521ms)
[PASS] T04-rollback-basic (10580ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11316ms)
[PASS] T52-conflict-skip-is-reported (19282ms)
[PASS] T08-container-transactions (5982ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17122ms)
[PASS] T11-sign-text (4698ms)
[PASS] T12-multiblock-door (3573ms)
[PASS] T13-integrity-verify (3064ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3294ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2178ms)
[PASS] T21-multi-click-no-double-count (5217ms)
[PASS] T22-worldedit-integration (17721ms)
[PASS] T24-hash-chain-tamper-detection (9675ms)
[PASS] T25-overwrite-permission-gate (3793ms)
[PASS] T26-purge-safety (6065ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (64167ms)
[PASS] T29-recovery-after-crash (17443ms)
[PASS] T32-undo-inventory-owner-not-requester (27761ms)
[PASS] T31-version-subcommand (91ms)
[PASS] T30-multiblock-partner-capture (15711ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (59912ms)
[PASS] T34-payload-format-coexistence (41ms)
[PASS] T35-burst-no-loss-and-ordering (35929ms)
[PASS] T36-concurrent-actors-attribution (34588ms)
[PASS] T37-perf-counters-reconcile (557ms)
[PASS] T38-shutdown-under-load-durability (62835ms)
[PASS] T39-db-unavailable-spill-and-replay (161961ms)
[PASS] T40-worker-exception-spill-and-replay (64680ms)
[PASS] T41-disk-full-fails-visibly (69243ms)
[PASS] T42-sequence-monotonic-across-spill-replay (72435ms)
[PASS] T49-resume-after-crash (161701ms)
[PASS] T50-resume-idempotent (17107ms)
[PASS] T51-resume-refuses-conflict (182769ms)
retrying failed tests: T33
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (158337ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 43,
  "failed": [],
  "jar_sha256": [
    "39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525"
  ]
}
```
