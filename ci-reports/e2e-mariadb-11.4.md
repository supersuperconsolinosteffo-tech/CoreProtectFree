## Provenance

```
commit=7485c80df00d9fd990e0c1c69f5b1038a5560f3c
run_id=48976128995
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T13:52:14Z
```
# Database end-to-end world evidence

Run: 48976128995  Commit: 7485c80df00d9fd990e0c1c69f5b1038a5560f3c
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5357ms)
[PASS] T02-block-break-capture (2560ms)
[PASS] T03-blockstate-fidelity (3346ms)
[PASS] T04-rollback-basic (9407ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10135ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16859ms)
[PASS] T08-container-transactions (6228ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (15918ms)
[PASS] T11-sign-text (3443ms)
[PASS] T12-multiblock-door (3449ms)
[PASS] T13-integrity-verify (3048ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3271ms)
[PASS] T16-dashboard-security (20ms)
[PASS] T17-i18n-completeness (24ms)
[PASS] T18-italian-locale-live (3580ms)
[PASS] T19-inventory-restore (2152ms)
[PASS] T21-multi-click-no-double-count (4168ms)
[PASS] T22-worldedit-integration (19167ms)
[PASS] T24-hash-chain-tamper-detection (9533ms)
[PASS] T25-overwrite-permission-gate (3768ms)
[PASS] T26-purge-safety (6049ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (53644ms)
[PASS] T29-recovery-after-crash (16037ms)
[FAIL] T32-undo-inventory-owner-not-requester (36814ms)
       the requester's inventory must be unchanged by the undo: expected [('purpur_block', 3)], got []
[PASS] T31-version-subcommand (66ms)
[PASS] T30-multiblock-partner-capture (14707ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24949ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6744}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (94549ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 150, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6744}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 405.7126804201203, 'y': -60, 'z': 399.32413727441644}, 'aim_ms': 0, 'yaw_after_aim': 1.238, 'pitch_after_aim': -0.013, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797080077943, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080084115, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080085167, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080091875, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080098642, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080114809, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080123633, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080124286, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080133701, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080151032, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797080155641, 'packet': 'position', 'x': 4.1, 'y': -59.418, 'z': 6.067, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080155692, 'packet': 'position', 'x': 4.182, 'y': -59.696, 'z': 5.99, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080155692, 'packet': 'position', 'x': 4.257, 'y': -60, 'z': 5.92, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080155791, 'packet': 'position', 'x': 4.325, 'y': -60, 'z': 5.856, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080155842, 'packet': 'position', 'x': 4.363, 'y': -60, 'z': 5.821, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080155842, 'packet': 'position', 'x': 4.383, 'y': -60, 'z': 5.802, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080155893, 'packet': 'position', 'x': 4.394, 'y': -60, 'z': 5.792, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080155942, 'packet': 'position', 'x': 4.4, 'y': -60, 'z': 5.786, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080155993, 'packet': 'position', 'x': 4.403, 'y': -60, 'z': 5.783, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080156493, 'packet': 'position', 'x': 4.695, 'y': -59.639, 'z': 5.51, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080156543, 'packet': 'position', 'x': 4.855, 'y': -59.364, 'z': 5.361, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080156593, 'packet': 'position', 'x': 5, 'y': -59.173, 'z': 5.225, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080156644, 'packet': 'position', 'x': 5.132, 'y': -59.064, 'z': 5.101, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080156693, 'packet': 'position', 'x': 5.252, 'y': -59.035, 'z': 4.989, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080156743, 'packet': 'position', 'x': 5.361, 'y': -59.086, 'z': 4.887, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080156793, 'packet': 'position', 'x': 5.461, 'y': -59.214, 'z': 4.793, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080156843, 'packet': 'position', 'x': 5.551, 'y': -59.418, 'z': 4.709, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080156894, 'packet': 'position', 'x': 5.634, 'y': -59.696, 'z': 4.632, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080156945, 'packet': 'position', 'x': 5.709, 'y': -60, 'z': 4.561, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080156995, 'packet': 'position', 'x': 5.777, 'y': -60, 'z': 4.498, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080157045, 'packet': 'position', 'x': 5.814, 'y': -60, 'z': 4.463, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080157096, 'packet': 'position', 'x': 5.835, 'y': -60, 'z': 4.444, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080157145, 'packet': 'position', 'x': 5.846, 'y': -60, 'z': 4.433, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080157195, 'packet': 'position', 'x': 5.852, 'y': -60, 'z': 4.428, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080157246, 'packet': 'position', 'x': 5.855, 'y': -60, 'z': 4.425, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797080123503, 'dir': 'in', 'teleportId': 94, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080123503, 'dir': 'out', 'confirmId': 94}, {'atMs': 1797080123503, 'dir': 'in', 'teleportId': 95, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080123503, 'dir': 'out', 'confirmId': 95}, {'atMs': 1797080123504, 'dir': 'in', 'teleportId': 96, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080123504, 'dir': 'out', 'confirmId': 96}, {'atMs': 1797080123504, 'dir': 'in', 'teleportId': 97, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080123504, 'dir': 'out', 'confirmId': 97}, {'atMs': 1797080123505, 'dir': 'in', 'teleportId': 98, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080123505, 'dir': 'out', 'confirmId': 98}, {'atMs': 1797080123505, 'dir': 'in', 'teleportId': 99, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080123505, 'dir': 'out', 'confirmId': 99}, {'atMs': 1797080124211, 'dir': 'in', 'teleportId': 100, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080124211, 'dir': 'out', 'confirmId': 100}, {'atMs': 1797080132910, 'dir': 'in', 'teleportId': 101, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080132910, 'dir': 'out', 'confirmId': 101}, {'atMs': 1797080133619, 'dir': 'in', 'teleportId': 102, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080133619, 'dir': 'out', 'confirmId': 102}, {'atMs': 1797080149449, 'dir': 'in', 'teleportId': 103, 'x': 1.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080149449, 'dir': 'out', 'confirmId': 103}], 'client_now': {'x': 1.5, 'y': -60, 'z': -1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797080181089, 'dir': 'out', 'confirmId': 201}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57063ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35664ms)
[PASS] T36-concurrent-actors-attribution (32351ms)
[PASS] T37-perf-counters-reconcile (496ms)
       queue depth at stop=0 peak=2957 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55459ms)
