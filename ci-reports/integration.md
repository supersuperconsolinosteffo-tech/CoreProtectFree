## Provenance

```
commit=7485c80df00d9fd990e0c1c69f5b1038a5560f3c
run_id=48976129023
workflow=Integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T13:45:50Z
```
# Real-server integration evidence

Run: 48976129023  Commit: 7485c80df00d9fd990e0c1c69f5b1038a5560f3c
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11713ms)
[PASS] T02-block-break-capture (6103ms)
[PASS] T03-blockstate-fidelity (3328ms)
[PASS] T04-rollback-basic (9443ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10143ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16875ms)
[PASS] T08-container-transactions (6273ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (15935ms)
[PASS] T11-sign-text (3454ms)
[PASS] T12-multiblock-door (3428ms)
[PASS] T13-integrity-verify (3047ms)
[PASS] T14-checkpoint-roundtrip (15912ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3593ms)
[PASS] T19-inventory-restore (2149ms)
[PASS] T21-multi-click-no-double-count (4164ms)
[PASS] T22-worldedit-integration (17147ms)
[PASS] T24-hash-chain-tamper-detection (9520ms)
[PASS] T25-overwrite-permission-gate (3767ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (54297ms)
[PASS] T29-recovery-after-crash (9746ms)
[PASS] T32-undo-inventory-owner-not-requester (21466ms)
[PASS] T31-version-subcommand (108ms)
[PASS] T30-multiblock-partner-capture (15042ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24957ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (79750ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 104, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797080097987, 'packet': 'position', 'x': 394.678, 'y': -59.639, 'z': 397.768, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797080098038, 'packet': 'position', 'x': 394.772, 'y': -59.364, 'z': 397.966, 'onGround': False, 'finite': True, 'dx': 0.094, 'dy': 0.275, 'dz': 0.198, 'gapMs': 51}, {'atMs': 1797080098088, 'packet': 'position', 'x': 394.858, 'y': -59.173, 'z': 398.145, 'onGround': False, 'finite': True, 'dx': 0.086, 'dy': 0.191, 'dz': 0.179, 'gapMs': 50}, {'atMs': 1797080098138, 'packet': 'position', 'x': 394.936, 'y': -59.064, 'z': 398.308, 'onGround': False, 'finite': True, 'dx': 0.078, 'dy': 0.109, 'dz': 0.163, 'gapMs': 50}, {'atMs': 1797080098189, 'packet': 'position', 'x': 395.007, 'y': -59.035, 'z': 398.456, 'onGround': False, 'finite': True, 'dx': 0.071, 'dy': 0.029, 'dz': 0.148, 'gapMs': 51}, {'atMs': 1797080098238, 'packet': 'position', 'x': 395.071, 'y': -59.086, 'z': 398.592, 'onGround': False, 'finite': True, 'dx': 0.064, 'dy': -0.051, 'dz': 0.136, 'gapMs': 49}, {'atMs': 1797080098289, 'packet': 'position', 'x': 395.13, 'y': -59.214, 'z': 398.715, 'onGround': False, 'finite': True, 'dx': 0.059, 'dy': -0.128, 'dz': 0.123, 'gapMs': 51}, {'atMs': 1797080098339, 'packet': 'position', 'x': 395.183, 'y': -59.418, 'z': 398.826, 'onGround': False, 'finite': True, 'dx': 0.053, 'dy': -0.204, 'dz': 0.111, 'gapMs': 50}, {'atMs': 1797080098389, 'packet': 'position', 'x': 395.232, 'y': -59.696, 'z': 398.928, 'onGround': False, 'finite': True, 'dx': 0.049, 'dy': -0.278, 'dz': 0.102, 'gapMs': 50}, {'atMs': 1797080098439, 'packet': 'position', 'x': 395.276, 'y': -60, 'z': 399.021, 'onGround': True, 'finite': True, 'dx': 0.044, 'dy': -0.304, 'dz': 0.093, 'gapMs': 50}, {'atMs': 1797080098489, 'packet': 'position', 'x': 395.316, 'y': -60, 'z': 399.105, 'onGround': True, 'finite': True, 'dx': 0.04, 'dy': 0, 'dz': 0.084, 'gapMs': 50}, {'atMs': 1797080098540, 'packet': 'position', 'x': 395.338, 'y': -60, 'z': 399.151, 'onGround': True, 'finite': True, 'dx': 0.022, 'dy': 0, 'dz': 0.046, 'gapMs': 51}, {'atMs': 1797080098590, 'packet': 'position', 'x': 395.35, 'y': -60, 'z': 399.176, 'onGround': True, 'finite': True, 'dx': 0.012, 'dy': 0, 'dz': 0.025, 'gapMs': 50}, {'atMs': 1797080098640, 'packet': 'position', 'x': 395.357, 'y': -60, 'z': 399.19, 'onGround': True, 'finite': True, 'dx': 0.007, 'dy': 0, 'dz': 0.014, 'gapMs': 50}, {'atMs': 1797080098689, 'packet': 'position', 'x': 395.36, 'y': -60, 'z': 399.198, 'onGround': True, 'finite': True, 'dx': 0.003, 'dy': 0, 'dz': 0.008, 'gapMs': 49}, {'atMs': 1797080098740, 'packet': 'position', 'x': 395.36, 'y': -60, 'z': 399.202, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.004, 'gapMs': 51}, {'atMs': 1797080098941, 'packet': 'position', 'x': 395.7, 'y': -59.639, 'z': 399.365, 'onGround': False, 'finite': True, 'dx': 0.34, 'dy': 0.361, 'dz': 0.163, 'gapMs': 201}, {'atMs': 1797080098990, 'packet': 'position', 'x': 395.7, 'y': -59.364, 'z': 399.454, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.275, 'dz': 0.089, 'gapMs': 49}, {'atMs': 1797080099040, 'packet': 'position', 'x': 395.7, 'y': -59.173, 'z': 399.535, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.191, 'dz': 0.081, 'gapMs': 50}, {'atMs': 1797080099091, 'packet': 'position', 'x': 395.7, 'y': -59.064, 'z': 399.609, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.109, 'dz': 0.074, 'gapMs': 51}, {'atMs': 1797080099142, 'packet': 'position', 'x': 395.7, 'y': -59.035, 'z': 399.677, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.029, 'dz': 0.068, 'gapMs': 51}, {'atMs': 1797080099192, 'packet': 'position', 'x': 395.7, 'y': -59.086, 'z': 399.738, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.051, 'dz': 0.061, 'gapMs': 50}, {'atMs': 1797080099242, 'packet': 'position', 'x': 395.7, 'y': -59.214, 'z': 399.793, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.128, 'dz': 0.055, 'gapMs': 50}, {'atMs': 1797080099291, 'packet': 'position', 'x': 395.7, 'y': -59.418, 'z': 399.844, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.204, 'dz': 0.051, 'gapMs': 49}, {'atMs': 1797080099342, 'packet': 'position', 'x': 395.7, 'y': -59.696, 'z': 399.89, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.278, 'dz': 0.046, 'gapMs': 51}, {'atMs': 1797080100862, 'packet': 'position_look', 'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': False, 'finite': True, 'dx': -395.2, 'dy': -0.304, 'dz': -409.39, 'gapMs': 1520}, {'atMs': 1797080100905, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 43}, {'atMs': 1797080100955, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1797080101905, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 950}, {'atMs': 1797080102906, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797080103906, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797080104908, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797080105909, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797080106910, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797080107912, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797080108914, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}], 'teleports': [{'atMs': 1797080084747, 'dir': 'in', 'teleportId': 176, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080084747, 'dir': 'out', 'confirmId': 176}, {'atMs': 1797080084747, 'dir': 'in', 'teleportId': 177, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080084747, 'dir': 'out', 'confirmId': 177}, {'atMs': 1797080084747, 'dir': 'in', 'teleportId': 178, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080084747, 'dir': 'out', 'confirmId': 178}, {'atMs': 1797080084747, 'dir': 'in', 'teleportId': 179, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080084747, 'dir': 'out', 'confirmId': 179}, {'atMs': 1797080084748, 'dir': 'in', 'teleportId': 180, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080084748, 'dir': 'out', 'confirmId': 180}, {'atMs': 1797080084748, 'dir': 'in', 'teleportId': 181, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080084748, 'dir': 'out', 'confirmId': 181}, {'atMs': 1797080093460, 'dir': 'in', 'teleportId': 182, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093460, 'dir': 'out', 'confirmId': 182}, {'atMs': 1797080093462, 'dir': 'in', 'teleportId': 183, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093462, 'dir': 'out', 'confirmId': 183}, {'atMs': 1797080093463, 'dir': 'in', 'teleportId': 184, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093463, 'dir': 'out', 'confirmId': 184}, {'atMs': 1797080093463, 'dir': 'in', 'teleportId': 185, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093463, 'dir': 'out', 'confirmId': 185}, {'atMs': 1797080093463, 'dir': 'in', 'teleportId': 186, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093463, 'dir': 'out', 'confirmId': 186}, {'atMs': 1797080093463, 'dir': 'in', 'teleportId': 187, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093463, 'dir': 'out', 'confirmId': 187}, {'atMs': 1797080093463, 'dir': 'in', 'teleportId': 188, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093463, 'dir': 'out', 'confirmId': 188}, {'atMs': 1797080093463, 'dir': 'in', 'teleportId': 189, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093463, 'dir': 'out', 'confirmId': 189}, {'atMs': 1797080093464, 'dir': 'in', 'teleportId': 190, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093464, 'dir': 'out', 'confirmId': 190}, {'atMs': 1797080093464, 'dir': 'in', 'teleportId': 191, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093464, 'dir': 'out', 'confirmId': 191}, {'atMs': 1797080093464, 'dir': 'in', 'teleportId': 192, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093464, 'dir': 'out', 'confirmId': 192}, {'atMs': 1797080093464, 'dir': 'in', 'teleportId': 193, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080093464, 'dir': 'out', 'confirmId': 193}, {'atMs': 1797080094214, 'dir': 'in', 'teleportId': 194, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080094214, 'dir': 'out', 'confirmId': 194}, {'atMs': 1797080099362, 'dir': 'in', 'teleportId': 195, 'x': 0.5, 'y': -60, 'z': -9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080099362, 'dir': 'out', 'confirmId': 195}], 'client_now': {'x': 0.5, 'y': -60, 'z': -9.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797080126798, 'dir': 'out', 'confirmId': 361}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57205ms)
[PASS] T34-payload-format-coexistence (24ms)
[PASS] T35-burst-no-loss-and-ordering (25019ms)
[PASS] T36-concurrent-actors-attribution (32289ms)
[PASS] T37-perf-counters-reconcile (497ms)
       queue depth at stop=0 peak=2132 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55438ms)
