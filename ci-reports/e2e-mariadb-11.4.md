## Provenance

```
commit=1c03c792ba9d845276892d9b4961036ad3098215
run_id=48991791508
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T16:26:27Z
```
# Database end-to-end world evidence

Run: 48991791508  Commit: 1c03c792ba9d845276892d9b4961036ad3098215
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12007ms)
[PASS] T02-block-break-capture (3416ms)
[PASS] T03-blockstate-fidelity (3408ms)
[PASS] T04-rollback-basic (9474ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (10261ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16980ms)
[PASS] T08-container-transactions (6295ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (15969ms)
[PASS] T11-sign-text (3552ms)
[PASS] T12-multiblock-door (3537ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3612ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (4203ms)
[PASS] T22-worldedit-integration (18465ms)
[PASS] T24-hash-chain-tamper-detection (9562ms)
[PASS] T25-overwrite-permission-gate (3793ms)
[PASS] T26-purge-safety (6062ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61674ms)
[PASS] T29-recovery-after-crash (10631ms)
[FAIL] T32-undo-inventory-owner-not-requester (29578ms)
       the requester's inventory must be unchanged by the undo: expected [('purpur_block', 3)], got []
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (15200ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25052ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (87450ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 104, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': 'oak_door', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'no server block_change packet', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797089773463, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797089787502, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797089798131, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797089799285, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797089806346, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797089813106, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797089829343, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797089838216, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797089838916, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797089850952, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797089847841, 'packet': 'position', 'x': 397.57, 'y': -60, 'z': 408.801, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089847892, 'packet': 'position', 'x': 397.613, 'y': -60, 'z': 408.884, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089847942, 'packet': 'position', 'x': 397.636, 'y': -60, 'z': 408.93, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089847992, 'packet': 'position', 'x': 397.649, 'y': -60, 'z': 408.954, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089848042, 'packet': 'position', 'x': 397.656, 'y': -60, 'z': 408.968, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089848092, 'packet': 'position', 'x': 397.66, 'y': -60, 'z': 408.975, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089848142, 'packet': 'position', 'x': 397.66, 'y': -60, 'z': 408.979, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089848846, 'packet': 'position', 'x': 397.842, 'y': -59.639, 'z': 409.335, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089848897, 'packet': 'position', 'x': 397.941, 'y': -59.364, 'z': 409.53, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089848947, 'packet': 'position', 'x': 398.032, 'y': -59.173, 'z': 409.707, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089848997, 'packet': 'position', 'x': 398.114, 'y': -59.064, 'z': 409.867, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089849047, 'packet': 'position', 'x': 398.189, 'y': -59.035, 'z': 410.014, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089849098, 'packet': 'position', 'x': 398.258, 'y': -59.086, 'z': 410.147, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089849149, 'packet': 'position', 'x': 398.32, 'y': -59.214, 'z': 410.269, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089849199, 'packet': 'position', 'x': 398.376, 'y': -59.418, 'z': 410.379, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089849250, 'packet': 'position', 'x': 398.428, 'y': -59.696, 'z': 410.479, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089849300, 'packet': 'position', 'x': 398.474, 'y': -60, 'z': 410.571, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089849350, 'packet': 'position', 'x': 398.517, 'y': -60, 'z': 410.654, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089850888, 'packet': 'position_look', 'x': -5.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089850903, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797089850952, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797089851902, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089852902, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089853903, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797089854904, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797089838097, 'dir': 'in', 'teleportId': 34, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089838097, 'dir': 'out', 'confirmId': 34}, {'atMs': 1797089838097, 'dir': 'in', 'teleportId': 35, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089838097, 'dir': 'out', 'confirmId': 35}, {'atMs': 1797089838098, 'dir': 'in', 'teleportId': 36, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089838098, 'dir': 'out', 'confirmId': 36}, {'atMs': 1797089838098, 'dir': 'in', 'teleportId': 37, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089838098, 'dir': 'out', 'confirmId': 37}, {'atMs': 1797089838099, 'dir': 'in', 'teleportId': 38, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089838099, 'dir': 'out', 'confirmId': 38}, {'atMs': 1797089838099, 'dir': 'in', 'teleportId': 39, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089838099, 'dir': 'out', 'confirmId': 39}, {'atMs': 1797089838099, 'dir': 'in', 'teleportId': 40, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089838099, 'dir': 'out', 'confirmId': 40}, {'atMs': 1797089838100, 'dir': 'in', 'teleportId': 41, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089838100, 'dir': 'out', 'confirmId': 41}, {'atMs': 1797089838854, 'dir': 'in', 'teleportId': 42, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089838854, 'dir': 'out', 'confirmId': 42}, {'atMs': 1797089849388, 'dir': 'in', 'teleportId': 43, 'x': -5.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089849388, 'dir': 'out', 'confirmId': 43}], 'client_now': {'x': -8.03045081486585, 'y': -60, 'z': 3.2546859756814444, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797089878686, 'dir': 'out', 'confirmId': 54}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57819ms)
[PASS] T34-payload-format-coexistence (36ms)
[PASS] T35-burst-no-loss-and-ordering (35847ms)
[PASS] T36-concurrent-actors-attribution (32535ms)
[PASS] T37-perf-counters-reconcile (538ms)
       queue depth at stop=0 peak=2958 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60333ms)
[PASS] T39-db-unavailable-spill-and-replay (160071ms)
[PASS] T40-worker-exception-spill-and-replay (82320ms)
[PASS] T41-disk-full-fails-visibly (86112ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92232ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (93199ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17097ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', 'TestBotB was slain by Zombie']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (92225ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (79730ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51018ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.3s; peak=4607 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.075 us/event over 21900 samples
[PASS] T55-api-flood-backpressure (139693ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(111313, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5812 seq=5812 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111312 seq=107172 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #111313 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was shot by Skeleton']
       [refusal] first recovery selected records: [{'id': 111313, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': -0.5, 'y': -62, 'z': 7.5} deaths=7
[FAIL] T56-unsupported-recovery-is-refused (34279ms)
       NameError: name 'once' is not defined
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 4 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -2.2681638096250727, 'y': -60, 'z': -0.125782367485072, 'onGround': True, 'velocity': {'x': -0.002429207846686686, 'y': -0.0784000015258789, 'z': 0.004823936614259111}}
            teleport handshake: [{'atMs': 1797091071232, 'dir': 'in', 'teleportId': 119, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091071232, 'dir': 'out', 'confirmId': 119}, {'atMs': 1797091080560, 'dir': 'in', 'teleportId': 120, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091080560, 'dir': 'out', 'confirmId': 120}, {'atMs': 1797091081880, 'dir': 'in', 'teleportId': 121, 'x': 2.5, 'y': -60, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091081880, 'dir': 'out', 'confirmId': 121}]
            last moves: [{'atMs': 1797091095869, 'packet': 'position', 'x': -2.213, 'y': -60, 'z': -0.235, 'onGround': True, 'finite': True, 'dx': -0.03, 'dy': -0.221, 'dz': 0.059, 'gapMs': 50}, {'atMs': 1797091095919, 'packet': 'position', 'x': -2.241, 'y': -60, 'z': -0.18, 'onGround': True, 'finite': True, 'dx': -0.028, 'dy': 0, 'dz': 0.055, 'gapMs': 50}, {'atMs': 1797091095969, 'packet': 'position', 'x': -2.256, 'y': -60, 'z': -0.151, 'onGround': True, 'finite': True, 'dx': -0.015, 'dy': 0, 'dz': 0.029, 'gapMs': 50}, {'atMs': 1797091096019, 'packet': 'position', 'x': -2.264, 'y': -60, 'z': -0.135, 'onGround': True, 'finite': True, 'dx': -0.008, 'dy': 0, 'dz': 0.016, 'gapMs': 50}, {'atMs': 1797091096069, 'packet': 'position', 'x': -2.268, 'y': -60, 'z': -0.126, 'onGround': True, 'finite': True, 'dx': -0.004, 'dy': 0, 'dz': 0.009, 'gapMs': 50}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -14.543924506448485, 'y': -60, 'z': -3.8931086518580624, 'onGround': True, 'velocity': {'x': -0.03450825908246616, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797091113415, 'dir': 'in', 'teleportId': 136, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091113415, 'dir': 'out', 'confirmId': 136}, {'atMs': 1797091113416, 'dir': 'in', 'teleportId': 137, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091113416, 'dir': 'out', 'confirmId': 137}, {'atMs': 1797091113724, 'dir': 'in', 'teleportId': 138, 'x': -6.5, 'y': -60, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091113724, 'dir': 'out', 'confirmId': 138}]
            last moves: [{'atMs': 1797091128756, 'packet': 'position', 'x': -14.251, 'y': -59.447, 'z': -3.893, 'onGround': False, 'finite': True, 'dx': -0.092, 'dy': -0.051, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091128807, 'packet': 'position', 'x': -14.335, 'y': -59.575, 'z': -3.893, 'onGround': False, 'finite': True, 'dx': -0.084, 'dy': -0.128, 'dz': 0, 'gapMs': 51}, {'atMs': 1797091128856, 'packet': 'position', 'x': -14.411, 'y': -59.779, 'z': -3.893, 'onGround': False, 'finite': True, 'dx': -0.076, 'dy': -0.204, 'dz': 0, 'gapMs': 49}, {'atMs': 1797091128907, 'packet': 'position', 'x': -14.481, 'y': -60, 'z': -3.893, 'onGround': True, 'finite': True, 'dx': -0.07, 'dy': -0.221, 'dz': 0, 'gapMs': 51}, {'atMs': 1797091128956, 'packet': 'position', 'x': -14.544, 'y': -60, 'z': -3.893, 'onGround': True, 'finite': True, 'dx': -0.063, 'dy': 0, 'dz': 0, 'gapMs': 49}]
         #3 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 12.989360994443151, 'y': -59.533652496278286, 'z': -0.34235278986493883, 'onGround': False, 'velocity': {'x': 0, 'y': 0.10899805576868063, 'z': -0.12197913}}
            teleport handshake: [{'atMs': 1797091146310, 'dir': 'in', 'teleportId': 194, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091146310, 'dir': 'out', 'confirmId': 194}, {'atMs': 1797091146623, 'dir': 'in', 'teleportId': 195, 'x': 2.5, 'y': -60, 'z': 3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091146623, 'dir': 'out', 'confirmId': 195}, {'atMs': 1797091154975, 'dir': 'in', 'teleportId': 196, 'x': 6.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091154975, 'dir': 'out', 'confirmId': 196}]
            last moves: [{'atMs': 1797091163214, 'packet': 'position', 'x': 12.916, 'y': -60, 'z': 0.001, 'onGround': True, 'finite': True, 'dx': 0.052, 'dy': -0.221, 'dz': 0.026, 'gapMs': 51}, {'atMs': 1797091163264, 'packet': 'position', 'x': 12.963, 'y': -60, 'z': 0.024, 'onGround': True, 'finite': True, 'dx': 0.047, 'dy': 0, 'dz': 0.023, 'gapMs': 50}, {'atMs': 1797091163315, 'packet': 'position', 'x': 12.989, 'y': -60, 'z': 0.037, 'onGround': True, 'finite': True, 'dx': 0.026, 'dy': 0, 'dz': 0.013, 'gapMs': 51}, {'atMs': 1797091163365, 'packet': 'position', 'x': 12.989, 'y': -59.725, 'z': -0.208, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.275, 'dz': -0.245, 'gapMs': 50}, {'atMs': 1797091163415, 'packet': 'position', 'x': 12.989, 'y': -59.534, 'z': -0.342, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.191, 'dz': -0.134, 'gapMs': 50}]
         #4 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 403.6518472649937, 'y': -60, 'z': 407.12165338642467, 'onGround': True, 'velocity': {'x': -0.0019340976272088704, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797091180816, 'dir': 'out', 'confirmId': 343}]
[FAIL] T59-nonfinite-movement-never-teleported (149143ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1657.6s (engine=mysql)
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
[PASS] T32-undo-inventory-owner-not-requester (22469ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=False computedDigMs=37500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 2195}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 2: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4565}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (160154ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 309, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797091217768, 'packet': 'position', 'x': 394.841, 'y': -59.425, 'z': 398.168, 'onGround': False, 'finite': True, 'dx': -0.076, 'dy': 0.109, 'dz': 0.087, 'gapMs': 49}, {'atMs': 1797091217819, 'packet': 'position', 'x': 394.772, 'y': -59.396, 'z': 398.246, 'onGround': False, 'finite': True, 'dx': -0.069, 'dy': 0.029, 'dz': 0.078, 'gapMs': 51}, {'atMs': 1797091217869, 'packet': 'position', 'x': 394.709, 'y': -59.447, 'z': 398.318, 'onGround': False, 'finite': True, 'dx': -0.063, 'dy': -0.051, 'dz': 0.072, 'gapMs': 50}, {'atMs': 1797091217919, 'packet': 'position', 'x': 394.652, 'y': -59.575, 'z': 398.383, 'onGround': False, 'finite': True, 'dx': -0.057, 'dy': -0.128, 'dz': 0.065, 'gapMs': 50}, {'atMs': 1797091217970, 'packet': 'position', 'x': 394.6, 'y': -59.779, 'z': 398.442, 'onGround': False, 'finite': True, 'dx': -0.052, 'dy': -0.204, 'dz': 0.059, 'gapMs': 51}, {'atMs': 1797091218019, 'packet': 'position', 'x': 394.553, 'y': -60, 'z': 398.496, 'onGround': True, 'finite': True, 'dx': -0.047, 'dy': -0.221, 'dz': 0.054, 'gapMs': 49}, {'atMs': 1797091218069, 'packet': 'position', 'x': 394.51, 'y': -60, 'z': 398.545, 'onGround': True, 'finite': True, 'dx': -0.043, 'dy': 0, 'dz': 0.049, 'gapMs': 50}, {'atMs': 1797091218119, 'packet': 'position', 'x': 394.487, 'y': -60, 'z': 398.572, 'onGround': True, 'finite': True, 'dx': -0.023, 'dy': 0, 'dz': 0.027, 'gapMs': 50}, {'atMs': 1797091218169, 'packet': 'position', 'x': 394.474, 'y': -60, 'z': 398.586, 'onGround': True, 'finite': True, 'dx': -0.013, 'dy': 0, 'dz': 0.014, 'gapMs': 50}, {'atMs': 1797091218219, 'packet': 'position', 'x': 394.467, 'y': -60, 'z': 398.594, 'onGround': True, 'finite': True, 'dx': -0.007, 'dy': 0, 'dz': 0.008, 'gapMs': 50}, {'atMs': 1797091218270, 'packet': 'position', 'x': 394.463, 'y': -60, 'z': 398.599, 'onGround': True, 'finite': True, 'dx': -0.004, 'dy': 0, 'dz': 0.005, 'gapMs': 51}, {'atMs': 1797091218369, 'packet': 'position', 'x': 394.349, 'y': -59.725, 'z': 398.788, 'onGround': False, 'finite': True, 'dx': -0.114, 'dy': 0.275, 'dz': 0.189, 'gapMs': 99}, {'atMs': 1797091218420, 'packet': 'position', 'x': 394.286, 'y': -59.534, 'z': 398.891, 'onGround': False, 'finite': True, 'dx': -0.063, 'dy': 0.191, 'dz': 0.103, 'gapMs': 51}, {'atMs': 1797091218469, 'packet': 'position', 'x': 394.229, 'y': -59.425, 'z': 398.985, 'onGround': False, 'finite': True, 'dx': -0.057, 'dy': 0.109, 'dz': 0.094, 'gapMs': 49}, {'atMs': 1797091218520, 'packet': 'position', 'x': 394.178, 'y': -59.396, 'z': 399.071, 'onGround': False, 'finite': True, 'dx': -0.051, 'dy': 0.029, 'dz': 0.086, 'gapMs': 51}, {'atMs': 1797091218570, 'packet': 'position', 'x': 394.13, 'y': -59.447, 'z': 399.148, 'onGround': False, 'finite': True, 'dx': -0.048, 'dy': -0.051, 'dz': 0.077, 'gapMs': 50}, {'atMs': 1797091218620, 'packet': 'position', 'x': 394.088, 'y': -59.575, 'z': 399.219, 'onGround': False, 'finite': True, 'dx': -0.042, 'dy': -0.128, 'dz': 0.071, 'gapMs': 50}, {'atMs': 1797091218669, 'packet': 'position', 'x': 394.049, 'y': -59.779, 'z': 399.284, 'onGround': False, 'finite': True, 'dx': -0.039, 'dy': -0.204, 'dz': 0.065, 'gapMs': 49}, {'atMs': 1797091218719, 'packet': 'position', 'x': 394.013, 'y': -60, 'z': 399.342, 'onGround': True, 'finite': True, 'dx': -0.036, 'dy': -0.221, 'dz': 0.058, 'gapMs': 50}, {'atMs': 1797091218770, 'packet': 'position', 'x': 393.981, 'y': -60, 'z': 399.396, 'onGround': True, 'finite': True, 'dx': -0.032, 'dy': 0, 'dz': 0.054, 'gapMs': 51}, {'atMs': 1797091218820, 'packet': 'position', 'x': 393.963, 'y': -60, 'z': 399.425, 'onGround': True, 'finite': True, 'dx': -0.018, 'dy': 0, 'dz': 0.029, 'gapMs': 50}, {'atMs': 1797091218870, 'packet': 'position', 'x': 393.702, 'y': -59.725, 'z': 399.37, 'onGround': False, 'finite': True, 'dx': -0.261, 'dy': 0.275, 'dz': -0.055, 'gapMs': 50}, {'atMs': 1797091218920, 'packet': 'position', 'x': 393.56, 'y': -59.534, 'z': 399.339, 'onGround': False, 'finite': True, 'dx': -0.142, 'dy': 0.191, 'dz': -0.031, 'gapMs': 50}, {'atMs': 1797091218971, 'packet': 'position', 'x': 393.43, 'y': -59.425, 'z': 399.312, 'onGround': False, 'finite': True, 'dx': -0.13, 'dy': 0.109, 'dz': -0.027, 'gapMs': 51}, {'atMs': 1797091219022, 'packet': 'position', 'x': 393.294, 'y': -59.376, 'z': 399.338, 'onGround': False, 'finite': True, 'dx': -0.136, 'dy': 0.049, 'dz': 0.026, 'gapMs': 51}, {'atMs': 1797091219071, 'packet': 'position', 'x': 393.169, 'y': -59.407, 'z': 399.361, 'onGround': False, 'finite': True, 'dx': -0.125, 'dy': -0.031, 'dz': 0.023, 'gapMs': 49}, {'atMs': 1797091219122, 'packet': 'position', 'x': 393.056, 'y': -59.516, 'z': 399.383, 'onGround': False, 'finite': True, 'dx': -0.113, 'dy': -0.109, 'dz': 0.022, 'gapMs': 51}, {'atMs': 1797091219173, 'packet': 'position', 'x': 392.954, 'y': -59.701, 'z': 399.402, 'onGround': False, 'finite': True, 'dx': -0.102, 'dy': -0.185, 'dz': 0.019, 'gapMs': 51}, {'atMs': 1797091219223, 'packet': 'position', 'x': 392.86, 'y': -59.961, 'z': 399.42, 'onGround': False, 'finite': True, 'dx': -0.094, 'dy': -0.26, 'dz': 0.018, 'gapMs': 50}, {'atMs': 1797091219274, 'packet': 'position', 'x': 392.775, 'y': -60, 'z': 399.436, 'onGround': True, 'finite': True, 'dx': -0.085, 'dy': -0.039, 'dz': 0.016, 'gapMs': 51}, {'atMs': 1797091220826, 'packet': 'position_look', 'x': -7.5, 'y': -60, 'z': 0.5, 'onGround': False, 'finite': True, 'dx': -400.275, 'dy': 0, 'dz': -398.936, 'gapMs': 1552}, {'atMs': 1797091220875, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 0.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797091220925, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1797091221875, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 950}, {'atMs': 1797091222876, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797091223879, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797091224881, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797091225884, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797091226890, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1006}, {'atMs': 1797091227891, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}], 'teleports': [{'atMs': 1797091195564, 'dir': 'in', 'teleportId': 527, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091195564, 'dir': 'out', 'confirmId': 527}, {'atMs': 1797091195564, 'dir': 'in', 'teleportId': 528, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091195564, 'dir': 'out', 'confirmId': 528}, {'atMs': 1797091195564, 'dir': 'in', 'teleportId': 529, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091195564, 'dir': 'out', 'confirmId': 529}, {'atMs': 1797091195565, 'dir': 'in', 'teleportId': 530, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091195565, 'dir': 'out', 'confirmId': 530}, {'atMs': 1797091195565, 'dir': 'in', 'teleportId': 531, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091195565, 'dir': 'out', 'confirmId': 531}, {'atMs': 1797091195565, 'dir': 'in', 'teleportId': 532, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091195565, 'dir': 'out', 'confirmId': 532}, {'atMs': 1797091195565, 'dir': 'in', 'teleportId': 533, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091195565, 'dir': 'out', 'confirmId': 533}, {'atMs': 1797091195566, 'dir': 'in', 'teleportId': 534, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091195566, 'dir': 'out', 'confirmId': 534}, {'atMs': 1797091195566, 'dir': 'in', 'teleportId': 535, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091195566, 'dir': 'out', 'confirmId': 535}, {'atMs': 1797091196075, 'dir': 'in', 'teleportId': 536, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091196075, 'dir': 'out', 'confirmId': 536}, {'atMs': 1797091212428, 'dir': 'in', 'teleportId': 537, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091212428, 'dir': 'out', 'confirmId': 537}, {'atMs': 1797091212430, 'dir': 'in', 'teleportId': 538, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091212430, 'dir': 'out', 'confirmId': 538}, {'atMs': 1797091212431, 'dir': 'in', 'teleportId': 539, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091212431, 'dir': 'out', 'confirmId': 539}, {'atMs': 1797091212431, 'dir': 'in', 'teleportId': 540, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091212431, 'dir': 'out', 'confirmId': 540}, {'atMs': 1797091212431, 'dir': 'in', 'teleportId': 541, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091212431, 'dir': 'out', 'confirmId': 541}, {'atMs': 1797091212432, 'dir': 'in', 'teleportId': 542, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091212432, 'dir': 'out', 'confirmId': 542}, {'atMs': 1797091212432, 'dir': 'in', 'teleportId': 543, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091212432, 'dir': 'out', 'confirmId': 543}, {'atMs': 1797091212432, 'dir': 'in', 'teleportId': 544, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091212432, 'dir': 'out', 'confirmId': 544}, {'atMs': 1797091213185, 'dir': 'in', 'teleportId': 545, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091213185, 'dir': 'out', 'confirmId': 545}, {'atMs': 1797091219326, 'dir': 'in', 'teleportId': 546, 'x': -7.5, 'y': -60, 'z': 0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091219326, 'dir': 'out', 'confirmId': 546}], 'client_now': {'x': -7.5, 'y': -60, 'z': 0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797091246066, 'dir': 'out', 'confirmId': 836}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (1, {'ok': True, 'id': 326, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': False, 'computed_dig_ms': 37500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 2195}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.72088475, 'y': -58.533652496278286, 'z': 398.24491}, 'aim_ms': 0, 'yaw_after_aim': 0.126, 'pitch_after_aim': -0.733, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797091246358, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091254878, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091255628, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797091267363, 'packet': 'position', 'x': -8.7, 'y': -61.575, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091267414, 'packet': 'position', 'x': -8.7, 'y': -61.779, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091267464, 'packet': 'position', 'x': -8.7, 'y': -62, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091267964, 'packet': 'position', 'x': -8.7, 'y': -61.725, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091268014, 'packet': 'position', 'x': -8.7, 'y': -61.534, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091268064, 'packet': 'position', 'x': -8.7, 'y': -61.425, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091268114, 'packet': 'position', 'x': -8.7, 'y': -61.396, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091268165, 'packet': 'position', 'x': -8.7, 'y': -61.447, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091268216, 'packet': 'position', 'x': -8.7, 'y': -61.575, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091268265, 'packet': 'position', 'x': -8.7, 'y': -61.779, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091268316, 'packet': 'position', 'x': -8.7, 'y': -62, 'z': 7.591, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091268973, 'packet': 'position', 'x': -8.7, 'y': -61.725, 'z': 7.623, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091269023, 'packet': 'position', 'x': -8.7, 'y': -61.534, 'z': 7.64, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091269073, 'packet': 'position', 'x': -8.7, 'y': -61.425, 'z': 7.656, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091269124, 'packet': 'position', 'x': -8.7, 'y': -61.396, 'z': 7.67, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091269174, 'packet': 'position', 'x': -8.7, 'y': -61.447, 'z': 7.684, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091269224, 'packet': 'position', 'x': -8.7, 'y': -61.575, 'z': 7.695, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091269275, 'packet': 'position', 'x': -8.7, 'y': -61.779, 'z': 7.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091269324, 'packet': 'position', 'x': -8.7, 'y': -62, 'z': 7.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091271373, 'packet': 'position_look', 'x': 6.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091271380, 'packet': 'position', 'x': 6.711, 'y': -59.725, 'z': 7.555, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091271429, 'packet': 'position', 'x': 6.903, 'y': -59.534, 'z': 7.606, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091271480, 'packet': 'position', 'x': 7.078, 'y': -59.425, 'z': 7.651, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091271530, 'packet': 'position', 'x': 7.238, 'y': -59.396, 'z': 7.693, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091271579, 'packet': 'position', 'x': 7.382, 'y': -59.447, 'z': 7.731, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}], 'teleports': [{'atMs': 1797091246065, 'dir': 'in', 'teleportId': 831, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091246065, 'dir': 'out', 'confirmId': 831}, {'atMs': 1797091246065, 'dir': 'in', 'teleportId': 832, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091246065, 'dir': 'out', 'confirmId': 832}, {'atMs': 1797091246065, 'dir': 'in', 'teleportId': 833, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091246065, 'dir': 'out', 'confirmId': 833}, {'atMs': 1797091246065, 'dir': 'in', 'teleportId': 834, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091246065, 'dir': 'out', 'confirmId': 834}, {'atMs': 1797091246065, 'dir': 'in', 'teleportId': 835, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091246065, 'dir': 'out', 'confirmId': 835}, {'atMs': 1797091246066, 'dir': 'in', 'teleportId': 836, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091246066, 'dir': 'out', 'confirmId': 836}, {'atMs': 1797091254821, 'dir': 'in', 'teleportId': 837, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091254821, 'dir': 'out', 'confirmId': 837}, {'atMs': 1797091255575, 'dir': 'in', 'teleportId': 838, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091255575, 'dir': 'out', 'confirmId': 838}, {'atMs': 1797091258825, 'dir': 'in', 'teleportId': 839, 'x': -5.5, 'y': -60, 'z': 6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091258825, 'dir': 'out', 'confirmId': 839}, {'atMs': 1797091269873, 'dir': 'in', 'teleportId': 840, 'x': 6.5, 'y': -60, 'z': 7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091269873, 'dir': 'out', 'confirmId': 840}], 'client_now': {'x': 7.615424159372402, 'y': -60, 'z': 4.975443094534438, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': -0.042056940756755624}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797091295367, 'dir': 'out', 'confirmId': 852}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (2, {'ok': True, 'id': 343, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4565}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797091289276, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091295641, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091304252, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091305053, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091312164, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797091319128, 'packet': 'position', 'x': 1.807, 'y': -59.534, 'z': -4.533, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091319178, 'packet': 'position', 'x': 1.887, 'y': -59.425, 'z': -4.607, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091319229, 'packet': 'position', 'x': 1.96, 'y': -59.396, 'z': -4.673, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091319278, 'packet': 'position', 'x': 2.026, 'y': -59.447, 'z': -4.734, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091319328, 'packet': 'position', 'x': 2.086, 'y': -59.575, 'z': -4.789, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091319379, 'packet': 'position', 'x': 2.141, 'y': -59.779, 'z': -4.84, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091319429, 'packet': 'position', 'x': 2.191, 'y': -60, 'z': -4.886, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091319479, 'packet': 'position', 'x': 2.236, 'y': -60, 'z': -4.927, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091319529, 'packet': 'position', 'x': 2.261, 'y': -60, 'z': -4.95, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091319579, 'packet': 'position', 'x': 2.274, 'y': -60, 'z': -4.962, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091319629, 'packet': 'position', 'x': 2.282, 'y': -60, 'z': -4.969, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091319680, 'packet': 'position', 'x': 2.286, 'y': -60, 'z': -4.973, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091320081, 'packet': 'position', 'x': 2.332, 'y': -59.725, 'z': -5.186, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091320131, 'packet': 'position', 'x': 2.357, 'y': -59.534, 'z': -5.303, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091320181, 'packet': 'position', 'x': 2.38, 'y': -59.425, 'z': -5.409, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091320231, 'packet': 'position', 'x': 2.401, 'y': -59.396, 'z': -5.505, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091320282, 'packet': 'position', 'x': 2.419, 'y': -59.447, 'z': -5.593, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091320332, 'packet': 'position', 'x': 2.437, 'y': -59.575, 'z': -5.673, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091320383, 'packet': 'position', 'x': 2.452, 'y': -59.779, 'z': -5.746, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091320433, 'packet': 'position', 'x': 2.467, 'y': -60, 'z': -5.812, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091320483, 'packet': 'position', 'x': 2.48, 'y': -60, 'z': -5.872, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091320533, 'packet': 'position', 'x': 2.487, 'y': -60, 'z': -5.905, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091320583, 'packet': 'position', 'x': 2.491, 'y': -60, 'z': -5.923, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091320633, 'packet': 'position', 'x': 2.491, 'y': -60, 'z': -5.933, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091320683, 'packet': 'position', 'x': 2.491, 'y': -60, 'z': -5.938, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797091294215, 'dir': 'in', 'teleportId': 846, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091294215, 'dir': 'out', 'confirmId': 846}, {'atMs': 1797091294215, 'dir': 'in', 'teleportId': 847, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091294215, 'dir': 'out', 'confirmId': 847}, {'atMs': 1797091294215, 'dir': 'in', 'teleportId': 848, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091294215, 'dir': 'out', 'confirmId': 848}, {'atMs': 1797091294215, 'dir': 'in', 'teleportId': 849, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091294215, 'dir': 'out', 'confirmId': 849}, {'atMs': 1797091294216, 'dir': 'in', 'teleportId': 850, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091294216, 'dir': 'out', 'confirmId': 850}, {'atMs': 1797091295365, 'dir': 'in', 'teleportId': 851, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091295365, 'dir': 'out', 'confirmId': 851}, {'atMs': 1797091295367, 'dir': 'in', 'teleportId': 852, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091295367, 'dir': 'out', 'confirmId': 852}, {'atMs': 1797091304176, 'dir': 'in', 'teleportId': 853, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091304176, 'dir': 'out', 'confirmId': 853}, {'atMs': 1797091304954, 'dir': 'in', 'teleportId': 854, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091304954, 'dir': 'out', 'confirmId': 854}, {'atMs': 1797091310575, 'dir': 'in', 'teleportId': 855, 'x': -0.5, 'y': -60, 'z': -3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091310575, 'dir': 'out', 'confirmId': 855}], 'client_now': {'x': 0.7975307689385212, 'y': -61, 'z': -8.40373658143723, 'onGround': True, 'velocity': {'x': -0.005057620496114785, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': 'string', 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797091344718, 'dir': 'out', 'confirmId': 861}], 'client_now': {'x': 398.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 3
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 52, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(111313, 4, -4), (111427, 3, 1), (111490, 3, 1), (111491, 3, 1), (111507, 3, 16), (111566, 3, 2), (111619, 3, 1), (111627, 3, 2), (111677, 3, 2), (111680, 3, 14), (111685, 3, 1), (111693, 3, 1), (111761, 3, 2), (111762, 3, 1), (111763, 3, 2), (111764, 3, 1), (111765, 3, 1), (111768, 3, 1), (111769, 3, 1), (111783, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 4
         id=5812 seq=5812 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111312 seq=107172 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=111688 seq=107548 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}, {'op': 22, 'applied': 1}] claim=[]
         id=111782 seq=107642 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=22 UNDO COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #111783 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 111313, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 111427, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111490, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111491, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111507, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111566, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111619, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111627, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111677, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111680, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111685, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111693, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111761, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111762, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111763, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111764, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111765, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111768, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111769, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111783, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 0.5, 'y': -62, 'z': 6.5} deaths=30
[FAIL] T56-unsupported-recovery-is-refused (34223ms)
       NameError: name 'once' is not defined
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=dirt mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3933}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 1.5, 'y': -60, 'z': -1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797091420082, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091428138, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091429742, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091458862, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091467579, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091474036, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797091458666, 'dir': 'in', 'teleportId': 1035, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091458666, 'dir': 'out', 'confirmId': 1035}, {'atMs': 1797091467488, 'dir': 'in', 'teleportId': 1036, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091467488, 'dir': 'out', 'confirmId': 1036}, {'atMs': 1797091472475, 'dir': 'in', 'teleportId': 1037, 'x': 1.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091472475, 'dir': 'out', 'confirmId': 1037}]
            last moves: [{'atMs': 1797091478990, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091479990, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091480992, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091481994, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091482995, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=rotten_flesh mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797091507266, 'dir': 'out', 'confirmId': 1541}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (118127ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
1/4 passed, 3 failed, 0 not run in 335.0s (engine=mysql)
  [real-client] 1/4 passed, 3 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[15:31:22 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[15:31:24 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2304ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:31:32 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[15:31:34 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[15:31:34 INFO]: [WorldEdit] Default configuration file written: config.yml
[15:31:34 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:31:34 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[15:31:41 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:31:45 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[15:31:45 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[15:31:45 INFO]: [Chronicle] WorldEdit integration attached.
[15:31:45 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 4526ms (backend=mysql, server-id=server-1, locale=en_US)
[15:34:05 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[15:34:08 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[15:35:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:49:50] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:50:06] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[15:50:26] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[15:51:43] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:51:58] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[16:08:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:08:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:08:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:08:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:08:43] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:08:45] [RCON Client /127.0.0.1 #913/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```


## Server-side disconnects and movement diagnostics

```
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:58] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:08:44] [Server thread/INFO]: TestBot lost connection: Server closed
[16:08:44] [Server thread/INFO]: TestBotB lost connection: Server closed
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[16:26:00] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 15:31 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12007ms)
[PASS] T02-block-break-capture (3416ms)
[PASS] T03-blockstate-fidelity (3408ms)
[PASS] T04-rollback-basic (9474ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (10261ms)
[PASS] T52-conflict-skip-is-reported (16980ms)
[PASS] T08-container-transactions (6295ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (15969ms)
[PASS] T11-sign-text (3552ms)
[PASS] T12-multiblock-door (3537ms)
[PASS] T13-integrity-verify (3066ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3612ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (4203ms)
[PASS] T22-worldedit-integration (18465ms)
[PASS] T24-hash-chain-tamper-detection (9562ms)
[PASS] T25-overwrite-permission-gate (3793ms)
[PASS] T26-purge-safety (6062ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61674ms)
[PASS] T29-recovery-after-crash (10631ms)
[FAIL] T32-undo-inventory-owner-not-requester (29578ms)
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (15200ms)
[PASS] T57-interaction-ack-is-authoritative (25052ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (87450ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57819ms)
[PASS] T34-payload-format-coexistence (36ms)
[PASS] T35-burst-no-loss-and-ordering (35847ms)
[PASS] T36-concurrent-actors-attribution (32535ms)
[PASS] T37-perf-counters-reconcile (538ms)
[PASS] T38-shutdown-under-load-durability (60333ms)
[PASS] T39-db-unavailable-spill-and-replay (160071ms)
[PASS] T40-worker-exception-spill-and-replay (82320ms)
[PASS] T41-disk-full-fails-visibly (86112ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92232ms)
[PASS] T49-resume-after-crash (93199ms)
[PASS] T50-resume-idempotent (17097ms)
[PASS] T51-resume-refuses-conflict (92225ms)
[PASS] T53-unloaded-chunks-during-operation (79730ms)
[PASS] T54-concurrent-rollback-requests (51018ms)
[PASS] T55-api-flood-backpressure (139693ms)
[FAIL] T56-unsupported-recovery-is-refused (34279ms)
[FAIL] T59-nonfinite-movement-never-teleported (149143ms)
retrying failed tests: T32 T56 T58 T59
[PASS] T32-undo-inventory-owner-not-requester (22469ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (160154ms)
[FAIL] T56-unsupported-recovery-is-refused (34223ms)
[FAIL] T59-nonfinite-movement-never-teleported (118127ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 64,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T30-multiblock-partner-capture#run2",
    "T30-multiblock-partner-capture#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T59-nonfinite-movement-never-teleported",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
