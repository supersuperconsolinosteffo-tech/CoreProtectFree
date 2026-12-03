# Database end-to-end world evidence

Run: 47078951708  Commit: 38fa811d55a952599ac490ad9295f81b80c92a9e
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 48 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12625ms)
[PASS] T02-block-break-capture (8786ms)
[PASS] T03-blockstate-fidelity (9091ms)
[PASS] T04-rollback-basic (10388ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11059ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18397ms)
[PASS] T08-container-transactions (5894ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (16898ms)
[PASS] T11-sign-text (4438ms)
[PASS] T12-multiblock-door (3331ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15908ms)
[PASS] T15-permission-separation (3267ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3577ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5156ms)
[PASS] T22-worldedit-integration (17159ms)
[PASS] T24-hash-chain-tamper-detection (9432ms)
[PASS] T25-overwrite-permission-gate (3769ms)
[PASS] T26-purge-safety (6056ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (53951ms)
[PASS] T29-recovery-after-crash (10637ms)
[PASS] T32-undo-inventory-owner-not-requester (21359ms)
[PASS] T31-version-subcommand (64ms)
       [interaction] T30 door: 4 attempt(s)
         #1 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_door observed=None server_removed=False err=client disconnected before acknowledgement
         #2 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_door observed=None server_removed=False err=client disconnected before acknowledgement
         #3 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_door observed=None server_removed=False err=client disconnected before acknowledgement
         #4 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
[FAIL] T30-multiblock-partner-capture (99990ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 115, 'ok': False, 'error': 'no block'}, 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_door', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 2, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_door', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 3, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_door', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 4, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False}], 'first_attempt': False}
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24881ms)
       [interaction] T33 minecraft:oak_slab@342,-59,320: 4 attempt(s)
         #1 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_slab observed=None server_removed=False err=client disconnected before acknowledgement
         #2 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_slab observed=None server_removed=False err=client disconnected before acknowledgement
         #3 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=oak_slab observed=None server_removed=False err=client disconnected before acknowledgement
         #4 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (102181ms)
       dig failed at 342,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 224, 'ok': False, 'error': 'no block'}, 'attempts': [{'attempt': 1, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_slab', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 2, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_slab', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 3, 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'oak_slab', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 4, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False}], 'first_attempt': False}
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35713ms)
[PASS] T36-concurrent-actors-attribution (32403ms)
[PASS] T37-perf-counters-reconcile (502ms)
       queue depth at stop=0 peak=3455 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55504ms)
[PASS] T39-db-unavailable-spill-and-replay (152868ms)
[PASS] T40-worker-exception-spill-and-replay (79566ms)
[PASS] T41-disk-full-fails-visibly (84706ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89219ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #11 UNDO COMPLETED plan=1 applied=1 centre=True
       [resume] op=12 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32503, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13', 'TestBotB left the game', 'TestBotB joined the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (115823ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.', 'TestBot joined the game']
[PASS] T50-resume-idempotent (17080ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87799 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (148541ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75772ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=18 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (56246ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4607 overflow=0 in_flight=0
       [we] region holds 1920 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 1920', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] 13824 blocks in 182.3s; peak=4607 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.434 us/event over 27742 samples
[PASS] T55-api-flood-backpressure (189977ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=6115 seq=6115 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=117560 seq=113057 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=13 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=6115 seq=6115 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=117560 seq=113057 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=6115 seq=6115 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=117560 seq=113057 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=17 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=16 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=14 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 4 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=21 applied=3 skipped=12 plan=15
[PASS] T56-unsupported-recovery-is-refused (101758ms)
------------------------------------------------------------------------
50/52 passed, 2 failed, 0 not run in 1727.8s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
retrying failed tests: T30 T33
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (14673ms)
       [interaction] T33 minecraft:dispenser@348,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=client disconnected before acknowledgement before=dispenser observed=None server_removed=False err=client disconnected before acknowledgement
         #2 client_ok=False server_ack=False signal=no server block_change packet before=dispenser observed=dispenser server_removed=True err=no server block_change packet
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (155407ms)
------------------------------------------------------------------------
2/2 passed, 0 failed, 0 not run in 170.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
```

## Plugin attachment

```
[09:45:12 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[09:45:14 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1727ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:45:19 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[09:45:21 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@60d478ca]
[09:45:21 INFO]: [WorldEdit] Default configuration file written: config.yml
[09:45:21 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:45:21 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[09:45:26 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:45:26 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[09:45:26 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[09:45:27 INFO]: [Chronicle] WorldEdit integration attached.
[09:45:27 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 551ms (backend=mysql, server-id=server-1, locale=en_US)
[09:48:03 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[09:48:05 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[09:49:34] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:03:47] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:04:31] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[10:04:51] [Server thread/INFO]: TestBot issued server command: /chronicle resume 12 #confirm
[10:05:58] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[10:07:20] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
[10:19:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:19:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:19:51] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:19:55] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:19:56] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:20:02] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:37:32] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[10:37:32] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[10:37:32] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[10:37:32] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 09:44 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12625ms)
[PASS] T02-block-break-capture (8786ms)
[PASS] T03-blockstate-fidelity (9091ms)
[PASS] T04-rollback-basic (10388ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11059ms)
[PASS] T52-conflict-skip-is-reported (18397ms)
[PASS] T08-container-transactions (5894ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (16898ms)
[PASS] T11-sign-text (4438ms)
[PASS] T12-multiblock-door (3331ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15908ms)
[PASS] T15-permission-separation (3267ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3577ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5156ms)
[PASS] T22-worldedit-integration (17159ms)
[PASS] T24-hash-chain-tamper-detection (9432ms)
[PASS] T25-overwrite-permission-gate (3769ms)
[PASS] T26-purge-safety (6056ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (53951ms)
[PASS] T29-recovery-after-crash (10637ms)
[PASS] T32-undo-inventory-owner-not-requester (21359ms)
[PASS] T31-version-subcommand (64ms)
[FAIL] T30-multiblock-partner-capture (99990ms)
[PASS] T57-interaction-ack-is-authoritative (24881ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (102181ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35713ms)
[PASS] T36-concurrent-actors-attribution (32403ms)
[PASS] T37-perf-counters-reconcile (502ms)
[PASS] T38-shutdown-under-load-durability (55504ms)
[PASS] T39-db-unavailable-spill-and-replay (152868ms)
[PASS] T40-worker-exception-spill-and-replay (79566ms)
[PASS] T41-disk-full-fails-visibly (84706ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89219ms)
[PASS] T49-resume-after-crash (115823ms)
[PASS] T50-resume-idempotent (17080ms)
[PASS] T51-resume-refuses-conflict (148541ms)
[PASS] T53-unloaded-chunks-during-operation (75772ms)
[PASS] T54-concurrent-rollback-requests (56246ms)
[PASS] T55-api-flood-backpressure (189977ms)
[PASS] T56-unsupported-recovery-is-refused (101758ms)
retrying failed tests: T30 T33
[PASS] T30-multiblock-partner-capture (14673ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (155407ms)
```

## Machine-readable results

```json
{
  "total": 66,
  "passed": 58,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback#run2",
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T41-disk-full-fails-visibly#run3",
    "T42-sequence-monotonic-across-spill-replay#run3",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run2",
    "T57-interaction-ack-is-authoritative#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
