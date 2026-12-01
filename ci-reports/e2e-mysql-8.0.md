# Database end-to-end world evidence

Run: 46759990356  Commit: 307bdf6c369a0dde4579ba4bf35925ae1ef1fe32
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7130ms)
[PASS] T02-block-break-capture (2725ms)
[PASS] T03-blockstate-fidelity (4579ms)
[PASS] T04-rollback-basic (10623ms)
[PASS] T05-restore-basic (6539ms)
[PASS] T07-conflict-skip-policy (11397ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
[FAIL] T52-conflict-skip-is-reported (17104ms)
       the rollback must be journalled
[PASS] T08-container-transactions (7277ms)
[PASS] T09-lookup-filters (42ms)
[PASS] T10-undo-journal (17152ms)
[PASS] T11-sign-text (4713ms)
[PASS] T12-multiblock-door (3624ms)
[PASS] T13-integrity-verify (3081ms)
[PASS] T14-checkpoint-roundtrip (15994ms)
[PASS] T15-permission-separation (3334ms)
[PASS] T16-dashboard-security (37ms)
[PASS] T17-i18n-completeness (43ms)
[PASS] T18-italian-locale-live (3663ms)
[PASS] T19-inventory-restore (2187ms)
[PASS] T21-multi-click-no-double-count (5211ms)
[PASS] T22-worldedit-integration (16425ms)
[PASS] T24-hash-chain-tamper-detection (10724ms)
[PASS] T25-overwrite-permission-gate (3821ms)
[PASS] T26-purge-safety (6087ms)
[PASS] T27-unbounded-query-refusal (2041ms)
[PASS] T28-crash-recovery (79155ms)
[PASS] T29-recovery-after-crash (17591ms)
[PASS] T32-undo-inventory-owner-not-requester (28845ms)
[PASS] T31-version-subcommand (1620ms)
[PASS] T30-multiblock-partner-capture (16164ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (144814ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 116, 'ok': False, 'error': 'Digging aborted'}}
[PASS] T34-payload-format-coexistence (57ms)
[PASS] T35-burst-no-loss-and-ordering (36140ms)
[PASS] T36-concurrent-actors-attribution (32602ms)
[PASS] T37-perf-counters-reconcile (592ms)
       queue depth at stop=0 peak=2870 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (75262ms)
[PASS] T39-db-unavailable-spill-and-replay (173834ms)
[PASS] T40-worker-exception-spill-and-replay (75871ms)
[PASS] T41-disk-full-fails-visibly (83758ms)
[PASS] T42-sequence-monotonic-across-spill-replay (90012ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #10 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #10 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [crash] newest op #10 ROLLBACK COMPLETED plan=2 applied=2 centre=True
       [resume] op=11 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32506, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['TestBot joined the game']
[FAIL] T49-resume-after-crash (237661ms)
       the resume never reached a terminal state. operations: #11 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796163485142 w:world r:104 a:[block]'; #10 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796164478527 w:world r:12 a:[block]'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796164390448 w:world a:[inventory]'; #8 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796164431970 w:world r:12 a:[block]'; #7 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796164237780 a:[block]'; #6 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796164323264 w:world r:12 a:[block]'
[FAIL] T50-resume-idempotent (42ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #11 ROLLBACK INTERRUPTED plan=27648 applied=512 centre=True
       [crash] newest op #11 ROLLBACK INTERRUPTED plan=27648 applied=512 centre=True
       [crash] newest op #11 ROLLBACK INTERRUPTED plan=27648 applied=512 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 12 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 60154 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 12.', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (122705ms)
------------------------------------------------------------------------
42/46 passed, 4 failed, 0 not run in 1382.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T33 T49 T50 T52
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T52-conflict-skip-is-reported (10036ms)
       place failed: {'id': 51, 'ok': False, 'error': 'no reference block'}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58770ms)
       [crash] //set gave no completion reply (attempt 1/3): ['Make a region selection first.', 'TestBot suffocated in a wall', 'TestBot joined the game']
       [crash] //set gave no completion reply (attempt 2/3): []
       [crash] //set gave no completion reply (attempt 3/3): ['TestBot joined the game', 'TestBot joined the game']
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 87808, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['TestBot joined the game', 'TestBotB joined the game']
[FAIL] T49-resume-after-crash (244452ms)
       the resume never reached a terminal state. operations: #14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796163922659 w:world r:104 a:[block]'; #13 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796165495279 w:world r:24 a:[block]'; #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796163716857 w:world r:104 a:[block]'; #11 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796163485142 w:world r:104 a:[block]'; #10 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796164478527 w:world r:12 a:[block]'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796164390448 w:world a:[inventory]'
[FAIL] T50-resume-idempotent (1569ms)
       T49 must have completed a resume for this test to mean anything
------------------------------------------------------------------------
2/5 passed, 3 failed, 0 not run in 314.8s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Plugin attachment

```
[22:29:32 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:29:36 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3284ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:29:48 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[22:29:51 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@62be8a51]
[22:29:51 INFO]: [WorldEdit] Default configuration file written: config.yml
[22:29:51 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:29:51 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[22:30:06 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:30:07 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[22:30:07 INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[22:30:07 INFO]: [Chronicle] WorldEdit integration attached.
[22:30:07 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1259ms (backend=mysql, server-id=server-1, locale=en_US)
[22:32:30 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:32:33 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[22:34:25] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:49:05] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:52:58] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:53:20] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[22:53:30] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:322)
[22:53:30] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$9(RecoveryEngine.java:299)
[22:56:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
```

## Errors and warnings (SEVERE / WARN / exception)

```
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 3 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:33] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:33] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[22:46:35] [RCON Client /127.0.0.1 #19/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[22:47:03] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:47:03] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:47:03] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:47:03] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:47:07] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 3bb43f50-7bfa-4786-855e-68aa35f92ae4, mapped to Horse['Horse'/94, uuid='3bb43f50-7bfa-4786-855e-68aa35f92ae4', l='ServerLevel[world]', x=28031.10, y=-60.00, z=1042.56, cpos=[1751, 65], tl=269, v=true], can't add Horse['Horse'/97, uuid='3bb43f50-7bfa-4786-855e-68aa35f92ae4', l='ServerLevel[world]', x=28032.59, y=-60.00, z=1043.75, cpos=[1752, 65], tl=1052, v=false]
[22:47:20] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: a466cf1f-a86a-44f6-af53-e7e8eb9431c9, mapped to Slime['Slime'/214, uuid='a466cf1f-a86a-44f6-af53-e7e8eb9431c9', l='ServerLevel[world]', x=26981.44, y=-60.00, z=1089.02, cpos=[1686, 68], tl=1767, v=true], can't add Slime['Slime'/216, uuid='a466cf1f-a86a-44f6-af53-e7e8eb9431c9', l='ServerLevel[world]', x=26975.74, y=-60.00, z=1090.46, cpos=[1685, 68], tl=1023, v=false]
[22:49:01] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:49:01] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:49:01] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:49:01] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:49:05] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:52:52] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:52:52] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:52:52] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:52:52] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:52:58] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[22:53:32] [Server thread/WARN]: Can't keep up! Is the server overloaded? Running 11671ms or 233 ticks behind
[22:56:18] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[22:56:18] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[22:56:18] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[22:56:18] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[22:56:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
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
[PASS] T01-block-place-capture (7130ms)
[PASS] T02-block-break-capture (2725ms)
[PASS] T03-blockstate-fidelity (4579ms)
[PASS] T04-rollback-basic (10623ms)
[PASS] T05-restore-basic (6539ms)
[PASS] T07-conflict-skip-policy (11397ms)
[FAIL] T52-conflict-skip-is-reported (17104ms)
[PASS] T08-container-transactions (7277ms)
[PASS] T09-lookup-filters (42ms)
[PASS] T10-undo-journal (17152ms)
[PASS] T11-sign-text (4713ms)
[PASS] T12-multiblock-door (3624ms)
[PASS] T13-integrity-verify (3081ms)
[PASS] T14-checkpoint-roundtrip (15994ms)
[PASS] T15-permission-separation (3334ms)
[PASS] T16-dashboard-security (37ms)
[PASS] T17-i18n-completeness (43ms)
[PASS] T18-italian-locale-live (3663ms)
[PASS] T19-inventory-restore (2187ms)
[PASS] T21-multi-click-no-double-count (5211ms)
[PASS] T22-worldedit-integration (16425ms)
[PASS] T24-hash-chain-tamper-detection (10724ms)
[PASS] T25-overwrite-permission-gate (3821ms)
[PASS] T26-purge-safety (6087ms)
[PASS] T27-unbounded-query-refusal (2041ms)
[PASS] T28-crash-recovery (79155ms)
[PASS] T29-recovery-after-crash (17591ms)
[PASS] T32-undo-inventory-owner-not-requester (28845ms)
[PASS] T31-version-subcommand (1620ms)
[PASS] T30-multiblock-partner-capture (16164ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (144814ms)
[PASS] T34-payload-format-coexistence (57ms)
[PASS] T35-burst-no-loss-and-ordering (36140ms)
[PASS] T36-concurrent-actors-attribution (32602ms)
[PASS] T37-perf-counters-reconcile (592ms)
[PASS] T38-shutdown-under-load-durability (75262ms)
[PASS] T39-db-unavailable-spill-and-replay (173834ms)
[PASS] T40-worker-exception-spill-and-replay (75871ms)
[PASS] T41-disk-full-fails-visibly (83758ms)
[PASS] T42-sequence-monotonic-across-spill-replay (90012ms)
[FAIL] T49-resume-after-crash (237661ms)
[FAIL] T50-resume-idempotent (42ms)
[PASS] T51-resume-refuses-conflict (122705ms)
retrying failed tests: T33 T49 T50 T52
[FAIL] T52-conflict-skip-is-reported (10036ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58770ms)
[FAIL] T49-resume-after-crash (244452ms)
[FAIL] T50-resume-idempotent (1569ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 40,
  "failed": [
    "T49-resume-after-crash",
    "T50-resume-idempotent",
    "T52-conflict-skip-is-reported"
  ],
  "jar_sha256": [
    "c0393b57f5481a35d04bd9efe6e779feaebfd821d6bf12ce26c134b89c1f39b7"
  ]
}
```
