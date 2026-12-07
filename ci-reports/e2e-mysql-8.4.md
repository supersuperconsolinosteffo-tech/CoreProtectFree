## Provenance

```
commit=e98d1b1b56b030d1ded7f0a15b7a952be1d9547c
run_id=47790570456
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-07T10:33:47Z
```
# Database end-to-end world evidence

Run: 47790570456  Commit: e98d1b1b56b030d1ded7f0a15b7a952be1d9547c
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5700ms)
[PASS] T02-block-break-capture (2739ms)
[PASS] T03-blockstate-fidelity (3485ms)
[PASS] T04-rollback-basic (9517ms)
[PASS] T05-restore-basic (6539ms)
[PASS] T07-conflict-skip-policy (10290ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17149ms)
[PASS] T08-container-transactions (6350ms)
[PASS] T09-lookup-filters (35ms)
[PASS] T10-undo-journal (15998ms)
[PASS] T11-sign-text (3551ms)
[PASS] T12-multiblock-door (3571ms)
[PASS] T13-integrity-verify (3093ms)
[PASS] T14-checkpoint-roundtrip (15972ms)
[PASS] T15-permission-separation (3296ms)
[PASS] T16-dashboard-security (32ms)
[PASS] T17-i18n-completeness (46ms)
[PASS] T18-italian-locale-live (3623ms)
[PASS] T19-inventory-restore (2173ms)
[PASS] T21-multi-click-no-double-count (4221ms)
[PASS] T22-worldedit-integration (16502ms)
[PASS] T24-hash-chain-tamper-detection (9628ms)
[PASS] T25-overwrite-permission-gate (3794ms)
[PASS] T26-purge-safety (6070ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64369ms)
[PASS] T29-recovery-after-crash (15309ms)
[FAIL] T32-undo-inventory-owner-not-requester (22078ms)
       the requester's inventory must be unchanged by the undo: expected [('purpur_block', 3)], got []
