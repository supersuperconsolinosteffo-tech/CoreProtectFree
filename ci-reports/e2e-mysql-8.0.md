# Database end-to-end world evidence

Run: 46963905051  Commit: 9ff6b1cbb0e312f067c11a86f4ed218570dd56bd
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12773ms)
[PASS] T02-block-break-capture (7497ms)
[PASS] T03-blockstate-fidelity (10794ms)
[PASS] T04-rollback-basic (10571ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (11271ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19222ms)
[PASS] T08-container-transactions (5914ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (17054ms)
[PASS] T11-sign-text (4606ms)
[PASS] T12-multiblock-door (3519ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15908ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3586ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5170ms)
[PASS] T22-worldedit-integration (16666ms)
[PASS] T24-hash-chain-tamper-detection (9632ms)
[PASS] T25-overwrite-permission-gate (3767ms)
[PASS] T26-purge-safety (6057ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (56105ms)
[PASS] T29-recovery-after-crash (15393ms)
[PASS] T32-undo-inventory-owner-not-requester (21329ms)
[PASS] T31-version-subcommand (72ms)
[FAIL] T30-multiblock-partner-capture (78118ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 66, 'ok': True}}
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (303753ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 136, 'ok': False, 'error': 'Digging aborted'}}
[PASS] T34-payload-format-coexistence (35ms)
[PASS] T35-burst-no-loss-and-ordering (35972ms)
[PASS] T36-concurrent-actors-attribution (32447ms)
[PASS] T37-perf-counters-reconcile (503ms)
       queue depth at stop=0 peak=2884 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57659ms)
[PASS] T39-db-unavailable-spill-and-replay (153143ms)
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
[PASS] T40-worker-exception-spill-and-replay (85938ms)
[PASS] T41-disk-full-fails-visibly (65149ms)
[PASS] T42-sequence-monotonic-across-spill-replay (117200ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #11 UNDO COMPLETED plan=1 applied=1 centre=True
       [resume] op=12 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32503, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (171124ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB was slain by Zombie', 'TestBotB left the game']
[PASS] T50-resume-idempotent (17073ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87799 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (106521ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (80113ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58871ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 1920 blocks
       [flood] round 2: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 10752 blocks
       [flood] round 3: queue=0 peak=10060 overflow=0 in_flight=0
       [flood] 17280 blocks in 79.4s; peak=10060 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (86813ms)
       T55 flood round 2: every acknowledged block must be durable: expected 1920, got 4608
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (97802ms)
       bot B could not reopen the chest: {'id': 40, 'ok': False, 'error': 'no block'}
------------------------------------------------------------------------
46/50 passed, 4 failed, 0 not run in 1822.2s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T30 T33 T55 T56
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T30-multiblock-partner-capture (95850ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 79, 'ok': True}}
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (82809ms)
       dig failed at 342,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 136, 'ok': False, 'error': 'Digging aborted'}}
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=10060 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=10060 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=10060 overflow=0 in_flight=0
       [flood] 13824 blocks in 104.9s; peak=10060 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.465 us/event over 40894 samples
[PASS] T55-api-flood-backpressure (107532ms)
[FAIL] T56-unsupported-recovery-is-refused (6843ms)
       precondition: the deposit must have emptied the owner's stack: expected 0, got 4
------------------------------------------------------------------------
1/4 passed, 3 failed, 0 not run in 293.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
```

## Plugin attachment

```
[20:31:48 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:31:50 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1920ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:31:55 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[20:31:57 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[20:31:57 INFO]: [WorldEdit] Default configuration file written: config.yml
[20:31:57 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:31:57 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[20:32:03 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:32:04 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[20:32:04 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[20:32:04 INFO]: [Chronicle] WorldEdit integration attached.
[20:32:04 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 630ms (backend=mysql, server-id=server-1, locale=en_US)
[20:34:43 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:34:45 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[20:36:15] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:53:28] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:55:06] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[20:55:26] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[20:56:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:57:12] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:50:58] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:50:58] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:51:00] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:51:01] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:51:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:51:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[20:51:07] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[20:51:23] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:51:23] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:51:23] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:51:23] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:53:26] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:53:26] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:53:26] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:53:26] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:53:28] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:55:10] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3570ms or 71 ticks behind
[20:55:30] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3685ms or 73 ticks behind
[20:56:39] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[20:56:39] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[20:56:39] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[20:56:39] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[20:56:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:57:16] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 3385ms or 67 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 20:31 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12773ms)
[PASS] T02-block-break-capture (7497ms)
[PASS] T03-blockstate-fidelity (10794ms)
[PASS] T04-rollback-basic (10571ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (11271ms)
[PASS] T52-conflict-skip-is-reported (19222ms)
[PASS] T08-container-transactions (5914ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (17054ms)
[PASS] T11-sign-text (4606ms)
[PASS] T12-multiblock-door (3519ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15908ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3586ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5170ms)
[PASS] T22-worldedit-integration (16666ms)
[PASS] T24-hash-chain-tamper-detection (9632ms)
[PASS] T25-overwrite-permission-gate (3767ms)
[PASS] T26-purge-safety (6057ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (56105ms)
[PASS] T29-recovery-after-crash (15393ms)
[PASS] T32-undo-inventory-owner-not-requester (21329ms)
[PASS] T31-version-subcommand (72ms)
[FAIL] T30-multiblock-partner-capture (78118ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (303753ms)
[PASS] T34-payload-format-coexistence (35ms)
[PASS] T35-burst-no-loss-and-ordering (35972ms)
[PASS] T36-concurrent-actors-attribution (32447ms)
[PASS] T37-perf-counters-reconcile (503ms)
[PASS] T38-shutdown-under-load-durability (57659ms)
[PASS] T39-db-unavailable-spill-and-replay (153143ms)
[PASS] T40-worker-exception-spill-and-replay (85938ms)
[PASS] T41-disk-full-fails-visibly (65149ms)
[PASS] T42-sequence-monotonic-across-spill-replay (117200ms)
[PASS] T49-resume-after-crash (171124ms)
[PASS] T50-resume-idempotent (17073ms)
[PASS] T51-resume-refuses-conflict (106521ms)
[PASS] T53-unloaded-chunks-during-operation (80113ms)
[PASS] T54-concurrent-rollback-requests (58871ms)
[FAIL] T55-api-flood-backpressure (86813ms)
[FAIL] T56-unsupported-recovery-is-refused (97802ms)
retrying failed tests: T30 T33 T55 T56
[FAIL] T30-multiblock-partner-capture (95850ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (82809ms)
[PASS] T55-api-flood-backpressure (107532ms)
[FAIL] T56-unsupported-recovery-is-refused (6843ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 44,
  "failed": [
    "T30-multiblock-partner-capture",
    "T33-nondefault-blockstate-fidelity-and-rollback",
    "T56-unsupported-recovery-is-refused"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