[PASS] T39-db-unavailable-spill-and-replay (152945ms)
[PASS] T40-worker-exception-spill-and-replay (77236ms)
[PASS] T41-disk-full-fails-visibly (80264ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82832ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13056/27648 processed, 13056 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15', 'TestBot was slain by Slime']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (86313ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Zombie']
[PASS] T50-resume-idempotent (17072ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (77029ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76514ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50588ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4390 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4390 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4390 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.8s; peak=4390 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.784 us/event over 21697 samples
[PASS] T55-api-flood-backpressure (139109ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(105596, 3, 2), (110468, 3, 6), (110475, 3, 1), (110479, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5606 seq=5606 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110478 seq=106095 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 105596, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110468, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110475, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110479, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73091ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=no server block_change packet
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': -12.09146202586384, 'y': -61, 'z': 7.718358560467696, 'onGround': True, 'velocity': {'x': -0.004331980380846411, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797081333891, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081352879, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797081333830, 'dir': 'in', 'teleportId': 849, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081333830, 'dir': 'out', 'confirmId': 849}, {'atMs': 1797081342611, 'dir': 'in', 'teleportId': 850, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081342611, 'dir': 'out', 'confirmId': 850}, {'atMs': 1797081351284, 'dir': 'in', 'teleportId': 851, 'x': -9.5, 'y': -60, 'z': 6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081351284, 'dir': 'out', 'confirmId': 851}]
            last moves: [{'atMs': 1797081353839, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081354846, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081355849, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081356850, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081357854, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797081382078, 'dir': 'out', 'confirmId': 1515}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (87429ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1578.2s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 32/36 passed, 4 failed, 0 not run
    failed: T32-undo-inventory-owner-not-requester T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T32 T56 T58 T59
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T32-undo-inventory-owner-not-requester (21565ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=False first_attempt=False attempts=4
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7128}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4343}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5654}]
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
       [t58] dig 2: ok=True first_attempt=False attempts=3
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4683}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (246158ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 201, 'ok': False, 'error': 'no block'}, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7128}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797081382334, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081390896, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081421281, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081421984, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081430709, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081431411, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081441124, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797081438468, 'packet': 'position', 'x': 400.623, 'y': -58.035, 'z': 398.772, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081438518, 'packet': 'position', 'x': 400.777, 'y': -58.086, 'z': 398.785, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081438569, 'packet': 'position', 'x': 400.918, 'y': -58.214, 'z': 398.797, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081438619, 'packet': 'position', 'x': 401.046, 'y': -58.418, 'z': 398.808, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081438668, 'packet': 'position', 'x': 401.162, 'y': -58.696, 'z': 398.818, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081438719, 'packet': 'position', 'x': 401.268, 'y': -59, 'z': 398.828, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081438769, 'packet': 'position', 'x': 401.364, 'y': -59, 'z': 398.836, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081438818, 'packet': 'position', 'x': 401.417, 'y': -59.078, 'z': 398.841, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081438868, 'packet': 'position', 'x': 401.445, 'y': -59.234, 'z': 398.841, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081438918, 'packet': 'position', 'x': 401.472, 'y': -59.464, 'z': 398.841, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081438968, 'packet': 'position', 'x': 401.495, 'y': -59.768, 'z': 398.841, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081439018, 'packet': 'position', 'x': 401.517, 'y': -60, 'z': 398.841, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081439069, 'packet': 'position', 'x': 401.537, 'y': -60, 'z': 398.841, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081439119, 'packet': 'position', 'x': 401.547, 'y': -60, 'z': 398.841, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081439168, 'packet': 'position', 'x': 401.553, 'y': -60, 'z': 398.841, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081439218, 'packet': 'position', 'x': 401.557, 'y': -60, 'z': 398.841, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081441034, 'packet': 'position_look', 'x': 1.5, 'y': -62, 'z': 10.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081441074, 'packet': 'position', 'x': 1.5, 'y': -62, 'z': 10.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081441124, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081442077, 'packet': 'position', 'x': 1.5, 'y': -62, 'z': 10.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081443077, 'packet': 'position', 'x': 1.5, 'y': -62, 'z': 10.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081444079, 'packet': 'position', 'x': 1.5, 'y': -62, 'z': 10.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081445080, 'packet': 'position', 'x': 1.5, 'y': -62, 'z': 10.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081446079, 'packet': 'position', 'x': 1.5, 'y': -62, 'z': 10.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081447080, 'packet': 'position', 'x': 1.5, 'y': -62, 'z': 10.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797081421221, 'dir': 'in', 'teleportId': 1521, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081421221, 'dir': 'out', 'confirmId': 1521}, {'atMs': 1797081421221, 'dir': 'in', 'teleportId': 1522, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081421221, 'dir': 'out', 'confirmId': 1522}, {'atMs': 1797081421221, 'dir': 'in', 'teleportId': 1523, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081421221, 'dir': 'out', 'confirmId': 1523}, {'atMs': 1797081421222, 'dir': 'in', 'teleportId': 1524, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081421222, 'dir': 'out', 'confirmId': 1524}, {'atMs': 1797081421222, 'dir': 'in', 'teleportId': 1525, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081421222, 'dir': 'out', 'confirmId': 1525}, {'atMs': 1797081421222, 'dir': 'in', 'teleportId': 1526, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081421222, 'dir': 'out', 'confirmId': 1526}, {'atMs': 1797081421929, 'dir': 'in', 'teleportId': 1527, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081421929, 'dir': 'out', 'confirmId': 1527}, {'atMs': 1797081430639, 'dir': 'in', 'teleportId': 1528, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081430639, 'dir': 'out', 'confirmId': 1528}, {'atMs': 1797081431350, 'dir': 'in', 'teleportId': 1529, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081431350, 'dir': 'out', 'confirmId': 1529}, {'atMs': 1797081439533, 'dir': 'in', 'teleportId': 1530, 'x': 1.5, 'y': -62, 'z': 10.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081439533, 'dir': 'out', 'confirmId': 1530}], 'client_now': {'x': 1.5, 'y': -62, 'z': 10.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4343}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797081471104, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081477818, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797081475612, 'packet': 'position', 'x': 399.301, 'y': -59.696, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081475662, 'packet': 'position', 'x': 399.324, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081475712, 'packet': 'position', 'x': 399.344, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081475762, 'packet': 'position', 'x': 399.355, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081475811, 'packet': 'position', 'x': 399.487, 'y': -59.639, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081475862, 'packet': 'position', 'x': 399.558, 'y': -59.364, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081475912, 'packet': 'position', 'x': 399.623, 'y': -59.173, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081475962, 'packet': 'position', 'x': 399.683, 'y': -59.064, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081476012, 'packet': 'position', 'x': 399.737, 'y': -59.035, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081476061, 'packet': 'position', 'x': 399.786, 'y': -59.086, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081476112, 'packet': 'position', 'x': 399.831, 'y': -59.214, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081476162, 'packet': 'position', 'x': 399.871, 'y': -59.418, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081476212, 'packet': 'position', 'x': 399.908, 'y': -59.696, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081477734, 'packet': 'position_look', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081477767, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081477818, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081478769, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081479773, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081480774, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081481774, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081482774, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081483774, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081484775, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081485774, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081486775, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797081470825, 'dir': 'in', 'teleportId': 1845, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081470825, 'dir': 'out', 'confirmId': 1845}, {'atMs': 1797081470826, 'dir': 'in', 'teleportId': 1846, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081470826, 'dir': 'out', 'confirmId': 1846}, {'atMs': 1797081470826, 'dir': 'in', 'teleportId': 1847, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081470826, 'dir': 'out', 'confirmId': 1847}, {'atMs': 1797081470826, 'dir': 'in', 'teleportId': 1848, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081470826, 'dir': 'out', 'confirmId': 1848}, {'atMs': 1797081470826, 'dir': 'in', 'teleportId': 1849, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081470826, 'dir': 'out', 'confirmId': 1849}, {'atMs': 1797081470826, 'dir': 'in', 'teleportId': 1850, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081470826, 'dir': 'out', 'confirmId': 1850}, {'atMs': 1797081470826, 'dir': 'in', 'teleportId': 1851, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081470826, 'dir': 'out', 'confirmId': 1851}, {'atMs': 1797081470826, 'dir': 'in', 'teleportId': 1852, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081470826, 'dir': 'out', 'confirmId': 1852}, {'atMs': 1797081470826, 'dir': 'in', 'teleportId': 1853, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081470826, 'dir': 'out', 'confirmId': 1853}, {'atMs': 1797081476233, 'dir': 'in', 'teleportId': 1854, 'x': 9.5, 'y': -62, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081476233, 'dir': 'out', 'confirmId': 1854}], 'client_now': {'x': 9.5, 'y': -62, 'z': -1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5654}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797081510620, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081518592, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797081515736, 'packet': 'position', 'x': 400.356, 'y': -59.364, 'z': 403.608, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081515786, 'packet': 'position', 'x': 400.528, 'y': -59.173, 'z': 403.706, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081515836, 'packet': 'position', 'x': 400.685, 'y': -59.064, 'z': 403.796, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081515885, 'packet': 'position', 'x': 400.828, 'y': -59.035, 'z': 403.878, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081515936, 'packet': 'position', 'x': 400.958, 'y': -59.086, 'z': 403.952, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081515986, 'packet': 'position', 'x': 401.076, 'y': -59.214, 'z': 404.02, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081516037, 'packet': 'position', 'x': 401.184, 'y': -59.418, 'z': 404.081, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081516087, 'packet': 'position', 'x': 401.282, 'y': -59.696, 'z': 404.137, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081516137, 'packet': 'position', 'x': 401.371, 'y': -60, 'z': 404.188, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081516187, 'packet': 'position', 'x': 401.452, 'y': -60, 'z': 404.235, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081516238, 'packet': 'position', 'x': 401.496, 'y': -60, 'z': 404.26, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081516287, 'packet': 'position', 'x': 401.521, 'y': -60, 'z': 404.274, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081516337, 'packet': 'position', 'x': 401.534, 'y': -60, 'z': 404.282, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081516388, 'packet': 'position', 'x': 401.541, 'y': -60, 'z': 404.286, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081516437, 'packet': 'position', 'x': 401.545, 'y': -60, 'z': 404.286, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081518533, 'packet': 'position_look', 'x': 8.5, 'y': -60, 'z': -6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081518541, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081518592, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081519545, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081520546, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081521549, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081522552, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081523553, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081524557, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081525557, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797081510326, 'dir': 'in', 'teleportId': 2605, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081510326, 'dir': 'out', 'confirmId': 2605}, {'atMs': 1797081510326, 'dir': 'in', 'teleportId': 2606, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081510326, 'dir': 'out', 'confirmId': 2606}, {'atMs': 1797081510326, 'dir': 'in', 'teleportId': 2607, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081510326, 'dir': 'out', 'confirmId': 2607}, {'atMs': 1797081510326, 'dir': 'in', 'teleportId': 2608, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081510326, 'dir': 'out', 'confirmId': 2608}, {'atMs': 1797081510326, 'dir': 'in', 'teleportId': 2609, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081510326, 'dir': 'out', 'confirmId': 2609}, {'atMs': 1797081510326, 'dir': 'in', 'teleportId': 2610, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081510326, 'dir': 'out', 'confirmId': 2610}, {'atMs': 1797081510326, 'dir': 'in', 'teleportId': 2611, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081510326, 'dir': 'out', 'confirmId': 2611}, {'atMs': 1797081510326, 'dir': 'in', 'teleportId': 2612, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081510326, 'dir': 'out', 'confirmId': 2612}, {'atMs': 1797081510326, 'dir': 'in', 'teleportId': 2613, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081510326, 'dir': 'out', 'confirmId': 2613}, {'atMs': 1797081517032, 'dir': 'in', 'teleportId': 2614, 'x': 8.5, 'y': -60, 'z': -6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081517032, 'dir': 'out', 'confirmId': 2614}], 'client_now': {'x': 8.5, 'y': -60, 'z': -6.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 4, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797081553534, 'packet': 'position_look', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797081553558, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 24}, {'atMs': 1797081553607, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 49}, {'atMs': 1797081554560, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 953}, {'atMs': 1797081555559, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1797081556563, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797081557565, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797081558567, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797081559567, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797081560568, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797081561569, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797081562573, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797081563577, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797081564577, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}], 'teleports': [{'atMs': 1797081549824, 'dir': 'in', 'teleportId': 3547, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549824, 'dir': 'out', 'confirmId': 3547}, {'atMs': 1797081549824, 'dir': 'in', 'teleportId': 3548, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549824, 'dir': 'out', 'confirmId': 3548}, {'atMs': 1797081549824, 'dir': 'in', 'teleportId': 3549, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549824, 'dir': 'out', 'confirmId': 3549}, {'atMs': 1797081549824, 'dir': 'in', 'teleportId': 3550, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549824, 'dir': 'out', 'confirmId': 3550}, {'atMs': 1797081549825, 'dir': 'in', 'teleportId': 3551, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549825, 'dir': 'out', 'confirmId': 3551}, {'atMs': 1797081549825, 'dir': 'in', 'teleportId': 3552, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549825, 'dir': 'out', 'confirmId': 3552}, {'atMs': 1797081549825, 'dir': 'in', 'teleportId': 3553, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549825, 'dir': 'out', 'confirmId': 3553}, {'atMs': 1797081549825, 'dir': 'in', 'teleportId': 3554, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549825, 'dir': 'out', 'confirmId': 3554}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3555, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3555}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3556, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3556}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3557, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3557}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3558, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3558}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3559, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3559}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3560, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3560}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3561, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3561}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3562, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3562}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3563, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3563}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3564, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3564}, {'atMs': 1797081549826, 'dir': 'in', 'teleportId': 3565, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081549826, 'dir': 'out', 'confirmId': 3565}, {'atMs': 1797081552035, 'dir': 'in', 'teleportId': 3566, 'x': -9.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081552035, 'dir': 'out', 'confirmId': 3566}], 'client_now': {'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}], 'first_attempt': False}), (2, {'ok': True, 'id': 266, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797081571346, 'packet': 'position', 'x': 404.771, 'y': -59.639, 'z': 396.608, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797081571396, 'packet': 'position', 'x': 404.979, 'y': -59.364, 'z': 396.544, 'onGround': False, 'finite': True, 'dx': 0.208, 'dy': 0.275, 'dz': -0.064, 'gapMs': 50}, {'atMs': 1797081571446, 'packet': 'position', 'x': 405.169, 'y': -59.173, 'z': 396.486, 'onGround': False, 'finite': True, 'dx': 0.19, 'dy': 0.191, 'dz': -0.058, 'gapMs': 50}, {'atMs': 1797081571496, 'packet': 'position', 'x': 405.342, 'y': -59.064, 'z': 396.433, 'onGround': False, 'finite': True, 'dx': 0.173, 'dy': 0.109, 'dz': -0.053, 'gapMs': 50}, {'atMs': 1797081571546, 'packet': 'position', 'x': 405.5, 'y': -59.035, 'z': 396.385, 'onGround': False, 'finite': True, 'dx': 0.158, 'dy': 0.029, 'dz': -0.048, 'gapMs': 50}, {'atMs': 1797081571596, 'packet': 'position', 'x': 405.643, 'y': -59.086, 'z': 396.342, 'onGround': False, 'finite': True, 'dx': 0.143, 'dy': -0.051, 'dz': -0.043, 'gapMs': 50}, {'atMs': 1797081571646, 'packet': 'position', 'x': 405.773, 'y': -59.214, 'z': 396.302, 'onGround': False, 'finite': True, 'dx': 0.13, 'dy': -0.128, 'dz': -0.04, 'gapMs': 50}, {'atMs': 1797081571696, 'packet': 'position', 'x': 405.892, 'y': -59.418, 'z': 396.266, 'onGround': False, 'finite': True, 'dx': 0.119, 'dy': -0.204, 'dz': -0.036, 'gapMs': 50}, {'atMs': 1797081571745, 'packet': 'position', 'x': 406, 'y': -59.696, 'z': 396.233, 'onGround': False, 'finite': True, 'dx': 0.108, 'dy': -0.278, 'dz': -0.033, 'gapMs': 49}, {'atMs': 1797081571795, 'packet': 'position', 'x': 406.098, 'y': -60, 'z': 396.203, 'onGround': True, 'finite': True, 'dx': 0.098, 'dy': -0.304, 'dz': -0.03, 'gapMs': 50}, {'atMs': 1797081571846, 'packet': 'position', 'x': 406.187, 'y': -60, 'z': 396.175, 'onGround': True, 'finite': True, 'dx': 0.089, 'dy': 0, 'dz': -0.028, 'gapMs': 51}, {'atMs': 1797081571895, 'packet': 'position', 'x': 406.236, 'y': -60, 'z': 396.16, 'onGround': True, 'finite': True, 'dx': 0.049, 'dy': 0, 'dz': -0.015, 'gapMs': 49}, {'atMs': 1797081571946, 'packet': 'position', 'x': 406.263, 'y': -60, 'z': 396.152, 'onGround': True, 'finite': True, 'dx': 0.027, 'dy': 0, 'dz': -0.008, 'gapMs': 51}, {'atMs': 1797081571997, 'packet': 'position', 'x': 406.277, 'y': -60, 'z': 396.148, 'onGround': True, 'finite': True, 'dx': 0.014, 'dy': 0, 'dz': -0.004, 'gapMs': 51}, {'atMs': 1797081572047, 'packet': 'position', 'x': 406.285, 'y': -60, 'z': 396.148, 'onGround': True, 'finite': True, 'dx': 0.008, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797081572096, 'packet': 'position', 'x': 406.29, 'y': -60, 'z': 396.148, 'onGround': True, 'finite': True, 'dx': 0.005, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797081574233, 'packet': 'position_look', 'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': False, 'finite': True, 'dx': -396.79, 'dy': -2, 'dz': -385.648, 'gapMs': 2137}, {'atMs': 1797081574249, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 16}, {'atMs': 1797081574300, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 51}, {'atMs': 1797081575251, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 951}, {'atMs': 1797081576255, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797081577257, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797081578256, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 999}, {'atMs': 1797081579256, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797081580257, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797081581257, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797081582257, 'packet': 'position', 'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}], 'teleports': [{'atMs': 1797081566175, 'dir': 'in', 'teleportId': 4071, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566175, 'dir': 'out', 'confirmId': 4071}, {'atMs': 1797081566175, 'dir': 'in', 'teleportId': 4072, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566175, 'dir': 'out', 'confirmId': 4072}, {'atMs': 1797081566175, 'dir': 'in', 'teleportId': 4073, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566175, 'dir': 'out', 'confirmId': 4073}, {'atMs': 1797081566175, 'dir': 'in', 'teleportId': 4074, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566175, 'dir': 'out', 'confirmId': 4074}, {'atMs': 1797081566175, 'dir': 'in', 'teleportId': 4075, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566175, 'dir': 'out', 'confirmId': 4075}, {'atMs': 1797081566175, 'dir': 'in', 'teleportId': 4076, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566175, 'dir': 'out', 'confirmId': 4076}, {'atMs': 1797081566175, 'dir': 'in', 'teleportId': 4077, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566175, 'dir': 'out', 'confirmId': 4077}, {'atMs': 1797081566175, 'dir': 'in', 'teleportId': 4078, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566175, 'dir': 'out', 'confirmId': 4078}, {'atMs': 1797081566176, 'dir': 'in', 'teleportId': 4079, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566176, 'dir': 'out', 'confirmId': 4079}, {'atMs': 1797081566176, 'dir': 'in', 'teleportId': 4080, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566176, 'dir': 'out', 'confirmId': 4080}, {'atMs': 1797081566176, 'dir': 'in', 'teleportId': 4081, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566176, 'dir': 'out', 'confirmId': 4081}, {'atMs': 1797081566176, 'dir': 'in', 'teleportId': 4082, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566176, 'dir': 'out', 'confirmId': 4082}, {'atMs': 1797081566176, 'dir': 'in', 'teleportId': 4083, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566176, 'dir': 'out', 'confirmId': 4083}, {'atMs': 1797081566176, 'dir': 'in', 'teleportId': 4084, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566176, 'dir': 'out', 'confirmId': 4084}, {'atMs': 1797081566176, 'dir': 'in', 'teleportId': 4085, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566176, 'dir': 'out', 'confirmId': 4085}, {'atMs': 1797081566176, 'dir': 'in', 'teleportId': 4086, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566176, 'dir': 'out', 'confirmId': 4086}, {'atMs': 1797081566176, 'dir': 'in', 'teleportId': 4087, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566176, 'dir': 'out', 'confirmId': 4087}, {'atMs': 1797081566176, 'dir': 'in', 'teleportId': 4088, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081566176, 'dir': 'out', 'confirmId': 4088}, {'atMs': 1797081567364, 'dir': 'in', 'teleportId': 4089, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081567364, 'dir': 'out', 'confirmId': 4089}, {'atMs': 1797081572733, 'dir': 'in', 'teleportId': 4090, 'x': 9.5, 'y': -62, 'z': 10.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081572733, 'dir': 'out', 'confirmId': 4090}], 'client_now': {'x': 9.5, 'y': -62, 'z': 10.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4683}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 1, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797081600130, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081607193, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797081604439, 'packet': 'position', 'x': 395.7, 'y': -60, 'z': 395.595, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081604489, 'packet': 'position', 'x': 395.7, 'y': -60, 'z': 395.57, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081604539, 'packet': 'position', 'x': 395.7, 'y': -60, 'z': 395.557, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081604589, 'packet': 'position', 'x': 395.7, 'y': -60, 'z': 395.55, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081604639, 'packet': 'position', 'x': 395.7, 'y': -60, 'z': 395.546, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081605190, 'packet': 'position', 'x': 395.541, 'y': -59.639, 'z': 395.912, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081605240, 'packet': 'position', 'x': 395.453, 'y': -59.364, 'z': 396.113, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081605290, 'packet': 'position', 'x': 395.374, 'y': -59.173, 'z': 396.295, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081605340, 'packet': 'position', 'x': 395.302, 'y': -59.064, 'z': 396.461, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081605390, 'packet': 'position', 'x': 395.236, 'y': -59.035, 'z': 396.612, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081605440, 'packet': 'position', 'x': 395.177, 'y': -59.086, 'z': 396.749, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081605490, 'packet': 'position', 'x': 395.122, 'y': -59.214, 'z': 396.874, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081605540, 'packet': 'position', 'x': 395.073, 'y': -59.418, 'z': 396.988, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081605589, 'packet': 'position', 'x': 395.028, 'y': -59.696, 'z': 397.091, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081607132, 'packet': 'position_look', 'x': 5.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081607143, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081607193, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081608143, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081609147, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081610148, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081611148, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081612150, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081613151, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081614151, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081615151, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797081599876, 'dir': 'in', 'teleportId': 4478, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081599876, 'dir': 'out', 'confirmId': 4478}, {'atMs': 1797081599876, 'dir': 'in', 'teleportId': 4479, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081599876, 'dir': 'out', 'confirmId': 4479}, {'atMs': 1797081599876, 'dir': 'in', 'teleportId': 4480, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081599876, 'dir': 'out', 'confirmId': 4480}, {'atMs': 1797081599876, 'dir': 'in', 'teleportId': 4481, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081599876, 'dir': 'out', 'confirmId': 4481}, {'atMs': 1797081599876, 'dir': 'in', 'teleportId': 4482, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081599876, 'dir': 'out', 'confirmId': 4482}, {'atMs': 1797081599876, 'dir': 'in', 'teleportId': 4483, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081599876, 'dir': 'out', 'confirmId': 4483}, {'atMs': 1797081599876, 'dir': 'in', 'teleportId': 4484, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081599876, 'dir': 'out', 'confirmId': 4484}, {'atMs': 1797081599876, 'dir': 'in', 'teleportId': 4485, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081599876, 'dir': 'out', 'confirmId': 4485}, {'atMs': 1797081599876, 'dir': 'in', 'teleportId': 4486, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081599876, 'dir': 'out', 'confirmId': 4486}, {'atMs': 1797081605633, 'dir': 'in', 'teleportId': 4487, 'x': 5.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081605633, 'dir': 'out', 'confirmId': 4487}], 'client_now': {'x': 5.5, 'y': -60, 'z': 5.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797081639376, 'dir': 'out', 'confirmId': 4905}], 'client_now': {'x': 398.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 2
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 50, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(110468, 3, 6), (110475, 3, 1), (110479, 4, -4), (110485, 3, 17), (110542, 3, 12), (110544, 3, 2), (110547, 3, 1), (110548, 3, 16), (110549, 3, 1), (110550, 3, 1), (110551, 3, 1), (110552, 3, 1), (110740, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 4
         id=5606 seq=5606 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110478 seq=106095 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=110612 seq=106229 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}, {'op': 22, 'applied': 1}] claim=[]
         id=110739 seq=106356 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=22 UNDO COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 110468, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110475, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110479, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 110485, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110542, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110544, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110547, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110548, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110549, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110550, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110551, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110552, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110740, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73610ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (47938ms)
