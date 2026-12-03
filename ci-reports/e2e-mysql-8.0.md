# Database end-to-end world evidence

Run: 47116587959  Commit: 2db1dd3b4bbce0850a0b126c8f7d3da8024a72a4
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 49 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6450ms)
[PASS] T02-block-break-capture (2608ms)
[PASS] T03-blockstate-fidelity (4362ms)
[PASS] T04-rollback-basic (10434ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11176ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18534ms)
[PASS] T08-container-transactions (5944ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16954ms)
[PASS] T11-sign-text (4500ms)
[PASS] T12-multiblock-door (3421ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15943ms)
[PASS] T15-permission-separation (3291ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3609ms)
[PASS] T19-inventory-restore (2169ms)
[PASS] T21-multi-click-no-double-count (5158ms)
[PASS] T22-worldedit-integration (16208ms)
[PASS] T24-hash-chain-tamper-detection (9464ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6069ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61853ms)
[PASS] T29-recovery-after-crash (17104ms)
[PASS] T32-undo-inventory-owner-not-requester (21437ms)
[PASS] T31-version-subcommand (80ms)
[PASS] T30-multiblock-partner-capture (14760ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=client disconnected before acknowledgement observed=None
[FAIL] T57-interaction-ack-is-authoritative (25384ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 49, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'client disconnected before acknowledgement', 'digError': None, 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'clientOnGround': True, 'clientPos': {'x': 312.5, 'y': -60, 'z': 314.5}, 'gameMode': 'survival', 'held': 'purpur_block', 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}], 'elapsedMs': 7500, 'serverAck': False, 'serverObserved': None}, 'error': 'client disconnected before acknowledgement'}
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (70864ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(3, {'ok': True, 'id': 101, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': 'purpur_block', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'stone', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': 'purpur_block', 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57400ms)
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (35857ms)
[PASS] T36-concurrent-actors-attribution (32596ms)
[PASS] T37-perf-counters-reconcile (541ms)
       queue depth at stop=0 peak=2957 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60318ms)
[PASS] T39-db-unavailable-spill-and-replay (158129ms)
[PASS] T40-worker-exception-spill-and-replay (82424ms)
[PASS] T41-disk-full-fails-visibly (87027ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91191ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (201402ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T50-resume-idempotent (17102ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (163054ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77373ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (52776ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4153 overflow=0 in_flight=0
       [we] region holds 1920 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 1920', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [we] //set gave no completion reply (attempt 2/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game', 'TestBotB left the game', 'TestBotB joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4153 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4606 overflow=0 in_flight=0
       [flood] 13824 blocks in 207.9s; peak=4606 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.683 us/event over 27881 samples
[PASS] T55-api-flood-backpressure (215590ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5657 seq=5657 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121500 seq=117324 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5657 seq=5657 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121500 seq=117324 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: []
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5657 seq=5657 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121500 seq=117324 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=0 client=0 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (90786ms)
       the SERVER must still hold exactly what one recovery produced; a repeat must neither duplicate nor erase the owner's items: expected 4, got 0
------------------------------------------------------------------------
49/52 passed, 3 failed, 0 not run in 1796.9s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 32/35 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
retrying failed tests: T56 T57 T58
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24943ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (48899ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=5657 seq=5657 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121500 seq=117324 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=121770 seq=117594 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=5657 seq=5657 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121500 seq=117324 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=121770 seq=117594 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 3
         id=5657 seq=5657 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=121500 seq=117324 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=121770 seq=117594 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 9 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=24 applied=10 skipped=10 plan=20
[PASS] T56-unsupported-recovery-is-refused (95711ms)
------------------------------------------------------------------------
4/4 passed, 0 failed, 0 not run in 169.6s (engine=mysql)
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[13:37:21 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:37:24 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2571ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:37:31 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[13:37:33 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@1ff5a714]
[13:37:33 INFO]: [WorldEdit] Default configuration file written: config.yml
[13:37:33 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:37:33 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[13:37:41 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:37:44 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[13:37:44 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[13:37:44 INFO]: [Chronicle] WorldEdit integration attached.
[13:37:44 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 3051ms (backend=mysql, server-id=server-1, locale=en_US)
[13:40:04 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:40:06 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[13:41:41] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:55:32] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:57:31] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:57:51] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:59:13] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:00:34] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[14:21:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:21:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:21:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:21:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:21:37] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:21:50] [RCON Client /127.0.0.1 #732/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[14:46:38] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[14:46:38] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[14:46:38] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[14:46:38] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[14:46:40] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 840798dc-deb1-4daa-bd74-128002e17b93, mapped to Chicken['Chicken'/17, uuid='840798dc-deb1-4daa-bd74-128002e17b93', l='ServerLevel[world]', x=32016.07, y=-60.00, z=1006.85, cpos=[2001, 62], tl=34452, v=true], can't add Chicken['Chicken'/25, uuid='840798dc-deb1-4daa-bd74-128002e17b93', l='ServerLevel[world]', x=32016.80, y=-60.00, z=1037.11, cpos=[2001, 64], tl=33551, v=false]
[14:46:40] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 56507ec2-e28b-46c7-8235-0c8c58f4da2c, mapped to Cow['Cow'/18, uuid='56507ec2-e28b-46c7-8235-0c8c58f4da2c', l='ServerLevel[world]', x=32047.83, y=-60.00, z=1004.77, cpos=[2002, 62], tl=6501, v=true], can't add Cow['Cow'/37, uuid='56507ec2-e28b-46c7-8235-0c8c58f4da2c', l='ServerLevel[world]', x=32055.78, y=-60.00, z=1007.85, cpos=[2003, 62], tl=5610, v=false]
[14:46:41] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 70b3696c-fcfa-483c-b88d-16e11ea6959e, mapped to Cow['Cow'/80, uuid='70b3696c-fcfa-483c-b88d-16e11ea6959e', l='ServerLevel[world]', x=692.75, y=-60.00, z=748.18, cpos=[43, 46], tl=52875, v=true], can't add Cow['Cow'/84, uuid='70b3696c-fcfa-483c-b88d-16e11ea6959e', l='ServerLevel[world]', x=684.87, y=-60.00, z=750.21, cpos=[42, 46], tl=54120, v=false]
[14:46:42] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 47e3be0b-f79e-47a2-a25c-9d5ee56c5818, mapped to Sheep['Sheep'/207, uuid='47e3be0b-f79e-47a2-a25c-9d5ee56c5818', l='ServerLevel[world]', x=31018.77, y=-60.00, z=985.27, cpos=[1938, 61], tl=4101, v=true], can't add Sheep['Sheep'/208, uuid='47e3be0b-f79e-47a2-a25c-9d5ee56c5818', l='ServerLevel[world]', x=31026.33, y=-60.00, z=981.23, cpos=[1939, 61], tl=3724, v=false]
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 13:37 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6450ms)
[PASS] T02-block-break-capture (2608ms)
[PASS] T03-blockstate-fidelity (4362ms)
[PASS] T04-rollback-basic (10434ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11176ms)
[PASS] T52-conflict-skip-is-reported (18534ms)
[PASS] T08-container-transactions (5944ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16954ms)
[PASS] T11-sign-text (4500ms)
[PASS] T12-multiblock-door (3421ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15943ms)
[PASS] T15-permission-separation (3291ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3609ms)
[PASS] T19-inventory-restore (2169ms)
[PASS] T21-multi-click-no-double-count (5158ms)
[PASS] T22-worldedit-integration (16208ms)
[PASS] T24-hash-chain-tamper-detection (9464ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6069ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61853ms)
[PASS] T29-recovery-after-crash (17104ms)
[PASS] T32-undo-inventory-owner-not-requester (21437ms)
[PASS] T31-version-subcommand (80ms)
[PASS] T30-multiblock-partner-capture (14760ms)
[FAIL] T57-interaction-ack-is-authoritative (25384ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (70864ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57400ms)
[PASS] T34-payload-format-coexistence (40ms)
[PASS] T35-burst-no-loss-and-ordering (35857ms)
[PASS] T36-concurrent-actors-attribution (32596ms)
[PASS] T37-perf-counters-reconcile (541ms)
[PASS] T38-shutdown-under-load-durability (60318ms)
[PASS] T39-db-unavailable-spill-and-replay (158129ms)
[PASS] T40-worker-exception-spill-and-replay (82424ms)
[PASS] T41-disk-full-fails-visibly (87027ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91191ms)
[PASS] T49-resume-after-crash (201402ms)
[PASS] T50-resume-idempotent (17102ms)
[PASS] T51-resume-refuses-conflict (163054ms)
[PASS] T53-unloaded-chunks-during-operation (77373ms)
[PASS] T54-concurrent-rollback-requests (52776ms)
[PASS] T55-api-flood-backpressure (215590ms)
[FAIL] T56-unsupported-recovery-is-refused (90786ms)
retrying failed tests: T56 T57 T58
[PASS] T57-interaction-ack-is-authoritative (24943ms)
[PASS] T58-dig-after-teleport-is-acknowledged (48899ms)
[PASS] T56-unsupported-recovery-is-refused (95711ms)
```

## Machine-readable results

```json
{
  "total": 70,
  "passed": 56,
  "failed": [
    "T30-multiblock-partner-capture#run2",
    "T30-multiblock-partner-capture#run3",
    "T33-nondefault-blockstate-fidelity-and-rollback#run1",
    "T33-nondefault-blockstate-fidelity-and-rollback#run2",
    "T41-disk-full-fails-visibly#run1",
    "T41-disk-full-fails-visibly#run2",
    "T42-sequence-monotonic-across-spill-replay#run1",
    "T42-sequence-monotonic-across-spill-replay#run2",
    "T56-unsupported-recovery-is-refused#run1",
    "T57-interaction-ack-is-authoritative#run1",
    "T57-interaction-ack-is-authoritative#run2",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
