## Provenance

```
commit=e9356faf758d3ded69d219c2bd75753f9c89200d
run_id=48986621101
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T15:44:44Z
```
# Database end-to-end world evidence

Run: 48986621101  Commit: e9356faf758d3ded69d219c2bd75753f9c89200d
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12102ms)
[PASS] T02-block-break-capture (2923ms)
[PASS] T03-blockstate-fidelity (3434ms)
[PASS] T04-rollback-basic (9504ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (10263ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17513ms)
[PASS] T08-container-transactions (6301ms)
[PASS] T09-lookup-filters (35ms)
[PASS] T10-undo-journal (16003ms)
[PASS] T11-sign-text (3583ms)
[PASS] T12-multiblock-door (3577ms)
[PASS] T13-integrity-verify (3068ms)
[PASS] T14-checkpoint-roundtrip (15952ms)
[PASS] T15-permission-separation (3297ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3620ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (4207ms)
[PASS] T22-worldedit-integration (16476ms)
[PASS] T24-hash-chain-tamper-detection (9615ms)
[PASS] T25-overwrite-permission-gate (3785ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (64138ms)
[PASS] T29-recovery-after-crash (16280ms)
[PASS] T32-undo-inventory-owner-not-requester (27881ms)
[PASS] T31-version-subcommand (86ms)
[PASS] T30-multiblock-partner-capture (15011ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25047ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
[FAIL] T58-dig-after-teleport-is-acknowledged (80749ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 112, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797086786266, 'packet': 'position', 'x': 403.48, 'y': -59.639, 'z': 403.158, 'onGround': False, 'finite': True, 'dx': 0.335, 'dy': 0.361, 'dz': 0.219, 'gapMs': 100}, {'atMs': 1797086786316, 'packet': 'position', 'x': 403.663, 'y': -59.364, 'z': 403.278, 'onGround': False, 'finite': True, 'dx': 0.183, 'dy': 0.275, 'dz': 0.12, 'gapMs': 50}, {'atMs': 1797086786366, 'packet': 'position', 'x': 403.83, 'y': -59.173, 'z': 403.387, 'onGround': False, 'finite': True, 'dx': 0.167, 'dy': 0.191, 'dz': 0.109, 'gapMs': 50}, {'atMs': 1797086786416, 'packet': 'position', 'x': 403.981, 'y': -59.064, 'z': 403.486, 'onGround': False, 'finite': True, 'dx': 0.151, 'dy': 0.109, 'dz': 0.099, 'gapMs': 50}, {'atMs': 1797086786467, 'packet': 'position', 'x': 404.119, 'y': -59.035, 'z': 403.576, 'onGround': False, 'finite': True, 'dx': 0.138, 'dy': 0.029, 'dz': 0.09, 'gapMs': 51}, {'atMs': 1797086786516, 'packet': 'position', 'x': 404.245, 'y': -59.086, 'z': 403.658, 'onGround': False, 'finite': True, 'dx': 0.126, 'dy': -0.051, 'dz': 0.082, 'gapMs': 49}, {'atMs': 1797086786566, 'packet': 'position', 'x': 404.359, 'y': -59.214, 'z': 403.733, 'onGround': False, 'finite': True, 'dx': 0.114, 'dy': -0.128, 'dz': 0.075, 'gapMs': 50}, {'atMs': 1797086786617, 'packet': 'position', 'x': 404.463, 'y': -59.418, 'z': 403.801, 'onGround': False, 'finite': True, 'dx': 0.104, 'dy': -0.204, 'dz': 0.068, 'gapMs': 51}, {'atMs': 1797086786666, 'packet': 'position', 'x': 404.557, 'y': -59.696, 'z': 403.863, 'onGround': False, 'finite': True, 'dx': 0.094, 'dy': -0.278, 'dz': 0.062, 'gapMs': 49}, {'atMs': 1797086786717, 'packet': 'position', 'x': 404.643, 'y': -60, 'z': 403.919, 'onGround': True, 'finite': True, 'dx': 0.086, 'dy': -0.304, 'dz': 0.056, 'gapMs': 51}, {'atMs': 1797086786766, 'packet': 'position', 'x': 404.721, 'y': -60, 'z': 403.97, 'onGround': True, 'finite': True, 'dx': 0.078, 'dy': 0, 'dz': 0.051, 'gapMs': 49}, {'atMs': 1797086786816, 'packet': 'position', 'x': 404.764, 'y': -60, 'z': 403.998, 'onGround': True, 'finite': True, 'dx': 0.043, 'dy': 0, 'dz': 0.028, 'gapMs': 50}, {'atMs': 1797086786866, 'packet': 'position', 'x': 404.788, 'y': -60, 'z': 404.013, 'onGround': True, 'finite': True, 'dx': 0.024, 'dy': 0, 'dz': 0.015, 'gapMs': 50}, {'atMs': 1797086786916, 'packet': 'position', 'x': 404.8, 'y': -60, 'z': 404.022, 'onGround': True, 'finite': True, 'dx': 0.012, 'dy': 0, 'dz': 0.009, 'gapMs': 50}, {'atMs': 1797086786966, 'packet': 'position', 'x': 404.807, 'y': -60, 'z': 404.026, 'onGround': True, 'finite': True, 'dx': 0.007, 'dy': 0, 'dz': 0.004, 'gapMs': 50}, {'atMs': 1797086787017, 'packet': 'position', 'x': 404.811, 'y': -60, 'z': 404.026, 'onGround': True, 'finite': True, 'dx': 0.004, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797086788017, 'packet': 'position', 'x': 404.811, 'y': -60, 'z': 404.026, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797086788918, 'packet': 'position', 'x': 405.208, 'y': -59.639, 'z': 403.981, 'onGround': False, 'finite': True, 'dx': 0.397, 'dy': 0.361, 'dz': -0.045, 'gapMs': 901}, {'atMs': 1797086788967, 'packet': 'position', 'x': 405.425, 'y': -59.364, 'z': 403.957, 'onGround': False, 'finite': True, 'dx': 0.217, 'dy': 0.275, 'dz': -0.024, 'gapMs': 49}, {'atMs': 1797086789017, 'packet': 'position', 'x': 405.623, 'y': -59.173, 'z': 403.935, 'onGround': False, 'finite': True, 'dx': 0.198, 'dy': 0.191, 'dz': -0.022, 'gapMs': 50}, {'atMs': 1797086789067, 'packet': 'position', 'x': 405.803, 'y': -59.064, 'z': 403.914, 'onGround': False, 'finite': True, 'dx': 0.18, 'dy': 0.109, 'dz': -0.021, 'gapMs': 50}, {'atMs': 1797086789117, 'packet': 'position', 'x': 405.966, 'y': -59.035, 'z': 403.896, 'onGround': False, 'finite': True, 'dx': 0.163, 'dy': 0.029, 'dz': -0.018, 'gapMs': 50}, {'atMs': 1797086789167, 'packet': 'position', 'x': 406.115, 'y': -59.086, 'z': 403.879, 'onGround': False, 'finite': True, 'dx': 0.149, 'dy': -0.051, 'dz': -0.017, 'gapMs': 50}, {'atMs': 1797086789217, 'packet': 'position', 'x': 406.25, 'y': -59.214, 'z': 403.864, 'onGround': False, 'finite': True, 'dx': 0.135, 'dy': -0.128, 'dz': -0.015, 'gapMs': 50}, {'atMs': 1797086789267, 'packet': 'position', 'x': 406.373, 'y': -59.418, 'z': 403.85, 'onGround': False, 'finite': True, 'dx': 0.123, 'dy': -0.204, 'dz': -0.014, 'gapMs': 50}, {'atMs': 1797086789317, 'packet': 'position', 'x': 406.486, 'y': -59.696, 'z': 403.837, 'onGround': False, 'finite': True, 'dx': 0.113, 'dy': -0.278, 'dz': -0.013, 'gapMs': 50}, {'atMs': 1797086789367, 'packet': 'position', 'x': 406.588, 'y': -60, 'z': 403.826, 'onGround': True, 'finite': True, 'dx': 0.102, 'dy': -0.304, 'dz': -0.011, 'gapMs': 50}, {'atMs': 1797086789417, 'packet': 'position', 'x': 406.68, 'y': -60, 'z': 403.815, 'onGround': True, 'finite': True, 'dx': 0.092, 'dy': 0, 'dz': -0.011, 'gapMs': 50}, {'atMs': 1797086789467, 'packet': 'position', 'x': 406.731, 'y': -60, 'z': 403.809, 'onGround': True, 'finite': True, 'dx': 0.051, 'dy': 0, 'dz': -0.006, 'gapMs': 50}, {'atMs': 1797086789517, 'packet': 'position', 'x': 406.759, 'y': -60, 'z': 403.806, 'onGround': True, 'finite': True, 'dx': 0.028, 'dy': 0, 'dz': -0.003, 'gapMs': 50}, {'atMs': 1797086789568, 'packet': 'position', 'x': 406.774, 'y': -60, 'z': 403.806, 'onGround': True, 'finite': True, 'dx': 0.015, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797086791088, 'packet': 'position_look', 'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': False, 'finite': True, 'dx': -398.274, 'dy': 0, 'dz': -408.306, 'gapMs': 1520}, {'atMs': 1797086791125, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 37}, {'atMs': 1797086791175, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1797086792129, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 954}, {'atMs': 1797086793131, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797086794131, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797086795131, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797086796135, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797086797135, 'packet': 'position', 'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}], 'teleports': [{'atMs': 1797086762813, 'dir': 'in', 'teleportId': 50, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086762813, 'dir': 'out', 'confirmId': 50}, {'atMs': 1797086762814, 'dir': 'in', 'teleportId': 51, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086762814, 'dir': 'out', 'confirmId': 51}, {'atMs': 1797086762815, 'dir': 'in', 'teleportId': 52, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086762815, 'dir': 'out', 'confirmId': 52}, {'atMs': 1797086762815, 'dir': 'in', 'teleportId': 53, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086762815, 'dir': 'out', 'confirmId': 53}, {'atMs': 1797086771587, 'dir': 'in', 'teleportId': 54, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771587, 'dir': 'out', 'confirmId': 54}, {'atMs': 1797086771590, 'dir': 'in', 'teleportId': 55, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771590, 'dir': 'out', 'confirmId': 55}, {'atMs': 1797086771590, 'dir': 'in', 'teleportId': 56, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771590, 'dir': 'out', 'confirmId': 56}, {'atMs': 1797086771590, 'dir': 'in', 'teleportId': 57, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771590, 'dir': 'out', 'confirmId': 57}, {'atMs': 1797086771591, 'dir': 'in', 'teleportId': 58, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771591, 'dir': 'out', 'confirmId': 58}, {'atMs': 1797086771591, 'dir': 'in', 'teleportId': 59, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771591, 'dir': 'out', 'confirmId': 59}, {'atMs': 1797086771591, 'dir': 'in', 'teleportId': 60, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771591, 'dir': 'out', 'confirmId': 60}, {'atMs': 1797086771592, 'dir': 'in', 'teleportId': 61, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771592, 'dir': 'out', 'confirmId': 61}, {'atMs': 1797086771592, 'dir': 'in', 'teleportId': 62, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771592, 'dir': 'out', 'confirmId': 62}, {'atMs': 1797086771593, 'dir': 'in', 'teleportId': 63, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771593, 'dir': 'out', 'confirmId': 63}, {'atMs': 1797086771593, 'dir': 'in', 'teleportId': 64, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771593, 'dir': 'out', 'confirmId': 64}, {'atMs': 1797086771593, 'dir': 'in', 'teleportId': 65, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086771593, 'dir': 'out', 'confirmId': 65}, {'atMs': 1797086772348, 'dir': 'in', 'teleportId': 66, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086772349, 'dir': 'out', 'confirmId': 66}, {'atMs': 1797086781138, 'dir': 'in', 'teleportId': 67, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086781138, 'dir': 'out', 'confirmId': 67}, {'atMs': 1797086782442, 'dir': 'in', 'teleportId': 68, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086782442, 'dir': 'out', 'confirmId': 68}, {'atMs': 1797086789588, 'dir': 'in', 'teleportId': 69, 'x': 8.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086789588, 'dir': 'out', 'confirmId': 69}], 'client_now': {'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797086814915, 'dir': 'out', 'confirmId': 73}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [interaction] T33 minecraft:dispenser@348,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -3.5, 'y': -60, 'z': 5.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797086870883, 'dir': 'in', 'teleportId': 94, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086870883, 'dir': 'out', 'confirmId': 94}, {'atMs': 1797086874227, 'dir': 'in', 'teleportId': 95, 'x': 8.5, 'y': -60, 'z': -8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086874227, 'dir': 'out', 'confirmId': 95}, {'atMs': 1797086884426, 'dir': 'in', 'teleportId': 96, 'x': -3.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086884426, 'dir': 'out', 'confirmId': 96}]
            last moves: [{'atMs': 1797086883359, 'packet': 'position', 'x': -2.567, 'y': -60, 'z': -0.024, 'onGround': True, 'finite': True, 'dx': -0.003, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797086884361, 'packet': 'position', 'x': -2.567, 'y': -60, 'z': -0.024, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797086885927, 'packet': 'position_look', 'x': -3.5, 'y': -60, 'z': 5.5, 'onGround': False, 'finite': True, 'dx': -0.933, 'dy': 0, 'dz': 5.524, 'gapMs': 1566}, {'atMs': 1797086885972, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': 5.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 45}, {'atMs': 1797086886022, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}]
         #2 client_ok=False server_ack=False signal=no server block_change packet before=dispenser observed=dispenser server_removed=True err=no server block_change packet
            grounded(server)=True onGround(client)=True computedDigMs=17500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 17500}]
            clientPos={'x': 348.5, 'y': -59, 'z': 322.5} now={'x': 348.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797086886022, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797086897042, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797086904116, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797086903815, 'dir': 'in', 'teleportId': 260, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086903815, 'dir': 'out', 'confirmId': 260}, {'atMs': 1797086903815, 'dir': 'in', 'teleportId': 261, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086903815, 'dir': 'out', 'confirmId': 261}, {'atMs': 1797086903815, 'dir': 'in', 'teleportId': 262, 'x': 348.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797086903815, 'dir': 'out', 'confirmId': 262}]
            last moves: [{'atMs': 1797086917793, 'packet': 'position', 'x': 348.5, 'y': -59, 'z': 322.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797086918793, 'packet': 'position', 'x': 348.5, 'y': -59, 'z': 322.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797086919794, 'packet': 'position', 'x': 348.5, 'y': -59, 'z': 322.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797086920795, 'packet': 'position', 'x': 348.5, 'y': -59, 'z': 322.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797086921796, 'packet': 'position', 'x': 348.5, 'y': -59, 'z': 322.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (90957ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35940ms)
[PASS] T36-concurrent-actors-attribution (32534ms)
[PASS] T37-perf-counters-reconcile (540ms)
       queue depth at stop=0 peak=3160 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62566ms)
[PASS] T39-db-unavailable-spill-and-replay (160476ms)
[PASS] T40-worker-exception-spill-and-replay (84658ms)
[PASS] T41-disk-full-fails-visibly (89652ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89622ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 11520/27648 processed, 11520 applied, 0 skipped.', '[Chronicle] Progress: 27136/27648 processed, 27136 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15', 'TestBotB was slain by Slime']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (102595ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17131ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (99514ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (83007ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (52396ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4070 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4393 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4393 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.4s; peak=4393 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.803 us/event over 21523 samples
[PASS] T55-api-flood-backpressure (139859ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(106145, 3, 1), (110974, 3, 11), (111025, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=6093 seq=6093 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111024 seq=106680 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #111025 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 106145, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110974, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111025, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 106145 (x=6 z=6): []
       [refusal] first recovery later events at same x/z as 110974 (x=7 z=10): []
       [refusal] first recovery later events at same x/z as 111025 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': -1.8517929031307145, 'y': -59.533652496278286, 'z': -0.13200771579519655} deaths=22 lastDeath={'atMs': 1797088063346, 'pos': {'x': 10.233520259690573, 'y': -60, 'z': -6.592520356307867}}
[FAIL] T56-unsupported-recovery-is-refused (75321ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 3 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=no server block_change packet
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 1.5, 'y': -60, 'z': 3.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797088072414, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088087746, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088091054, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088099866, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088110832, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797088090954, 'dir': 'in', 'teleportId': 254, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088090954, 'dir': 'out', 'confirmId': 254}, {'atMs': 1797088099805, 'dir': 'in', 'teleportId': 255, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088099805, 'dir': 'out', 'confirmId': 255}, {'atMs': 1797088109246, 'dir': 'in', 'teleportId': 256, 'x': 2.5, 'y': -60, 'z': 3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088109246, 'dir': 'out', 'confirmId': 256}]
            last moves: [{'atMs': 1797088115639, 'packet': 'position', 'x': 0.948, 'y': -60, 'z': 4.452, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088115689, 'packet': 'position', 'x': 0.98, 'y': -60, 'z': 4.521, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088115739, 'packet': 'position', 'x': 0.997, 'y': -60, 'z': 4.558, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088115789, 'packet': 'position', 'x': 1.007, 'y': -60, 'z': 4.578, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088115839, 'packet': 'position', 'x': 1.012, 'y': -60, 'z': 4.59, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -0.5, 'y': -62, 'z': -1.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}
            teleport handshake: [{'atMs': 1797088139238, 'dir': 'in', 'teleportId': 431, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088139238, 'dir': 'out', 'confirmId': 431}, {'atMs': 1797088139545, 'dir': 'in', 'teleportId': 432, 'x': 9.5, 'y': -60, 'z': 7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088139545, 'dir': 'out', 'confirmId': 432}, {'atMs': 1797088153597, 'dir': 'in', 'teleportId': 433, 'x': -0.5, 'y': -62, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088153597, 'dir': 'out', 'confirmId': 433}]
            last moves: [{'atMs': 1797088152943, 'packet': 'position', 'x': 1.619, 'y': -60, 'z': 4.664, 'onGround': True, 'finite': True, 'dx': -0.062, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797088152993, 'packet': 'position', 'x': 1.586, 'y': -60, 'z': 4.664, 'onGround': True, 'finite': True, 'dx': -0.033, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797088153043, 'packet': 'position', 'x': 1.567, 'y': -60, 'z': 4.664, 'onGround': True, 'finite': True, 'dx': -0.019, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797088153093, 'packet': 'position', 'x': 1.557, 'y': -60, 'z': 4.664, 'onGround': True, 'finite': True, 'dx': -0.01, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797088153143, 'packet': 'position', 'x': 1.552, 'y': -60, 'z': 4.664, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0, 'gapMs': 50}]
         #3 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=string mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797088172188, 'dir': 'out', 'confirmId': 639}]
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=string mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5742}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': -7.525637985325474, 'y': -62, 'z': -4.975341455570898, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797088165266, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088172477, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797088189407, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797088172188, 'dir': 'in', 'teleportId': 639, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088172188, 'dir': 'out', 'confirmId': 639}, {'atMs': 1797088181051, 'dir': 'in', 'teleportId': 640, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088181051, 'dir': 'out', 'confirmId': 640}, {'atMs': 1797088187847, 'dir': 'in', 'teleportId': 641, 'x': -7.5, 'y': -60, 'z': -8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088187847, 'dir': 'out', 'confirmId': 641}]
            last moves: [{'atMs': 1797088196809, 'packet': 'position', 'x': -9.561, 'y': -60, 'z': -8.052, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088196859, 'packet': 'position', 'x': -9.561, 'y': -60, 'z': -8.034, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088196909, 'packet': 'position', 'x': -9.561, 'y': -60, 'z': -8.024, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088196959, 'packet': 'position', 'x': -9.561, 'y': -60, 'z': -8.018, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797088197059, 'packet': 'position', 'x': -9.567, 'y': -59.725, 'z': -7.798, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 406.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797088220890, 'dir': 'out', 'confirmId': 758}]
[FAIL] T59-nonfinite-movement-never-teleported (160556ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1768.7s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T58 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
[FAIL] T58-dig-after-teleport-is-acknowledged (80483ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 223, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797088234947, 'packet': 'position_look', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797088234961, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 14}, {'atMs': 1797088235011, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1797088235961, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 950}, {'atMs': 1797088236962, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797088237964, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797088238964, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797088239967, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797088240967, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797088241971, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797088242974, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797088243975, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797088244977, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797088245979, 'packet': 'position', 'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}], 'teleports': [{'atMs': 1797088220883, 'dir': 'in', 'teleportId': 742, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220883, 'dir': 'out', 'confirmId': 742}, {'atMs': 1797088220884, 'dir': 'in', 'teleportId': 743, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220884, 'dir': 'out', 'confirmId': 743}, {'atMs': 1797088220884, 'dir': 'in', 'teleportId': 744, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220884, 'dir': 'out', 'confirmId': 744}, {'atMs': 1797088220885, 'dir': 'in', 'teleportId': 745, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220885, 'dir': 'out', 'confirmId': 745}, {'atMs': 1797088220885, 'dir': 'in', 'teleportId': 746, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220885, 'dir': 'out', 'confirmId': 746}, {'atMs': 1797088220886, 'dir': 'in', 'teleportId': 747, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220886, 'dir': 'out', 'confirmId': 747}, {'atMs': 1797088220886, 'dir': 'in', 'teleportId': 748, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220886, 'dir': 'out', 'confirmId': 748}, {'atMs': 1797088220886, 'dir': 'in', 'teleportId': 749, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220886, 'dir': 'out', 'confirmId': 749}, {'atMs': 1797088220887, 'dir': 'in', 'teleportId': 750, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220887, 'dir': 'out', 'confirmId': 750}, {'atMs': 1797088220887, 'dir': 'in', 'teleportId': 751, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220887, 'dir': 'out', 'confirmId': 751}, {'atMs': 1797088220887, 'dir': 'in', 'teleportId': 752, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220887, 'dir': 'out', 'confirmId': 752}, {'atMs': 1797088220888, 'dir': 'in', 'teleportId': 753, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220888, 'dir': 'out', 'confirmId': 753}, {'atMs': 1797088220888, 'dir': 'in', 'teleportId': 754, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220888, 'dir': 'out', 'confirmId': 754}, {'atMs': 1797088220889, 'dir': 'in', 'teleportId': 755, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220889, 'dir': 'out', 'confirmId': 755}, {'atMs': 1797088220889, 'dir': 'in', 'teleportId': 756, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220889, 'dir': 'out', 'confirmId': 756}, {'atMs': 1797088220889, 'dir': 'in', 'teleportId': 757, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220889, 'dir': 'out', 'confirmId': 757}, {'atMs': 1797088220890, 'dir': 'in', 'teleportId': 758, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088220890, 'dir': 'out', 'confirmId': 758}, {'atMs': 1797088229876, 'dir': 'in', 'teleportId': 759, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088229876, 'dir': 'out', 'confirmId': 759}, {'atMs': 1797088230626, 'dir': 'in', 'teleportId': 760, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088230626, 'dir': 'out', 'confirmId': 760}, {'atMs': 1797088233447, 'dir': 'in', 'teleportId': 761, 'x': -2.5, 'y': -60, 'z': -6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797088233447, 'dir': 'out', 'confirmId': 761}], 'client_now': {'x': -2.5, 'y': -60, 'z': -6.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797088263489, 'dir': 'out', 'confirmId': 793}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 47, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(110974, 3, 11), (111025, 4, -4), (111100, 3, 1), (111101, 3, 2), (111102, 3, 1), (111107, 3, 3), (111108, 3, 16), (111257, 3, 1), (111269, 3, 1), (111364, 3, 1), (111408, 3, 14), (111409, 3, 4), (111410, 3, 1), (111411, 3, 2), (111412, 3, 1), (111416, 3, 2), (111417, 3, 1), (111472, 3, 1), (111473, 3, 10), (111477, 3, 2), (111478, 3, 12), (111481, 3, 1), (111485, 3, 2), (111537, 3, 2), (111605, 3, 2), (111607, 3, 16), (111614, 3, 11), (111615, 3, 2), (111617, 3, 1), (111618, 3, 11), (111718, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=6093 seq=6093 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111024 seq=106680 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=111717 seq=107373 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #111718 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 110974, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111025, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 111100, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111101, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111102, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111107, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111108, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111257, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111269, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111364, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111408, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111409, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111410, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111411, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111412, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111416, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111417, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111472, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111473, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111477, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111478, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111481, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111485, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111537, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111605, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111607, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111614, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111615, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111617, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111618, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111718, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 110974 (x=7 z=10): [{'id': 111099, 'seq': 106755, 'category': 3, 'action': 3, 'reverted': 0, 'cause': 'pickup', 'actor': 'TestBot', 'y': -61, 'z': 10}, {'id': 111699, 'seq': 107355, 'category': 0, 'action': 2, 'reverted': 0, 'cause': 'spread', 'actor': '#growth', 'y': -62, 'z': 10}]
       [refusal] first recovery later events at same x/z as 111025 (x=72000 z=72002): [{'id': 111717, 'seq': 107373, 'category': 2, 'action': 4, 'reverted': 0, 'cause': 'click:left', 'actor': 'TestBotB', 'y': -59, 'z': 72002}, {'id': 111718, 'seq': 107374, 'category': 3, 'action': 4, 'reverted': 0, 'cause': 'drop', 'actor': 'TestBotB', 'y': -58, 'z': 72002}]
       [refusal] first recovery later events at same x/z as 111100 (x=7 z=-8): [{'id': 111182, 'seq': 106838, 'category': 0, 'action': 1, 'reverted': 0, 'cause': 'explosion', 'actor': '#creeper', 'y': -61, 'z': -8}]
       [refusal] first recovery later events at same x/z as 111101 (x=9 z=-9): [{'id': 111169, 'seq': 106825, 'category': 0, 'action': 1, 'reverted': 0, 'cause': 'explosion', 'actor': '#creeper', 'y': -61, 'z': -9}, {'id': 111172, 'seq': 106828, 'category': 0, 'action': 1, 'reverted': 0, 'cause': 'explosion', 'actor': '#creeper', 'y': -62, 'z': -9}]
       [refusal] first recovery later events at same x/z as 111102 (x=11 z=-7): []
       [refusal] first recovery later events at same x/z as 111107 (x=-8 z=-2): []
       [refusal] first recovery later events at same x/z as 111108 (x=-8 z=-5): [{'id': 111474, 'seq': 107130, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'entity_attack', 'actor': '#zombie', 'y': -62, 'z': -5}, {'id': 111534, 'seq': 107190, 'category': 3, 'action': 3, 'reverted': 0, 'cause': 'pickup', 'actor': 'TestBot', 'y': -62, 'z': -5}, {'id': 111564, 'seq': 107220, 'category': 0, 'action': 1, 'reverted': 0, 'cause': 'explosion', 'actor': '#creeper', 'y': -63, 'z': -5}]
       [refusal] first recovery later events at same x/z as 111257 (x=5 z=-6): []
       [refusal] first recovery later events at same x/z as 111269 (x=3 z=9): []
       [refusal] first recovery later events at same x/z as 111364 (x=8 z=-5): []
       [refusal] first recovery later events at same x/z as 111408 (x=0 z=-7): [{'id': 111415, 'seq': 107071, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -62, 'z': -7}, {'id': 111641, 'seq': 107297, 'category': 0, 'action': 2, 'reverted': 0, 'cause': 'spread', 'actor': '#growth', 'y': -63, 'z': -7}]
       [refusal] first recovery later events at same x/z as 111409 (x=-1 z=-6): []
       [refusal] first recovery later events at same x/z as 111410 (x=-1 z=-7): []
       [refusal] first recovery later events at same x/z as 111411 (x=0 z=-8): []
       [refusal] first recovery later events at same x/z as 111412 (x=-1 z=-8): []
       [refusal] first recovery later events at same x/z as 111416 (x=-1 z=4): [{'id': 111438, 'seq': 107094, 'category': 0, 'action': 1, 'reverted': 0, 'cause': 'explosion', 'actor': '#creeper', 'y': -61, 'z': 4}, {'id': 111453, 'seq': 107109, 'category': 0, 'action': 1, 'reverted': 0, 'cause': 'explosion', 'actor': '#creeper', 'y': -63, 'z': 4}, {'id': 111461, 'seq': 107117, 'category': 0, 'action': 1, 'reverted': 0, 'cause': 'explosion', 'actor': '#creeper', 'y': -62, 'z': 4}]
       [refusal] first recovery later events at same x/z as 111417 (x=2 z=6): []
       [refusal] first recovery later events at same x/z as 111472 (x=15 z=-6): []
       [refusal] first recovery later events at same x/z as 111473 (x=16 z=-7): []
       [refusal] first recovery later events at same x/z as 111477 (x=-1 z=-1): []
       [refusal] first recovery later events at same x/z as 111478 (x=-1 z=-2): []
       [refusal] first recovery later events at same x/z as 111481 (x=7 z=8): []
       [refusal] first recovery later events at same x/z as 111485 (x=8 z=8): []
       [refusal] first recovery later events at same x/z as 111537 (x=-6 z=-2): []
       [refusal] first recovery later events at same x/z as 111605 (x=-12 z=-7): []
       [refusal] first recovery later events at same x/z as 111607 (x=-8 z=-10): [{'id': 111609, 'seq': 107265, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -62, 'z': -10}]
       [refusal] first recovery later events at same x/z as 111614 (x=-4 z=-1): []
       [refusal] first recovery later events at same x/z as 111615 (x=-8 z=-3): []
       [refusal] first recovery later events at same x/z as 111617 (x=5 z=10): []
       [refusal] first recovery later events at same x/z as 111618 (x=6 z=6): []
       [refusal] first recovery later events at same x/z as 111718 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 1.5, 'y': -61, 'z': 6.5} deaths=45 lastDeath={'atMs': 1797088355144, 'pos': {'x': 71992.44223283442, 'y': -60, 'z': 72000.81303997608}}
[FAIL] T56-unsupported-recovery-is-refused (76912ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48287ms)
------------------------------------------------------------------------
1/3 passed, 2 failed, 0 not run in 205.7s (engine=mysql)
  [real-client] 1/3 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[14:40:12 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[14:40:14 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2291ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:40:23 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[14:40:25 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[14:40:25 INFO]: [WorldEdit] Default configuration file written: config.yml
[14:40:25 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:40:25 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[14:40:33 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:40:33 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[14:40:33 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[14:40:34 INFO]: [Chronicle] WorldEdit integration attached.
[14:40:34 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 779ms (backend=mysql, server-id=server-1, locale=en_US)
[14:42:55 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[14:42:57 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[14:44:33] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:59:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:59:41] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[15:00:01] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[15:01:24] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:01:41] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[15:19:05] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:19:07] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:19:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:19:08] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:19:14] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[15:19:17] [RCON Client /127.0.0.1 #901/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:17:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:18:30] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[15:19:16] [Server thread/INFO]: TestBot lost connection: Server closed
[15:19:16] [Server thread/INFO]: TestBotB lost connection: Server closed
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:16] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[15:44:17] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 14:39 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12102ms)
[PASS] T02-block-break-capture (2923ms)
[PASS] T03-blockstate-fidelity (3434ms)
[PASS] T04-rollback-basic (9504ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (10263ms)
[PASS] T52-conflict-skip-is-reported (17513ms)
[PASS] T08-container-transactions (6301ms)
[PASS] T09-lookup-filters (35ms)
[PASS] T10-undo-journal (16003ms)
[PASS] T11-sign-text (3583ms)
[PASS] T12-multiblock-door (3577ms)
[PASS] T13-integrity-verify (3068ms)
[PASS] T14-checkpoint-roundtrip (15952ms)
[PASS] T15-permission-separation (3297ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3620ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (4207ms)
[PASS] T22-worldedit-integration (16476ms)
[PASS] T24-hash-chain-tamper-detection (9615ms)
[PASS] T25-overwrite-permission-gate (3785ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (64138ms)
[PASS] T29-recovery-after-crash (16280ms)
[PASS] T32-undo-inventory-owner-not-requester (27881ms)
[PASS] T31-version-subcommand (86ms)
[PASS] T30-multiblock-partner-capture (15011ms)
[PASS] T57-interaction-ack-is-authoritative (25047ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (80749ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (90957ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35940ms)
[PASS] T36-concurrent-actors-attribution (32534ms)
[PASS] T37-perf-counters-reconcile (540ms)
[PASS] T38-shutdown-under-load-durability (62566ms)
[PASS] T39-db-unavailable-spill-and-replay (160476ms)
[PASS] T40-worker-exception-spill-and-replay (84658ms)
[PASS] T41-disk-full-fails-visibly (89652ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89622ms)
[PASS] T49-resume-after-crash (102595ms)
[PASS] T50-resume-idempotent (17131ms)
[PASS] T51-resume-refuses-conflict (99514ms)
[PASS] T53-unloaded-chunks-during-operation (83007ms)
[PASS] T54-concurrent-rollback-requests (52396ms)
[PASS] T55-api-flood-backpressure (139859ms)
[FAIL] T56-unsupported-recovery-is-refused (75321ms)
[FAIL] T59-nonfinite-movement-never-teleported (160556ms)
retrying failed tests: T56 T58 T59
[FAIL] T58-dig-after-teleport-is-acknowledged (80483ms)
[FAIL] T56-unsupported-recovery-is-refused (76912ms)
[PASS] T59-nonfinite-movement-never-teleported (48287ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 65,
  "failed": [
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
