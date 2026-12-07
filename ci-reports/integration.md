## Provenance

```
commit=931accba9a50f543278a3f9d5db06d70810e68dc
run_id=47804466524
workflow=Integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-07T11:49:38Z
```
# Real-server integration evidence

Run: 47804466524  Commit: 931accba9a50f543278a3f9d5db06d70810e68dc
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5415ms)
[PASS] T02-block-break-capture (2588ms)
[PASS] T03-blockstate-fidelity (3354ms)
[PASS] T04-rollback-basic (9405ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10205ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16860ms)
[PASS] T08-container-transactions (6264ms)
[PASS] T09-lookup-filters (21ms)
[PASS] T10-undo-journal (15916ms)
[PASS] T11-sign-text (3489ms)
[PASS] T12-multiblock-door (3440ms)
[PASS] T13-integrity-verify (3049ms)
[PASS] T14-checkpoint-roundtrip (15899ms)
[PASS] T15-permission-separation (3267ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (24ms)
[PASS] T18-italian-locale-live (3577ms)
[PASS] T19-inventory-restore (2146ms)
[PASS] T21-multi-click-no-double-count (4163ms)
[PASS] T22-worldedit-integration (16394ms)
[PASS] T24-hash-chain-tamper-detection (9513ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6046ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (52020ms)
[PASS] T29-recovery-after-crash (9722ms)
[PASS] T32-undo-inventory-owner-not-requester (21474ms)
[PASS] T31-version-subcommand (65ms)
[PASS] T30-multiblock-partner-capture (14845ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24981ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (86952ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 66, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'no server block_change packet', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796641048930, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796641066590, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796641066690, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796641073355, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796641080113, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796641096336, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796641105094, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796641105846, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796641118615, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796641115055, 'packet': 'position', 'x': 393.35, 'y': -60, 'z': 385.964, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641115105, 'packet': 'position', 'x': 393.35, 'y': -60, 'z': 385.956, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641115156, 'packet': 'position', 'x': 393.35, 'y': -60, 'z': 385.952, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641115809, 'packet': 'position', 'x': 393.332, 'y': -59.639, 'z': 385.552, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641115859, 'packet': 'position', 'x': 393.321, 'y': -59.364, 'z': 385.334, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641115909, 'packet': 'position', 'x': 393.312, 'y': -59.173, 'z': 385.135, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641115959, 'packet': 'position', 'x': 393.303, 'y': -59.064, 'z': 384.955, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641116009, 'packet': 'position', 'x': 393.296, 'y': -59.035, 'z': 384.79, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641116059, 'packet': 'position', 'x': 393.289, 'y': -59.086, 'z': 384.641, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641116110, 'packet': 'position', 'x': 393.282, 'y': -59.214, 'z': 384.505, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641116160, 'packet': 'position', 'x': 393.277, 'y': -59.418, 'z': 384.381, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641116210, 'packet': 'position', 'x': 393.271, 'y': -59.696, 'z': 384.268, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641116261, 'packet': 'position', 'x': 393.266, 'y': -60, 'z': 384.166, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641116311, 'packet': 'position', 'x': 393.262, 'y': -60, 'z': 384.072, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641116361, 'packet': 'position', 'x': 393.262, 'y': -60, 'z': 384.021, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641116411, 'packet': 'position', 'x': 393.262, 'y': -60, 'z': 383.993, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641116461, 'packet': 'position', 'x': 393.262, 'y': -60, 'z': 383.978, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641116512, 'packet': 'position', 'x': 393.262, 'y': -60, 'z': 383.97, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641116562, 'packet': 'position', 'x': 393.262, 'y': -60, 'z': 383.965, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641118550, 'packet': 'position_look', 'x': -9.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641118566, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796641118615, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796641119566, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641120566, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796641121566, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796641105024, 'dir': 'in', 'teleportId': 74, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796641105024, 'dir': 'out', 'confirmId': 74}, {'atMs': 1796641105024, 'dir': 'in', 'teleportId': 75, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796641105024, 'dir': 'out', 'confirmId': 75}, {'atMs': 1796641105024, 'dir': 'in', 'teleportId': 76, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796641105024, 'dir': 'out', 'confirmId': 76}, {'atMs': 1796641105025, 'dir': 'in', 'teleportId': 77, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796641105025, 'dir': 'out', 'confirmId': 77}, {'atMs': 1796641105025, 'dir': 'in', 'teleportId': 78, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796641105025, 'dir': 'out', 'confirmId': 78}, {'atMs': 1796641105025, 'dir': 'in', 'teleportId': 79, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796641105025, 'dir': 'out', 'confirmId': 79}, {'atMs': 1796641105025, 'dir': 'in', 'teleportId': 80, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796641105025, 'dir': 'out', 'confirmId': 80}, {'atMs': 1796641105025, 'dir': 'in', 'teleportId': 81, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796641105025, 'dir': 'out', 'confirmId': 81}, {'atMs': 1796641105770, 'dir': 'in', 'teleportId': 82, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796641105770, 'dir': 'out', 'confirmId': 82}, {'atMs': 1796641117050, 'dir': 'in', 'teleportId': 83, 'x': -9.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796641117050, 'dir': 'out', 'confirmId': 83}], 'client_now': {'x': -9.5, 'y': -60, 'z': 2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796641145387, 'dir': 'out', 'confirmId': 382}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57510ms)
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35545ms)
[PASS] T36-concurrent-actors-attribution (32240ms)
[PASS] T37-perf-counters-reconcile (509ms)
       queue depth at stop=0 peak=2497 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55419ms)