[PASS] T39-db-unavailable-spill-and-replay (153095ms)
[PASS] T40-worker-exception-spill-and-replay (79358ms)
[PASS] T41-disk-full-fails-visibly (80295ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84060ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14592/27648 processed, 14592 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (75492ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17071ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (74777ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (74667ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 20 started (4608 changes queued).', '[Chronicle] Operation 20 finished: aborted. 0 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 20', '[Chronicle] 4608 record(s) were not applied: they are owned by operation 19, which is applying them now. Nothing was overwritten.']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (49773ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3454 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3454 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4280 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.8s; peak=4280 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.890 us/event over 21639 samples
[PASS] T55-api-flood-backpressure (138975ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(103796, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5514 seq=5514 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=103795 seq=103795 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 103796, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (72953ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6435}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 10.163267958760546, 'y': -60, 'z': 3.7713481949080108, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797081266035, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081274850, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081283815, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797081265962, 'dir': 'in', 'teleportId': 1026, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081265962, 'dir': 'out', 'confirmId': 1026}, {'atMs': 1797081274774, 'dir': 'in', 'teleportId': 1027, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081274774, 'dir': 'out', 'confirmId': 1027}, {'atMs': 1797081282263, 'dir': 'in', 'teleportId': 1028, 'x': 9.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081282263, 'dir': 'out', 'confirmId': 1028}]
            last moves: [{'atMs': 1797081289226, 'packet': 'position', 'x': 10.158, 'y': -60, 'z': 3.795, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081289276, 'packet': 'position', 'x': 10.163, 'y': -60, 'z': 3.782, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081289325, 'packet': 'position', 'x': 10.163, 'y': -60, 'z': 3.775, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081289376, 'packet': 'position', 'x': 10.163, 'y': -60, 'z': 3.771, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081290426, 'packet': 'position', 'x': 10.163, 'y': -60, 'z': 3.771, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=1 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797081314304, 'dir': 'out', 'confirmId': 1459}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (95122ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1535.4s (engine=sqlite)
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
       [t58] dig 1: ok=True first_attempt=False attempts=3
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6450}]
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (119205ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 185, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6450}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797081339683, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081340282, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081348949, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081349703, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081358667, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797081363481, 'packet': 'position', 'x': -7.073, 'y': -59.425, 'z': 6.562, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081363531, 'packet': 'position', 'x': -7.08, 'y': -59.396, 'z': 6.463, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081363581, 'packet': 'position', 'x': -7.086, 'y': -59.447, 'z': 6.372, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081363631, 'packet': 'position', 'x': -7.092, 'y': -59.575, 'z': 6.29, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081363682, 'packet': 'position', 'x': -7.097, 'y': -59.779, 'z': 6.215, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081363731, 'packet': 'position', 'x': -7.102, 'y': -60, 'z': 6.147, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081363782, 'packet': 'position', 'x': -7.106, 'y': -60, 'z': 6.085, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081363832, 'packet': 'position', 'x': -7.106, 'y': -60, 'z': 6.051, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081363883, 'packet': 'position', 'x': -7.106, 'y': -60, 'z': 6.033, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081363932, 'packet': 'position', 'x': -7.106, 'y': -60, 'z': 6.022, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081363983, 'packet': 'position', 'x': -7.106, 'y': -60, 'z': 6.017, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081364033, 'packet': 'position', 'x': -7.106, 'y': -60, 'z': 6.014, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081364382, 'packet': 'position', 'x': -7.127, 'y': -59.725, 'z': 5.797, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081364432, 'packet': 'position', 'x': -7.138, 'y': -59.534, 'z': 5.678, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081364483, 'packet': 'position', 'x': -7.149, 'y': -59.425, 'z': 5.57, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081364533, 'packet': 'position', 'x': -7.158, 'y': -59.396, 'z': 5.472, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081364583, 'packet': 'position', 'x': -7.167, 'y': -59.447, 'z': 5.382, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081364633, 'packet': 'position', 'x': -7.175, 'y': -59.575, 'z': 5.301, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081364683, 'packet': 'position', 'x': -7.182, 'y': -59.779, 'z': 5.227, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081364733, 'packet': 'position', 'x': -7.189, 'y': -60, 'z': 5.159, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081364783, 'packet': 'position', 'x': -7.194, 'y': -60, 'z': 5.098, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081364833, 'packet': 'position', 'x': -7.198, 'y': -60, 'z': 5.064, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081364883, 'packet': 'position', 'x': -7.198, 'y': -60, 'z': 5.046, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081364933, 'packet': 'position', 'x': -7.198, 'y': -60, 'z': 5.036, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081364983, 'packet': 'position', 'x': -7.198, 'y': -60, 'z': 5.031, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797081339503, 'dir': 'in', 'teleportId': 1734, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081339503, 'dir': 'out', 'confirmId': 1734}, {'atMs': 1797081339503, 'dir': 'in', 'teleportId': 1735, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081339503, 'dir': 'out', 'confirmId': 1735}, {'atMs': 1797081339504, 'dir': 'in', 'teleportId': 1736, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081339504, 'dir': 'out', 'confirmId': 1736}, {'atMs': 1797081339504, 'dir': 'in', 'teleportId': 1737, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081339504, 'dir': 'out', 'confirmId': 1737}, {'atMs': 1797081339504, 'dir': 'in', 'teleportId': 1738, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081339504, 'dir': 'out', 'confirmId': 1738}, {'atMs': 1797081339507, 'dir': 'in', 'teleportId': 1739, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081339507, 'dir': 'out', 'confirmId': 1739}, {'atMs': 1797081340194, 'dir': 'in', 'teleportId': 1740, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081340194, 'dir': 'out', 'confirmId': 1740}, {'atMs': 1797081348887, 'dir': 'in', 'teleportId': 1741, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081348887, 'dir': 'out', 'confirmId': 1741}, {'atMs': 1797081349610, 'dir': 'in', 'teleportId': 1742, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081349610, 'dir': 'out', 'confirmId': 1742}, {'atMs': 1797081357114, 'dir': 'in', 'teleportId': 1743, 'x': -9.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081357114, 'dir': 'out', 'confirmId': 1743}], 'client_now': {'x': -5.727455016067835, 'y': -60, 'z': 0.716580379562235, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797081394374, 'packet': 'position', 'x': 4.517, 'y': -60, 'z': 6.124, 'onGround': True, 'finite': True, 'dx': -0.006, 'dy': 0, 'dz': 0.003, 'gapMs': 50}, {'atMs': 1797081394774, 'packet': 'position', 'x': 4.398, 'y': -59.725, 'z': 5.931, 'onGround': False, 'finite': True, 'dx': -0.119, 'dy': 0.275, 'dz': -0.193, 'gapMs': 400}, {'atMs': 1797081394824, 'packet': 'position', 'x': 4.333, 'y': -59.534, 'z': 5.826, 'onGround': False, 'finite': True, 'dx': -0.065, 'dy': 0.191, 'dz': -0.105, 'gapMs': 50}, {'atMs': 1797081394874, 'packet': 'position', 'x': 4.273, 'y': -59.425, 'z': 5.73, 'onGround': False, 'finite': True, 'dx': -0.06, 'dy': 0.109, 'dz': -0.096, 'gapMs': 50}, {'atMs': 1797081394924, 'packet': 'position', 'x': 4.219, 'y': -59.396, 'z': 5.642, 'onGround': False, 'finite': True, 'dx': -0.054, 'dy': 0.029, 'dz': -0.088, 'gapMs': 50}, {'atMs': 1797081394974, 'packet': 'position', 'x': 4.17, 'y': -59.447, 'z': 5.563, 'onGround': False, 'finite': True, 'dx': -0.049, 'dy': -0.051, 'dz': -0.079, 'gapMs': 50}, {'atMs': 1797081395023, 'packet': 'position', 'x': 4.125, 'y': -59.575, 'z': 5.491, 'onGround': False, 'finite': True, 'dx': -0.045, 'dy': -0.128, 'dz': -0.072, 'gapMs': 49}, {'atMs': 1797081395074, 'packet': 'position', 'x': 4.085, 'y': -59.779, 'z': 5.425, 'onGround': False, 'finite': True, 'dx': -0.04, 'dy': -0.204, 'dz': -0.066, 'gapMs': 51}, {'atMs': 1797081395124, 'packet': 'position', 'x': 4.048, 'y': -60, 'z': 5.365, 'onGround': True, 'finite': True, 'dx': -0.037, 'dy': -0.221, 'dz': -0.06, 'gapMs': 50}, {'atMs': 1797081395174, 'packet': 'position', 'x': 4.014, 'y': -60, 'z': 5.31, 'onGround': True, 'finite': True, 'dx': -0.034, 'dy': 0, 'dz': -0.055, 'gapMs': 50}, {'atMs': 1797081395224, 'packet': 'position', 'x': 3.995, 'y': -60, 'z': 5.281, 'onGround': True, 'finite': True, 'dx': -0.019, 'dy': 0, 'dz': -0.029, 'gapMs': 50}, {'atMs': 1797081395273, 'packet': 'position', 'x': 3.985, 'y': -60, 'z': 5.264, 'onGround': True, 'finite': True, 'dx': -0.01, 'dy': 0, 'dz': -0.017, 'gapMs': 49}, {'atMs': 1797081395323, 'packet': 'position', 'x': 3.98, 'y': -60, 'z': 5.256, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': -0.008, 'gapMs': 50}, {'atMs': 1797081395374, 'packet': 'position', 'x': 3.98, 'y': -60, 'z': 5.251, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.005, 'gapMs': 51}, {'atMs': 1797081395774, 'packet': 'position', 'x': 3.789, 'y': -59.725, 'z': 5.145, 'onGround': False, 'finite': True, 'dx': -0.191, 'dy': 0.275, 'dz': -0.106, 'gapMs': 400}, {'atMs': 1797081395824, 'packet': 'position', 'x': 3.685, 'y': -59.534, 'z': 5.087, 'onGround': False, 'finite': True, 'dx': -0.104, 'dy': 0.191, 'dz': -0.058, 'gapMs': 50}, {'atMs': 1797081395874, 'packet': 'position', 'x': 3.59, 'y': -59.425, 'z': 5.034, 'onGround': False, 'finite': True, 'dx': -0.095, 'dy': 0.109, 'dz': -0.053, 'gapMs': 50}, {'atMs': 1797081395924, 'packet': 'position', 'x': 3.504, 'y': -59.396, 'z': 4.987, 'onGround': False, 'finite': True, 'dx': -0.086, 'dy': 0.029, 'dz': -0.047, 'gapMs': 50}, {'atMs': 1797081395973, 'packet': 'position', 'x': 3.425, 'y': -59.447, 'z': 4.943, 'onGround': False, 'finite': True, 'dx': -0.079, 'dy': -0.051, 'dz': -0.044, 'gapMs': 49}, {'atMs': 1797081396024, 'packet': 'position', 'x': 3.354, 'y': -59.575, 'z': 4.903, 'onGround': False, 'finite': True, 'dx': -0.071, 'dy': -0.128, 'dz': -0.04, 'gapMs': 51}, {'atMs': 1797081396074, 'packet': 'position', 'x': 3.289, 'y': -59.779, 'z': 4.867, 'onGround': False, 'finite': True, 'dx': -0.065, 'dy': -0.204, 'dz': -0.036, 'gapMs': 50}, {'atMs': 1797081396123, 'packet': 'position', 'x': 3.229, 'y': -60, 'z': 4.834, 'onGround': True, 'finite': True, 'dx': -0.06, 'dy': -0.221, 'dz': -0.033, 'gapMs': 49}, {'atMs': 1797081396174, 'packet': 'position', 'x': 3.176, 'y': -60, 'z': 4.805, 'onGround': True, 'finite': True, 'dx': -0.053, 'dy': 0, 'dz': -0.029, 'gapMs': 51}, {'atMs': 1797081396224, 'packet': 'position', 'x': 2.836, 'y': -59.95, 'z': 4.742, 'onGround': False, 'finite': True, 'dx': -0.34, 'dy': 0.05, 'dz': -0.063, 'gapMs': 50}, {'atMs': 1797081396273, 'packet': 'position', 'x': 2.64, 'y': -59.98, 'z': 4.702, 'onGround': False, 'finite': True, 'dx': -0.196, 'dy': -0.03, 'dz': -0.04, 'gapMs': 49}, {'atMs': 1797081396324, 'packet': 'position', 'x': 2.461, 'y': -60, 'z': 4.665, 'onGround': True, 'finite': True, 'dx': -0.179, 'dy': -0.02, 'dz': -0.037, 'gapMs': 51}, {'atMs': 1797081396373, 'packet': 'position', 'x': 2.299, 'y': -60, 'z': 4.632, 'onGround': True, 'finite': True, 'dx': -0.162, 'dy': 0, 'dz': -0.033, 'gapMs': 49}, {'atMs': 1797081396424, 'packet': 'position', 'x': 2.21, 'y': -60, 'z': 4.614, 'onGround': True, 'finite': True, 'dx': -0.089, 'dy': 0, 'dz': -0.018, 'gapMs': 51}, {'atMs': 1797081396474, 'packet': 'position', 'x': 2.162, 'y': -60, 'z': 4.604, 'onGround': True, 'finite': True, 'dx': -0.048, 'dy': 0, 'dz': -0.01, 'gapMs': 50}, {'atMs': 1797081396523, 'packet': 'position', 'x': 2.135, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': -0.027, 'dy': 0, 'dz': -0.006, 'gapMs': 49}, {'atMs': 1797081396574, 'packet': 'position', 'x': 2.121, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': -0.014, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797081396623, 'packet': 'position', 'x': 2.113, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': -0.008, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797081396673, 'packet': 'position', 'x': 2.109, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': -0.004, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797081397674, 'packet': 'position', 'x': 2.109, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797081398675, 'packet': 'position', 'x': 2.109, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797081399677, 'packet': 'position', 'x': 2.109, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797081400677, 'packet': 'position', 'x': 2.109, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797081401678, 'packet': 'position', 'x': 2.109, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797081402678, 'packet': 'position', 'x': 2.109, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797081403682, 'packet': 'position', 'x': 2.109, 'y': -60, 'z': 4.598, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}], 'teleports': [{'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2584, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2584}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2585, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2585}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2586, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2586}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2587, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2587}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2588, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2588}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2589, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2589}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2590, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2590}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2591, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2591}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2592, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2592}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2593, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2593}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2594, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2594}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2595, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2595}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2596, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2596}, {'atMs': 1797081389155, 'dir': 'in', 'teleportId': 2597, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389155, 'dir': 'out', 'confirmId': 2597}, {'atMs': 1797081389156, 'dir': 'in', 'teleportId': 2598, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389156, 'dir': 'out', 'confirmId': 2598}, {'atMs': 1797081389156, 'dir': 'in', 'teleportId': 2599, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389156, 'dir': 'out', 'confirmId': 2599}, {'atMs': 1797081389156, 'dir': 'in', 'teleportId': 2600, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389156, 'dir': 'out', 'confirmId': 2600}, {'atMs': 1797081389156, 'dir': 'in', 'teleportId': 2601, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389156, 'dir': 'out', 'confirmId': 2601}, {'atMs': 1797081389156, 'dir': 'in', 'teleportId': 2602, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389156, 'dir': 'out', 'confirmId': 2602}, {'atMs': 1797081389462, 'dir': 'in', 'teleportId': 2603, 'x': 5.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081389462, 'dir': 'out', 'confirmId': 2603}], 'client_now': {'x': 2.108680597133718, 'y': -60, 'z': 4.598454982827274, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797081421706, 'dir': 'out', 'confirmId': 3285}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 44, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(103796, 4, -4), (103807, 3, 1), (103821, 3, 16), (103822, 3, 1), (103918, 3, 15), (103997, 3, 1), (104050, 3, 1), (104124, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5514 seq=5514 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=103795 seq=103795 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=104123 seq=104123 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 103796, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 103807, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103821, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103822, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103918, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 103997, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 104050, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 104124, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73655ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (26346ms)
------------------------------------------------------------------------
1/3 passed, 2 failed, 0 not run in 219.2s (engine=sqlite)
  [real-client] 1/3 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-12T12_49_14_953Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec 12 12:49 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[12:49:28 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[12:49:30 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1746ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[12:49:37 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[12:49:42 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[12:49:42 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[12:49:42 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[12:49:42 INFO]: [Chronicle] WorldEdit integration attached.
[12:49:42 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 289ms (backend=sqlite, server-id=server-1, locale=en_US)
[12:51:59 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[12:52:01 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[13:43:06 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[13:43:09 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[13:43:09 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[13:43:10 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[13:43:11 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[13:43:11 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:43:27 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:43:30 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:43:31 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:43:31 INFO]: [Chronicle] [Chronicle] replayed 273 spilled records; archive kept at overflow.spill.replayed-1797083011261
[13:43:31 INFO]: [Chronicle] Recovered 273 records from the overflow spill file.
[13:43:31 INFO]: [Chronicle] WorldEdit integration attached.
[13:43:31 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 687ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[13:43:31] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 273 spilled records; archive kept at overflow.spill.replayed-1797083011261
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
@@{"id":76,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":77,"ok":true,"name":"stone"}
@@{"id":78,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 405.500000, -59.000000, 406.500000
@@{"id":79,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
@@{"id":80,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5},"health":17.499998092651367,"food":19}
@@{"id":81,"ok":true,"name":"stone"}
@@{"id":82,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7542,"serverAck":true,"serverObserved":"air"}}
@@{"id":83,"ok":true,"count":0,"moves":[],"now":{"x":405.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797083133359,"dir":"out","confirmId":207}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":84,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":85,"ok":true,"ready":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":86,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":87,"ok":true,"name":"stone"}
@@{"id":88,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":89,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":90,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":18.499998092651367,"food":17}
@@{"id":91,"ok":true,"name":"stone"}
@@{"id":92,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7506,"serverAck":true,"serverObserved":"air"}}
@@{"id":93,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797083142145,"dir":"out","confirmId":208}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":94,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":95,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":96,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797083142145,"dir":"out","confirmId":208}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":97,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
--- .testbot/bot-25581.out ---
@@{"id":7,"ok":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
@@{"id":8,"ok":true,"name":"chest"}
@@{"id":9,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":10,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":11,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":12,"ok":true,"ms":302}
@@{"id":13,"ok":true,"items":[]}
@@{"id":14,"ok":true,"items":[]}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 0 to apply, 1 other skips
[bot] CHAT [Chronicle]   item: 1
[bot] CHAT [Chronicle] Records matched but none can be applied. Use #verbose to see why.
@@{"id":15,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 0 to apply, 1 other skips","[Chronicle]   item: 1","[Chronicle] Records matched but none can be applied. Use #verbose to see why."]}
[bot] CHAT TestBot was slain by Slime
[bot] CHAT TestBotB was slain by Slime
@@{"id":16,"ok":true,"ready":true,"pos":{"x":-1.5,"y":-60,"z":10.5}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
```

## Player connections (server view)

```
[13:43:34] [Server thread/INFO]: TestBot joined the game
[13:43:34] [Server thread/INFO]: TestBot[/127.0.0.1:57870] logged in with entity id 291 at ([world]32000.5, -60.0, 1010.5)
[13:43:38] [Server thread/INFO]: TestBotB joined the game
[13:43:38] [Server thread/INFO]: TestBotB[/127.0.0.1:57872] logged in with entity id 312 at ([world]7.5, -63.0, 4.5)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (14782ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (24948ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run1 (79601ms)
       [interaction] T33 minecraft:oak_stairs@350,-59,320: 2 attempt(s)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (89603ms)
[FAIL] T41-disk-full-fails-visibly#run1 (90000ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (84794ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (72933ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (47983ms)
[PASS] T30-multiblock-partner-capture#run2 (14743ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (24904ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run2 (198311ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (57112ms)
[PASS] T41-disk-full-fails-visibly#run2 (82277ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (84437ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (74953ms)
       [interaction] T59 dig 1: 2 attempt(s)
[FAIL] T59-nonfinite-movement-never-teleported#run2 (110695ms)
[FAIL] T30-multiblock-partner-capture#run3 (22780ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run3 (24917ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run3 (47151ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run3 (57322ms)
[PASS] T41-disk-full-fails-visibly#run3 (82291ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (84595ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (72924ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48014ms)
16/24 passed, 8 failed, 0 not run in 1592.1s (engine=sqlite)
  [real-client] 16/24 passed, 8 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (11713ms)
[PASS] T02-block-break-capture (6103ms)
[PASS] T03-blockstate-fidelity (3328ms)
[PASS] T04-rollback-basic (9443ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10143ms)
[PASS] T52-conflict-skip-is-reported (16875ms)
[PASS] T08-container-transactions (6273ms)
[PASS] T09-lookup-filters (23ms)
[PASS] T10-undo-journal (15935ms)
[PASS] T11-sign-text (3454ms)
[PASS] T12-multiblock-door (3428ms)
[PASS] T13-integrity-verify (3047ms)
[PASS] T14-checkpoint-roundtrip (15912ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3593ms)
[PASS] T19-inventory-restore (2149ms)
[PASS] T21-multi-click-no-double-count (4164ms)
[PASS] T22-worldedit-integration (17147ms)
[PASS] T24-hash-chain-tamper-detection (9520ms)
[PASS] T25-overwrite-permission-gate (3767ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (54297ms)
[PASS] T29-recovery-after-crash (9746ms)
[PASS] T32-undo-inventory-owner-not-requester (21466ms)
[PASS] T31-version-subcommand (108ms)
[PASS] T30-multiblock-partner-capture (15042ms)
[PASS] T57-interaction-ack-is-authoritative (24957ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (79750ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57205ms)
[PASS] T34-payload-format-coexistence (24ms)
[PASS] T35-burst-no-loss-and-ordering (25019ms)
[PASS] T36-concurrent-actors-attribution (32289ms)
[PASS] T37-perf-counters-reconcile (497ms)
[PASS] T38-shutdown-under-load-durability (55438ms)
[PASS] T39-db-unavailable-spill-and-replay (153095ms)
[PASS] T40-worker-exception-spill-and-replay (79358ms)
[PASS] T41-disk-full-fails-visibly (80295ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84060ms)
[PASS] T49-resume-after-crash (75492ms)
[PASS] T50-resume-idempotent (17071ms)
[PASS] T51-resume-refuses-conflict (74777ms)
[PASS] T53-unloaded-chunks-during-operation (74667ms)
[PASS] T54-concurrent-rollback-requests (49773ms)
[PASS] T55-api-flood-backpressure (138975ms)
[FAIL] T56-unsupported-recovery-is-refused (72953ms)
[FAIL] T59-nonfinite-movement-never-teleported (95122ms)
retrying failed tests: T56 T58 T59
[FAIL] T58-dig-after-teleport-is-acknowledged (119205ms)
[FAIL] T56-unsupported-recovery-is-refused (73655ms)
[PASS] T59-nonfinite-movement-never-teleported (26346ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 64,
  "failed": [
    "T30-multiblock-partner-capture#run3",
    "T41-disk-full-fails-visibly#run1",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
