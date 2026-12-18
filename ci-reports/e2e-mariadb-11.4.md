## Provenance

```
commit=07751e6e873dd8209198312dfaec4a04bf98903f
run_id=50181656364
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-18T00:10:10Z
```
# Database end-to-end world evidence

Run: 50181656364  Commit: 07751e6e873dd8209198312dfaec4a04bf98903f
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5365ms)
[PASS] T02-block-break-capture (2571ms)
[PASS] T03-blockstate-fidelity (3340ms)
[PASS] T04-rollback-basic (9447ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10142ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16894ms)
[PASS] T08-container-transactions (6237ms)
[PASS] T09-lookup-filters (24ms)
[PASS] T10-undo-journal (15928ms)
[PASS] T11-sign-text (3447ms)
[PASS] T12-multiblock-door (3448ms)
[PASS] T13-integrity-verify (3048ms)
[PASS] T14-checkpoint-roundtrip (15906ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3577ms)
[PASS] T19-inventory-restore (2152ms)
[PASS] T21-multi-click-no-double-count (4168ms)
[PASS] T22-worldedit-integration (16153ms)
[PASS] T24-hash-chain-tamper-detection (9530ms)
[PASS] T25-overwrite-permission-gate (3768ms)
[PASS] T26-purge-safety (6050ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (53668ms)
[PASS] T29-recovery-after-crash (16018ms)
[PASS] T32-undo-inventory-owner-not-requester (28296ms)
[FAIL] T31-version-subcommand (41ms)
       version must report the plugin version
[PASS] T30-multiblock-partner-capture (14726ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24907ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
[PASS] T58-dig-after-teleport-is-acknowledged (47057ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57073ms)
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35652ms)
[PASS] T36-concurrent-actors-attribution (32392ms)
[PASS] T37-perf-counters-reconcile (498ms)
       queue depth at stop=0 peak=3188 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55407ms)
