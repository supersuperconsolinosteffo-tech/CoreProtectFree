# Database end-to-end world evidence

Run: 46972415405  Commit: 7229530d9575fd5afdd7e656c40ad5e780f8d975
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12943ms)
[PASS] T02-block-break-capture (9050ms)
[PASS] T03-blockstate-fidelity (4559ms)
[PASS] T04-rollback-basic (10575ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11314ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19304ms)
[PASS] T08-container-transactions (5983ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17125ms)
[PASS] T11-sign-text (4652ms)
[PASS] T12-multiblock-door (3629ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (15945ms)
[PASS] T15-permission-separation (3293ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (35ms)
[PASS] T18-italian-locale-live (3632ms)
[PASS] T19-inventory-restore (2173ms)
[PASS] T21-multi-click-no-double-count (5171ms)
[PASS] T22-worldedit-integration (21750ms)
[PASS] T24-hash-chain-tamper-detection (9655ms)
[PASS] T25-overwrite-permission-gate (3788ms)
[PASS] T26-purge-safety (6064ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61547ms)
[PASS] T29-recovery-after-crash (17302ms)
[PASS] T32-undo-inventory-owner-not-requester (27736ms)
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (15026ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (59357ms)
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (35843ms)
[PASS] T36-concurrent-actors-attribution (32575ms)
[PASS] T37-perf-counters-reconcile (565ms)
       queue depth at stop=0 peak=3387 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60133ms)
[PASS] T39-db-unavailable-spill-and-replay (160045ms)
[PASS] T40-worker-exception-spill-and-replay (82466ms)
[PASS] T41-disk-full-fails-visibly (88527ms)
[PASS] T42-sequence-monotonic-across-spill-replay (93612ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32512, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13056/27648 processed, 13056 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (115191ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17107ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87808 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (166981ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (81573ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58041ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4186 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4488 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4488 overflow=0 in_flight=0
       [flood] 13824 blocks in 165.1s; peak=4488 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.801 us/event over 26499 samples
[PASS] T55-api-flood-backpressure (172855ms)
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (92672ms)
       repeating the same recovery must not invent a second copy of the items: expected 4, got 0
------------------------------------------------------------------------
49/50 passed, 1 failed, 0 not run in 1621.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T56
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=1 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (16498ms)
       one recovery must restore exactly the recorded amount: expected 4, got 0
------------------------------------------------------------------------
0/1 passed, 1 failed, 0 not run in 16.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
```

## Plugin attachment

```
[21:17:16 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:17:18 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2425ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:17:26 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[21:17:28 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[21:17:28 INFO]: [WorldEdit] Default configuration file written: config.yml
[21:17:28 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:17:28 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[21:17:36 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:17:37 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[21:17:37 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[21:17:37 INFO]: [Chronicle] WorldEdit integration attached.
[21:17:37 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 764ms (backend=mysql, server-id=server-1, locale=en_US)
[21:20:13 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:20:16 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[21:21:57] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:34:25] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:34:58] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[21:35:18] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[21:36:38] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:38:05] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:32:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:32:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:32:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:32:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:32:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:32:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[21:32:37] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[21:32:56] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:32:56] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:32:56] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:32:56] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:32:59] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 15405cf3-4e3d-43b7-b49f-582c41737524, mapped to Pig['Pig'/92, uuid='15405cf3-4e3d-43b7-b49f-582c41737524', l='ServerLevel[world]', x=28031.19, y=-60.00, z=1002.19, cpos=[1751, 62], tl=5060, v=true], can't add Pig['Pig'/103, uuid='15405cf3-4e3d-43b7-b49f-582c41737524', l='ServerLevel[world]', x=28037.24, y=-60.00, z=1010.19, cpos=[1752, 63], tl=6322, v=false]
[21:34:22] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:34:22] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:34:22] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:34:22] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:34:25] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:35:06] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 7611ms or 152 ticks behind
[21:35:25] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 4800ms or 96 ticks behind
[21:36:35] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[21:36:35] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[21:36:35] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[21:36:35] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[21:36:38] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:38:13] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 7792ms or 155 ticks behind
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 21:16 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12943ms)
[PASS] T02-block-break-capture (9050ms)
[PASS] T03-blockstate-fidelity (4559ms)
[PASS] T04-rollback-basic (10575ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11314ms)
[PASS] T52-conflict-skip-is-reported (19304ms)
[PASS] T08-container-transactions (5983ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17125ms)
[PASS] T11-sign-text (4652ms)
[PASS] T12-multiblock-door (3629ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (15945ms)
[PASS] T15-permission-separation (3293ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (35ms)
[PASS] T18-italian-locale-live (3632ms)
[PASS] T19-inventory-restore (2173ms)
[PASS] T21-multi-click-no-double-count (5171ms)
[PASS] T22-worldedit-integration (21750ms)
[PASS] T24-hash-chain-tamper-detection (9655ms)
[PASS] T25-overwrite-permission-gate (3788ms)
[PASS] T26-purge-safety (6064ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61547ms)
[PASS] T29-recovery-after-crash (17302ms)
[PASS] T32-undo-inventory-owner-not-requester (27736ms)
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (15026ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (59357ms)
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (35843ms)
[PASS] T36-concurrent-actors-attribution (32575ms)
[PASS] T37-perf-counters-reconcile (565ms)
[PASS] T38-shutdown-under-load-durability (60133ms)
[PASS] T39-db-unavailable-spill-and-replay (160045ms)
[PASS] T40-worker-exception-spill-and-replay (82466ms)
[PASS] T41-disk-full-fails-visibly (88527ms)
[PASS] T42-sequence-monotonic-across-spill-replay (93612ms)
[PASS] T49-resume-after-crash (115191ms)
[PASS] T50-resume-idempotent (17107ms)
[PASS] T51-resume-refuses-conflict (166981ms)
[PASS] T53-unloaded-chunks-during-operation (81573ms)
[PASS] T54-concurrent-rollback-requests (58041ms)
[PASS] T55-api-flood-backpressure (172855ms)
[FAIL] T56-unsupported-recovery-is-refused (92672ms)
retrying failed tests: T56
[FAIL] T56-unsupported-recovery-is-refused (16498ms)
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
