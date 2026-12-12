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
generated_at=2026-12-12T13:54:38Z
```
# Database end-to-end world evidence

Run: 48976128995  Commit: 7485c80df00d9fd990e0c1c69f5b1038a5560f3c
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5529ms)
[PASS] T02-block-break-capture (2928ms)
[PASS] T03-blockstate-fidelity (3393ms)
[PASS] T04-rollback-basic (9484ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (10258ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17010ms)
[PASS] T08-container-transactions (6315ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16004ms)
[PASS] T11-sign-text (3535ms)
[PASS] T12-multiblock-door (3577ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3606ms)
[PASS] T19-inventory-restore (2167ms)
[PASS] T21-multi-click-no-double-count (4202ms)
[PASS] T22-worldedit-integration (17963ms)
[PASS] T24-hash-chain-tamper-detection (9619ms)
[PASS] T25-overwrite-permission-gate (3786ms)
[PASS] T26-purge-safety (6069ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61258ms)
[PASS] T29-recovery-after-crash (16226ms)
[PASS] T32-undo-inventory-owner-not-requester (21539ms)
[PASS] T31-version-subcommand (87ms)
[PASS] T30-multiblock-partner-capture (15200ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25054ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=4
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6047}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5544}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (161702ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 130, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797080146741, 'packet': 'position', 'x': 400.787, 'y': -59.364, 'z': 396.983, 'onGround': False, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1797080146790, 'packet': 'position', 'x': 400.978, 'y': -59.173, 'z': 397.087, 'onGround': False, 'finite': True, 'dx': 0.191, 'dy': 0.191, 'dz': 0.104, 'gapMs': 49}, {'atMs': 1797080146841, 'packet': 'position', 'x': 401.151, 'y': -59.064, 'z': 397.182, 'onGround': False, 'finite': True, 'dx': 0.173, 'dy': 0.109, 'dz': 0.095, 'gapMs': 51}, {'atMs': 1797080146891, 'packet': 'position', 'x': 401.309, 'y': -59.035, 'z': 397.269, 'onGround': False, 'finite': True, 'dx': 0.158, 'dy': 0.029, 'dz': 0.087, 'gapMs': 50}, {'atMs': 1797080146941, 'packet': 'position', 'x': 401.453, 'y': -59.086, 'z': 397.347, 'onGround': False, 'finite': True, 'dx': 0.144, 'dy': -0.051, 'dz': 0.078, 'gapMs': 50}, {'atMs': 1797080146991, 'packet': 'position', 'x': 401.583, 'y': -59.214, 'z': 397.419, 'onGround': False, 'finite': True, 'dx': 0.13, 'dy': -0.128, 'dz': 0.072, 'gapMs': 50}, {'atMs': 1797080147041, 'packet': 'position', 'x': 401.702, 'y': -59.418, 'z': 397.484, 'onGround': False, 'finite': True, 'dx': 0.119, 'dy': -0.204, 'dz': 0.065, 'gapMs': 50}, {'atMs': 1797080147091, 'packet': 'position', 'x': 401.81, 'y': -59.696, 'z': 397.543, 'onGround': False, 'finite': True, 'dx': 0.108, 'dy': -0.278, 'dz': 0.059, 'gapMs': 50}, {'atMs': 1797080147141, 'packet': 'position', 'x': 401.909, 'y': -60, 'z': 397.597, 'onGround': True, 'finite': True, 'dx': 0.099, 'dy': -0.304, 'dz': 0.054, 'gapMs': 50}, {'atMs': 1797080147191, 'packet': 'position', 'x': 401.998, 'y': -60, 'z': 397.646, 'onGround': True, 'finite': True, 'dx': 0.089, 'dy': 0, 'dz': 0.049, 'gapMs': 50}, {'atMs': 1797080147241, 'packet': 'position', 'x': 402.047, 'y': -60, 'z': 397.673, 'onGround': True, 'finite': True, 'dx': 0.049, 'dy': 0, 'dz': 0.027, 'gapMs': 50}, {'atMs': 1797080147291, 'packet': 'position', 'x': 402.074, 'y': -60, 'z': 397.688, 'onGround': True, 'finite': True, 'dx': 0.027, 'dy': 0, 'dz': 0.015, 'gapMs': 50}, {'atMs': 1797080147342, 'packet': 'position', 'x': 402.088, 'y': -60, 'z': 397.696, 'onGround': True, 'finite': True, 'dx': 0.014, 'dy': 0, 'dz': 0.008, 'gapMs': 51}, {'atMs': 1797080147392, 'packet': 'position', 'x': 402.096, 'y': -60, 'z': 397.7, 'onGround': True, 'finite': True, 'dx': 0.008, 'dy': 0, 'dz': 0.004, 'gapMs': 50}, {'atMs': 1797080147442, 'packet': 'position', 'x': 402.101, 'y': -60, 'z': 397.7, 'onGround': True, 'finite': True, 'dx': 0.005, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797080148442, 'packet': 'position', 'x': 402.101, 'y': -60, 'z': 397.7, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797080150815, 'packet': 'position_look', 'x': 6.5, 'y': -60, 'z': 3.5, 'onGround': False, 'finite': True, 'dx': -395.601, 'dy': 0, 'dz': -394.2, 'gapMs': 2373}, {'atMs': 1797080150851, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 36}, {'atMs': 1797080150901, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1797080151852, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 951}, {'atMs': 1797080152854, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797080153855, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797080154857, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797080155862, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1797080156862, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797080157863, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': 3.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}], 'teleports': [{'atMs': 1797080131919, 'dir': 'in', 'teleportId': 104, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131919, 'dir': 'out', 'confirmId': 104}, {'atMs': 1797080131920, 'dir': 'in', 'teleportId': 105, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131920, 'dir': 'out', 'confirmId': 105}, {'atMs': 1797080131920, 'dir': 'in', 'teleportId': 106, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131920, 'dir': 'out', 'confirmId': 106}, {'atMs': 1797080131920, 'dir': 'in', 'teleportId': 107, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131920, 'dir': 'out', 'confirmId': 107}, {'atMs': 1797080131920, 'dir': 'in', 'teleportId': 108, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131920, 'dir': 'out', 'confirmId': 108}, {'atMs': 1797080131921, 'dir': 'in', 'teleportId': 109, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131921, 'dir': 'out', 'confirmId': 109}, {'atMs': 1797080131921, 'dir': 'in', 'teleportId': 110, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131921, 'dir': 'out', 'confirmId': 110}, {'atMs': 1797080131921, 'dir': 'in', 'teleportId': 111, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131921, 'dir': 'out', 'confirmId': 111}, {'atMs': 1797080131922, 'dir': 'in', 'teleportId': 112, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131922, 'dir': 'out', 'confirmId': 112}, {'atMs': 1797080131922, 'dir': 'in', 'teleportId': 113, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131922, 'dir': 'out', 'confirmId': 113}, {'atMs': 1797080131923, 'dir': 'in', 'teleportId': 114, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131923, 'dir': 'out', 'confirmId': 114}, {'atMs': 1797080131923, 'dir': 'in', 'teleportId': 115, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131923, 'dir': 'out', 'confirmId': 115}, {'atMs': 1797080131923, 'dir': 'in', 'teleportId': 116, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131923, 'dir': 'out', 'confirmId': 116}, {'atMs': 1797080131924, 'dir': 'in', 'teleportId': 117, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131924, 'dir': 'out', 'confirmId': 117}, {'atMs': 1797080131924, 'dir': 'in', 'teleportId': 118, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131924, 'dir': 'out', 'confirmId': 118}, {'atMs': 1797080131925, 'dir': 'in', 'teleportId': 119, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080131925, 'dir': 'out', 'confirmId': 119}, {'atMs': 1797080132646, 'dir': 'in', 'teleportId': 120, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080132646, 'dir': 'out', 'confirmId': 120}, {'atMs': 1797080141397, 'dir': 'in', 'teleportId': 121, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080141397, 'dir': 'out', 'confirmId': 121}, {'atMs': 1797080143209, 'dir': 'in', 'teleportId': 122, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080143209, 'dir': 'out', 'confirmId': 122}, {'atMs': 1797080149315, 'dir': 'in', 'teleportId': 123, 'x': 6.5, 'y': -60, 'z': 3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080149315, 'dir': 'out', 'confirmId': 123}], 'client_now': {'x': 6.5, 'y': -60, 'z': 3.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6047}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797080132019, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080132722, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080141483, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080150901, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080176395, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080184816, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797080182410, 'packet': 'position', 'x': 399.386, 'y': -59.364, 'z': 395.458, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080182460, 'packet': 'position', 'x': 399.23, 'y': -59.173, 'z': 395.261, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080182511, 'packet': 'position', 'x': 399.087, 'y': -59.064, 'z': 395.082, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080182561, 'packet': 'position', 'x': 398.957, 'y': -59.035, 'z': 394.919, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080182610, 'packet': 'position', 'x': 398.839, 'y': -59.086, 'z': 394.771, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080182660, 'packet': 'position', 'x': 398.732, 'y': -59.214, 'z': 394.636, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080182710, 'packet': 'position', 'x': 398.634, 'y': -59.418, 'z': 394.513, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080182760, 'packet': 'position', 'x': 398.545, 'y': -59.696, 'z': 394.401, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080182811, 'packet': 'position', 'x': 398.464, 'y': -60, 'z': 394.3, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080182860, 'packet': 'position', 'x': 398.391, 'y': -60, 'z': 394.207, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080182910, 'packet': 'position', 'x': 398.351, 'y': -60, 'z': 394.157, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080182960, 'packet': 'position', 'x': 398.329, 'y': -60, 'z': 394.129, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080183010, 'packet': 'position', 'x': 398.317, 'y': -60, 'z': 394.114, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080183061, 'packet': 'position', 'x': 398.31, 'y': -60, 'z': 394.106, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080183110, 'packet': 'position', 'x': 398.307, 'y': -60, 'z': 394.101, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080184736, 'packet': 'position_look', 'x': -6.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080184766, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080184816, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080185767, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080186767, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080187769, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080188770, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080189770, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080190771, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080191772, 'packet': 'position', 'x': -6.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797080176122, 'dir': 'in', 'teleportId': 258, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080176122, 'dir': 'out', 'confirmId': 258}, {'atMs': 1797080176123, 'dir': 'in', 'teleportId': 259, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080176123, 'dir': 'out', 'confirmId': 259}, {'atMs': 1797080176123, 'dir': 'in', 'teleportId': 260, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080176123, 'dir': 'out', 'confirmId': 260}, {'atMs': 1797080176123, 'dir': 'in', 'teleportId': 261, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080176123, 'dir': 'out', 'confirmId': 261}, {'atMs': 1797080176124, 'dir': 'in', 'teleportId': 262, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080176124, 'dir': 'out', 'confirmId': 262}, {'atMs': 1797080176124, 'dir': 'in', 'teleportId': 263, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080176124, 'dir': 'out', 'confirmId': 263}, {'atMs': 1797080176124, 'dir': 'in', 'teleportId': 264, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080176124, 'dir': 'out', 'confirmId': 264}, {'atMs': 1797080176125, 'dir': 'in', 'teleportId': 265, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080176125, 'dir': 'out', 'confirmId': 265}, {'atMs': 1797080176125, 'dir': 'in', 'teleportId': 266, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080176125, 'dir': 'out', 'confirmId': 266}, {'atMs': 1797080183236, 'dir': 'in', 'teleportId': 267, 'x': -6.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080183236, 'dir': 'out', 'confirmId': 267}], 'client_now': {'x': -6.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5544}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 1, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797080150901, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080176395, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080184816, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080216234, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080224144, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797080221492, 'packet': 'position', 'x': 396.947, 'y': -59.364, 'z': 403.54, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080221542, 'packet': 'position', 'x': 397, 'y': -59.173, 'z': 403.732, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080221593, 'packet': 'position', 'x': 397.048, 'y': -59.064, 'z': 403.906, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080221642, 'packet': 'position', 'x': 397.092, 'y': -59.035, 'z': 404.065, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080221693, 'packet': 'position', 'x': 397.131, 'y': -59.086, 'z': 404.209, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080221742, 'packet': 'position', 'x': 397.168, 'y': -59.214, 'z': 404.341, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080221793, 'packet': 'position', 'x': 397.201, 'y': -59.418, 'z': 404.46, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080221842, 'packet': 'position', 'x': 397.23, 'y': -59.696, 'z': 404.569, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080221892, 'packet': 'position', 'x': 397.258, 'y': -60, 'z': 404.668, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080221943, 'packet': 'position', 'x': 397.283, 'y': -60, 'z': 404.758, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080221992, 'packet': 'position', 'x': 397.296, 'y': -60, 'z': 404.807, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080222043, 'packet': 'position', 'x': 397.303, 'y': -60, 'z': 404.834, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080222093, 'packet': 'position', 'x': 397.308, 'y': -60, 'z': 404.849, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080222142, 'packet': 'position', 'x': 397.308, 'y': -60, 'z': 404.857, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080222193, 'packet': 'position', 'x': 397.308, 'y': -60, 'z': 404.861, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080224089, 'packet': 'position_look', 'x': 9.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080224094, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797080224144, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797080225094, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080226097, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080227097, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080228097, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080229098, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080230099, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797080231103, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797080215943, 'dir': 'in', 'teleportId': 291, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080215943, 'dir': 'out', 'confirmId': 291}, {'atMs': 1797080215944, 'dir': 'in', 'teleportId': 292, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080215944, 'dir': 'out', 'confirmId': 292}, {'atMs': 1797080215945, 'dir': 'in', 'teleportId': 293, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080215945, 'dir': 'out', 'confirmId': 293}, {'atMs': 1797080215945, 'dir': 'in', 'teleportId': 294, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080215945, 'dir': 'out', 'confirmId': 294}, {'atMs': 1797080215952, 'dir': 'in', 'teleportId': 295, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080215952, 'dir': 'out', 'confirmId': 295}, {'atMs': 1797080215953, 'dir': 'in', 'teleportId': 296, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080215953, 'dir': 'out', 'confirmId': 296}, {'atMs': 1797080215960, 'dir': 'in', 'teleportId': 297, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080215960, 'dir': 'out', 'confirmId': 297}, {'atMs': 1797080215965, 'dir': 'in', 'teleportId': 298, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080215965, 'dir': 'out', 'confirmId': 298}, {'atMs': 1797080215973, 'dir': 'in', 'teleportId': 299, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080215973, 'dir': 'out', 'confirmId': 299}, {'atMs': 1797080222588, 'dir': 'in', 'teleportId': 300, 'x': 9.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080222588, 'dir': 'out', 'confirmId': 300}], 'client_now': {'x': 9.5, 'y': -60, 'z': 8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 4, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797080255825, 'dir': 'out', 'confirmId': 529}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57687ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35806ms)
[PASS] T36-concurrent-actors-attribution (32474ms)
[PASS] T37-perf-counters-reconcile (532ms)
       queue depth at stop=0 peak=3454 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60427ms)
[PASS] T39-db-unavailable-spill-and-replay (158445ms)
[PASS] T40-worker-exception-spill-and-replay (82487ms)
[PASS] T41-disk-full-fails-visibly (85304ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87033ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12288/27648 processed, 12288 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (99122ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17098ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Zombie', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (92066ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77113ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51797ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4214 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4214 overflow=0 in_flight=0
       [we] region holds 4607 of 4608 after attempt 1; completing the fixture before asserting: ['Counted: 4607', 'TestBotB was slain by Spider', 'TestBot was slain by Zombie', 'TestBotB was slain by Zombie']
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4335 overflow=0 in_flight=0
       [flood] 13824 blocks in 182.2s; peak=4335 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (183547ms)
       T55 flood round 3: every acknowledged block must be durable: expected 4608, got 4609
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(111560, 3, 1), (111716, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5673 seq=5673 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111715 seq=107212 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 111560, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111716, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73326ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=False computedDigMs=37500 held=rotten_flesh mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 238}]
            clientPos={'x': 405.97074757347497, 'y': -58.39623634530321, 'z': 406.37119549077505} now={'x': -0.5, 'y': -60, 'z': -4.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}
            aim=0 ms took=True yaw=-0.275 pitch=-0.725
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797081509759, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081518572, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081527732, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081530542, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081540502, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797081527658, 'dir': 'in', 'teleportId': 445, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081527658, 'dir': 'out', 'confirmId': 445}, {'atMs': 1797081528952, 'dir': 'in', 'teleportId': 446, 'x': 1.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081528952, 'dir': 'out', 'confirmId': 446}, {'atMs': 1797081538944, 'dir': 'in', 'teleportId': 447, 'x': 0.5, 'y': -60, 'z': -3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081538944, 'dir': 'out', 'confirmId': 447}]
            last moves: [{'atMs': 1797081543505, 'packet': 'position', 'x': 0.175, 'y': -59.396, 'z': -1.997, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081543556, 'packet': 'position', 'x': 0.156, 'y': -59.447, 'z': -1.906, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081543606, 'packet': 'position', 'x': 0.139, 'y': -59.575, 'z': -1.823, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081543656, 'packet': 'position', 'x': 0.123, 'y': -59.779, 'z': -1.747, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797081543706, 'packet': 'position', 'x': 0.109, 'y': -60, 'z': -1.678, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=bone mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 406.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797081567485, 'dir': 'out', 'confirmId': 644}]
[FAIL] T59-nonfinite-movement-never-teleported (88396ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1740.2s (engine=mysql)
  [deterministic] 13/14 passed, 1 failed, 0 not run
    failed: T55-api-flood-backpressure
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T55 T56 T58 T59
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47527ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4335 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4459 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4459 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.1s; peak=4459 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.212 us/event over 36850 samples
[PASS] T55-api-flood-backpressure (139537ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 45, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(126481, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5673 seq=5673 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111715 seq=107212 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=126480 seq=121977 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 126481, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73257ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48256ms)
------------------------------------------------------------------------
3/4 passed, 1 failed, 0 not run in 308.6s (engine=mysql)
  [deterministic] 1/1 passed, 0 failed, 0 not run
  [real-client] 2/3 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[12:49:48 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[12:49:50 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2316ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[12:49:57 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[12:49:59 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@6e40a660]
[12:49:59 INFO]: [WorldEdit] Default configuration file written: config.yml
[12:49:59 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[12:49:59 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[12:50:06 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[12:50:09 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[12:50:09 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[12:50:09 INFO]: [Chronicle] WorldEdit integration attached.
[12:50:09 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 2650ms (backend=mysql, server-id=server-1, locale=en_US)
[12:52:22 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[12:52:25 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[12:54:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:09:14] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:09:32] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:09:52] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:11:10] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:11:24] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[13:28:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:28:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:28:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:28:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:28:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:28:37] [RCON Client /127.0.0.1 #672/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```