[PASS] T31-version-subcommand (105ms)
[PASS] T30-multiblock-partner-capture (15016ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25084ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (80897ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 104, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796636234127, 'packet': 'position', 'x': 397.926, 'y': -60, 'z': 404.361, 'onGround': True, 'finite': True, 'dx': -0.021, 'dy': -0.304, 'dz': 0.101, 'gapMs': 50}, {'atMs': 1796636234177, 'packet': 'position', 'x': 397.907, 'y': -60, 'z': 404.452, 'onGround': True, 'finite': True, 'dx': -0.019, 'dy': 0, 'dz': 0.091, 'gapMs': 50}, {'atMs': 1796636234227, 'packet': 'position', 'x': 397.897, 'y': -60, 'z': 404.502, 'onGround': True, 'finite': True, 'dx': -0.01, 'dy': 0, 'dz': 0.05, 'gapMs': 50}, {'atMs': 1796636234277, 'packet': 'position', 'x': 397.891, 'y': -60, 'z': 404.53, 'onGround': True, 'finite': True, 'dx': -0.006, 'dy': 0, 'dz': 0.028, 'gapMs': 50}, {'atMs': 1796636234327, 'packet': 'position', 'x': 398.209, 'y': -59.639, 'z': 404.778, 'onGround': False, 'finite': True, 'dx': 0.318, 'dy': 0.361, 'dz': 0.248, 'gapMs': 50}, {'atMs': 1796636234377, 'packet': 'position', 'x': 398.382, 'y': -59.364, 'z': 404.913, 'onGround': False, 'finite': True, 'dx': 0.173, 'dy': 0.275, 'dz': 0.135, 'gapMs': 50}, {'atMs': 1796636234427, 'packet': 'position', 'x': 398.54, 'y': -59.173, 'z': 405.036, 'onGround': False, 'finite': True, 'dx': 0.158, 'dy': 0.191, 'dz': 0.123, 'gapMs': 50}, {'atMs': 1796636234477, 'packet': 'position', 'x': 398.684, 'y': -59.064, 'z': 405.148, 'onGround': False, 'finite': True, 'dx': 0.144, 'dy': 0.109, 'dz': 0.112, 'gapMs': 50}, {'atMs': 1796636234527, 'packet': 'position', 'x': 398.815, 'y': -59.035, 'z': 405.25, 'onGround': False, 'finite': True, 'dx': 0.131, 'dy': 0.029, 'dz': 0.102, 'gapMs': 50}, {'atMs': 1796636234577, 'packet': 'position', 'x': 398.934, 'y': -59.086, 'z': 405.343, 'onGround': False, 'finite': True, 'dx': 0.119, 'dy': -0.051, 'dz': 0.093, 'gapMs': 50}, {'atMs': 1796636234627, 'packet': 'position', 'x': 399.042, 'y': -59.214, 'z': 405.428, 'onGround': False, 'finite': True, 'dx': 0.108, 'dy': -0.128, 'dz': 0.085, 'gapMs': 50}, {'atMs': 1796636234677, 'packet': 'position', 'x': 399.141, 'y': -59.418, 'z': 405.505, 'onGround': False, 'finite': True, 'dx': 0.099, 'dy': -0.204, 'dz': 0.077, 'gapMs': 50}, {'atMs': 1796636234727, 'packet': 'position', 'x': 399.231, 'y': -59.696, 'z': 405.575, 'onGround': False, 'finite': True, 'dx': 0.09, 'dy': -0.278, 'dz': 0.07, 'gapMs': 50}, {'atMs': 1796636234777, 'packet': 'position', 'x': 399.312, 'y': -60, 'z': 405.638, 'onGround': True, 'finite': True, 'dx': 0.081, 'dy': -0.304, 'dz': 0.063, 'gapMs': 50}, {'atMs': 1796636234827, 'packet': 'position', 'x': 399.677, 'y': -59.639, 'z': 405.896, 'onGround': False, 'finite': True, 'dx': 0.365, 'dy': 0.361, 'dz': 0.258, 'gapMs': 50}, {'atMs': 1796636234877, 'packet': 'position', 'x': 399.876, 'y': -59.364, 'z': 406.037, 'onGround': False, 'finite': True, 'dx': 0.199, 'dy': 0.275, 'dz': 0.141, 'gapMs': 50}, {'atMs': 1796636234928, 'packet': 'position', 'x': 400.058, 'y': -59.173, 'z': 406.165, 'onGround': False, 'finite': True, 'dx': 0.182, 'dy': 0.191, 'dz': 0.128, 'gapMs': 51}, {'atMs': 1796636234978, 'packet': 'position', 'x': 400.223, 'y': -59.064, 'z': 406.282, 'onGround': False, 'finite': True, 'dx': 0.165, 'dy': 0.109, 'dz': 0.117, 'gapMs': 50}, {'atMs': 1796636235028, 'packet': 'position', 'x': 400.373, 'y': -59.035, 'z': 406.388, 'onGround': False, 'finite': True, 'dx': 0.15, 'dy': 0.029, 'dz': 0.106, 'gapMs': 50}, {'atMs': 1796636235078, 'packet': 'position', 'x': 400.51, 'y': -59.086, 'z': 406.485, 'onGround': False, 'finite': True, 'dx': 0.137, 'dy': -0.051, 'dz': 0.097, 'gapMs': 50}, {'atMs': 1796636235128, 'packet': 'position', 'x': 400.634, 'y': -59.214, 'z': 406.573, 'onGround': False, 'finite': True, 'dx': 0.124, 'dy': -0.128, 'dz': 0.088, 'gapMs': 50}, {'atMs': 1796636235178, 'packet': 'position', 'x': 400.747, 'y': -59.418, 'z': 406.653, 'onGround': False, 'finite': True, 'dx': 0.113, 'dy': -0.204, 'dz': 0.08, 'gapMs': 50}, {'atMs': 1796636235229, 'packet': 'position', 'x': 400.85, 'y': -59.696, 'z': 406.726, 'onGround': False, 'finite': True, 'dx': 0.103, 'dy': -0.278, 'dz': 0.073, 'gapMs': 51}, {'atMs': 1796636235279, 'packet': 'position', 'x': 400.944, 'y': -60, 'z': 406.792, 'onGround': True, 'finite': True, 'dx': 0.094, 'dy': -0.304, 'dz': 0.066, 'gapMs': 50}, {'atMs': 1796636235329, 'packet': 'position', 'x': 401.029, 'y': -60, 'z': 406.852, 'onGround': True, 'finite': True, 'dx': 0.085, 'dy': 0, 'dz': 0.06, 'gapMs': 50}, {'atMs': 1796636235379, 'packet': 'position', 'x': 401.076, 'y': -60, 'z': 406.885, 'onGround': True, 'finite': True, 'dx': 0.047, 'dy': 0, 'dz': 0.033, 'gapMs': 50}, {'atMs': 1796636235429, 'packet': 'position', 'x': 401.101, 'y': -60, 'z': 406.903, 'onGround': True, 'finite': True, 'dx': 0.025, 'dy': 0, 'dz': 0.018, 'gapMs': 50}, {'atMs': 1796636235479, 'packet': 'position', 'x': 401.115, 'y': -60, 'z': 406.913, 'onGround': True, 'finite': True, 'dx': 0.014, 'dy': 0, 'dz': 0.01, 'gapMs': 50}, {'atMs': 1796636235529, 'packet': 'position', 'x': 401.123, 'y': -60, 'z': 406.918, 'onGround': True, 'finite': True, 'dx': 0.008, 'dy': 0, 'dz': 0.005, 'gapMs': 50}, {'atMs': 1796636235579, 'packet': 'position', 'x': 401.127, 'y': -60, 'z': 406.918, 'onGround': True, 'finite': True, 'dx': 0.004, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1796636237712, 'packet': 'position_look', 'x': 1.5, 'y': -60, 'z': 9.5, 'onGround': False, 'finite': True, 'dx': -399.627, 'dy': 0, 'dz': -397.418, 'gapMs': 2133}, {'atMs': 1796636237731, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 9.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 19}, {'atMs': 1796636237781, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 50}, {'atMs': 1796636238734, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 953}, {'atMs': 1796636239737, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796636240738, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796636241738, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796636242738, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796636243740, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796636244743, 'packet': 'position', 'x': 1.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}], 'teleports': [{'atMs': 1796636228940, 'dir': 'in', 'teleportId': 137, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228940, 'dir': 'out', 'confirmId': 137}, {'atMs': 1796636228940, 'dir': 'in', 'teleportId': 138, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228940, 'dir': 'out', 'confirmId': 138}, {'atMs': 1796636228941, 'dir': 'in', 'teleportId': 139, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228941, 'dir': 'out', 'confirmId': 139}, {'atMs': 1796636228941, 'dir': 'in', 'teleportId': 140, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228941, 'dir': 'out', 'confirmId': 140}, {'atMs': 1796636228942, 'dir': 'in', 'teleportId': 141, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228942, 'dir': 'out', 'confirmId': 141}, {'atMs': 1796636228942, 'dir': 'in', 'teleportId': 142, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228942, 'dir': 'out', 'confirmId': 142}, {'atMs': 1796636228942, 'dir': 'in', 'teleportId': 143, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228942, 'dir': 'out', 'confirmId': 143}, {'atMs': 1796636228943, 'dir': 'in', 'teleportId': 144, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228943, 'dir': 'out', 'confirmId': 144}, {'atMs': 1796636228943, 'dir': 'in', 'teleportId': 145, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228943, 'dir': 'out', 'confirmId': 145}, {'atMs': 1796636228943, 'dir': 'in', 'teleportId': 146, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228943, 'dir': 'out', 'confirmId': 146}, {'atMs': 1796636228944, 'dir': 'in', 'teleportId': 147, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228944, 'dir': 'out', 'confirmId': 147}, {'atMs': 1796636228944, 'dir': 'in', 'teleportId': 148, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228944, 'dir': 'out', 'confirmId': 148}, {'atMs': 1796636228944, 'dir': 'in', 'teleportId': 149, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228944, 'dir': 'out', 'confirmId': 149}, {'atMs': 1796636228945, 'dir': 'in', 'teleportId': 150, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228945, 'dir': 'out', 'confirmId': 150}, {'atMs': 1796636228945, 'dir': 'in', 'teleportId': 151, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228945, 'dir': 'out', 'confirmId': 151}, {'atMs': 1796636228945, 'dir': 'in', 'teleportId': 152, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228945, 'dir': 'out', 'confirmId': 152}, {'atMs': 1796636228946, 'dir': 'in', 'teleportId': 153, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228946, 'dir': 'out', 'confirmId': 153}, {'atMs': 1796636228946, 'dir': 'in', 'teleportId': 154, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636228946, 'dir': 'out', 'confirmId': 154}, {'atMs': 1796636230203, 'dir': 'in', 'teleportId': 155, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636230203, 'dir': 'out', 'confirmId': 155}, {'atMs': 1796636236211, 'dir': 'in', 'teleportId': 156, 'x': 1.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796636236211, 'dir': 'out', 'confirmId': 156}], 'client_now': {'x': 1.5, 'y': -60, 'z': 9.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796636262796, 'dir': 'out', 'confirmId': 282}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58051ms)
[PASS] T34-payload-format-coexistence (43ms)
[PASS] T35-burst-no-loss-and-ordering (36196ms)
[PASS] T36-concurrent-actors-attribution (32549ms)
[PASS] T37-perf-counters-reconcile (546ms)
       queue depth at stop=0 peak=3340 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62497ms)