[PASS] T39-db-unavailable-spill-and-replay (150908ms)
[PASS] T40-worker-exception-spill-and-replay (77321ms)
[PASS] T41-disk-full-fails-visibly (79856ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82537ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14848/27648 processed, 14848 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15', 'TestBot was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (75193ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBotB was slain by Zombie', 'TestBot was slain by Zombie', 'TestBotB was slain by Zombie']
[PASS] T50-resume-idempotent (17071ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was blown up by Creeper']
[PASS] T51-resume-refuses-conflict (70309ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75089ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4352 to apply, 256 other skips', '[Chronicle]   block: 4608', '[Chronicle] Operation 20 started (4352 changes queued).', '[Chronicle] Operation 20 finished: aborted. 0 applied, 256 skipped, 0 conflicts. Reverse it with /chronicle undo 20', '[Chronicle] 4352 record(s) were not applied: they are owned by operation 19, which is applying them now. Nothing was overwritten.']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=256 conflicts=0
[PASS] T54-concurrent-rollback-requests (48481ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3264 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3207 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3963 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.7s; peak=3963 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.554 us/event over 21929 samples
[PASS] T55-api-flood-backpressure (138907ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (49987ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (120870ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1531.2s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T58 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47023ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 49, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 53, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 57, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (49950ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (65851ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
1/3 passed, 2 failed, 0 not run in 162.8s (engine=sqlite)
  [real-client] 1/3 passed, 2 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-07T10_53_01_331Z-debug-0.log
npm warn EBADENGINE Unsupported engine {
npm warn EBADENGINE   package: 'mineflayer@4.39.0',
npm warn EBADENGINE   required: { node: '>=22' },
npm warn EBADENGINE   current: { node: 'v20.20.2', npm: '10.8.2' }
npm warn EBADENGINE }
npm warn EBADENGINE Unsupported engine {
npm warn EBADENGINE   package: 'minecraft-protocol@1.68.0',
npm warn EBADENGINE   required: { node: '>=22' },
npm warn EBADENGINE   current: { node: 'v20.20.2', npm: '10.8.2' }
npm warn EBADENGINE }
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 91 packages in 4s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  7 10:53 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[10:53:13 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[10:53:15 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1615ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[10:53:21 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[10:53:26 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[10:53:27 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[10:53:27 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[10:53:27 INFO]: [Chronicle] WorldEdit integration attached.
[10:53:27 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 328ms (backend=sqlite, server-id=server-1, locale=en_US)
[10:55:34 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[10:55:36 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:47:02 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:47:04 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:47:21 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:47:22 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[11:47:24 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[11:47:24 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[11:47:39 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[11:47:42 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[11:47:42 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[11:47:42 INFO]: [Chronicle] [Chronicle] replayed 265 spilled records; archive kept at overflow.spill.replayed-1796644062895
[11:47:42 INFO]: [Chronicle] Recovered 265 records from the overflow spill file.
[11:47:43 INFO]: [Chronicle] WorldEdit integration attached.
[11:47:43 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 340ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[11:47:42] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 265 spilled records; archive kept at overflow.spill.replayed-1796644062895
```

## Bot client logs

```
--- .testbot/bot.out ---
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
--- .testbot/bot-b.out ---
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
Error: connect ECONNREFUSED 127.0.0.1:25565
    at TCPConnectWrap.afterConnect [as oncomplete] (node:net:1611:16) {
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
--- .testbot/bot-25580.out ---
@@{"id":77,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 405.500000, -59.000000, 406.500000
@@{"id":78,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
@@{"id":79,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5},"health":16.5,"food":19}
@@{"id":80,"ok":true,"name":"stone"}
@@{"id":81,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":1},{"dir":"out","packet":"block_dig","status":2,"atMs":7502}],"elapsedMs":7517,"serverAck":true,"serverObserved":"air"}}
@@{"id":82,"ok":true,"count":0,"moves":[],"now":{"x":405.0325637225129,"y":-59,"z":406.7022462190903,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796644161318,"dir":"out","confirmId":56}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":83,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.0325637225129,"y":-59,"z":406.7022462190903},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":84,"ok":true,"ready":true,"pos":{"x":405.0325637225129,"y":-59,"z":406.7022462190903}}
[bot] CHAT [Rcon: Changed the block at 406, -60, 404]
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":85,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.0325637225129,"y":-59,"z":406.7022462190903},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":86,"ok":true,"name":"stone"}
@@{"id":87,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.0325637225129,"y":-59,"z":406.7022462190903},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT [Rcon: Changed the block at 406, -60, 406]
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":88,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":89,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":13.1882963180542,"food":17}
@@{"id":90,"ok":true,"name":"stone"}
@@{"id":91,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7553,"serverAck":true,"serverObserved":"air"}}
@@{"id":92,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796644170080,"dir":"out","confirmId":57}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":93,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":94,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":95,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796644170080,"dir":"out","confirmId":57}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":96,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
--- .testbot/bot-25581.out ---
@@{"id":10,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":11,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":12,"ok":true,"ms":302}
[bot] CHAT TestBot was slain by Slime
@@{"id":13,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":14,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":15,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":16,"ok":true,"ms":301}
@@{"id":17,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":18,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":19,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":20,"ok":true,"ms":300}
@@{"id":21,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 406, -60, 404]
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT [Rcon: Changed the block at 406, -60, 406]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
```

## Player connections (server view)

```
[11:47:44] [Server thread/INFO]: TestBot joined the game
[11:47:45] [Server thread/INFO]: TestBot[/127.0.0.1:51562] logged in with entity id 262 at ([world]32000.5, -60.0, 1010.5)
[11:47:49] [Server thread/INFO]: TestBotB joined the game
[11:47:49] [Server thread/INFO]: TestBotB[/127.0.0.1:49114] logged in with entity id 286 at ([world]3.5, -63.0, -1.5)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (15071ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (24952ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run1 (94649ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (57162ms)
[PASS] T41-disk-full-fails-visibly#run1 (80087ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (82504ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (50043ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (47995ms)
       [interaction] T30 door: 2 attempt(s)
[PASS] T30-multiblock-partner-capture#run2 (54121ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (24873ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run2 (87000ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (57060ms)
[PASS] T41-disk-full-fails-visibly#run2 (80171ms)
[FAIL] T42-sequence-monotonic-across-spill-replay#run2 (90058ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (50012ms)
[FAIL] T59-nonfinite-movement-never-teleported#run2 (120453ms)
[FAIL] T30-multiblock-partner-capture#run3 (11581ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative#run3 (32351ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run3 (158118ms)
       [interaction] T33 minecraft:dispenser@348,-59,320: 4 attempt(s)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run3 (176914ms)
[PASS] T41-disk-full-fails-visibly#run3 (80259ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (82473ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (50080ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48033ms)
14/24 passed, 10 failed, 0 not run in 1656.0s (engine=sqlite)
  [real-client] 14/24 passed, 10 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (5415ms)
[PASS] T02-block-break-capture (2588ms)
[PASS] T03-blockstate-fidelity (3354ms)
[PASS] T04-rollback-basic (9405ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (10205ms)
[PASS] T52-conflict-skip-is-reported (16860ms)
[PASS] T08-container-transactions (6264ms)
[PASS] T09-lookup-filters (21ms)
[PASS] T10-undo-journal (15916ms)
[PASS] T11-sign-text (3489ms)
[PASS] T12-multiblock-door (3440ms)
[PASS] T13-integrity-verify (3049ms)
[PASS] T14-checkpoint-roundtrip (15899ms)
[PASS] T15-permission-separation (3267ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (24ms)
[PASS] T18-italian-locale-live (3577ms)
[PASS] T19-inventory-restore (2146ms)
[PASS] T21-multi-click-no-double-count (4163ms)
[PASS] T22-worldedit-integration (16394ms)
[PASS] T24-hash-chain-tamper-detection (9513ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6046ms)
[PASS] T27-unbounded-query-refusal (2021ms)
[PASS] T28-crash-recovery (52020ms)
[PASS] T29-recovery-after-crash (9722ms)
[PASS] T32-undo-inventory-owner-not-requester (21474ms)
[PASS] T31-version-subcommand (65ms)
[PASS] T30-multiblock-partner-capture (14845ms)
[PASS] T57-interaction-ack-is-authoritative (24981ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (86952ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57510ms)
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35545ms)
[PASS] T36-concurrent-actors-attribution (32240ms)
[PASS] T37-perf-counters-reconcile (509ms)
[PASS] T38-shutdown-under-load-durability (55419ms)
[PASS] T39-db-unavailable-spill-and-replay (150908ms)
[PASS] T40-worker-exception-spill-and-replay (77321ms)
[PASS] T41-disk-full-fails-visibly (79856ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82537ms)
[PASS] T49-resume-after-crash (75193ms)
[PASS] T50-resume-idempotent (17071ms)
[PASS] T51-resume-refuses-conflict (70309ms)
[PASS] T53-unloaded-chunks-during-operation (75089ms)
[PASS] T54-concurrent-rollback-requests (48481ms)
[PASS] T55-api-flood-backpressure (138907ms)
[FAIL] T56-unsupported-recovery-is-refused (49987ms)
[FAIL] T59-nonfinite-movement-never-teleported (120870ms)
retrying failed tests: T56 T58 T59
[PASS] T58-dig-after-teleport-is-acknowledged (47023ms)
[FAIL] T56-unsupported-recovery-is-refused (49950ms)
[FAIL] T59-nonfinite-movement-never-teleported (65851ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 63,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T30-multiblock-partner-capture#run2",
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
