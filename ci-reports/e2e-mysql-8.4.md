# Database end-to-end world evidence

Run: 46759990356  Commit: 307bdf6c369a0dde4579ba4bf35925ae1ef1fe32
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11768ms)
[PASS] T02-block-break-capture (2766ms)
[PASS] T03-blockstate-fidelity (4560ms)
[PASS] T04-rollback-basic (10632ms)
[PASS] T05-restore-basic (6541ms)
[PASS] T07-conflict-skip-policy (11393ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
[FAIL] T52-conflict-skip-is-reported (17039ms)
       the rollback must be journalled
[PASS] T08-container-transactions (6510ms)
[PASS] T09-lookup-filters (38ms)
[PASS] T10-undo-journal (17106ms)
[PASS] T11-sign-text (4694ms)
[PASS] T12-multiblock-door (3588ms)
[PASS] T13-integrity-verify (3077ms)
[PASS] T14-checkpoint-roundtrip (15987ms)
[PASS] T15-permission-separation (3318ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3683ms)
[PASS] T19-inventory-restore (2179ms)
[PASS] T21-multi-click-no-double-count (5145ms)
[PASS] T22-worldedit-integration (17544ms)
[PASS] T24-hash-chain-tamper-detection (9692ms)
[PASS] T25-overwrite-permission-gate (3834ms)
[PASS] T26-purge-safety (6077ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (79677ms)
[PASS] T29-recovery-after-crash (11147ms)
[PASS] T32-undo-inventory-owner-not-requester (21841ms)
[PASS] T31-version-subcommand (106ms)
[PASS] T30-multiblock-partner-capture (15125ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58506ms)
[PASS] T34-payload-format-coexistence (44ms)
[PASS] T35-burst-no-loss-and-ordering (36160ms)
[PASS] T36-concurrent-actors-attribution (32803ms)
[PASS] T37-perf-counters-reconcile (583ms)
       queue depth at stop=0 peak=2869 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (75124ms)
[PASS] T39-db-unavailable-spill-and-replay (172893ms)
[PASS] T40-worker-exception-spill-and-replay (76835ms)
[PASS] T41-disk-full-fails-visibly (90213ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (174257ms)
       TimeoutError: timed out
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot suffocated in a wall', 'TestBot joined the game']
       [crash] newest op #11 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #11 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=12 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32511, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: []
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (132184ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.']
[PASS] T50-resume-idempotent (17150ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #13 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87807 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.']
[PASS] T51-resume-refuses-conflict (117384ms)
------------------------------------------------------------------------
44/46 passed, 2 failed, 0 not run in 1281.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T42 T52
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
[FAIL] T52-conflict-skip-is-reported (17690ms)
       the rollback must be journalled
[PASS] T42-sequence-monotonic-across-spill-replay (88755ms)
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 106.4s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Plugin attachment

```
[22:29:29 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:29:32 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3460ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:29:44 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:29:47 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@35f9149d]
[22:29:47 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:29:47 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:29:47 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:30:01 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:30:02 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:30:02 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[22:30:02 INFO]: [Chronicle] WorldEdit integration attached.
[22:30:02 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1040ms (backend=mysql, server-id=server-1, locale=en_US)
[22:32:28 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:32:30 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[22:34:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:48:47] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:49:09] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[22:49:20] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:322)
[22:49:20] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:299)
[22:49:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[22:49:46] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:322)
[22:49:46] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:299)
[22:51:14] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:51:33] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[22:51:43] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:322)
[22:51:43] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:299)
```

## Errors and warnings (SEVERE / WARN / exception)

```
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:52:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:52:24] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:52:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:52:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:52:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:52:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:52:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:52:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:52:35] [RCON Client /127.0.0.1 #31/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[22:53:05] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:53:05] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:53:05] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:53:05] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 22:29 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (11768ms)
[PASS] T02-block-break-capture (2766ms)
[PASS] T03-blockstate-fidelity (4560ms)
[PASS] T04-rollback-basic (10632ms)
[PASS] T05-restore-basic (6541ms)
[PASS] T07-conflict-skip-policy (11393ms)
[FAIL] T52-conflict-skip-is-reported (17039ms)
[PASS] T08-container-transactions (6510ms)
[PASS] T09-lookup-filters (38ms)
[PASS] T10-undo-journal (17106ms)
[PASS] T11-sign-text (4694ms)
[PASS] T12-multiblock-door (3588ms)
[PASS] T13-integrity-verify (3077ms)
[PASS] T14-checkpoint-roundtrip (15987ms)
[PASS] T15-permission-separation (3318ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3683ms)
[PASS] T19-inventory-restore (2179ms)
[PASS] T21-multi-click-no-double-count (5145ms)
[PASS] T22-worldedit-integration (17544ms)
[PASS] T24-hash-chain-tamper-detection (9692ms)
[PASS] T25-overwrite-permission-gate (3834ms)
[PASS] T26-purge-safety (6077ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (79677ms)
[PASS] T29-recovery-after-crash (11147ms)
[PASS] T32-undo-inventory-owner-not-requester (21841ms)
[PASS] T31-version-subcommand (106ms)
[PASS] T30-multiblock-partner-capture (15125ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58506ms)
[PASS] T34-payload-format-coexistence (44ms)
[PASS] T35-burst-no-loss-and-ordering (36160ms)
[PASS] T36-concurrent-actors-attribution (32803ms)
[PASS] T37-perf-counters-reconcile (583ms)
[PASS] T38-shutdown-under-load-durability (75124ms)
[PASS] T39-db-unavailable-spill-and-replay (172893ms)
[PASS] T40-worker-exception-spill-and-replay (76835ms)
[PASS] T41-disk-full-fails-visibly (90213ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (174257ms)
[PASS] T49-resume-after-crash (132184ms)
[PASS] T50-resume-idempotent (17150ms)
[PASS] T51-resume-refuses-conflict (117384ms)
retrying failed tests: T42 T52
[FAIL] T52-conflict-skip-is-reported (17690ms)
[PASS] T42-sequence-monotonic-across-spill-replay (88755ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 42,
  "failed": [
    "T52-conflict-skip-is-reported"
  ],
  "jar_sha256": [
    "c0393b57f5481a35d04bd9efe6e779feaebfd821d6bf12ce26c134b89c1f39b7"
  ]
}
```
