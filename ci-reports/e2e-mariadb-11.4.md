# Database end-to-end world evidence

Run: 46933689919  Commit: a5478bacb4f53e7d7b5ce76d6001e524c4518fed
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12790ms)
[PASS] T02-block-break-capture (6440ms)
[PASS] T03-blockstate-fidelity (4470ms)
[PASS] T04-rollback-basic (10551ms)
[PASS] T05-restore-basic (6522ms)
[PASS] T07-conflict-skip-policy (11263ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19201ms)
[PASS] T08-container-transactions (6905ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (17607ms)
[PASS] T11-sign-text (4588ms)
[PASS] T12-multiblock-door (3469ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15911ms)
[PASS] T15-permission-separation (3263ms)
[PASS] T16-dashboard-security (20ms)
[PASS] T17-i18n-completeness (23ms)
[PASS] T18-italian-locale-live (3580ms)
[PASS] T19-inventory-restore (2147ms)
[PASS] T21-multi-click-no-double-count (5135ms)
[PASS] T22-worldedit-integration (16154ms)
[PASS] T24-hash-chain-tamper-detection (9630ms)
[PASS] T25-overwrite-permission-gate (3763ms)
[PASS] T26-purge-safety (6046ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (53429ms)
[PASS] T29-recovery-after-crash (17096ms)
[PASS] T32-undo-inventory-owner-not-requester (24573ms)
[PASS] T31-version-subcommand (59ms)
[PASS] T30-multiblock-partner-capture (14639ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (83807ms)
[PASS] T34-payload-format-coexistence (25ms)
[PASS] T35-burst-no-loss-and-ordering (35655ms)
[PASS] T36-concurrent-actors-attribution (32381ms)
[PASS] T37-perf-counters-reconcile (497ms)
       queue depth at stop=0 peak=2955 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (53402ms)
[PASS] T39-db-unavailable-spill-and-replay (152392ms)
[PASS] T40-worker-exception-spill-and-replay (57878ms)
[PASS] T41-disk-full-fails-visibly (63020ms)
[PASS] T42-sequence-monotonic-across-spill-replay (66321ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32511, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 14080/27648 processed, 14080 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (171558ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17070ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87807 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (183692ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0'}
[FAIL] T53-unloaded-chunks-during-operation (183502ms)
       the whole region must really be rolled back in the world
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] No records matched; nothing to do.']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] No records matched; nothing to do.']
[FAIL] T54-concurrent-rollback-requests (130225ms)
       at least one operation must be journalled
       [flood] round 1: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] 13824 blocks in 94.2s; peak=4607 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (103861ms)
       T55 flood round 3: every acknowledged block must be durable: expected 4608, got 192
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 22 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=19 applied=30 skipped=18 plan=48
[PASS] T56-unsupported-recovery-is-refused (34602ms)
------------------------------------------------------------------------
48/51 passed, 3 failed, 0 not run in 1654.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T53 T54 T55
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=20 {'id': 20, 'state': 'COMPLETED', 'applied': 10944, 'skipped': 2048, 'conflicts': 0, 'summary': 'rollback applied=10944 skipped=2048 conflicts=0'}
[FAIL] T53-unloaded-chunks-during-operation (67493ms)
       every record must be applied after its chunk is loaded on demand: expected 2048, got 10944
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=21 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=22 state=COMPLETED applied=4608 skipped=0 conflicts=0
[FAIL] T54-concurrent-rollback-requests (56013ms)
       each block may be rolled back at most once: applied 9216 across 2 operations for a volume of 4608
       [flood] round 1: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=5641 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=5641 overflow=0 in_flight=0
       [flood] 13824 blocks in 94.2s; peak=5641 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (96148ms)
       T55 flood round 3: every acknowledged block must be durable: expected 4608, got 192
------------------------------------------------------------------------
0/3 passed, 3 failed, 0 not run in 219.7s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Plugin attachment

```
[17:33:33 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:33:34 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1460ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:33:39 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[17:33:41 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@33857853]
[17:33:41 INFO]: [WorldEdit] Default configuration file written: config.yml
[17:33:41 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:33:41 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[17:33:45 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:33:46 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[17:33:46 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[17:33:46 INFO]: [Chronicle] WorldEdit integration attached.
[17:33:46 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 522ms (backend=mysql, server-id=server-1, locale=en_US)
[17:36:18 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[17:36:21 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[17:37:47] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:48:49] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:50:33] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[17:50:54] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[17:51:57] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:53:57] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
[17:47:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:47:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:47:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:47:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:47:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:47:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:47:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[17:47:38] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:47:38] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:47:38] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:47:38] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:48:47] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:48:47] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:48:47] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:48:47] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:48:49] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:50:37] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3649ms or 72 ticks behind
[17:50:58] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3827ms or 76 ticks behind
[17:51:55] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[17:51:55] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[17:51:55] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[17:51:55] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[17:51:57] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:54:01] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3767ms or 75 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 17:33 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12790ms)
[PASS] T02-block-break-capture (6440ms)
[PASS] T03-blockstate-fidelity (4470ms)
[PASS] T04-rollback-basic (10551ms)
[PASS] T05-restore-basic (6522ms)
[PASS] T07-conflict-skip-policy (11263ms)
[PASS] T52-conflict-skip-is-reported (19201ms)
[PASS] T08-container-transactions (6905ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (17607ms)
[PASS] T11-sign-text (4588ms)
[PASS] T12-multiblock-door (3469ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15911ms)
[PASS] T15-permission-separation (3263ms)
[PASS] T16-dashboard-security (20ms)
[PASS] T17-i18n-completeness (23ms)
[PASS] T18-italian-locale-live (3580ms)
[PASS] T19-inventory-restore (2147ms)
[PASS] T21-multi-click-no-double-count (5135ms)
[PASS] T22-worldedit-integration (16154ms)
[PASS] T24-hash-chain-tamper-detection (9630ms)
[PASS] T25-overwrite-permission-gate (3763ms)
[PASS] T26-purge-safety (6046ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (53429ms)
[PASS] T29-recovery-after-crash (17096ms)
[PASS] T32-undo-inventory-owner-not-requester (24573ms)
[PASS] T31-version-subcommand (59ms)
[PASS] T30-multiblock-partner-capture (14639ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (83807ms)
[PASS] T34-payload-format-coexistence (25ms)
[PASS] T35-burst-no-loss-and-ordering (35655ms)
[PASS] T36-concurrent-actors-attribution (32381ms)
[PASS] T37-perf-counters-reconcile (497ms)
[PASS] T38-shutdown-under-load-durability (53402ms)
[PASS] T39-db-unavailable-spill-and-replay (152392ms)
[PASS] T40-worker-exception-spill-and-replay (57878ms)
[PASS] T41-disk-full-fails-visibly (63020ms)
[PASS] T42-sequence-monotonic-across-spill-replay (66321ms)
[PASS] T49-resume-after-crash (171558ms)
[PASS] T50-resume-idempotent (17070ms)
[PASS] T51-resume-refuses-conflict (183692ms)
[FAIL] T53-unloaded-chunks-during-operation (183502ms)
[FAIL] T54-concurrent-rollback-requests (130225ms)
[FAIL] T55-api-flood-backpressure (103861ms)
[PASS] T56-unsupported-recovery-is-refused (34602ms)
retrying failed tests: T53 T54 T55
[FAIL] T53-unloaded-chunks-during-operation (67493ms)
[FAIL] T54-concurrent-rollback-requests (56013ms)
[FAIL] T55-api-flood-backpressure (96148ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 44,
  "failed": [
    "T53-unloaded-chunks-during-operation",
    "T54-concurrent-rollback-requests",
    "T55-api-flood-backpressure"
  ],
  "jar_sha256": [
    "0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a"
  ]
}
```
