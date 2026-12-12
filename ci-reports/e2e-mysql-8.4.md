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
generated_at=2026-12-12T16:33:13Z
```
# Database end-to-end world evidence

Run: 48991791508  Commit: 1c03c792ba9d845276892d9b4961036ad3098215
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12059ms)
[PASS] T02-block-break-capture (6729ms)
[PASS] T03-blockstate-fidelity (3413ms)
[PASS] T04-rollback-basic (9471ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (10269ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17011ms)
[PASS] T08-container-transactions (6349ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16004ms)
[PASS] T11-sign-text (3553ms)
[PASS] T12-multiblock-door (3575ms)
[PASS] T13-integrity-verify (3071ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3296ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3608ms)
[PASS] T19-inventory-restore (2179ms)
[PASS] T21-multi-click-no-double-count (4211ms)
[PASS] T22-worldedit-integration (16728ms)
[PASS] T24-hash-chain-tamper-detection (9567ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64164ms)
[PASS] T29-recovery-after-crash (10147ms)
[FAIL] T32-undo-inventory-owner-not-requester (21546ms)
       the requester's inventory must be unchanged by the undo: expected [('purpur_block', 3)], got []
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (14973ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25051ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (81049ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 104, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797089855526, 'packet': 'position', 'x': 8.204, 'y': -59.086, 'z': 10.708, 'onGround': False, 'finite': True, 'dx': -0.148, 'dy': -0.051, 'dz': 0.024, 'gapMs': 50}, {'atMs': 1797089855576, 'packet': 'position', 'x': 8.07, 'y': -59.214, 'z': 10.73, 'onGround': False, 'finite': True, 'dx': -0.134, 'dy': -0.128, 'dz': 0.022, 'gapMs': 50}, {'atMs': 1797089855626, 'packet': 'position', 'x': 7.947, 'y': -59.418, 'z': 10.749, 'onGround': False, 'finite': True, 'dx': -0.123, 'dy': -0.204, 'dz': 0.019, 'gapMs': 50}, {'atMs': 1797089855676, 'packet': 'position', 'x': 7.836, 'y': -59.696, 'z': 10.767, 'onGround': False, 'finite': True, 'dx': -0.111, 'dy': -0.278, 'dz': 0.018, 'gapMs': 50}, {'atMs': 1797089855725, 'packet': 'position', 'x': 7.735, 'y': -60, 'z': 10.783, 'onGround': True, 'finite': True, 'dx': -0.101, 'dy': -0.304, 'dz': 0.016, 'gapMs': 49}, {'atMs': 1797089855775, 'packet': 'position', 'x': 7.642, 'y': -60, 'z': 10.798, 'onGround': True, 'finite': True, 'dx': -0.093, 'dy': 0, 'dz': 0.015, 'gapMs': 50}, {'atMs': 1797089855826, 'packet': 'position', 'x': 7.592, 'y': -60, 'z': 10.806, 'onGround': True, 'finite': True, 'dx': -0.05, 'dy': 0, 'dz': 0.008, 'gapMs': 51}, {'atMs': 1797089855876, 'packet': 'position', 'x': 7.565, 'y': -60, 'z': 10.811, 'onGround': True, 'finite': True, 'dx': -0.027, 'dy': 0, 'dz': 0.005, 'gapMs': 50}, {'atMs': 1797089855926, 'packet': 'position', 'x': 7.55, 'y': -60, 'z': 10.811, 'onGround': True, 'finite': True, 'dx': -0.015, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797089855976, 'packet': 'position', 'x': 7.541, 'y': -60, 'z': 10.811, 'onGround': True, 'finite': True, 'dx': -0.009, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797089856025, 'packet': 'position', 'x': 7.537, 'y': -60, 'z': 10.811, 'onGround': True, 'finite': True, 'dx': -0.004, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797089856426, 'packet': 'position', 'x': 7.142, 'y': -59.639, 'z': 10.874, 'onGround': False, 'finite': True, 'dx': -0.395, 'dy': 0.361, 'dz': 0.063, 'gapMs': 401}, {'atMs': 1797089856477, 'packet': 'position', 'x': 6.926, 'y': -59.364, 'z': 10.909, 'onGround': False, 'finite': True, 'dx': -0.216, 'dy': 0.275, 'dz': 0.035, 'gapMs': 51}, {'atMs': 1797089856527, 'packet': 'position', 'x': 6.73, 'y': -59.173, 'z': 10.94, 'onGround': False, 'finite': True, 'dx': -0.196, 'dy': 0.191, 'dz': 0.031, 'gapMs': 50}, {'atMs': 1797089856577, 'packet': 'position', 'x': 6.552, 'y': -59.064, 'z': 10.969, 'onGround': False, 'finite': True, 'dx': -0.178, 'dy': 0.109, 'dz': 0.029, 'gapMs': 50}, {'atMs': 1797089856626, 'packet': 'position', 'x': 6.389, 'y': -59.035, 'z': 10.995, 'onGround': False, 'finite': True, 'dx': -0.163, 'dy': 0.029, 'dz': 0.026, 'gapMs': 49}, {'atMs': 1797089856677, 'packet': 'position', 'x': 6.241, 'y': -59.086, 'z': 11.019, 'onGround': False, 'finite': True, 'dx': -0.148, 'dy': -0.051, 'dz': 0.024, 'gapMs': 51}, {'atMs': 1797089856727, 'packet': 'position', 'x': 6.107, 'y': -59.214, 'z': 11.04, 'onGround': False, 'finite': True, 'dx': -0.134, 'dy': -0.128, 'dz': 0.021, 'gapMs': 50}, {'atMs': 1797089856776, 'packet': 'position', 'x': 5.984, 'y': -59.418, 'z': 11.06, 'onGround': False, 'finite': True, 'dx': -0.123, 'dy': -0.204, 'dz': 0.02, 'gapMs': 49}, {'atMs': 1797089856827, 'packet': 'position', 'x': 5.873, 'y': -59.696, 'z': 11.078, 'onGround': False, 'finite': True, 'dx': -0.111, 'dy': -0.278, 'dz': 0.018, 'gapMs': 51}, {'atMs': 1797089856877, 'packet': 'position', 'x': 5.772, 'y': -60, 'z': 11.094, 'onGround': True, 'finite': True, 'dx': -0.101, 'dy': -0.304, 'dz': 0.016, 'gapMs': 50}, {'atMs': 1797089856927, 'packet': 'position', 'x': 5.679, 'y': -60, 'z': 11.109, 'onGround': True, 'finite': True, 'dx': -0.093, 'dy': 0, 'dz': 0.015, 'gapMs': 50}, {'atMs': 1797089856977, 'packet': 'position', 'x': 5.629, 'y': -60, 'z': 11.117, 'onGround': True, 'finite': True, 'dx': -0.05, 'dy': 0, 'dz': 0.008, 'gapMs': 50}, {'atMs': 1797089857028, 'packet': 'position', 'x': 5.601, 'y': -60, 'z': 11.121, 'onGround': True, 'finite': True, 'dx': -0.028, 'dy': 0, 'dz': 0.004, 'gapMs': 51}, {'atMs': 1797089857078, 'packet': 'position', 'x': 5.586, 'y': -60, 'z': 11.121, 'onGround': True, 'finite': True, 'dx': -0.015, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797089857128, 'packet': 'position', 'x': 5.578, 'y': -60, 'z': 11.121, 'onGround': True, 'finite': True, 'dx': -0.008, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797089857178, 'packet': 'position', 'x': 5.574, 'y': -60, 'z': 11.121, 'onGround': True, 'finite': True, 'dx': -0.004, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797089857680, 'packet': 'position', 'x': 5.179, 'y': -59.639, 'z': 11.185, 'onGround': False, 'finite': True, 'dx': -0.395, 'dy': 0.361, 'dz': 0.064, 'gapMs': 502}, {'atMs': 1797089857730, 'packet': 'position', 'x': 4.963, 'y': -59.364, 'z': 11.219, 'onGround': False, 'finite': True, 'dx': -0.216, 'dy': 0.275, 'dz': 0.034, 'gapMs': 50}, {'atMs': 1797089857781, 'packet': 'position', 'x': 4.767, 'y': -59.173, 'z': 11.251, 'onGround': False, 'finite': True, 'dx': -0.196, 'dy': 0.191, 'dz': 0.032, 'gapMs': 51}, {'atMs': 1797089857831, 'packet': 'position', 'x': 4.588, 'y': -59.064, 'z': 11.279, 'onGround': False, 'finite': True, 'dx': -0.179, 'dy': 0.109, 'dz': 0.028, 'gapMs': 50}, {'atMs': 1797089857880, 'packet': 'position', 'x': 4.426, 'y': -59.035, 'z': 11.305, 'onGround': False, 'finite': True, 'dx': -0.162, 'dy': 0.029, 'dz': 0.026, 'gapMs': 49}, {'atMs': 1797089857931, 'packet': 'position', 'x': 4.278, 'y': -59.086, 'z': 11.329, 'onGround': False, 'finite': True, 'dx': -0.148, 'dy': -0.051, 'dz': 0.024, 'gapMs': 51}, {'atMs': 1797089857981, 'packet': 'position', 'x': 4.144, 'y': -59.214, 'z': 11.351, 'onGround': False, 'finite': True, 'dx': -0.134, 'dy': -0.128, 'dz': 0.022, 'gapMs': 50}, {'atMs': 1797089858030, 'packet': 'position', 'x': 4.021, 'y': -59.418, 'z': 11.37, 'onGround': False, 'finite': True, 'dx': -0.123, 'dy': -0.204, 'dz': 0.019, 'gapMs': 49}, {'atMs': 1797089858080, 'packet': 'position', 'x': 3.91, 'y': -59.696, 'z': 11.388, 'onGround': False, 'finite': True, 'dx': -0.111, 'dy': -0.278, 'dz': 0.018, 'gapMs': 50}, {'atMs': 1797089858131, 'packet': 'position', 'x': 3.808, 'y': -60, 'z': 11.405, 'onGround': True, 'finite': True, 'dx': -0.102, 'dy': -0.304, 'dz': 0.017, 'gapMs': 51}, {'atMs': 1797089858181, 'packet': 'position', 'x': 3.716, 'y': -60, 'z': 11.419, 'onGround': True, 'finite': True, 'dx': -0.092, 'dy': 0, 'dz': 0.014, 'gapMs': 50}, {'atMs': 1797089858231, 'packet': 'position', 'x': 3.666, 'y': -60, 'z': 11.427, 'onGround': True, 'finite': True, 'dx': -0.05, 'dy': 0, 'dz': 0.008, 'gapMs': 50}, {'atMs': 1797089858281, 'packet': 'position', 'x': 3.257, 'y': -59.639, 'z': 11.493, 'onGround': False, 'finite': True, 'dx': -0.409, 'dy': 0.361, 'dz': 0.066, 'gapMs': 50}], 'teleports': [{'atMs': 1797089816442, 'dir': 'in', 'teleportId': 23, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089816442, 'dir': 'out', 'confirmId': 23}, {'atMs': 1797089816442, 'dir': 'in', 'teleportId': 24, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089816442, 'dir': 'out', 'confirmId': 24}, {'atMs': 1797089816443, 'dir': 'in', 'teleportId': 25, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089816443, 'dir': 'out', 'confirmId': 25}, {'atMs': 1797089816444, 'dir': 'in', 'teleportId': 26, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089816444, 'dir': 'out', 'confirmId': 26}, {'atMs': 1797089816444, 'dir': 'in', 'teleportId': 27, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089816444, 'dir': 'out', 'confirmId': 27}, {'atMs': 1797089832708, 'dir': 'in', 'teleportId': 28, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089832708, 'dir': 'out', 'confirmId': 28}, {'atMs': 1797089841500, 'dir': 'in', 'teleportId': 29, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841500, 'dir': 'out', 'confirmId': 29}, {'atMs': 1797089841504, 'dir': 'in', 'teleportId': 30, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841504, 'dir': 'out', 'confirmId': 30}, {'atMs': 1797089841504, 'dir': 'in', 'teleportId': 31, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841504, 'dir': 'out', 'confirmId': 31}, {'atMs': 1797089841505, 'dir': 'in', 'teleportId': 32, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841505, 'dir': 'out', 'confirmId': 32}, {'atMs': 1797089841506, 'dir': 'in', 'teleportId': 33, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841506, 'dir': 'out', 'confirmId': 33}, {'atMs': 1797089841506, 'dir': 'in', 'teleportId': 34, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841506, 'dir': 'out', 'confirmId': 34}, {'atMs': 1797089841507, 'dir': 'in', 'teleportId': 35, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841507, 'dir': 'out', 'confirmId': 35}, {'atMs': 1797089841507, 'dir': 'in', 'teleportId': 36, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841507, 'dir': 'out', 'confirmId': 36}, {'atMs': 1797089841507, 'dir': 'in', 'teleportId': 37, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841507, 'dir': 'out', 'confirmId': 37}, {'atMs': 1797089841508, 'dir': 'in', 'teleportId': 38, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841508, 'dir': 'out', 'confirmId': 38}, {'atMs': 1797089841508, 'dir': 'in', 'teleportId': 39, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841508, 'dir': 'out', 'confirmId': 39}, {'atMs': 1797089841509, 'dir': 'in', 'teleportId': 40, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089841509, 'dir': 'out', 'confirmId': 40}, {'atMs': 1797089842800, 'dir': 'in', 'teleportId': 41, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089842800, 'dir': 'out', 'confirmId': 41}, {'atMs': 1797089845083, 'dir': 'in', 'teleportId': 42, 'x': 9.5, 'y': -60, 'z': 10.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797089845083, 'dir': 'out', 'confirmId': 42}], 'client_now': {'x': 3.257127239710468, 'y': -59.63925, 'z': 11.492971211300219, 'onGround': False, 'velocity': {'x': -0.22310925000000004, 'y': 0.2751350053548813, 'z': 0.035763}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797089875719, 'dir': 'out', 'confirmId': 170}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 1
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57842ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35915ms)
[PASS] T36-concurrent-actors-attribution (32655ms)
[PASS] T37-perf-counters-reconcile (543ms)
       queue depth at stop=0 peak=2817 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62308ms)
[PASS] T39-db-unavailable-spill-and-replay (159719ms)
[PASS] T40-worker-exception-spill-and-replay (86631ms)
[PASS] T41-disk-full-fails-visibly (87526ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92181ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12032/27648 processed, 12032 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (98621ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17105ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (98600ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (79412ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51763ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4323 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4323 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4323 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.3s; peak=4323 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.806 us/event over 21593 samples
[PASS] T55-api-flood-backpressure (139747ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(110688, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5567 seq=5567 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110687 seq=106495 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #110688 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBotB was slain by Enderman', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 110688, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': -1.4711544593107886, 'y': -60, 'z': 14.215285333969094} deaths=13
[FAIL] T56-unsupported-recovery-is-refused (34858ms)
       NameError: name 'once' is not defined
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6828}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 0.7505931695939184, 'y': -60, 'z': -4.732074069362202, 'onGround': True, 'velocity': {'x': -0.209875, 'y': 0.275125, 'z': -0.06025}}
            aim=1 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797091071613, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091079885, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091088699, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797091088646, 'dir': 'in', 'teleportId': 434, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091088646, 'dir': 'out', 'confirmId': 434}, {'atMs': 1797091096530, 'dir': 'in', 'teleportId': 435, 'x': -4.5, 'y': -63, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091096530, 'dir': 'out', 'confirmId': 435}, {'atMs': 1797091104181, 'dir': 'in', 'teleportId': 436, 'x': 4.5, 'y': -60, 'z': -3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091104181, 'dir': 'out', 'confirmId': 436}]
            last moves: [{'atMs': 1797091103380, 'packet': 'position', 'x': -6.7, 'y': -62.396, 'z': 4.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091103429, 'packet': 'position', 'x': -6.7, 'y': -62.447, 'z': 4.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091103480, 'packet': 'position', 'x': -6.7, 'y': -62.575, 'z': 4.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091103530, 'packet': 'position', 'x': -6.7, 'y': -62.779, 'z': 4.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091103580, 'packet': 'position', 'x': -6.7, 'y': -63, 'z': 4.7, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797091128521, 'dir': 'out', 'confirmId': 736}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (88321ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
49/53 passed, 4 failed, 0 not run in 1606.4s (engine=mysql)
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
[PASS] T32-undo-inventory-owner-not-requester (22451ms)
       [t58] dig 0: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1203}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5235}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (167880ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 175, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1203}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 391.998238422472, 'y': -60, 'z': 396.8686706421655}, 'aim_ms': 0, 'yaw_after_aim': -1.49, 'pitch_after_aim': -0.026, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797091152887, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091153088, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091169013, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091169813, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091181629, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797091179324, 'packet': 'position', 'x': 391.28, 'y': -59.447, 'z': 396.762, 'yaw': 265.35, 'pitch': 1.5, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091179373, 'packet': 'position', 'x': 391.187, 'y': -59.575, 'z': 396.749, 'yaw': 265.35, 'pitch': 1.5, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091179423, 'packet': 'position', 'x': 391.103, 'y': -59.779, 'z': 396.736, 'yaw': 265.35, 'pitch': 1.5, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091179473, 'packet': 'position', 'x': 391.027, 'y': -60, 'z': 396.725, 'yaw': 265.35, 'pitch': 1.5, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091179524, 'packet': 'position', 'x': 390.957, 'y': -60, 'z': 396.714, 'yaw': 265.35, 'pitch': 1.5, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091179574, 'packet': 'position', 'x': 390.919, 'y': -60, 'z': 396.709, 'yaw': 265.35, 'pitch': 1.5, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091179623, 'packet': 'position', 'x': 390.898, 'y': -60, 'z': 396.706, 'yaw': 265.35, 'pitch': 1.5, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091179674, 'packet': 'position', 'x': 390.887, 'y': -60, 'z': 396.706, 'yaw': 265.35, 'pitch': 1.5, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091179724, 'packet': 'position', 'x': 390.88, 'y': -60, 'z': 396.706, 'yaw': 265.35, 'pitch': 1.5, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091179774, 'packet': 'position', 'x': 390.877, 'y': -60, 'z': 396.706, 'yaw': 265.35, 'pitch': 1.5, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091181534, 'packet': 'position_look', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091181578, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091181629, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091182582, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091183583, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091184585, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091185585, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091186585, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091187585, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091188586, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091189587, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091190587, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091191587, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091192587, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091193587, 'packet': 'position', 'x': 3.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797091168949, 'dir': 'in', 'teleportId': 885, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091168949, 'dir': 'out', 'confirmId': 885}, {'atMs': 1797091168950, 'dir': 'in', 'teleportId': 886, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091168950, 'dir': 'out', 'confirmId': 886}, {'atMs': 1797091168950, 'dir': 'in', 'teleportId': 887, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091168950, 'dir': 'out', 'confirmId': 887}, {'atMs': 1797091168951, 'dir': 'in', 'teleportId': 888, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091168951, 'dir': 'out', 'confirmId': 888}, {'atMs': 1797091168951, 'dir': 'in', 'teleportId': 889, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091168951, 'dir': 'out', 'confirmId': 889}, {'atMs': 1797091168951, 'dir': 'in', 'teleportId': 890, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091168951, 'dir': 'out', 'confirmId': 890}, {'atMs': 1797091168951, 'dir': 'in', 'teleportId': 891, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091168951, 'dir': 'out', 'confirmId': 891}, {'atMs': 1797091168952, 'dir': 'in', 'teleportId': 892, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091168952, 'dir': 'out', 'confirmId': 892}, {'atMs': 1797091169729, 'dir': 'in', 'teleportId': 893, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091169729, 'dir': 'out', 'confirmId': 893}, {'atMs': 1797091180033, 'dir': 'in', 'teleportId': 894, 'x': 3.5, 'y': -60, 'z': -2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091180033, 'dir': 'out', 'confirmId': 894}], 'client_now': {'x': 5.048230677315319, 'y': -60, 'z': 0.9266326739237578, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797091217621, 'dir': 'out', 'confirmId': 1095}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (1, {'ok': True, 'id': 192, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5235}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797091212758, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091217918, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091226437, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091227239, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091235000, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797091232245, 'packet': 'position', 'x': 394.749, 'y': -60, 'z': 399.059, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091232645, 'packet': 'position', 'x': 394.549, 'y': -59.725, 'z': 398.972, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091232696, 'packet': 'position', 'x': 394.44, 'y': -59.534, 'z': 398.924, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091232746, 'packet': 'position', 'x': 394.34, 'y': -59.425, 'z': 398.881, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091232796, 'packet': 'position', 'x': 394.25, 'y': -59.396, 'z': 398.842, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091232845, 'packet': 'position', 'x': 394.167, 'y': -59.447, 'z': 398.806, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091232896, 'packet': 'position', 'x': 394.092, 'y': -59.575, 'z': 398.773, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091232946, 'packet': 'position', 'x': 394.024, 'y': -59.779, 'z': 398.743, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091232995, 'packet': 'position', 'x': 393.962, 'y': -60, 'z': 398.716, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091233046, 'packet': 'position', 'x': 393.906, 'y': -60, 'z': 398.692, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091233096, 'packet': 'position', 'x': 393.875, 'y': -60, 'z': 398.678, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091233145, 'packet': 'position', 'x': 393.858, 'y': -60, 'z': 398.671, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091233196, 'packet': 'position', 'x': 393.849, 'y': -60, 'z': 398.667, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091233246, 'packet': 'position', 'x': 393.844, 'y': -60, 'z': 398.667, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091234930, 'packet': 'position_look', 'x': -3.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091234949, 'packet': 'position', 'x': -3.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797091235000, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797091235950, 'packet': 'position', 'x': -3.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091236953, 'packet': 'position', 'x': -3.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091237953, 'packet': 'position', 'x': -3.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091238953, 'packet': 'position', 'x': -3.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091239954, 'packet': 'position', 'x': -3.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091240953, 'packet': 'position', 'x': -3.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091241954, 'packet': 'position', 'x': -3.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797091242954, 'packet': 'position', 'x': -3.5, 'y': -63, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797091217617, 'dir': 'in', 'teleportId': 1089, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091217617, 'dir': 'out', 'confirmId': 1089}, {'atMs': 1797091217617, 'dir': 'in', 'teleportId': 1090, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091217617, 'dir': 'out', 'confirmId': 1090}, {'atMs': 1797091217618, 'dir': 'in', 'teleportId': 1091, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091217618, 'dir': 'out', 'confirmId': 1091}, {'atMs': 1797091217619, 'dir': 'in', 'teleportId': 1092, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091217619, 'dir': 'out', 'confirmId': 1092}, {'atMs': 1797091217620, 'dir': 'in', 'teleportId': 1093, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091217620, 'dir': 'out', 'confirmId': 1093}, {'atMs': 1797091217620, 'dir': 'in', 'teleportId': 1094, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091217620, 'dir': 'out', 'confirmId': 1094}, {'atMs': 1797091217621, 'dir': 'in', 'teleportId': 1095, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091217621, 'dir': 'out', 'confirmId': 1095}, {'atMs': 1797091226380, 'dir': 'in', 'teleportId': 1096, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091226380, 'dir': 'out', 'confirmId': 1096}, {'atMs': 1797091227139, 'dir': 'in', 'teleportId': 1097, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091227139, 'dir': 'out', 'confirmId': 1097}, {'atMs': 1797091233429, 'dir': 'in', 'teleportId': 1098, 'x': -3.5, 'y': -63, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091233429, 'dir': 'out', 'confirmId': 1098}], 'client_now': {'x': -3.5, 'y': -63, 'z': -0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': 'bone', 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797091266571, 'dir': 'out', 'confirmId': 1431}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (3, {'ok': True, 'id': 255, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'aim_ms': None, 'yaw_after_aim': None, 'pitch_after_aim': None, 'aim_took': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1797091292722, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797091293724, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797091294724, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797091295724, 'packet': 'position', 'x': -3.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797091296725, 'packet': 'position', 'x': -3.451, 'y': -59.725, 'z': -1.287, 'onGround': False, 'finite': True, 'dx': 0.049, 'dy': 0.275, 'dz': 0.213, 'gapMs': 1001}, {'atMs': 1797091296776, 'packet': 'position', 'x': -3.424, 'y': -59.534, 'z': -1.171, 'onGround': False, 'finite': True, 'dx': 0.027, 'dy': 0.191, 'dz': 0.116, 'gapMs': 51}, {'atMs': 1797091296826, 'packet': 'position', 'x': -3.4, 'y': -59.425, 'z': -1.065, 'onGround': False, 'finite': True, 'dx': 0.024, 'dy': 0.109, 'dz': 0.106, 'gapMs': 50}, {'atMs': 1797091296876, 'packet': 'position', 'x': -3.378, 'y': -59.396, 'z': -0.969, 'onGround': False, 'finite': True, 'dx': 0.022, 'dy': 0.029, 'dz': 0.096, 'gapMs': 50}, {'atMs': 1797091296926, 'packet': 'position', 'x': -3.358, 'y': -59.447, 'z': -0.882, 'onGround': False, 'finite': True, 'dx': 0.02, 'dy': -0.051, 'dz': 0.087, 'gapMs': 50}, {'atMs': 1797091296975, 'packet': 'position', 'x': -3.34, 'y': -59.575, 'z': -0.802, 'onGround': False, 'finite': True, 'dx': 0.018, 'dy': -0.128, 'dz': 0.08, 'gapMs': 49}, {'atMs': 1797091297026, 'packet': 'position', 'x': -3.323, 'y': -59.779, 'z': -0.73, 'onGround': False, 'finite': True, 'dx': 0.017, 'dy': -0.204, 'dz': 0.072, 'gapMs': 51}, {'atMs': 1797091297076, 'packet': 'position', 'x': -3.308, 'y': -60, 'z': -0.664, 'onGround': True, 'finite': True, 'dx': 0.015, 'dy': -0.221, 'dz': 0.066, 'gapMs': 50}, {'atMs': 1797091297126, 'packet': 'position', 'x': -3.294, 'y': -60.078, 'z': -0.604, 'onGround': False, 'finite': True, 'dx': 0.014, 'dy': -0.078, 'dz': 0.06, 'gapMs': 50}, {'atMs': 1797091297175, 'packet': 'position', 'x': -3.287, 'y': -60.234, 'z': -0.571, 'onGround': False, 'finite': True, 'dx': 0.007, 'dy': -0.156, 'dz': 0.033, 'gapMs': 49}, {'atMs': 1797091297226, 'packet': 'position', 'x': -3.28, 'y': -60.464, 'z': -0.541, 'onGround': False, 'finite': True, 'dx': 0.007, 'dy': -0.23, 'dz': 0.03, 'gapMs': 51}, {'atMs': 1797091297276, 'packet': 'position', 'x': -3.273, 'y': -60.768, 'z': -0.514, 'onGround': False, 'finite': True, 'dx': 0.007, 'dy': -0.304, 'dz': 0.027, 'gapMs': 50}, {'atMs': 1797091297327, 'packet': 'position', 'x': -3.268, 'y': -61.145, 'z': -0.489, 'onGround': False, 'finite': True, 'dx': 0.005, 'dy': -0.377, 'dz': 0.025, 'gapMs': 51}, {'atMs': 1797091297376, 'packet': 'position', 'x': -3.263, 'y': -61.593, 'z': -0.467, 'onGround': False, 'finite': True, 'dx': 0.005, 'dy': -0.448, 'dz': 0.022, 'gapMs': 49}, {'atMs': 1797091297426, 'packet': 'position', 'x': -3.258, 'y': -62, 'z': -0.446, 'onGround': True, 'finite': True, 'dx': 0.005, 'dy': -0.407, 'dz': 0.021, 'gapMs': 50}, {'atMs': 1797091297477, 'packet': 'position', 'x': -3.254, 'y': -62, 'z': -0.428, 'onGround': True, 'finite': True, 'dx': 0.004, 'dy': 0, 'dz': 0.018, 'gapMs': 51}, {'atMs': 1797091297527, 'packet': 'position', 'x': -3.254, 'y': -62, 'z': -0.417, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.011, 'gapMs': 50}, {'atMs': 1797091297577, 'packet': 'position', 'x': -3.254, 'y': -62, 'z': -0.412, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.005, 'gapMs': 50}, {'atMs': 1797091297626, 'packet': 'position', 'x': -3.254, 'y': -62, 'z': -0.409, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0.003, 'gapMs': 49}, {'atMs': 1797091298626, 'packet': 'position', 'x': -3.254, 'y': -62, 'z': -0.409, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797091299530, 'packet': 'position', 'x': -3.472, 'y': -61.725, 'z': -0.4, 'onGround': False, 'finite': True, 'dx': -0.218, 'dy': 0.275, 'dz': 0.009, 'gapMs': 904}, {'atMs': 1797091299579, 'packet': 'position', 'x': -3.591, 'y': -61.534, 'z': -0.395, 'onGround': False, 'finite': True, 'dx': -0.119, 'dy': 0.191, 'dz': 0.005, 'gapMs': 49}, {'atMs': 1797091299629, 'packet': 'position', 'x': -3.699, 'y': -61.425, 'z': -0.391, 'onGround': False, 'finite': True, 'dx': -0.108, 'dy': 0.109, 'dz': 0.004, 'gapMs': 50}, {'atMs': 1797091299680, 'packet': 'position', 'x': -3.798, 'y': -61.396, 'z': -0.387, 'onGround': False, 'finite': True, 'dx': -0.099, 'dy': 0.029, 'dz': 0.004, 'gapMs': 51}, {'atMs': 1797091299729, 'packet': 'position', 'x': -3.888, 'y': -61.447, 'z': -0.383, 'onGround': False, 'finite': True, 'dx': -0.09, 'dy': -0.051, 'dz': 0.004, 'gapMs': 49}, {'atMs': 1797091299779, 'packet': 'position', 'x': -3.969, 'y': -61.575, 'z': -0.38, 'onGround': False, 'finite': True, 'dx': -0.081, 'dy': -0.128, 'dz': 0.003, 'gapMs': 50}, {'atMs': 1797091299830, 'packet': 'position', 'x': -4.044, 'y': -61.779, 'z': -0.38, 'onGround': False, 'finite': True, 'dx': -0.075, 'dy': -0.204, 'dz': 0, 'gapMs': 51}, {'atMs': 1797091299880, 'packet': 'position', 'x': -4.111, 'y': -62.057, 'z': -0.38, 'onGround': False, 'finite': True, 'dx': -0.067, 'dy': -0.278, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091299930, 'packet': 'position', 'x': -4.173, 'y': -62.408, 'z': -0.38, 'onGround': False, 'finite': True, 'dx': -0.062, 'dy': -0.351, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091299980, 'packet': 'position', 'x': -4.229, 'y': -62.83, 'z': -0.38, 'onGround': False, 'finite': True, 'dx': -0.056, 'dy': -0.422, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091300030, 'packet': 'position', 'x': -4.28, 'y': -63, 'z': -0.38, 'onGround': True, 'finite': True, 'dx': -0.051, 'dy': -0.17, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091300081, 'packet': 'position', 'x': -4.326, 'y': -63, 'z': -0.38, 'onGround': True, 'finite': True, 'dx': -0.046, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797091300131, 'packet': 'position', 'x': -4.351, 'y': -63, 'z': -0.38, 'onGround': True, 'finite': True, 'dx': -0.025, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091300181, 'packet': 'position', 'x': -4.365, 'y': -63, 'z': -0.38, 'onGround': True, 'finite': True, 'dx': -0.014, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091300231, 'packet': 'position', 'x': -4.373, 'y': -63, 'z': -0.38, 'onGround': True, 'finite': True, 'dx': -0.008, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797091300280, 'packet': 'position', 'x': -4.377, 'y': -63, 'z': -0.38, 'onGround': True, 'finite': True, 'dx': -0.004, 'dy': 0, 'dz': 0, 'gapMs': 49}], 'teleports': [{'atMs': 1797091266568, 'dir': 'in', 'teleportId': 1417, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266568, 'dir': 'out', 'confirmId': 1417}, {'atMs': 1797091266568, 'dir': 'in', 'teleportId': 1418, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266568, 'dir': 'out', 'confirmId': 1418}, {'atMs': 1797091266568, 'dir': 'in', 'teleportId': 1419, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266568, 'dir': 'out', 'confirmId': 1419}, {'atMs': 1797091266568, 'dir': 'in', 'teleportId': 1420, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266568, 'dir': 'out', 'confirmId': 1420}, {'atMs': 1797091266568, 'dir': 'in', 'teleportId': 1421, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266568, 'dir': 'out', 'confirmId': 1421}, {'atMs': 1797091266569, 'dir': 'in', 'teleportId': 1422, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266569, 'dir': 'out', 'confirmId': 1422}, {'atMs': 1797091266569, 'dir': 'in', 'teleportId': 1423, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266569, 'dir': 'out', 'confirmId': 1423}, {'atMs': 1797091266569, 'dir': 'in', 'teleportId': 1424, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266569, 'dir': 'out', 'confirmId': 1424}, {'atMs': 1797091266569, 'dir': 'in', 'teleportId': 1425, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266569, 'dir': 'out', 'confirmId': 1425}, {'atMs': 1797091266569, 'dir': 'in', 'teleportId': 1426, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266569, 'dir': 'out', 'confirmId': 1426}, {'atMs': 1797091266570, 'dir': 'in', 'teleportId': 1427, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266570, 'dir': 'out', 'confirmId': 1427}, {'atMs': 1797091266570, 'dir': 'in', 'teleportId': 1428, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266570, 'dir': 'out', 'confirmId': 1428}, {'atMs': 1797091266570, 'dir': 'in', 'teleportId': 1429, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266570, 'dir': 'out', 'confirmId': 1429}, {'atMs': 1797091266570, 'dir': 'in', 'teleportId': 1430, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266570, 'dir': 'out', 'confirmId': 1430}, {'atMs': 1797091266571, 'dir': 'in', 'teleportId': 1431, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091266571, 'dir': 'out', 'confirmId': 1431}, {'atMs': 1797091275350, 'dir': 'in', 'teleportId': 1432, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091275350, 'dir': 'out', 'confirmId': 1432}, {'atMs': 1797091276100, 'dir': 'in', 'teleportId': 1433, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091276100, 'dir': 'out', 'confirmId': 1433}, {'atMs': 1797091284833, 'dir': 'in', 'teleportId': 1434, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091284833, 'dir': 'out', 'confirmId': 1434}, {'atMs': 1797091285587, 'dir': 'in', 'teleportId': 1435, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091285587, 'dir': 'out', 'confirmId': 1435}, {'atMs': 1797091286179, 'dir': 'in', 'teleportId': 1436, 'x': -3.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797091286179, 'dir': 'out', 'confirmId': 1436}], 'client_now': {'x': -4.3769252945602455, 'y': -63, 'z': -0.3800856576168668, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 399.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797091318471, 'dir': 'out', 'confirmId': 1497}], 'client_now': {'x': 399.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 3
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 52, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(110688, 4, -4), (111065, 3, 13), (111155, 3, 2), (111200, 3, 12), (111205, 3, 2), (111206, 3, 16), (111216, 3, 14), (111217, 3, 3), (111218, 3, 4), (111219, 3, 2), (111222, 3, 4), (111225, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 4
         id=5567 seq=5567 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110687 seq=106495 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=111013 seq=106821 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}, {'op': 22, 'applied': 1}] claim=[]
         id=111224 seq=107032 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=22 UNDO COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] #111225 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002 UNSUPPORTED category item is not reversible', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Zombie']
       [refusal] first recovery selected records: [{'id': 110688, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 111065, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111155, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111200, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111205, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111206, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111216, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111217, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111218, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111219, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111222, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 111225, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=30
[FAIL] T56-unsupported-recovery-is-refused (34251ms)
       NameError: name 'once' is not defined
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48250ms)
------------------------------------------------------------------------
2/4 passed, 2 failed, 0 not run in 272.8s (engine=mysql)
  [real-client] 2/4 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[15:31:31 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[15:31:33 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2348ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:31:41 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[15:31:43 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@6bbc9ba1]
[15:31:43 INFO]: [WorldEdit] Default configuration file written: config.yml
[15:31:43 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:31:43 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[15:31:52 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:31:52 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[15:31:52 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[15:31:52 INFO]: [Chronicle] WorldEdit integration attached.
[15:31:53 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 877ms (backend=mysql, server-id=server-1, locale=en_US)
[15:34:17 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[15:34:19 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[15:35:55] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:49:58] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:50:16] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[15:50:36] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[15:51:58] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:52:14] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[16:07:49] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:07:54] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:07:55] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:07:56] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:08:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[16:08:05] [RCON Client /127.0.0.1 #852/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[16:31:29] [Server thread/WARN]: **** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!
[16:31:29] [Server thread/WARN]: The server will make no attempt to authenticate usernames. Beware.
[16:31:29] [Server thread/WARN]: While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.
[16:31:29] [Server thread/WARN]: To change this, set "online-mode" to "true" in the server.properties file.
[16:31:31] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 8c050e8e-d574-4593-90a1-0b209a90c1ab, mapped to Slime['Slime'/48, uuid='8c050e8e-d574-4593-90a1-0b209a90c1ab', l='ServerLevel[world]', x=46.06, y=-60.00, z=27.81, cpos=[2, 1], tl=1831, v=true], can't add Slime['Slime'/56, uuid='8c050e8e-d574-4593-90a1-0b209a90c1ab', l='ServerLevel[world]', x=47.68, y=-60.00, z=33.11, cpos=[2, 2], tl=727, v=false]
[16:31:32] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 16de6b2d-bc30-42e6-b2fc-19cd68b54180, mapped to Chicken['Chicken'/132, uuid='16de6b2d-bc30-42e6-b2fc-19cd68b54180', l='ServerLevel[world]', x=364.07, y=-60.00, z=337.07, cpos=[22, 21], tl=26094, v=true], can't add Chicken['Chicken'/148, uuid='16de6b2d-bc30-42e6-b2fc-19cd68b54180', l='ServerLevel[world]', x=373.09, y=-60.00, z=339.19, cpos=[23, 21], tl=27383, v=false]
[16:31:40] [Server thread/WARN]: [ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup] Entity uuid already exists: 998e2047-79fb-42cb-a974-6a4df8a68307, mapped to Sheep['Sheep'/62, uuid='998e2047-79fb-42cb-a974-6a4df8a68307', l='ServerLevel[world]', x=6.20, y=-60.00, z=-43.74, cpos=[0, -3], tl=43025, v=true], can't add Sheep['Sheep'/339, uuid='998e2047-79fb-42cb-a974-6a4df8a68307', l='ServerLevel[world]', x=-1.42, y=-60.00, z=-49.25, cpos=[-1, -4], tl=41917, v=false]
[16:31:45] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:32:45] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:07:18] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[16:08:04] [Server thread/INFO]: TestBot lost connection: Server closed
[16:08:04] [Server thread/INFO]: TestBotB lost connection: Server closed
[16:31:45] [Server thread/WARN]: TestBot moved too quickly! 12.0,1.0,-8.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:31:51] [Server thread/WARN]: TestBotB moved too quickly! 72002.0,1.0,71992.0
[16:32:45] [Server thread/WARN]: TestBot moved too quickly! -31610.0,40.0,-398.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[16:32:46] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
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
[PASS] T01-block-place-capture (12059ms)
[PASS] T02-block-break-capture (6729ms)
[PASS] T03-blockstate-fidelity (3413ms)
[PASS] T04-rollback-basic (9471ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (10269ms)
[PASS] T52-conflict-skip-is-reported (17011ms)
[PASS] T08-container-transactions (6349ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16004ms)
[PASS] T11-sign-text (3553ms)
[PASS] T12-multiblock-door (3575ms)
[PASS] T13-integrity-verify (3071ms)
[PASS] T14-checkpoint-roundtrip (15942ms)
[PASS] T15-permission-separation (3296ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3608ms)
[PASS] T19-inventory-restore (2179ms)
[PASS] T21-multi-click-no-double-count (4211ms)
[PASS] T22-worldedit-integration (16728ms)
[PASS] T24-hash-chain-tamper-detection (9567ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64164ms)
[PASS] T29-recovery-after-crash (10147ms)
[FAIL] T32-undo-inventory-owner-not-requester (21546ms)
[PASS] T31-version-subcommand (84ms)
[PASS] T30-multiblock-partner-capture (14973ms)
[PASS] T57-interaction-ack-is-authoritative (25051ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (81049ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57842ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35915ms)
[PASS] T36-concurrent-actors-attribution (32655ms)
[PASS] T37-perf-counters-reconcile (543ms)
[PASS] T38-shutdown-under-load-durability (62308ms)
[PASS] T39-db-unavailable-spill-and-replay (159719ms)
[PASS] T40-worker-exception-spill-and-replay (86631ms)
[PASS] T41-disk-full-fails-visibly (87526ms)
[PASS] T42-sequence-monotonic-across-spill-replay (92181ms)
[PASS] T49-resume-after-crash (98621ms)
[PASS] T50-resume-idempotent (17105ms)
[PASS] T51-resume-refuses-conflict (98600ms)
[PASS] T53-unloaded-chunks-during-operation (79412ms)
[PASS] T54-concurrent-rollback-requests (51763ms)
[PASS] T55-api-flood-backpressure (139747ms)
[FAIL] T56-unsupported-recovery-is-refused (34858ms)
[FAIL] T59-nonfinite-movement-never-teleported (88321ms)
retrying failed tests: T32 T56 T58 T59
[PASS] T32-undo-inventory-owner-not-requester (22451ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (167880ms)
[FAIL] T56-unsupported-recovery-is-refused (34251ms)
[PASS] T59-nonfinite-movement-never-teleported (48250ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 64,
  "failed": [
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run1"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