[PASS] T39-db-unavailable-spill-and-replay (162699ms)
[PASS] T40-worker-exception-spill-and-replay (84415ms)
[PASS] T41-disk-full-fails-visibly (87612ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91600ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32515, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', 'TestBot was slain by Slime', '[Chronicle] Progress: 11520/27648 processed, 11520 applied, 0 skipped.', '[Chronicle] Progress: 27136/27648 processed, 27136 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (104141ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBotB was slain by Slime']
[PASS] T50-resume-idempotent (17111ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87811 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (99545ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77606ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (58589ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.4s; peak=4107 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.777 us/event over 21766 samples
[PASS] T55-api-flood-backpressure (139898ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 300}
[FAIL] T56-unsupported-recovery-is-refused (51025ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (144232ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1686.6s (engine=mysql)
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
[PASS] T32-undo-inventory-owner-not-requester (21699ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5528}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (119749ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 327, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796637654446, 'packet': 'position', 'x': 400.178, 'y': -60, 'z': 397.3, 'onGround': True, 'finite': True, 'dx': 0.019, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1796637654496, 'packet': 'position', 'x': 400.187, 'y': -60, 'z': 397.3, 'onGround': True, 'finite': True, 'dx': 0.009, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1796637654547, 'packet': 'position', 'x': 400.193, 'y': -60, 'z': 397.3, 'onGround': True, 'finite': True, 'dx': 0.006, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1796637656275, 'packet': 'position_look', 'x': -9.5, 'y': -60, 'z': -2.5, 'onGround': False, 'finite': True, 'dx': -409.693, 'dy': 0, 'dz': -399.8, 'gapMs': 1728}, {'atMs': 1796637656299, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -2.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 24}, {'atMs': 1796637656350, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 51}, {'atMs': 1796637657300, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 950}, {'atMs': 1796637658300, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796637659301, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796637660301, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796637661304, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796637662306, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796637663308, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -2.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796637663758, 'packet': 'position', 'x': -9.704, 'y': -59.725, 'z': -2.578, 'onGround': False, 'finite': True, 'dx': -0.204, 'dy': 0.275, 'dz': -0.078, 'gapMs': 450}, {'atMs': 1796637663808, 'packet': 'position', 'x': -9.816, 'y': -59.534, 'z': -2.621, 'onGround': False, 'finite': True, 'dx': -0.112, 'dy': 0.191, 'dz': -0.043, 'gapMs': 50}, {'atMs': 1796637663858, 'packet': 'position', 'x': -9.918, 'y': -59.425, 'z': -2.66, 'onGround': False, 'finite': True, 'dx': -0.102, 'dy': 0.109, 'dz': -0.039, 'gapMs': 50}, {'atMs': 1796637663908, 'packet': 'position', 'x': -10.01, 'y': -59.396, 'z': -2.695, 'onGround': False, 'finite': True, 'dx': -0.092, 'dy': 0.029, 'dz': -0.035, 'gapMs': 50}, {'atMs': 1796637663958, 'packet': 'position', 'x': -10.094, 'y': -59.447, 'z': -2.727, 'onGround': False, 'finite': True, 'dx': -0.084, 'dy': -0.051, 'dz': -0.032, 'gapMs': 50}, {'atMs': 1796637664008, 'packet': 'position', 'x': -10.171, 'y': -59.575, 'z': -2.757, 'onGround': False, 'finite': True, 'dx': -0.077, 'dy': -0.128, 'dz': -0.03, 'gapMs': 50}, {'atMs': 1796637664058, 'packet': 'position', 'x': -10.241, 'y': -59.779, 'z': -2.783, 'onGround': False, 'finite': True, 'dx': -0.07, 'dy': -0.204, 'dz': -0.026, 'gapMs': 50}, {'atMs': 1796637664108, 'packet': 'position', 'x': -10.304, 'y': -60, 'z': -2.808, 'onGround': True, 'finite': True, 'dx': -0.063, 'dy': -0.221, 'dz': -0.025, 'gapMs': 50}, {'atMs': 1796637664158, 'packet': 'position', 'x': -10.362, 'y': -60, 'z': -2.83, 'onGround': True, 'finite': True, 'dx': -0.058, 'dy': 0, 'dz': -0.022, 'gapMs': 50}, {'atMs': 1796637664208, 'packet': 'position', 'x': -10.393, 'y': -60, 'z': -2.842, 'onGround': True, 'finite': True, 'dx': -0.031, 'dy': 0, 'dz': -0.012, 'gapMs': 50}, {'atMs': 1796637664257, 'packet': 'position', 'x': -10.41, 'y': -60, 'z': -2.848, 'onGround': True, 'finite': True, 'dx': -0.017, 'dy': 0, 'dz': -0.006, 'gapMs': 49}, {'atMs': 1796637664308, 'packet': 'position', 'x': -10.42, 'y': -60, 'z': -2.852, 'onGround': True, 'finite': True, 'dx': -0.01, 'dy': 0, 'dz': -0.004, 'gapMs': 51}, {'atMs': 1796637664358, 'packet': 'position', 'x': -10.425, 'y': -60, 'z': -2.852, 'onGround': True, 'finite': True, 'dx': -0.005, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1796637664759, 'packet': 'position', 'x': -10.571, 'y': -59.725, 'z': -3.038, 'onGround': False, 'finite': True, 'dx': -0.146, 'dy': 0.275, 'dz': -0.186, 'gapMs': 401}, {'atMs': 1796637664809, 'packet': 'position', 'x': -10.651, 'y': -59.534, 'z': -3.139, 'onGround': False, 'finite': True, 'dx': -0.08, 'dy': 0.191, 'dz': -0.101, 'gapMs': 50}, {'atMs': 1796637664859, 'packet': 'position', 'x': -10.723, 'y': -59.425, 'z': -3.232, 'onGround': False, 'finite': True, 'dx': -0.072, 'dy': 0.109, 'dz': -0.093, 'gapMs': 50}, {'atMs': 1796637664909, 'packet': 'position', 'x': -10.79, 'y': -59.396, 'z': -3.316, 'onGround': False, 'finite': True, 'dx': -0.067, 'dy': 0.029, 'dz': -0.084, 'gapMs': 50}, {'atMs': 1796637664959, 'packet': 'position', 'x': -10.85, 'y': -59.447, 'z': -3.392, 'onGround': False, 'finite': True, 'dx': -0.06, 'dy': -0.051, 'dz': -0.076, 'gapMs': 50}, {'atMs': 1796637665009, 'packet': 'position', 'x': -10.904, 'y': -59.575, 'z': -3.462, 'onGround': False, 'finite': True, 'dx': -0.054, 'dy': -0.128, 'dz': -0.07, 'gapMs': 50}, {'atMs': 1796637665059, 'packet': 'position', 'x': -10.954, 'y': -59.779, 'z': -3.525, 'onGround': False, 'finite': True, 'dx': -0.05, 'dy': -0.204, 'dz': -0.063, 'gapMs': 50}, {'atMs': 1796637665109, 'packet': 'position', 'x': -10.999, 'y': -60, 'z': -3.583, 'onGround': True, 'finite': True, 'dx': -0.045, 'dy': -0.221, 'dz': -0.058, 'gapMs': 50}, {'atMs': 1796637665158, 'packet': 'position', 'x': -11.041, 'y': -60, 'z': -3.635, 'onGround': True, 'finite': True, 'dx': -0.042, 'dy': 0, 'dz': -0.052, 'gapMs': 49}, {'atMs': 1796637665209, 'packet': 'position', 'x': -11.063, 'y': -60, 'z': -3.664, 'onGround': True, 'finite': True, 'dx': -0.022, 'dy': 0, 'dz': -0.029, 'gapMs': 51}, {'atMs': 1796637665259, 'packet': 'position', 'x': -11.075, 'y': -60, 'z': -3.679, 'onGround': True, 'finite': True, 'dx': -0.012, 'dy': 0, 'dz': -0.015, 'gapMs': 50}, {'atMs': 1796637665309, 'packet': 'position', 'x': -11.082, 'y': -60, 'z': -3.688, 'onGround': True, 'finite': True, 'dx': -0.007, 'dy': 0, 'dz': -0.009, 'gapMs': 50}, {'atMs': 1796637665359, 'packet': 'position', 'x': -11.086, 'y': -60, 'z': -3.693, 'onGround': True, 'finite': True, 'dx': -0.004, 'dy': 0, 'dz': -0.005, 'gapMs': 50}, {'atMs': 1796637665761, 'packet': 'position', 'x': -11.146, 'y': -59.725, 'z': -3.963, 'onGround': False, 'finite': True, 'dx': -0.06, 'dy': 0.275, 'dz': -0.27, 'gapMs': 402}], 'teleports': [{'atMs': 1796637623662, 'dir': 'in', 'teleportId': 782, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637623662, 'dir': 'out', 'confirmId': 782}, {'atMs': 1796637623662, 'dir': 'in', 'teleportId': 783, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637623662, 'dir': 'out', 'confirmId': 783}, {'atMs': 1796637623663, 'dir': 'in', 'teleportId': 784, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637623663, 'dir': 'out', 'confirmId': 784}, {'atMs': 1796637623663, 'dir': 'in', 'teleportId': 785, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637623663, 'dir': 'out', 'confirmId': 785}, {'atMs': 1796637623663, 'dir': 'in', 'teleportId': 786, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637623663, 'dir': 'out', 'confirmId': 786}, {'atMs': 1796637623663, 'dir': 'in', 'teleportId': 787, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637623663, 'dir': 'out', 'confirmId': 787}, {'atMs': 1796637623664, 'dir': 'in', 'teleportId': 788, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637623664, 'dir': 'out', 'confirmId': 788}, {'atMs': 1796637623664, 'dir': 'in', 'teleportId': 789, 'x': 340.5, 'y': -59, 'z': 346.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637623664, 'dir': 'out', 'confirmId': 789}, {'atMs': 1796637640043, 'dir': 'in', 'teleportId': 790, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637640043, 'dir': 'out', 'confirmId': 790}, {'atMs': 1796637640046, 'dir': 'in', 'teleportId': 791, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637640046, 'dir': 'out', 'confirmId': 791}, {'atMs': 1796637640046, 'dir': 'in', 'teleportId': 792, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637640046, 'dir': 'out', 'confirmId': 792}, {'atMs': 1796637640046, 'dir': 'in', 'teleportId': 793, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637640046, 'dir': 'out', 'confirmId': 793}, {'atMs': 1796637640047, 'dir': 'in', 'teleportId': 794, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637640047, 'dir': 'out', 'confirmId': 794}, {'atMs': 1796637640047, 'dir': 'in', 'teleportId': 795, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637640047, 'dir': 'out', 'confirmId': 795}, {'atMs': 1796637640047, 'dir': 'in', 'teleportId': 796, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637640047, 'dir': 'out', 'confirmId': 796}, {'atMs': 1796637640047, 'dir': 'in', 'teleportId': 797, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637640047, 'dir': 'out', 'confirmId': 797}, {'atMs': 1796637640807, 'dir': 'in', 'teleportId': 798, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637640807, 'dir': 'out', 'confirmId': 798}, {'atMs': 1796637649530, 'dir': 'in', 'teleportId': 799, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637649530, 'dir': 'out', 'confirmId': 799}, {'atMs': 1796637650290, 'dir': 'in', 'teleportId': 800, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637650290, 'dir': 'out', 'confirmId': 800}, {'atMs': 1796637654774, 'dir': 'in', 'teleportId': 801, 'x': -9.5, 'y': -60, 'z': -2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637654774, 'dir': 'out', 'confirmId': 801}], 'client_now': {'x': -11.145741992717111, 'y': -59.724875, 'z': -3.963417757651426, 'onGround': False, 'velocity': {'x': -0.032691750000000006, 'y': 0.191222503721714, 'z': -0.1478295}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': 'dirt', 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796637683214, 'dir': 'out', 'confirmId': 967}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (2, {'ok': True, 'id': 344, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5528}], 'held': 'dirt', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1796637681332, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637683486, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637692056, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637692806, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796637700917, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796637707326, 'packet': 'position', 'x': 8.465, 'y': -59.534, 'z': -3.622, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707376, 'packet': 'position', 'x': 8.564, 'y': -59.425, 'z': -3.577, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707425, 'packet': 'position', 'x': 8.655, 'y': -59.396, 'z': -3.537, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707476, 'packet': 'position', 'x': 8.738, 'y': -59.447, 'z': -3.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707526, 'packet': 'position', 'x': 8.813, 'y': -59.575, 'z': -3.466, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707576, 'packet': 'position', 'x': 8.881, 'y': -59.779, 'z': -3.436, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707626, 'packet': 'position', 'x': 8.943, 'y': -60.057, 'z': -3.408, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707676, 'packet': 'position', 'x': 9, 'y': -60.408, 'z': -3.383, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707726, 'packet': 'position', 'x': 9.051, 'y': -60.83, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707776, 'packet': 'position', 'x': 9.243, 'y': -61.322, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707827, 'packet': 'position', 'x': 9.418, 'y': -61.883, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637707876, 'packet': 'position', 'x': 9.578, 'y': -62, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637707927, 'packet': 'position', 'x': 9.723, 'y': -62, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637707977, 'packet': 'position', 'x': 9.802, 'y': -62, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637708027, 'packet': 'position', 'x': 9.845, 'y': -62, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637708077, 'packet': 'position', 'x': 9.868, 'y': -62, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637708127, 'packet': 'position', 'x': 9.881, 'y': -62, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637708177, 'packet': 'position', 'x': 9.888, 'y': -62, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637708227, 'packet': 'position', 'x': 9.892, 'y': -62, 'z': -3.36, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796637708527, 'packet': 'position', 'x': 9.971, 'y': -61.725, 'z': -3.573, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637708577, 'packet': 'position', 'x': 10.014, 'y': -61.534, 'z': -3.69, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637708627, 'packet': 'position', 'x': 10.053, 'y': -61.425, 'z': -3.796, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637708677, 'packet': 'position', 'x': 10.089, 'y': -61.396, 'z': -3.893, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637708727, 'packet': 'position', 'x': 10.121, 'y': -61.447, 'z': -3.981, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796637708777, 'packet': 'position', 'x': 10.151, 'y': -61.575, 'z': -4.061, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}], 'teleports': [{'atMs': 1796637683212, 'dir': 'in', 'teleportId': 961, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637683212, 'dir': 'out', 'confirmId': 961}, {'atMs': 1796637683212, 'dir': 'in', 'teleportId': 962, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637683212, 'dir': 'out', 'confirmId': 962}, {'atMs': 1796637683213, 'dir': 'in', 'teleportId': 963, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637683213, 'dir': 'out', 'confirmId': 963}, {'atMs': 1796637683213, 'dir': 'in', 'teleportId': 964, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637683213, 'dir': 'out', 'confirmId': 964}, {'atMs': 1796637683213, 'dir': 'in', 'teleportId': 965, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637683213, 'dir': 'out', 'confirmId': 965}, {'atMs': 1796637683214, 'dir': 'in', 'teleportId': 966, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637683214, 'dir': 'out', 'confirmId': 966}, {'atMs': 1796637683214, 'dir': 'in', 'teleportId': 967, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637683214, 'dir': 'out', 'confirmId': 967}, {'atMs': 1796637691977, 'dir': 'in', 'teleportId': 968, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637691977, 'dir': 'out', 'confirmId': 968}, {'atMs': 1796637692739, 'dir': 'in', 'teleportId': 969, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637692739, 'dir': 'out', 'confirmId': 969}, {'atMs': 1796637699323, 'dir': 'in', 'teleportId': 970, 'x': 6.5, 'y': -60, 'z': -6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796637699323, 'dir': 'out', 'confirmId': 970}], 'client_now': {'x': 2.686146159446323, 'y': -60, 'z': -4.605685064036053, 'onGround': True, 'velocity': {'x': -0.002750245686781324, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796637731914, 'dir': 'out', 'confirmId': 1100}], 'client_now': {'x': 398.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 2
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 55, 'ok': True, 'ms': 300}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 59, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 63, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (50794ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (59504ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
1/4 passed, 3 failed, 0 not run in 251.8s (engine=mysql)
  [real-client] 1/4 passed, 3 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[09:31:19 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[09:31:22 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2338ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:31:31 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[09:31:34 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7821aaef]
[09:31:34 INFO]: [WorldEdit] Default configuration file written: config.yml
[09:31:34 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:31:34 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[09:31:43 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:31:43 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[09:31:43 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[09:31:44 INFO]: [Chronicle] WorldEdit integration attached.
[09:31:44 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 954ms (backend=mysql, server-id=server-1, locale=en_US)
[09:33:58 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[09:34:01 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[09:35:38] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[09:49:52] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[09:50:09] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[09:50:30] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[09:51:53] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[09:52:09] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[10:08:19] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:08:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:08:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:08:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:08:28] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[10:08:30] [RCON Client /127.0.0.1 #1008/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
```


## Server-side disconnects and movement diagnostics

```
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:06:48] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:07:43] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[10:08:29] [Server thread/INFO]: TestBot lost connection: Server closed
[10:08:29] [Server thread/INFO]: TestBotB lost connection: Server closed
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:28] [Server thread/WARN]: TestBot moved too quickly! 406.0,43.0,595.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
[10:33:30] [Server thread/WARN]: TestBot moved too quickly! 0.0,-27.99840417860722,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  7 09:31 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5700ms)
[PASS] T02-block-break-capture (2739ms)
[PASS] T03-blockstate-fidelity (3485ms)
[PASS] T04-rollback-basic (9517ms)
[PASS] T05-restore-basic (6539ms)
[PASS] T07-conflict-skip-policy (10290ms)
[PASS] T52-conflict-skip-is-reported (17149ms)
[PASS] T08-container-transactions (6350ms)
[PASS] T09-lookup-filters (35ms)
[PASS] T10-undo-journal (15998ms)
[PASS] T11-sign-text (3551ms)
[PASS] T12-multiblock-door (3571ms)
[PASS] T13-integrity-verify (3093ms)
[PASS] T14-checkpoint-roundtrip (15972ms)
[PASS] T15-permission-separation (3296ms)
[PASS] T16-dashboard-security (32ms)
[PASS] T17-i18n-completeness (46ms)
[PASS] T18-italian-locale-live (3623ms)
[PASS] T19-inventory-restore (2173ms)
[PASS] T21-multi-click-no-double-count (4221ms)
[PASS] T22-worldedit-integration (16502ms)
[PASS] T24-hash-chain-tamper-detection (9628ms)
[PASS] T25-overwrite-permission-gate (3794ms)
[PASS] T26-purge-safety (6070ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64369ms)
[PASS] T29-recovery-after-crash (15309ms)
[FAIL] T32-undo-inventory-owner-not-requester (22078ms)
[PASS] T31-version-subcommand (105ms)
[PASS] T30-multiblock-partner-capture (15016ms)
[PASS] T57-interaction-ack-is-authoritative (25084ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (80897ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58051ms)
[PASS] T34-payload-format-coexistence (43ms)
[PASS] T35-burst-no-loss-and-ordering (36196ms)
[PASS] T36-concurrent-actors-attribution (32549ms)
[PASS] T37-perf-counters-reconcile (546ms)
[PASS] T38-shutdown-under-load-durability (62497ms)
[PASS] T39-db-unavailable-spill-and-replay (162699ms)
[PASS] T40-worker-exception-spill-and-replay (84415ms)
[PASS] T41-disk-full-fails-visibly (87612ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91600ms)
[PASS] T49-resume-after-crash (104141ms)
[PASS] T50-resume-idempotent (17111ms)
[PASS] T51-resume-refuses-conflict (99545ms)
[PASS] T53-unloaded-chunks-during-operation (77606ms)
[PASS] T54-concurrent-rollback-requests (58589ms)
[PASS] T55-api-flood-backpressure (139898ms)
[FAIL] T56-unsupported-recovery-is-refused (51025ms)
[FAIL] T59-nonfinite-movement-never-teleported (144232ms)
retrying failed tests: T32 T56 T58 T59
[PASS] T32-undo-inventory-owner-not-requester (21699ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (119749ms)
[FAIL] T56-unsupported-recovery-is-refused (50794ms)
[FAIL] T59-nonfinite-movement-never-teleported (59504ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 62,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T30-multiblock-partner-capture#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported",
    "T59-nonfinite-movement-never-teleported#run2",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