## Server-side disconnects and movement diagnostics

```
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:27:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:28:36] [Server thread/INFO]: TestBotB lost connection: Server closed
[13:28:36] [Server thread/INFO]: TestBot lost connection: Server closed
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:54:12] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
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
[PASS] T01-block-place-capture (5529ms)
[PASS] T02-block-break-capture (2928ms)
[PASS] T03-blockstate-fidelity (3393ms)
[PASS] T04-rollback-basic (9484ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (10258ms)
[PASS] T52-conflict-skip-is-reported (17010ms)
[PASS] T08-container-transactions (6315ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16004ms)
[PASS] T11-sign-text (3535ms)
[PASS] T12-multiblock-door (3577ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3606ms)
[PASS] T19-inventory-restore (2167ms)
[PASS] T21-multi-click-no-double-count (4202ms)
[PASS] T22-worldedit-integration (17963ms)
[PASS] T24-hash-chain-tamper-detection (9619ms)
[PASS] T25-overwrite-permission-gate (3786ms)
[PASS] T26-purge-safety (6069ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (61258ms)
[PASS] T29-recovery-after-crash (16226ms)
[PASS] T32-undo-inventory-owner-not-requester (21539ms)
[PASS] T31-version-subcommand (87ms)
[PASS] T30-multiblock-partner-capture (15200ms)
[PASS] T57-interaction-ack-is-authoritative (25054ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (161702ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57687ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35806ms)
[PASS] T36-concurrent-actors-attribution (32474ms)
[PASS] T37-perf-counters-reconcile (532ms)
[PASS] T38-shutdown-under-load-durability (60427ms)
[PASS] T39-db-unavailable-spill-and-replay (158445ms)
[PASS] T40-worker-exception-spill-and-replay (82487ms)
[PASS] T41-disk-full-fails-visibly (85304ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87033ms)
[PASS] T49-resume-after-crash (99122ms)
[PASS] T50-resume-idempotent (17098ms)
[PASS] T51-resume-refuses-conflict (92066ms)
[PASS] T53-unloaded-chunks-during-operation (77113ms)
[PASS] T54-concurrent-rollback-requests (51797ms)
[FAIL] T55-api-flood-backpressure (183547ms)
[FAIL] T56-unsupported-recovery-is-refused (73326ms)
[FAIL] T59-nonfinite-movement-never-teleported (88396ms)
retrying failed tests: T55 T56 T58 T59
[PASS] T58-dig-after-teleport-is-acknowledged (47527ms)
[PASS] T55-api-flood-backpressure (139537ms)
[FAIL] T56-unsupported-recovery-is-refused (73257ms)
[PASS] T59-nonfinite-movement-never-teleported (48256ms)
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
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T59-nonfinite-movement-never-teleported#run1",
    "T59-nonfinite-movement-never-teleported#run2",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
