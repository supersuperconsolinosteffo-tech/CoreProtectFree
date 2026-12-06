# Real-server integration evidence

Run: 47707646451  Commit: c9fd462b6e5bc7a025244f227ac291477fde380f
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11883ms)
[PASS] T02-block-break-capture (8930ms)
[PASS] T03-blockstate-fidelity (9666ms)
[PASS] T04-rollback-basic (13486ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (10226ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17004ms)
[PASS] T08-container-transactions (6273ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (15965ms)
[PASS] T11-sign-text (3513ms)
[PASS] T12-multiblock-door (3536ms)
[PASS] T13-integrity-verify (3061ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (33ms)
[PASS] T18-italian-locale-live (3611ms)
[PASS] T19-inventory-restore (2160ms)
[PASS] T21-multi-click-no-double-count (4194ms)
[PASS] T22-worldedit-integration (17457ms)
[PASS] T24-hash-chain-tamper-detection (9553ms)
[PASS] T25-overwrite-permission-gate (3791ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (59407ms)
[PASS] T29-recovery-after-crash (16240ms)
[PASS] T32-undo-inventory-owner-not-requester (27762ms)
[PASS] T31-version-subcommand (82ms)
[PASS] T30-multiblock-partner-capture (14926ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
[FAIL] T57-interaction-ack-is-authoritative (55624ms)
       the client must hold the in-range control block before digging it
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=False attempts=3
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (114491ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(2, {'ok': True, 'id': 262, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796595056041, 'packet': 'position', 'x': 394.01, 'y': -59.696, 'z': 399.96, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1796595056091, 'packet': 'position', 'x': 393.897, 'y': -60, 'z': 399.98, 'onGround': True, 'finite': True, 'dx': -0.113, 'dy': -0.304, 'dz': 0.02, 'gapMs': 50}, {'atMs': 1796595056141, 'packet': 'position', 'x': 393.794, 'y': -60, 'z': 399.998, 'onGround': True, 'finite': True, 'dx': -0.103, 'dy': 0, 'dz': 0.018, 'gapMs': 50}, {'atMs': 1796595056191, 'packet': 'position', 'x': 393.738, 'y': -60, 'z': 400.008, 'onGround': True, 'finite': True, 'dx': -0.056, 'dy': 0, 'dz': 0.01, 'gapMs': 50}, {'atMs': 1796595056241, 'packet': 'position', 'x': 393.708, 'y': -60, 'z': 400.013, 'onGround': True, 'finite': True, 'dx': -0.03, 'dy': 0, 'dz': 0.005, 'gapMs': 50}, {'atMs': 1796595056291, 'packet': 'position', 'x': 393.691, 'y': -60, 'z': 400.013, 'onGround': True, 'finite': True, 'dx': -0.017, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1796595056341, 'packet': 'position', 'x': 393.682, 'y': -60, 'z': 400.013, 'onGround': True, 'finite': True, 'dx': -0.009, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1796595056391, 'packet': 'position', 'x': 393.677, 'y': -60, 'z': 400.013, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1796595058267, 'packet': 'position_look', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': False, 'finite': True, 'dx': -386.177, 'dy': 0, 'dz': -396.513, 'gapMs': 1876}, {'atMs': 1796595058294, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 27}, {'atMs': 1796595058344, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1796595059297, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 953}, {'atMs': 1796595060299, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796595061299, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796595062301, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796595063304, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796595064309, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1796595065313, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1796595066318, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1796595067322, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}], 'teleports': [{'atMs': 1796595032099, 'dir': 'in', 'teleportId': 67, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032099, 'dir': 'out', 'confirmId': 67}, {'atMs': 1796595032099, 'dir': 'in', 'teleportId': 68, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032099, 'dir': 'out', 'confirmId': 68}, {'atMs': 1796595032100, 'dir': 'in', 'teleportId': 69, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032100, 'dir': 'out', 'confirmId': 69}, {'atMs': 1796595032100, 'dir': 'in', 'teleportId': 70, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032100, 'dir': 'out', 'confirmId': 70}, {'atMs': 1796595032101, 'dir': 'in', 'teleportId': 71, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032101, 'dir': 'out', 'confirmId': 71}, {'atMs': 1796595032101, 'dir': 'in', 'teleportId': 72, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032101, 'dir': 'out', 'confirmId': 72}, {'atMs': 1796595032101, 'dir': 'in', 'teleportId': 73, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032101, 'dir': 'out', 'confirmId': 73}, {'atMs': 1796595032102, 'dir': 'in', 'teleportId': 74, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032102, 'dir': 'out', 'confirmId': 74}, {'atMs': 1796595032102, 'dir': 'in', 'teleportId': 75, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032102, 'dir': 'out', 'confirmId': 75}, {'atMs': 1796595032102, 'dir': 'in', 'teleportId': 76, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032102, 'dir': 'out', 'confirmId': 76}, {'atMs': 1796595032103, 'dir': 'in', 'teleportId': 77, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032103, 'dir': 'out', 'confirmId': 77}, {'atMs': 1796595032103, 'dir': 'in', 'teleportId': 78, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032103, 'dir': 'out', 'confirmId': 78}, {'atMs': 1796595032104, 'dir': 'in', 'teleportId': 79, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032104, 'dir': 'out', 'confirmId': 79}, {'atMs': 1796595032104, 'dir': 'in', 'teleportId': 80, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032104, 'dir': 'out', 'confirmId': 80}, {'atMs': 1796595032839, 'dir': 'in', 'teleportId': 81, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595032839, 'dir': 'out', 'confirmId': 81}, {'atMs': 1796595041569, 'dir': 'in', 'teleportId': 82, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595041569, 'dir': 'out', 'confirmId': 82}, {'atMs': 1796595042322, 'dir': 'in', 'teleportId': 83, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595042322, 'dir': 'out', 'confirmId': 83}, {'atMs': 1796595051219, 'dir': 'in', 'teleportId': 84, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595051219, 'dir': 'out', 'confirmId': 84}, {'atMs': 1796595052497, 'dir': 'in', 'teleportId': 85, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595052497, 'dir': 'out', 'confirmId': 85}, {'atMs': 1796595056767, 'dir': 'in', 'teleportId': 86, 'x': 7.5, 'y': -60, 'z': 3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595056767, 'dir': 'out', 'confirmId': 86}], 'client_now': {'x': 7.5, 'y': -60, 'z': 3.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796595097253, 'packet': 'position', 'x': -2.974, 'y': -60, 'z': 5.152, 'onGround': True, 'finite': True, 'dx': 0.078, 'dy': 0, 'dz': -0.052, 'gapMs': 51}, {'atMs': 1796595097303, 'packet': 'position', 'x': -2.932, 'y': -60, 'z': 5.124, 'onGround': True, 'finite': True, 'dx': 0.042, 'dy': 0, 'dz': -0.028, 'gapMs': 50}, {'atMs': 1796595097353, 'packet': 'position', 'x': -2.909, 'y': -60, 'z': 5.108, 'onGround': True, 'finite': True, 'dx': 0.023, 'dy': 0, 'dz': -0.016, 'gapMs': 50}, {'atMs': 1796595097404, 'packet': 'position', 'x': -2.896, 'y': -60, 'z': 5.1, 'onGround': True, 'finite': True, 'dx': 0.013, 'dy': 0, 'dz': -0.008, 'gapMs': 51}, {'atMs': 1796595097453, 'packet': 'position', 'x': -2.889, 'y': -60, 'z': 5.095, 'onGround': True, 'finite': True, 'dx': 0.007, 'dy': 0, 'dz': -0.005, 'gapMs': 49}, {'atMs': 1796595097503, 'packet': 'position', 'x': -2.885, 'y': -60, 'z': 5.095, 'onGround': True, 'finite': True, 'dx': 0.004, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1796595098256, 'packet': 'position', 'x': -2.553, 'y': -59.639, 'z': 4.873, 'onGround': False, 'finite': True, 'dx': 0.332, 'dy': 0.361, 'dz': -0.222, 'gapMs': 753}, {'atMs': 1796595098306, 'packet': 'position', 'x': -2.371, 'y': -59.364, 'z': 4.752, 'onGround': False, 'finite': True, 'dx': 0.182, 'dy': 0.275, 'dz': -0.121, 'gapMs': 50}, {'atMs': 1796595098356, 'packet': 'position', 'x': -2.206, 'y': -59.173, 'z': 4.642, 'onGround': False, 'finite': True, 'dx': 0.165, 'dy': 0.191, 'dz': -0.11, 'gapMs': 50}, {'atMs': 1796595098407, 'packet': 'position', 'x': -2.055, 'y': -59.064, 'z': 4.541, 'onGround': False, 'finite': True, 'dx': 0.151, 'dy': 0.109, 'dz': -0.101, 'gapMs': 51}, {'atMs': 1796595098456, 'packet': 'position', 'x': -1.919, 'y': -59.035, 'z': 4.45, 'onGround': False, 'finite': True, 'dx': 0.136, 'dy': 0.029, 'dz': -0.091, 'gapMs': 49}, {'atMs': 1796595098507, 'packet': 'position', 'x': -1.794, 'y': -59.086, 'z': 4.367, 'onGround': False, 'finite': True, 'dx': 0.125, 'dy': -0.051, 'dz': -0.083, 'gapMs': 51}, {'atMs': 1796595098557, 'packet': 'position', 'x': -1.681, 'y': -59.214, 'z': 4.291, 'onGround': False, 'finite': True, 'dx': 0.113, 'dy': -0.128, 'dz': -0.076, 'gapMs': 50}, {'atMs': 1796595098607, 'packet': 'position', 'x': -1.578, 'y': -59.418, 'z': 4.222, 'onGround': False, 'finite': True, 'dx': 0.103, 'dy': -0.204, 'dz': -0.069, 'gapMs': 50}, {'atMs': 1796595098657, 'packet': 'position', 'x': -1.484, 'y': -59.696, 'z': 4.16, 'onGround': False, 'finite': True, 'dx': 0.094, 'dy': -0.278, 'dz': -0.062, 'gapMs': 50}, {'atMs': 1796595098707, 'packet': 'position', 'x': -1.112, 'y': -60, 'z': 3.912, 'onGround': True, 'finite': True, 'dx': 0.372, 'dy': -0.304, 'dz': -0.248, 'gapMs': 50}, {'atMs': 1796595098758, 'packet': 'position', 'x': -0.774, 'y': -60, 'z': 3.686, 'onGround': True, 'finite': True, 'dx': 0.338, 'dy': 0, 'dz': -0.226, 'gapMs': 51}, {'atMs': 1796595098808, 'packet': 'position', 'x': -0.59, 'y': -60, 'z': 3.563, 'onGround': True, 'finite': True, 'dx': 0.184, 'dy': 0, 'dz': -0.123, 'gapMs': 50}, {'atMs': 1796595098858, 'packet': 'position', 'x': -0.489, 'y': -60, 'z': 3.496, 'onGround': True, 'finite': True, 'dx': 0.101, 'dy': 0, 'dz': -0.067, 'gapMs': 50}, {'atMs': 1796595098908, 'packet': 'position', 'x': -0.434, 'y': -60, 'z': 3.459, 'onGround': True, 'finite': True, 'dx': 0.055, 'dy': 0, 'dz': -0.037, 'gapMs': 50}, {'atMs': 1796595098958, 'packet': 'position', 'x': -0.404, 'y': -60, 'z': 3.439, 'onGround': True, 'finite': True, 'dx': 0.03, 'dy': 0, 'dz': -0.02, 'gapMs': 50}, {'atMs': 1796595099008, 'packet': 'position', 'x': -0.387, 'y': -60, 'z': 3.428, 'onGround': True, 'finite': True, 'dx': 0.017, 'dy': 0, 'dz': -0.011, 'gapMs': 50}, {'atMs': 1796595099058, 'packet': 'position', 'x': -0.378, 'y': -60, 'z': 3.422, 'onGround': True, 'finite': True, 'dx': 0.009, 'dy': 0, 'dz': -0.006, 'gapMs': 50}, {'atMs': 1796595099108, 'packet': 'position', 'x': -0.373, 'y': -60, 'z': 3.419, 'onGround': True, 'finite': True, 'dx': 0.005, 'dy': 0, 'dz': -0.003, 'gapMs': 50}, {'atMs': 1796595099758, 'packet': 'position', 'x': -0.041, 'y': -59.639, 'z': 3.197, 'onGround': False, 'finite': True, 'dx': 0.332, 'dy': 0.361, 'dz': -0.222, 'gapMs': 650}, {'atMs': 1796595099808, 'packet': 'position', 'x': 0.141, 'y': -59.364, 'z': 3.076, 'onGround': False, 'finite': True, 'dx': 0.182, 'dy': 0.275, 'dz': -0.121, 'gapMs': 50}, {'atMs': 1796595099858, 'packet': 'position', 'x': 0.306, 'y': -59.173, 'z': 2.965, 'onGround': False, 'finite': True, 'dx': 0.165, 'dy': 0.191, 'dz': -0.111, 'gapMs': 50}, {'atMs': 1796595099908, 'packet': 'position', 'x': 0.456, 'y': -59.064, 'z': 2.865, 'onGround': False, 'finite': True, 'dx': 0.15, 'dy': 0.109, 'dz': -0.1, 'gapMs': 50}, {'atMs': 1796595099958, 'packet': 'position', 'x': 0.593, 'y': -59.035, 'z': 2.773, 'onGround': False, 'finite': True, 'dx': 0.137, 'dy': 0.029, 'dz': -0.092, 'gapMs': 50}, {'atMs': 1796595100008, 'packet': 'position', 'x': 0.717, 'y': -59.086, 'z': 2.69, 'onGround': False, 'finite': True, 'dx': 0.124, 'dy': -0.051, 'dz': -0.083, 'gapMs': 50}, {'atMs': 1796595100058, 'packet': 'position', 'x': 0.831, 'y': -59.214, 'z': 2.615, 'onGround': False, 'finite': True, 'dx': 0.114, 'dy': -0.128, 'dz': -0.075, 'gapMs': 50}, {'atMs': 1796595100108, 'packet': 'position', 'x': 0.934, 'y': -59.418, 'z': 2.546, 'onGround': False, 'finite': True, 'dx': 0.103, 'dy': -0.204, 'dz': -0.069, 'gapMs': 50}, {'atMs': 1796595100158, 'packet': 'position', 'x': 1.028, 'y': -59.696, 'z': 2.483, 'onGround': False, 'finite': True, 'dx': 0.094, 'dy': -0.278, 'dz': -0.063, 'gapMs': 50}, {'atMs': 1796595100208, 'packet': 'position', 'x': 1.113, 'y': -60, 'z': 2.426, 'onGround': True, 'finite': True, 'dx': 0.085, 'dy': -0.304, 'dz': -0.057, 'gapMs': 50}, {'atMs': 1796595100258, 'packet': 'position', 'x': 1.191, 'y': -60, 'z': 2.374, 'onGround': True, 'finite': True, 'dx': 0.078, 'dy': 0, 'dz': -0.052, 'gapMs': 50}, {'atMs': 1796595100308, 'packet': 'position', 'x': 1.233, 'y': -60, 'z': 2.346, 'onGround': True, 'finite': True, 'dx': 0.042, 'dy': 0, 'dz': -0.028, 'gapMs': 50}, {'atMs': 1796595100358, 'packet': 'position', 'x': 1.256, 'y': -60, 'z': 2.33, 'onGround': True, 'finite': True, 'dx': 0.023, 'dy': 0, 'dz': -0.016, 'gapMs': 50}, {'atMs': 1796595100408, 'packet': 'position', 'x': 1.269, 'y': -60, 'z': 2.322, 'onGround': True, 'finite': True, 'dx': 0.013, 'dy': 0, 'dz': -0.008, 'gapMs': 50}, {'atMs': 1796595100458, 'packet': 'position', 'x': 1.276, 'y': -60, 'z': 2.317, 'onGround': True, 'finite': True, 'dx': 0.007, 'dy': 0, 'dz': -0.005, 'gapMs': 50}, {'atMs': 1796595100508, 'packet': 'position', 'x': 1.28, 'y': -60, 'z': 2.317, 'onGround': True, 'finite': True, 'dx': 0.004, 'dy': 0, 'dz': 0, 'gapMs': 50}], 'teleports': [{'atMs': 1796595085349, 'dir': 'in', 'teleportId': 182, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085349, 'dir': 'out', 'confirmId': 182}, {'atMs': 1796595085349, 'dir': 'in', 'teleportId': 183, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085349, 'dir': 'out', 'confirmId': 183}, {'atMs': 1796595085349, 'dir': 'in', 'teleportId': 184, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085350, 'dir': 'out', 'confirmId': 184}, {'atMs': 1796595085350, 'dir': 'in', 'teleportId': 185, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085350, 'dir': 'out', 'confirmId': 185}, {'atMs': 1796595085350, 'dir': 'in', 'teleportId': 186, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085350, 'dir': 'out', 'confirmId': 186}, {'atMs': 1796595085350, 'dir': 'in', 'teleportId': 187, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085350, 'dir': 'out', 'confirmId': 187}, {'atMs': 1796595085351, 'dir': 'in', 'teleportId': 188, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085351, 'dir': 'out', 'confirmId': 188}, {'atMs': 1796595085351, 'dir': 'in', 'teleportId': 189, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085351, 'dir': 'out', 'confirmId': 189}, {'atMs': 1796595085351, 'dir': 'in', 'teleportId': 190, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085351, 'dir': 'out', 'confirmId': 190}, {'atMs': 1796595085351, 'dir': 'in', 'teleportId': 191, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085351, 'dir': 'out', 'confirmId': 191}, {'atMs': 1796595085352, 'dir': 'in', 'teleportId': 192, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085352, 'dir': 'out', 'confirmId': 192}, {'atMs': 1796595085352, 'dir': 'in', 'teleportId': 193, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085352, 'dir': 'out', 'confirmId': 193}, {'atMs': 1796595085352, 'dir': 'in', 'teleportId': 194, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085352, 'dir': 'out', 'confirmId': 194}, {'atMs': 1796595085352, 'dir': 'in', 'teleportId': 195, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085352, 'dir': 'out', 'confirmId': 195}, {'atMs': 1796595085353, 'dir': 'in', 'teleportId': 196, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085353, 'dir': 'out', 'confirmId': 196}, {'atMs': 1796595085353, 'dir': 'in', 'teleportId': 197, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085353, 'dir': 'out', 'confirmId': 197}, {'atMs': 1796595085353, 'dir': 'in', 'teleportId': 198, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085353, 'dir': 'out', 'confirmId': 198}, {'atMs': 1796595085354, 'dir': 'in', 'teleportId': 199, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085354, 'dir': 'out', 'confirmId': 199}, {'atMs': 1796595085661, 'dir': 'in', 'teleportId': 200, 'x': -9.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595085661, 'dir': 'out', 'confirmId': 200}, {'atMs': 1796595100913, 'dir': 'in', 'teleportId': 201, 'x': 10.5, 'y': -60, 'z': -2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796595100913, 'dir': 'out', 'confirmId': 201}], 'client_now': {'x': 10.5, 'y': -60, 'z': -2.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796595118755, 'dir': 'out', 'confirmId': 311}], 'client_now': {'x': 398.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57836ms)
[PASS] T34-payload-format-coexistence (35ms)
[PASS] T35-burst-no-loss-and-ordering (35671ms)
[PASS] T36-concurrent-actors-attribution (32385ms)
[PASS] T37-perf-counters-reconcile (532ms)
       queue depth at stop=0 peak=2456 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62368ms)
[PASS] T39-db-unavailable-spill-and-replay (160223ms)
[PASS] T40-worker-exception-spill-and-replay (84366ms)
[PASS] T41-disk-full-fails-visibly (87682ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91917ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32511, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14592/27648 processed, 14592 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (88583ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17097ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87807 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (83021ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (80243ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50451ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3911 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3992 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3992 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.1s; peak=3992 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.411 us/event over 21976 samples
[PASS] T55-api-flood-backpressure (139397ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (50752ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48257ms)
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1637.6s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T57 T58
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25036ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5241}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5892}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=False attempts=3
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5795}]
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6026}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (240698ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 140, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5241}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'non_finite_moves': [{'atMs': 1796596317750, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596329267, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596334030, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596342690, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596343443, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596352157, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596353962, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596361787, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796596358423, 'packet': 'position', 'x': 397.495, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596358473, 'packet': 'position', 'x': 397.48, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596358524, 'packet': 'position', 'x': 397.472, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596358574, 'packet': 'position', 'x': 397.467, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596359577, 'packet': 'position', 'x': 397.467, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596359777, 'packet': 'position', 'x': 397.279, 'y': -59.725, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596359827, 'packet': 'position', 'x': 397.176, 'y': -59.534, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596359877, 'packet': 'position', 'x': 397.082, 'y': -59.425, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596359927, 'packet': 'position', 'x': 396.997, 'y': -59.396, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596359977, 'packet': 'position', 'x': 396.919, 'y': -59.447, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596360027, 'packet': 'position', 'x': 396.848, 'y': -59.575, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596360077, 'packet': 'position', 'x': 396.784, 'y': -59.779, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596360127, 'packet': 'position', 'x': 396.726, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596360177, 'packet': 'position', 'x': 396.672, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596361692, 'packet': 'position_look', 'x': -3.5, 'y': -62, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596361737, 'packet': 'position', 'x': -3.5, 'y': -62, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596361787, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596362739, 'packet': 'position', 'x': -3.5, 'y': -62, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596363744, 'packet': 'position', 'x': -3.5, 'y': -62, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596364745, 'packet': 'position', 'x': -3.5, 'y': -62, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596365747, 'packet': 'position', 'x': -3.5, 'y': -62, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596366749, 'packet': 'position', 'x': -3.5, 'y': -62, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596367753, 'packet': 'position', 'x': -3.5, 'y': -62, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596368754, 'packet': 'position', 'x': -3.5, 'y': -62, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596369757, 'packet': 'position', 'x': -3.5, 'y': -62, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796596342596, 'dir': 'in', 'teleportId': 472, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596342596, 'dir': 'out', 'confirmId': 472}, {'atMs': 1796596342596, 'dir': 'in', 'teleportId': 473, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596342596, 'dir': 'out', 'confirmId': 473}, {'atMs': 1796596342596, 'dir': 'in', 'teleportId': 474, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596342596, 'dir': 'out', 'confirmId': 474}, {'atMs': 1796596342597, 'dir': 'in', 'teleportId': 475, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596342597, 'dir': 'out', 'confirmId': 475}, {'atMs': 1796596342597, 'dir': 'in', 'teleportId': 476, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596342597, 'dir': 'out', 'confirmId': 476}, {'atMs': 1796596342597, 'dir': 'in', 'teleportId': 477, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596342598, 'dir': 'out', 'confirmId': 477}, {'atMs': 1796596343347, 'dir': 'in', 'teleportId': 478, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596343347, 'dir': 'out', 'confirmId': 478}, {'atMs': 1796596352091, 'dir': 'in', 'teleportId': 479, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596352091, 'dir': 'out', 'confirmId': 479}, {'atMs': 1796596353892, 'dir': 'in', 'teleportId': 480, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596353892, 'dir': 'out', 'confirmId': 480}, {'atMs': 1796596360191, 'dir': 'in', 'teleportId': 481, 'x': -3.5, 'y': -62, 'z': -2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596360191, 'dir': 'out', 'confirmId': 481}], 'client_now': {'x': -3.5, 'y': -62, 'z': -2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796596393789, 'dir': 'out', 'confirmId': 714}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (2, {'ok': True, 'id': 157, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5892}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'non_finite_moves': [{'atMs': 1796596394028, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596402591, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596403343, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596411761, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796596409456, 'packet': 'position', 'x': 396.932, 'y': -60, 'z': 400.919, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596409506, 'packet': 'position', 'x': 396.935, 'y': -60, 'z': 400.929, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596409557, 'packet': 'position', 'x': 396.935, 'y': -60, 'z': 400.934, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596409607, 'packet': 'position', 'x': 397.121, 'y': -59.725, 'z': 401.052, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596409657, 'packet': 'position', 'x': 397.222, 'y': -59.534, 'z': 401.116, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596409707, 'packet': 'position', 'x': 397.314, 'y': -59.425, 'z': 401.175, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596409757, 'packet': 'position', 'x': 397.398, 'y': -59.396, 'z': 401.228, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596409807, 'packet': 'position', 'x': 397.474, 'y': -59.447, 'z': 401.277, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596409857, 'packet': 'position', 'x': 397.543, 'y': -59.575, 'z': 401.321, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596409907, 'packet': 'position', 'x': 397.607, 'y': -59.779, 'z': 401.361, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596409957, 'packet': 'position', 'x': 397.664, 'y': -60, 'z': 401.397, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596410007, 'packet': 'position', 'x': 397.716, 'y': -60, 'z': 401.431, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596410057, 'packet': 'position', 'x': 397.745, 'y': -60, 'z': 401.449, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596410107, 'packet': 'position', 'x': 397.76, 'y': -60, 'z': 401.459, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596410157, 'packet': 'position', 'x': 397.769, 'y': -60, 'z': 401.464, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596411692, 'packet': 'position_look', 'x': 8.5, 'y': -62, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596411711, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596411761, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596412716, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596413721, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596414724, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596415728, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596416733, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596417737, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596418739, 'packet': 'position', 'x': 8.5, 'y': -62, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796596393729, 'dir': 'in', 'teleportId': 708, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596393729, 'dir': 'out', 'confirmId': 708}, {'atMs': 1796596393729, 'dir': 'in', 'teleportId': 709, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596393729, 'dir': 'out', 'confirmId': 709}, {'atMs': 1796596393729, 'dir': 'in', 'teleportId': 710, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596393729, 'dir': 'out', 'confirmId': 710}, {'atMs': 1796596393730, 'dir': 'in', 'teleportId': 711, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596393730, 'dir': 'out', 'confirmId': 711}, {'atMs': 1796596393730, 'dir': 'in', 'teleportId': 712, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596393730, 'dir': 'out', 'confirmId': 712}, {'atMs': 1796596393730, 'dir': 'in', 'teleportId': 713, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596393730, 'dir': 'out', 'confirmId': 713}, {'atMs': 1796596393789, 'dir': 'in', 'teleportId': 714, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596393789, 'dir': 'out', 'confirmId': 714}, {'atMs': 1796596402491, 'dir': 'in', 'teleportId': 715, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596402491, 'dir': 'out', 'confirmId': 715}, {'atMs': 1796596403244, 'dir': 'in', 'teleportId': 716, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596403244, 'dir': 'out', 'confirmId': 716}, {'atMs': 1796596410192, 'dir': 'in', 'teleportId': 717, 'x': 8.5, 'y': -62, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596410192, 'dir': 'out', 'confirmId': 717}], 'client_now': {'x': 8.5, 'y': -62, 'z': 1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796596443030, 'dir': 'out', 'confirmId': 853}], 'client_now': {'x': 398.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (3, {'ok': True, 'id': 221, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5795}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 399.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'non_finite_moves': [{'atMs': 1796596394028, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596402591, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596403343, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596411761, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596443327, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596451888, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596452641, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596460944, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796596458643, 'packet': 'position', 'x': 398.923, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596458693, 'packet': 'position', 'x': 398.994, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596458743, 'packet': 'position', 'x': 399.033, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596458793, 'packet': 'position', 'x': 399.055, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596458843, 'packet': 'position', 'x': 399.263, 'y': -59.725, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596458893, 'packet': 'position', 'x': 399.377, 'y': -59.534, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596458943, 'packet': 'position', 'x': 399.481, 'y': -59.425, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596458993, 'packet': 'position', 'x': 399.575, 'y': -59.396, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596459043, 'packet': 'position', 'x': 399.661, 'y': -59.447, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596459093, 'packet': 'position', 'x': 399.739, 'y': -59.575, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596459143, 'packet': 'position', 'x': 399.81, 'y': -59.779, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596459193, 'packet': 'position', 'x': 399.874, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596459243, 'packet': 'position', 'x': 399.933, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596459293, 'packet': 'position', 'x': 399.965, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596459343, 'packet': 'position', 'x': 399.983, 'y': -60, 'z': 397.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596460892, 'packet': 'position_look', 'x': -4.5, 'y': -63, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596460894, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596460944, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596461897, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596462898, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596463898, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596464898, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596465899, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596466900, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596467901, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796596443029, 'dir': 'in', 'teleportId': 847, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596443029, 'dir': 'out', 'confirmId': 847}, {'atMs': 1796596443029, 'dir': 'in', 'teleportId': 848, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596443029, 'dir': 'out', 'confirmId': 848}, {'atMs': 1796596443029, 'dir': 'in', 'teleportId': 849, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596443029, 'dir': 'out', 'confirmId': 849}, {'atMs': 1796596443029, 'dir': 'in', 'teleportId': 850, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596443029, 'dir': 'out', 'confirmId': 850}, {'atMs': 1796596443030, 'dir': 'in', 'teleportId': 851, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596443030, 'dir': 'out', 'confirmId': 851}, {'atMs': 1796596443030, 'dir': 'in', 'teleportId': 852, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596443030, 'dir': 'out', 'confirmId': 852}, {'atMs': 1796596443030, 'dir': 'in', 'teleportId': 853, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596443030, 'dir': 'out', 'confirmId': 853}, {'atMs': 1796596451790, 'dir': 'in', 'teleportId': 854, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596451790, 'dir': 'out', 'confirmId': 854}, {'atMs': 1796596452540, 'dir': 'in', 'teleportId': 855, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596452540, 'dir': 'out', 'confirmId': 855}, {'atMs': 1796596459391, 'dir': 'in', 'teleportId': 856, 'x': -4.5, 'y': -63, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596459391, 'dir': 'out', 'confirmId': 856}], 'client_now': {'x': -4.5, 'y': -63, 'z': -4.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796596504865, 'packet': 'position', 'x': -0.956, 'y': -59.575, 'z': -1.451, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.128, 'dz': -0.082, 'gapMs': 50}, {'atMs': 1796596504915, 'packet': 'position', 'x': -0.956, 'y': -59.779, 'z': -1.525, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.204, 'dz': -0.074, 'gapMs': 50}, {'atMs': 1796596504965, 'packet': 'position', 'x': -0.956, 'y': -60, 'z': -1.593, 'onGround': True, 'finite': True, 'dx': 0, 'dy': -0.221, 'dz': -0.068, 'gapMs': 50}, {'atMs': 1796596505015, 'packet': 'position', 'x': -0.956, 'y': -60, 'z': -1.654, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.061, 'gapMs': 50}, {'atMs': 1796596505065, 'packet': 'position', 'x': -0.956, 'y': -60, 'z': -1.688, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.034, 'gapMs': 50}, {'atMs': 1796596505115, 'packet': 'position', 'x': -0.956, 'y': -60, 'z': -1.706, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.018, 'gapMs': 50}, {'atMs': 1796596505165, 'packet': 'position', 'x': -0.956, 'y': -60, 'z': -1.716, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.01, 'gapMs': 50}, {'atMs': 1796596505215, 'packet': 'position', 'x': -0.956, 'y': -60, 'z': -1.722, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.006, 'gapMs': 50}, {'atMs': 1796596505617, 'packet': 'position', 'x': -0.962, 'y': -59.725, 'z': -1.94, 'onGround': False, 'finite': True, 'dx': -0.006, 'dy': 0.275, 'dz': -0.218, 'gapMs': 402}, {'atMs': 1796596505667, 'packet': 'position', 'x': -0.966, 'y': -59.534, 'z': -2.059, 'onGround': False, 'finite': True, 'dx': -0.004, 'dy': 0.191, 'dz': -0.119, 'gapMs': 50}, {'atMs': 1796596505717, 'packet': 'position', 'x': -0.969, 'y': -59.425, 'z': -2.168, 'onGround': False, 'finite': True, 'dx': -0.003, 'dy': 0.109, 'dz': -0.109, 'gapMs': 50}, {'atMs': 1796596505767, 'packet': 'position', 'x': -0.969, 'y': -59.396, 'z': -2.266, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0.029, 'dz': -0.098, 'gapMs': 50}, {'atMs': 1796596505817, 'packet': 'position', 'x': -0.969, 'y': -59.447, 'z': -2.356, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.051, 'dz': -0.09, 'gapMs': 50}, {'atMs': 1796596505868, 'packet': 'position', 'x': -0.969, 'y': -59.575, 'z': -2.438, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.128, 'dz': -0.082, 'gapMs': 51}, {'atMs': 1796596505918, 'packet': 'position', 'x': -0.969, 'y': -59.779, 'z': -2.512, 'onGround': False, 'finite': True, 'dx': 0, 'dy': -0.204, 'dz': -0.074, 'gapMs': 50}, {'atMs': 1796596505968, 'packet': 'position', 'x': -0.969, 'y': -60, 'z': -2.58, 'onGround': True, 'finite': True, 'dx': 0, 'dy': -0.221, 'dz': -0.068, 'gapMs': 50}, {'atMs': 1796596506019, 'packet': 'position', 'x': -0.969, 'y': -60, 'z': -2.642, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.062, 'gapMs': 51}, {'atMs': 1796596506069, 'packet': 'position', 'x': -0.969, 'y': -60, 'z': -2.675, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.033, 'gapMs': 50}, {'atMs': 1796596506120, 'packet': 'position', 'x': -0.969, 'y': -60, 'z': -2.694, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.019, 'gapMs': 51}, {'atMs': 1796596506170, 'packet': 'position', 'x': -0.969, 'y': -60, 'z': -2.704, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.01, 'gapMs': 50}, {'atMs': 1796596506220, 'packet': 'position', 'x': -0.969, 'y': -60, 'z': -2.709, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.005, 'gapMs': 50}, {'atMs': 1796596506622, 'packet': 'position', 'x': -0.955, 'y': -59.725, 'z': -2.857, 'onGround': False, 'finite': True, 'dx': 0.014, 'dy': 0.275, 'dz': -0.148, 'gapMs': 402}, {'atMs': 1796596506672, 'packet': 'position', 'x': -0.948, 'y': -59.534, 'z': -2.938, 'onGround': False, 'finite': True, 'dx': 0.007, 'dy': 0.191, 'dz': -0.081, 'gapMs': 50}, {'atMs': 1796596506723, 'packet': 'position', 'x': -0.941, 'y': -59.425, 'z': -3.012, 'onGround': False, 'finite': True, 'dx': 0.007, 'dy': 0.109, 'dz': -0.074, 'gapMs': 51}, {'atMs': 1796596506773, 'packet': 'position', 'x': -0.935, 'y': -59.396, 'z': -3.079, 'onGround': False, 'finite': True, 'dx': 0.006, 'dy': 0.029, 'dz': -0.067, 'gapMs': 50}, {'atMs': 1796596506823, 'packet': 'position', 'x': -0.929, 'y': -59.447, 'z': -3.14, 'onGround': False, 'finite': True, 'dx': 0.006, 'dy': -0.051, 'dz': -0.061, 'gapMs': 50}, {'atMs': 1796596506873, 'packet': 'position', 'x': -0.924, 'y': -59.575, 'z': -3.195, 'onGround': False, 'finite': True, 'dx': 0.005, 'dy': -0.128, 'dz': -0.055, 'gapMs': 50}, {'atMs': 1796596506923, 'packet': 'position', 'x': -0.919, 'y': -59.779, 'z': -3.246, 'onGround': False, 'finite': True, 'dx': 0.005, 'dy': -0.204, 'dz': -0.051, 'gapMs': 50}, {'atMs': 1796596506973, 'packet': 'position', 'x': -0.915, 'y': -60, 'z': -3.291, 'onGround': True, 'finite': True, 'dx': 0.004, 'dy': -0.221, 'dz': -0.045, 'gapMs': 50}, {'atMs': 1796596507023, 'packet': 'position', 'x': -0.911, 'y': -60, 'z': -3.333, 'onGround': True, 'finite': True, 'dx': 0.004, 'dy': 0, 'dz': -0.042, 'gapMs': 50}, {'atMs': 1796596507073, 'packet': 'position', 'x': -0.911, 'y': -60, 'z': -3.356, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.023, 'gapMs': 50}, {'atMs': 1796596507123, 'packet': 'position', 'x': -0.911, 'y': -60, 'z': -3.369, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.013, 'gapMs': 50}, {'atMs': 1796596507173, 'packet': 'position', 'x': -0.911, 'y': -60, 'z': -3.375, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.006, 'gapMs': 50}, {'atMs': 1796596507223, 'packet': 'position', 'x': -0.911, 'y': -60, 'z': -3.379, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.004, 'gapMs': 50}, {'atMs': 1796596507576, 'packet': 'position', 'x': -1.087, 'y': -59.725, 'z': -3.376, 'onGround': False, 'finite': True, 'dx': -0.176, 'dy': 0.275, 'dz': 0.003, 'gapMs': 353}, {'atMs': 1796596507626, 'packet': 'position', 'x': -1.183, 'y': -59.534, 'z': -3.376, 'onGround': False, 'finite': True, 'dx': -0.096, 'dy': 0.191, 'dz': 0, 'gapMs': 50}, {'atMs': 1796596507676, 'packet': 'position', 'x': -1.271, 'y': -59.425, 'z': -3.376, 'onGround': False, 'finite': True, 'dx': -0.088, 'dy': 0.109, 'dz': 0, 'gapMs': 50}, {'atMs': 1796596507727, 'packet': 'position', 'x': -1.351, 'y': -59.396, 'z': -3.376, 'onGround': False, 'finite': True, 'dx': -0.08, 'dy': 0.029, 'dz': 0, 'gapMs': 51}, {'atMs': 1796596507777, 'packet': 'position', 'x': -1.423, 'y': -59.447, 'z': -3.376, 'onGround': False, 'finite': True, 'dx': -0.072, 'dy': -0.051, 'dz': 0, 'gapMs': 50}, {'atMs': 1796596507827, 'packet': 'position', 'x': -1.489, 'y': -59.575, 'z': -3.376, 'onGround': False, 'finite': True, 'dx': -0.066, 'dy': -0.128, 'dz': 0, 'gapMs': 50}], 'teleports': [{'atMs': 1796596492326, 'dir': 'in', 'teleportId': 1009, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492326, 'dir': 'out', 'confirmId': 1009}, {'atMs': 1796596492326, 'dir': 'in', 'teleportId': 1010, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492326, 'dir': 'out', 'confirmId': 1010}, {'atMs': 1796596492327, 'dir': 'in', 'teleportId': 1011, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492327, 'dir': 'out', 'confirmId': 1011}, {'atMs': 1796596492327, 'dir': 'in', 'teleportId': 1012, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492327, 'dir': 'out', 'confirmId': 1012}, {'atMs': 1796596492327, 'dir': 'in', 'teleportId': 1013, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492327, 'dir': 'out', 'confirmId': 1013}, {'atMs': 1796596492327, 'dir': 'in', 'teleportId': 1014, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492327, 'dir': 'out', 'confirmId': 1014}, {'atMs': 1796596492328, 'dir': 'in', 'teleportId': 1015, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492328, 'dir': 'out', 'confirmId': 1015}, {'atMs': 1796596492328, 'dir': 'in', 'teleportId': 1016, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492328, 'dir': 'out', 'confirmId': 1016}, {'atMs': 1796596492328, 'dir': 'in', 'teleportId': 1017, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492328, 'dir': 'out', 'confirmId': 1017}, {'atMs': 1796596492328, 'dir': 'in', 'teleportId': 1018, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492328, 'dir': 'out', 'confirmId': 1018}, {'atMs': 1796596492329, 'dir': 'in', 'teleportId': 1019, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492329, 'dir': 'out', 'confirmId': 1019}, {'atMs': 1796596492329, 'dir': 'in', 'teleportId': 1020, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492329, 'dir': 'out', 'confirmId': 1020}, {'atMs': 1796596492329, 'dir': 'in', 'teleportId': 1021, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492329, 'dir': 'out', 'confirmId': 1021}, {'atMs': 1796596492329, 'dir': 'in', 'teleportId': 1022, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492329, 'dir': 'out', 'confirmId': 1022}, {'atMs': 1796596492330, 'dir': 'in', 'teleportId': 1023, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492330, 'dir': 'out', 'confirmId': 1023}, {'atMs': 1796596492330, 'dir': 'in', 'teleportId': 1024, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492330, 'dir': 'out', 'confirmId': 1024}, {'atMs': 1796596492330, 'dir': 'in', 'teleportId': 1025, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492330, 'dir': 'out', 'confirmId': 1025}, {'atMs': 1796596492330, 'dir': 'in', 'teleportId': 1026, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492330, 'dir': 'out', 'confirmId': 1026}, {'atMs': 1796596492637, 'dir': 'in', 'teleportId': 1027, 'x': 3.5, 'y': -60, 'z': -6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596492637, 'dir': 'out', 'confirmId': 1027}, {'atMs': 1796596499039, 'dir': 'in', 'teleportId': 1028, 'x': 0.5, 'y': -60, 'z': 3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596499039, 'dir': 'out', 'confirmId': 1028}], 'client_now': {'x': -1.4889882996724046, 'y': -59.57472587780277, 'z': -3.3756716133217037, 'onGround': False, 'velocity': {'x': -0.060009583209432685, 'y': -0.20378048348775793, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 399.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796596525180, 'dir': 'out', 'confirmId': 1240}], 'client_now': {'x': 399.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (4, {'ok': True, 'id': 238, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6026}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 400.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'non_finite_moves': [{'atMs': 1796596521428, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596525444, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596534003, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596534804, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596543377, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796596541068, 'packet': 'position', 'x': 403.213, 'y': -60, 'z': 398.745, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596541118, 'packet': 'position', 'x': 403.219, 'y': -60, 'z': 398.745, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596541168, 'packet': 'position', 'x': 403.389, 'y': -59.725, 'z': 398.887, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596541218, 'packet': 'position', 'x': 403.482, 'y': -59.534, 'z': 398.964, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596541268, 'packet': 'position', 'x': 403.567, 'y': -59.425, 'z': 399.035, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596541318, 'packet': 'position', 'x': 403.644, 'y': -59.396, 'z': 399.099, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596541368, 'packet': 'position', 'x': 403.714, 'y': -59.447, 'z': 399.157, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596541418, 'packet': 'position', 'x': 403.777, 'y': -59.575, 'z': 399.211, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596541468, 'packet': 'position', 'x': 403.835, 'y': -59.779, 'z': 399.259, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596541518, 'packet': 'position', 'x': 403.888, 'y': -60, 'z': 399.303, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596541568, 'packet': 'position', 'x': 403.936, 'y': -60, 'z': 399.343, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596541618, 'packet': 'position', 'x': 403.963, 'y': -60, 'z': 399.365, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596541668, 'packet': 'position', 'x': 403.977, 'y': -60, 'z': 399.377, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596541718, 'packet': 'position', 'x': 403.985, 'y': -60, 'z': 399.383, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596541768, 'packet': 'position', 'x': 403.989, 'y': -60, 'z': 399.387, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596543290, 'packet': 'position_look', 'x': -1.5, 'y': -60, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596543327, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796596543377, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796596544330, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596545331, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596546333, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596547335, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596548338, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596549342, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796596550345, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796596525179, 'dir': 'in', 'teleportId': 1234, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596525179, 'dir': 'out', 'confirmId': 1234}, {'atMs': 1796596525179, 'dir': 'in', 'teleportId': 1235, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596525179, 'dir': 'out', 'confirmId': 1235}, {'atMs': 1796596525179, 'dir': 'in', 'teleportId': 1236, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596525179, 'dir': 'out', 'confirmId': 1236}, {'atMs': 1796596525180, 'dir': 'in', 'teleportId': 1237, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596525180, 'dir': 'out', 'confirmId': 1237}, {'atMs': 1796596525180, 'dir': 'in', 'teleportId': 1238, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596525180, 'dir': 'out', 'confirmId': 1238}, {'atMs': 1796596525180, 'dir': 'in', 'teleportId': 1239, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596525180, 'dir': 'out', 'confirmId': 1239}, {'atMs': 1796596525180, 'dir': 'in', 'teleportId': 1240, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596525180, 'dir': 'out', 'confirmId': 1240}, {'atMs': 1796596533957, 'dir': 'in', 'teleportId': 1241, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596533957, 'dir': 'out', 'confirmId': 1241}, {'atMs': 1796596534708, 'dir': 'in', 'teleportId': 1242, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596534708, 'dir': 'out', 'confirmId': 1242}, {'atMs': 1796596541789, 'dir': 'in', 'teleportId': 1243, 'x': -1.5, 'y': -60, 'z': -3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796596541789, 'dir': 'out', 'confirmId': 1243}], 'client_now': {'x': -2.686714730022539, 'y': -60, 'z': -1.907348549560034, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 400.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796596574480, 'dir': 'out', 'confirmId': 1345}], 'client_now': {'x': 400.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 4
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 50, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 54, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 58, 'ok': True, 'ms': 300}
[FAIL] T56-unsupported-recovery-is-refused (50630ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
------------------------------------------------------------------------
1/3 passed, 2 failed, 0 not run in 316.4s (engine=sqlite)
  [real-client] 1/3 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-06T22_03_39_912Z-debug-0.log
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

added 91 packages in 6s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 22:03 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[22:03:57 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[22:03:59 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2059ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:04:09 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:04:17 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:04:17 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:04:17 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[22:04:18 INFO]: [Chronicle] WorldEdit integration attached.
[22:04:18 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 693ms (backend=sqlite, server-id=server-1, locale=en_US)
[22:06:49 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[22:06:51 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:59:16 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:59:20 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:59:22 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:59:22 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[22:59:28 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:59:28 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:59:46 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:59:51 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:59:51 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:59:52 INFO]: [Chronicle] [Chronicle] replayed 266 spilled records; archive kept at overflow.spill.replayed-1796597992007
[22:59:52 INFO]: [Chronicle] Recovered 266 records from the overflow spill file.
[22:59:52 INFO]: [Chronicle] WorldEdit integration attached.
[22:59:52 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 799ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[22:59:52] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 266 spilled records; archive kept at overflow.spill.replayed-1796597992007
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
@@{"id":75,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 405.500000, -59.000000, 406.500000
@@{"id":76,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
@@{"id":77,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5},"health":18.499998092651367,"food":19}
@@{"id":78,"ok":true,"name":"stone"}
[bot] CHAT TestBotB was slain by Zombie
@@{"id":79,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":1,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7527,"serverAck":true,"serverObserved":"air"}}
@@{"id":80,"ok":true,"count":0,"moves":[],"now":{"x":405.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796598128160,"dir":"out","confirmId":43}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":81,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":82,"ok":true,"ready":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":83,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":84,"ok":true,"name":"stone"}
@@{"id":85,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
[bot] CHAT TestBotB was slain by Zombie
@@{"id":86,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":87,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":19.499998092651367,"food":17}
@@{"id":88,"ok":true,"name":"stone"}
@@{"id":89,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":0,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7542,"serverAck":true,"serverObserved":"air"}}
@@{"id":90,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796598136997,"dir":"out","confirmId":44}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":91,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":92,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":93,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796598136997,"dir":"out","confirmId":44}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":94,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
--- .testbot/bot-25581.out ---
[bot] CHAT [Chronicle]   item: 4
[bot] CHAT [Chronicle] Records matched but none can be applied. Use #verbose to see why.
[bot] CHAT TestBot was slain by Spider
@@{"id":15,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 0 to apply, 4 other skips","[Chronicle]   item: 4","[Chronicle] Records matched but none can be applied. Use #verbose to see why.","TestBot was slain by Spider"]}
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBot was shot by Skeleton
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBot was slain by Spider
@@{"id":16,"ok":true,"ready":true,"pos":{"x":-2.5,"y":-63,"z":-7.5}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT TestBot was slain by Spider
[bot] CHAT TestBot was slain by Spider
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
[bot] CHAT TestBotB was slain by Zombie
```

## Player connections (server view)

```
[22:59:55] [Server thread/INFO]: TestBot joined the game
[22:59:55] [Server thread/INFO]: TestBot[/127.0.0.1:50186] logged in with entity id 275 at ([world]3.5, -62.0, 9.5)
[23:00:00] [Server thread/INFO]: TestBotB joined the game
[23:00:00] [Server thread/INFO]: TestBotB[/127.0.0.1:58380] logged in with entity id 300 at ([world]10.333587815781993, -62.0, 6.142890603767403)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[FAIL] T30-multiblock-partner-capture#run1 (22923ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (25041ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run1 (47549ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (57854ms)
[PASS] T41-disk-full-fails-visibly#run1 (87267ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (89339ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (50740ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (48281ms)
[PASS] T30-multiblock-partner-capture#run2 (15206ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (25037ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run2 (80454ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (58079ms)
[PASS] T41-disk-full-fails-visibly#run2 (87636ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (89370ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (50771ms)
[PASS] T59-nonfinite-movement-never-teleported#run2 (48247ms)
[PASS] T30-multiblock-partner-capture#run3 (14943ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative#run3 (32493ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run3 (80711ms)
       [interaction] T33 minecraft:oak_log@346,-59,320: 2 attempt(s)
       [interaction] T33 minecraft:dispenser@348,-59,320: 4 attempt(s)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback#run3 (188455ms)
[PASS] T41-disk-full-fails-visibly#run3 (87641ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (89574ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (85836ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48257ms)
16/24 passed, 8 failed, 0 not run in 1511.7s (engine=sqlite)
  [real-client] 16/24 passed, 8 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (11883ms)
[PASS] T02-block-break-capture (8930ms)
[PASS] T03-blockstate-fidelity (9666ms)
[PASS] T04-rollback-basic (13486ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (10226ms)
[PASS] T52-conflict-skip-is-reported (17004ms)
[PASS] T08-container-transactions (6273ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (15965ms)
[PASS] T11-sign-text (3513ms)
[PASS] T12-multiblock-door (3536ms)
[PASS] T13-integrity-verify (3061ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (33ms)
[PASS] T18-italian-locale-live (3611ms)
[PASS] T19-inventory-restore (2160ms)
[PASS] T21-multi-click-no-double-count (4194ms)
[PASS] T22-worldedit-integration (17457ms)
[PASS] T24-hash-chain-tamper-detection (9553ms)
[PASS] T25-overwrite-permission-gate (3791ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (59407ms)
[PASS] T29-recovery-after-crash (16240ms)
[PASS] T32-undo-inventory-owner-not-requester (27762ms)
[PASS] T31-version-subcommand (82ms)
[PASS] T30-multiblock-partner-capture (14926ms)
[FAIL] T57-interaction-ack-is-authoritative (55624ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (114491ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57836ms)
[PASS] T34-payload-format-coexistence (35ms)
[PASS] T35-burst-no-loss-and-ordering (35671ms)
[PASS] T36-concurrent-actors-attribution (32385ms)
[PASS] T37-perf-counters-reconcile (532ms)
[PASS] T38-shutdown-under-load-durability (62368ms)
[PASS] T39-db-unavailable-spill-and-replay (160223ms)
[PASS] T40-worker-exception-spill-and-replay (84366ms)
[PASS] T41-disk-full-fails-visibly (87682ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91917ms)
[PASS] T49-resume-after-crash (88583ms)
[PASS] T50-resume-idempotent (17097ms)
[PASS] T51-resume-refuses-conflict (83021ms)
[PASS] T53-unloaded-chunks-during-operation (80243ms)
[PASS] T54-concurrent-rollback-requests (50451ms)
[PASS] T55-api-flood-backpressure (139397ms)
[FAIL] T56-unsupported-recovery-is-refused (50752ms)
[PASS] T59-nonfinite-movement-never-teleported (48257ms)
retrying failed tests: T56 T57 T58
[PASS] T57-interaction-ack-is-authoritative (25036ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (240698ms)
[FAIL] T56-unsupported-recovery-is-refused (50630ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 64,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
