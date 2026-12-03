# Database end-to-end world evidence

Run: 47066273767  Commit: acfe28cb96f3d25a2f803f232b8fff257a322609
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 48 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6431ms)
[PASS] T02-block-break-capture (2545ms)
[PASS] T03-blockstate-fidelity (4316ms)
[PASS] T04-rollback-basic (10349ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11109ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18507ms)
[PASS] T08-container-transactions (6948ms)
[PASS] T09-lookup-filters (31ms)
[PASS] T10-undo-journal (16897ms)
[PASS] T11-sign-text (4450ms)
[PASS] T12-multiblock-door (3408ms)
[PASS] T13-integrity-verify (3059ms)
[PASS] T14-checkpoint-roundtrip (15938ms)
[PASS] T15-permission-separation (3286ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3602ms)
[PASS] T19-inventory-restore (2165ms)
[PASS] T21-multi-click-no-double-count (5183ms)
[PASS] T22-worldedit-integration (16194ms)
[PASS] T24-hash-chain-tamper-detection (9441ms)
[PASS] T25-overwrite-permission-gate (3782ms)
[PASS] T26-purge-safety (6063ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (56615ms)
[PASS] T29-recovery-after-crash (17068ms)
[PASS] T32-undo-inventory-owner-not-requester (25462ms)
[PASS] T31-version-subcommand (84ms)
       [interaction] T30 door: 1 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_door observed=oak_door server_removed=False err=no server block_change packet
[FAIL] T30-multiblock-partner-capture (23437ms)
       door dig failed: {'id': 31, 'ok': False, 'ack': False, 'before': 'oak_door', 'observed': 'oak_door', 'signal': 'no server block_change packet', 'digError': None, 'error': 'no server block_change packet', 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'oak_door', 'client_observed': 'oak_door', 'client_error': 'no server block_change packet', 'server_removed': False}], 'first_attempt': False}
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (33497ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (69200ms)
[PASS] T34-payload-format-coexistence (36ms)
[PASS] T35-burst-no-loss-and-ordering (35754ms)
[PASS] T36-concurrent-actors-attribution (32521ms)
[PASS] T37-perf-counters-reconcile (537ms)
       queue depth at stop=0 peak=3342 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (58091ms)
[PASS] T39-db-unavailable-spill-and-replay (155782ms)
[PASS] T40-worker-exception-spill-and-replay (79959ms)
[PASS] T41-disk-full-fails-visibly (84580ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89870ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #11 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=12 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32511, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (164214ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.']
[PASS] T50-resume-idempotent (17119ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #14 ROLLBACK PENDING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87807 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (181999ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (83870ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57891ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4109 overflow=0 in_flight=0
       [we] region holds None of 4608 after attempt 1; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game']
       [we] region holds None of 4608 after attempt 2; completing the fixture before asserting: ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB was slain by Zombie', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBot was slain by Zombie']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4212 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4212 overflow=0 in_flight=0
       [flood] 13824 blocks in 227.0s; peak=4212 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.676 us/event over 26847 samples
[PASS] T55-api-flood-backpressure (234669ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5643 seq=5643 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}] claim=[]
         id=118936 seq=114433 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=13 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5643 seq=5643 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}] claim=[]
         id=118936 seq=114433 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5643 seq=5643 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}] claim=[]
         id=118936 seq=114433 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 6 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=21 applied=20 skipped=19 plan=39
[PASS] T56-unsupported-recovery-is-refused (109431ms)
------------------------------------------------------------------------
51/52 passed, 1 failed, 0 not run in 1774.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
retrying failed tests: T30
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (14814ms)
------------------------------------------------------------------------
1/1 passed, 0 failed, 0 not run in 14.8s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
```

## Plugin attachment

```
[08:30:55 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[08:30:57 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1659ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[08:31:03 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[08:31:05 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[08:31:05 INFO]: [WorldEdit] Default configuration file written: config.yml
[08:31:05 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[08:31:05 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[08:31:10 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[08:31:14 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[08:31:14 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[08:31:14 INFO]: [Chronicle] WorldEdit integration attached.
[08:31:14 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 3769ms (backend=mysql, server-id=server-1, locale=en_US)
[08:33:35 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[08:33:37 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[08:35:08] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[08:48:02] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[08:49:30] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[08:49:50] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[08:51:03] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[08:52:52] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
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
[09:03:44] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:03:45] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:03:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:03:51] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:03:53] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[09:03:55] [RCON Client /127.0.0.1 #296/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[09:17:56] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[09:17:56] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[09:17:56] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[09:17:56] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 08:30 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6431ms)
[PASS] T02-block-break-capture (2545ms)
[PASS] T03-blockstate-fidelity (4316ms)
[PASS] T04-rollback-basic (10349ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11109ms)
[PASS] T52-conflict-skip-is-reported (18507ms)
[PASS] T08-container-transactions (6948ms)
[PASS] T09-lookup-filters (31ms)
[PASS] T10-undo-journal (16897ms)
[PASS] T11-sign-text (4450ms)
[PASS] T12-multiblock-door (3408ms)
[PASS] T13-integrity-verify (3059ms)
[PASS] T14-checkpoint-roundtrip (15938ms)
[PASS] T15-permission-separation (3286ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3602ms)
[PASS] T19-inventory-restore (2165ms)
[PASS] T21-multi-click-no-double-count (5183ms)
[PASS] T22-worldedit-integration (16194ms)
[PASS] T24-hash-chain-tamper-detection (9441ms)
[PASS] T25-overwrite-permission-gate (3782ms)
[PASS] T26-purge-safety (6063ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (56615ms)
[PASS] T29-recovery-after-crash (17068ms)
[PASS] T32-undo-inventory-owner-not-requester (25462ms)
[PASS] T31-version-subcommand (84ms)
[FAIL] T30-multiblock-partner-capture (23437ms)
[PASS] T57-interaction-ack-is-authoritative (33497ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (69200ms)
[PASS] T34-payload-format-coexistence (36ms)
[PASS] T35-burst-no-loss-and-ordering (35754ms)
[PASS] T36-concurrent-actors-attribution (32521ms)
[PASS] T37-perf-counters-reconcile (537ms)
[PASS] T38-shutdown-under-load-durability (58091ms)
[PASS] T39-db-unavailable-spill-and-replay (155782ms)
[PASS] T40-worker-exception-spill-and-replay (79959ms)
[PASS] T41-disk-full-fails-visibly (84580ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89870ms)
[PASS] T49-resume-after-crash (164214ms)
[PASS] T50-resume-idempotent (17119ms)
[PASS] T51-resume-refuses-conflict (181999ms)
[PASS] T53-unloaded-chunks-during-operation (83870ms)
[PASS] T54-concurrent-rollback-requests (57891ms)
[PASS] T55-api-flood-backpressure (234669ms)
[PASS] T56-unsupported-recovery-is-refused (109431ms)
retrying failed tests: T30
[PASS] T30-multiblock-partner-capture (14814ms)
```

## Machine-readable results

```json
{
  "total": 66,
  "passed": 65,
  "failed": [
    "T56-unsupported-recovery-is-refused#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
