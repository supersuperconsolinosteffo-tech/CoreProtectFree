# Database end-to-end world evidence

Run: 47132546901  Commit: 8cb294b00033eedf409bcdaff3555aaec0385882
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 49 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12676ms)
[PASS] T02-block-break-capture (6847ms)
[PASS] T03-blockstate-fidelity (4325ms)
[PASS] T04-rollback-basic (10391ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11102ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18490ms)
[PASS] T08-container-transactions (5924ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (16916ms)
[PASS] T11-sign-text (4385ms)
[PASS] T12-multiblock-door (3380ms)
[PASS] T13-integrity-verify (3058ms)
[PASS] T14-checkpoint-roundtrip (15917ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3585ms)
[PASS] T19-inventory-restore (2152ms)
[PASS] T21-multi-click-no-double-count (5177ms)
[PASS] T22-worldedit-integration (16155ms)
[PASS] T24-hash-chain-tamper-detection (9451ms)
[PASS] T25-overwrite-permission-gate (3775ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56962ms)
[PASS] T29-recovery-after-crash (10700ms)
[PASS] T32-undo-inventory-owner-not-requester (22156ms)
[PASS] T31-version-subcommand (67ms)
[PASS] T30-multiblock-partner-capture (14661ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (26375ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
[PASS] T58-dig-after-teleport-is-acknowledged (47351ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (70678ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35735ms)
[PASS] T36-concurrent-actors-attribution (32430ms)
[PASS] T37-perf-counters-reconcile (517ms)
       queue depth at stop=0 peak=2955 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57720ms)
[PASS] T39-db-unavailable-spill-and-replay (155344ms)
[PASS] T40-worker-exception-spill-and-replay (79618ms)
[PASS] T41-disk-full-fails-visibly (83548ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86295ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13056/27648 processed, 13056 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (144198ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17085ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB left the game', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (172780ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76144ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58369ms)
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4107 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB was slain by Spider', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4174 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4542 overflow=0 in_flight=0
       [flood] 13824 blocks in 210.0s; peak=4542 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.783 us/event over 26772 samples
[PASS] T55-api-flood-backpressure (217600ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5578 seq=5578 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=118350 seq=113847 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5578 seq=5578 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=118350 seq=113847 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5578 seq=5578 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=118350 seq=113847 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 25 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=23 applied=35 skipped=15 plan=50
[PASS] T56-unsupported-recovery-is-refused (102077ms)
------------------------------------------------------------------------
53/53 passed, 0 failed, 0 not run in 1740.1s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 35/35 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[14:58:00 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[14:58:02 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1940ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:58:08 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[14:58:10 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@700446b7]
[14:58:10 INFO]: [WorldEdit] Default configuration file written: config.yml
[14:58:10 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:58:10 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[14:58:15 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:58:16 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[14:58:16 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[14:58:16 INFO]: [Chronicle] WorldEdit integration attached.
[14:58:16 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 664ms (backend=mysql, server-id=server-1, locale=en_US)
[15:00:45 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[15:00:48 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[15:02:19] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:15:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:16:38] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[15:16:58] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[15:18:15] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:19:51] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:31:02] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:31:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:31:05] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:31:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:31:09] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:31:13] [RCON Client /127.0.0.1 #352/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[15:51:08] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[15:51:08] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[15:51:08] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[15:51:08] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 14:57 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12676ms)
[PASS] T02-block-break-capture (6847ms)
[PASS] T03-blockstate-fidelity (4325ms)
[PASS] T04-rollback-basic (10391ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11102ms)
[PASS] T52-conflict-skip-is-reported (18490ms)
[PASS] T08-container-transactions (5924ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (16916ms)
[PASS] T11-sign-text (4385ms)
[PASS] T12-multiblock-door (3380ms)
[PASS] T13-integrity-verify (3058ms)
[PASS] T14-checkpoint-roundtrip (15917ms)
[PASS] T15-permission-separation (3275ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3585ms)
[PASS] T19-inventory-restore (2152ms)
[PASS] T21-multi-click-no-double-count (5177ms)
[PASS] T22-worldedit-integration (16155ms)
[PASS] T24-hash-chain-tamper-detection (9451ms)
[PASS] T25-overwrite-permission-gate (3775ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56962ms)
[PASS] T29-recovery-after-crash (10700ms)
[PASS] T32-undo-inventory-owner-not-requester (22156ms)
[PASS] T31-version-subcommand (67ms)
[PASS] T30-multiblock-partner-capture (14661ms)
[PASS] T57-interaction-ack-is-authoritative (26375ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47351ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (70678ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35735ms)
[PASS] T36-concurrent-actors-attribution (32430ms)
[PASS] T37-perf-counters-reconcile (517ms)
[PASS] T38-shutdown-under-load-durability (57720ms)
[PASS] T39-db-unavailable-spill-and-replay (155344ms)
[PASS] T40-worker-exception-spill-and-replay (79618ms)
[PASS] T41-disk-full-fails-visibly (83548ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86295ms)
[PASS] T49-resume-after-crash (144198ms)
[PASS] T50-resume-idempotent (17085ms)
[PASS] T51-resume-refuses-conflict (172780ms)
[PASS] T53-unloaded-chunks-during-operation (76144ms)
[PASS] T54-concurrent-rollback-requests (58369ms)
[PASS] T55-api-flood-backpressure (217600ms)
[PASS] T56-unsupported-recovery-is-refused (102077ms)
```

## Machine-readable results

```json
{
  "total": 70,
  "passed": 65,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T41-disk-full-fails-visibly#run3",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