------------------------------------------------------------------------
2/4 passed, 2 failed, 0 not run in 389.3s (engine=mysql)
  [real-client] 2/4 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[12:49:39 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[12:49:41 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1870ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[12:49:47 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[12:49:48 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7821aaef]
[12:49:48 INFO]: [WorldEdit] Default configuration file written: config.yml
[12:49:48 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[12:49:48 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[12:49:54 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[12:49:54 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[12:49:54 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[12:49:54 INFO]: [Chronicle] WorldEdit integration attached.
[12:49:54 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 489ms (backend=mysql, server-id=server-1, locale=en_US)
[12:52:06 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[12:52:09 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[12:53:38] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:07:22] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:07:38] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:07:58] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:09:01] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:09:15] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[13:26:49] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:26:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:26:50] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:26:52] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:26:54] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:26:59] [RCON Client /127.0.0.1 #923/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:12] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:26:58] [Server thread/INFO]: TestBotB lost connection: Server closed
[13:26:58] [Server thread/INFO]: TestBot lost connection: Server closed
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:46] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[13:51:47] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 12:49 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5357ms)
[PASS] T02-block-break-capture (2560ms)
[PASS] T03-blockstate-fidelity (3346ms)
[PASS] T04-rollback-basic (9407ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10135ms)
[PASS] T52-conflict-skip-is-reported (16859ms)
[PASS] T08-container-transactions (6228ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (15918ms)
[PASS] T11-sign-text (3443ms)
[PASS] T12-multiblock-door (3449ms)
[PASS] T13-integrity-verify (3048ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3271ms)
[PASS] T16-dashboard-security (20ms)
[PASS] T17-i18n-completeness (24ms)
[PASS] T18-italian-locale-live (3580ms)
[PASS] T19-inventory-restore (2152ms)
[PASS] T21-multi-click-no-double-count (4168ms)
[PASS] T22-worldedit-integration (19167ms)
[PASS] T24-hash-chain-tamper-detection (9533ms)
[PASS] T25-overwrite-permission-gate (3768ms)
[PASS] T26-purge-safety (6049ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (53644ms)
[PASS] T29-recovery-after-crash (16037ms)
[FAIL] T32-undo-inventory-owner-not-requester (36814ms)
[PASS] T31-version-subcommand (66ms)
[PASS] T30-multiblock-partner-capture (14707ms)
[PASS] T57-interaction-ack-is-authoritative (24949ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (94549ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57063ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35664ms)
[PASS] T36-concurrent-actors-attribution (32351ms)
[PASS] T37-perf-counters-reconcile (496ms)
[PASS] T38-shutdown-under-load-durability (55459ms)
[PASS] T39-db-unavailable-spill-and-replay (152945ms)
[PASS] T40-worker-exception-spill-and-replay (77236ms)
[PASS] T41-disk-full-fails-visibly (80264ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82832ms)
[PASS] T49-resume-after-crash (86313ms)
[PASS] T50-resume-idempotent (17072ms)
[PASS] T51-resume-refuses-conflict (77029ms)
[PASS] T53-unloaded-chunks-during-operation (76514ms)
[PASS] T54-concurrent-rollback-requests (50588ms)
[PASS] T55-api-flood-backpressure (139109ms)
[FAIL] T56-unsupported-recovery-is-refused (73091ms)
[FAIL] T59-nonfinite-movement-never-teleported (87429ms)
retrying failed tests: T32 T56 T58 T59
[PASS] T32-undo-inventory-owner-not-requester (21565ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (246158ms)
[FAIL] T56-unsupported-recovery-is-refused (73610ms)
[PASS] T59-nonfinite-movement-never-teleported (47938ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 64,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback#run2",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run2",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