[PASS] T39-db-unavailable-spill-and-replay (153130ms)
[PASS] T40-worker-exception-spill-and-replay (77450ms)
[PASS] T41-disk-full-fails-visibly (80571ms)
[PASS] T42-sequence-monotonic-across-spill-replay (81895ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14080/27648 processed, 14080 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (90848ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17073ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (85379ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (82119ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50564ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4199 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.7s; peak=4607 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.557 us/event over 26824 samples
[PASS] T55-api-flood-backpressure (145242ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(120678, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5656 seq=5656 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=120676 seq=116170 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #120678 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 120678, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the refusal: dropped_entities=1 reverted_flags=[0]
       [refusal] repeat recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #120678 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] repeat recovery selected records: [{'id': 120678, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] repeat recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=0
       [t56] after the repeat: dropped_entities=1 inventory_records=1 (none applied)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 301}
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] after the offline attempt: dropped_entities=1 carried=0
       [refusal] 4 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=4 skipped=0 plan=4
[PASS] T56-unsupported-recovery-is-refused (100091ms)
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (47961ms)
------------------------------------------------------------------------
53/54 passed, 1 failed, 0 not run in 1531.2s (engine=mysql)
  [deterministic] 13/14 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
  [real-client] 36/36 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
retrying failed tests: T31
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T31-version-subcommand (44ms)
       version must report the plugin version
------------------------------------------------------------------------
0/1 passed, 1 failed, 0 not run in 0.0s (engine=mysql)
  [deterministic] 0/1 passed, 1 failed, 0 not run
    failed: T31-version-subcommand
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[23:22:22 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.3.0.jar'...
[23:22:24 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.3.0.jar' in 1807ms.
 - Chronicle (1.3.0), WorldEdit (7.3.9+6959-7adf70b)
[23:22:29 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[23:22:31 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@63569182]
[23:22:31 INFO]: [WorldEdit] Default configuration file written: config.yml
[23:22:31 INFO]: [Chronicle] Loading server plugin Chronicle v1.3.0
[23:22:31 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[23:22:36 INFO]: [Chronicle] Enabling Chronicle v1.3.0
[23:22:37 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[23:22:37 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[23:22:37 INFO]: [Chronicle] WorldEdit integration attached.
[23:22:37 INFO]: [Chronicle] Chronicle 1.3.0 enabled in 515ms (backend=mysql, server-id=server-1, locale=en_US)
[23:24:49 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[23:24:52 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[23:26:18] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:39:09] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:39:26] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[23:39:46] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[23:40:55] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[23:41:12] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:47] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:06:49] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:06:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 255 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:07:11] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:07:15] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:07:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
[00:07:30] [RCON Client /127.0.0.1 #37/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:05:21] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[00:06:07] [Server thread/INFO]: TestBot lost connection: Server closed
[00:06:07] [Server thread/INFO]: TestBotB lost connection: Server closed
[00:06:40] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:06:43] [Server thread/WARN]: TestBot moved too quickly! 988.0,0.0,8.0
[00:07:29] [Server thread/INFO]: TestBot lost connection: Server closed
[00:07:29] [Server thread/INFO]: TestBotB lost connection: Server closed
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[00:09:43] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 17 23:22 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5365ms)
[PASS] T02-block-break-capture (2571ms)
[PASS] T03-blockstate-fidelity (3340ms)
[PASS] T04-rollback-basic (9447ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10142ms)
[PASS] T52-conflict-skip-is-reported (16894ms)
[PASS] T08-container-transactions (6237ms)
[PASS] T09-lookup-filters (24ms)
[PASS] T10-undo-journal (15928ms)
[PASS] T11-sign-text (3447ms)
[PASS] T12-multiblock-door (3448ms)
[PASS] T13-integrity-verify (3048ms)
[PASS] T14-checkpoint-roundtrip (15906ms)
[PASS] T15-permission-separation (3269ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3577ms)
[PASS] T19-inventory-restore (2152ms)
[PASS] T21-multi-click-no-double-count (4168ms)
[PASS] T22-worldedit-integration (16153ms)
[PASS] T24-hash-chain-tamper-detection (9530ms)
[PASS] T25-overwrite-permission-gate (3768ms)
[PASS] T26-purge-safety (6050ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (53668ms)
[PASS] T29-recovery-after-crash (16018ms)
[PASS] T32-undo-inventory-owner-not-requester (28296ms)
[FAIL] T31-version-subcommand (41ms)
[PASS] T30-multiblock-partner-capture (14726ms)
[PASS] T57-interaction-ack-is-authoritative (24907ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47057ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57073ms)
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35652ms)
[PASS] T36-concurrent-actors-attribution (32392ms)
[PASS] T37-perf-counters-reconcile (498ms)
[PASS] T38-shutdown-under-load-durability (55407ms)
[PASS] T39-db-unavailable-spill-and-replay (153130ms)
[PASS] T40-worker-exception-spill-and-replay (77450ms)
[PASS] T41-disk-full-fails-visibly (80571ms)
[PASS] T42-sequence-monotonic-across-spill-replay (81895ms)
[PASS] T49-resume-after-crash (90848ms)
[PASS] T50-resume-idempotent (17073ms)
[PASS] T51-resume-refuses-conflict (85379ms)
[PASS] T53-unloaded-chunks-during-operation (82119ms)
[PASS] T54-concurrent-rollback-requests (50564ms)
[PASS] T55-api-flood-backpressure (145242ms)
[PASS] T56-unsupported-recovery-is-refused (100091ms)
[PASS] T59-nonfinite-movement-never-teleported (47961ms)
retrying failed tests: T31
[FAIL] T31-version-subcommand (44ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 73,
  "failed": [
    "T31-version-subcommand"
  ],
  "jar_sha256": [
    "da1a031d885744ba3b78d16d87e883c792211f2da4e72fa021bd98cbdd72d4fc"
  ]
}
```
