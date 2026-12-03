# Database end-to-end world evidence

Run: 47116587959  Commit: 2db1dd3b4bbce0850a0b126c8f7d3da8024a72a4
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 49 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6630ms)
[PASS] T02-block-break-capture (2601ms)
[PASS] T03-blockstate-fidelity (4362ms)
[PASS] T04-rollback-basic (10422ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11177ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18565ms)
[PASS] T08-container-transactions (5948ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (16909ms)
[PASS] T11-sign-text (4499ms)
[PASS] T12-multiblock-door (3446ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15948ms)
[PASS] T15-permission-separation (3295ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3622ms)
[PASS] T19-inventory-restore (2170ms)
[PASS] T21-multi-click-no-double-count (5209ms)
[PASS] T22-worldedit-integration (16214ms)
[PASS] T24-hash-chain-tamper-detection (9492ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6066ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64129ms)
[PASS] T29-recovery-after-crash (10850ms)
[PASS] T32-undo-inventory-owner-not-requester (21479ms)
[PASS] T31-version-subcommand (93ms)
[FAIL] T30-multiblock-partner-capture (8484ms)
       both door halves must be recorded, not just the broken one: expected [-59, -58], got [-61, -59, -58]
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24983ms)
       [t58] dig 0: ok=True first_attempt=False attempts=3
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (83451ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 79, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': 'purpur_block', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'stone', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': 'purpur_block', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'stone', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': 'purpur_block', 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57884ms)
[PASS] T34-payload-format-coexistence (42ms)
[PASS] T35-burst-no-loss-and-ordering (35981ms)
[PASS] T36-concurrent-actors-attribution (32643ms)
[PASS] T37-perf-counters-reconcile (548ms)
       queue depth at stop=0 peak=3257 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (64716ms)
[PASS] T39-db-unavailable-spill-and-replay (162275ms)
[PASS] T40-worker-exception-spill-and-replay (86293ms)
[PASS] T41-disk-full-fails-visibly (90588ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91995ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32512, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 13312/27648 processed, 13312 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (203520ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (19123ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87808 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (163481ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (78228ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: []
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (57182ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4108 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB joined the game', 'TestBot joined the game', 'TestBotB joined the game']
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4108 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB was slain by Zombie', 'TestBotB left the game']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] 13824 blocks in 189.9s; peak=4108 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.581 us/event over 25790 samples
[PASS] T55-api-flood-backpressure (191370ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5323 seq=5323 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119216 seq=114713 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
         op=13 ROLLBACK COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=19 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5323 seq=5323 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119216 seq=114713 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5323 seq=5323 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119216 seq=114713 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (115207ms)
       bot B could not reopen the chest: {'id': 41, 'ok': False, 'error': 'Event windowOpen did not fire within timeout of 20000ms'}
------------------------------------------------------------------------
49/52 passed, 3 failed, 0 not run in 1826.7s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 32/35 passed, 3 failed, 0 not run
    failed: T30-multiblock-partner-capture T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (52 total recorded)
retrying failed tests: T30 T56 T58
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (15910ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=False attempts=3
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4714}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (136695ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 104, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'stone', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True}]}), (1, {'ok': True, 'id': 174, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'stone', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True}]}), (2, {'ok': True, 'id': 198, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4714}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True}]}), (3, {'ok': True, 'id': 222, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'client disconnected before acknowledgement', 'client_before': 'stone', 'client_observed': None, 'client_error': 'client disconnected before acknowledgement', 'server_removed': False}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True}]})]: expected 0, got 4
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=5323 seq=5323 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119216 seq=114713 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=119613 seq=115110 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=5323 seq=5323 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119216 seq=114713 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=119613 seq=115110 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 3
         id=5323 seq=5323 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=119216 seq=114713 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 19, 'applied': 1}] claim=[]
         id=119613 seq=115110 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 8 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=23 applied=12 skipped=13 plan=25
[PASS] T56-unsupported-recovery-is-refused (96405ms)
------------------------------------------------------------------------
3/4 passed, 1 failed, 0 not run in 249.0s (engine=mysql)
  [real-client] 2/3 passed, 1 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[13:36:54 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:36:56 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2335ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:37:05 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[13:37:08 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@45286b6f]
[13:37:08 INFO]: [WorldEdit] Default configuration file written: config.yml
[13:37:08 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:37:08 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[13:37:17 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:37:17 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[13:37:17 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[13:37:17 INFO]: [Chronicle] WorldEdit integration attached.
[13:37:17 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 780ms (backend=mysql, server-id=server-1, locale=en_US)
[13:39:38 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:39:40 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[13:41:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:55:26] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:57:26] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[13:57:48] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[13:59:14] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:00:32] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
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
[14:15:55] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:15:57] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:15:58] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:16:00] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:16:02] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:16:08] [RCON Client /127.0.0.1 #510/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[14:37:07] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[14:37:07] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[14:37:07] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[14:37:07] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
```

## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  3 13:36 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (6630ms)
[PASS] T02-block-break-capture (2601ms)
[PASS] T03-blockstate-fidelity (4362ms)
[PASS] T04-rollback-basic (10422ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11177ms)
[PASS] T52-conflict-skip-is-reported (18565ms)
[PASS] T08-container-transactions (5948ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (16909ms)
[PASS] T11-sign-text (4499ms)
[PASS] T12-multiblock-door (3446ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15948ms)
[PASS] T15-permission-separation (3295ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3622ms)
[PASS] T19-inventory-restore (2170ms)
[PASS] T21-multi-click-no-double-count (5209ms)
[PASS] T22-worldedit-integration (16214ms)
[PASS] T24-hash-chain-tamper-detection (9492ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6066ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64129ms)
[PASS] T29-recovery-after-crash (10850ms)
[PASS] T32-undo-inventory-owner-not-requester (21479ms)
[PASS] T31-version-subcommand (93ms)
[FAIL] T30-multiblock-partner-capture (8484ms)
[PASS] T57-interaction-ack-is-authoritative (24983ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (83451ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57884ms)
[PASS] T34-payload-format-coexistence (42ms)
[PASS] T35-burst-no-loss-and-ordering (35981ms)
[PASS] T36-concurrent-actors-attribution (32643ms)
[PASS] T37-perf-counters-reconcile (548ms)
[PASS] T38-shutdown-under-load-durability (64716ms)
[PASS] T39-db-unavailable-spill-and-replay (162275ms)
[PASS] T40-worker-exception-spill-and-replay (86293ms)
[PASS] T41-disk-full-fails-visibly (90588ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91995ms)
[PASS] T49-resume-after-crash (203520ms)
[PASS] T50-resume-idempotent (19123ms)
[PASS] T51-resume-refuses-conflict (163481ms)
[PASS] T53-unloaded-chunks-during-operation (78228ms)
[PASS] T54-concurrent-rollback-requests (57182ms)
[PASS] T55-api-flood-backpressure (191370ms)
[FAIL] T56-unsupported-recovery-is-refused (115207ms)
retrying failed tests: T30 T56 T58
[PASS] T30-multiblock-partner-capture (15910ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (136695ms)
[PASS] T56-unsupported-recovery-is-refused (96405ms)
```

## Machine-readable results

```json
{
  "total": 70,
  "passed": 66,
  "failed": [
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
