# Database end-to-end world evidence

Run: 47684186614  Commit: f2f59b44efee8236f49372c806fa6d9e8bde172b
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12731ms)
[PASS] T02-block-break-capture (8931ms)
[PASS] T03-blockstate-fidelity (10653ms)
[PASS] T04-rollback-basic (10434ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11187ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18614ms)
[PASS] T08-container-transactions (5953ms)
[PASS] T09-lookup-filters (30ms)
[PASS] T10-undo-journal (16964ms)
[PASS] T11-sign-text (4443ms)
[PASS] T12-multiblock-door (3488ms)
[PASS] T13-integrity-verify (3059ms)
[PASS] T14-checkpoint-roundtrip (15915ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3591ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5185ms)
[PASS] T22-worldedit-integration (16169ms)
[PASS] T24-hash-chain-tamper-detection (9537ms)
[PASS] T25-overwrite-permission-gate (3807ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56032ms)
[PASS] T29-recovery-after-crash (17076ms)
[PASS] T32-undo-inventory-owner-not-requester (27505ms)
[PASS] T31-version-subcommand (66ms)
[PASS] T30-multiblock-partner-capture (14792ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24941ms)
       [t58] dig 0: ok=True first_attempt=False attempts=4
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3557}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 954}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3367}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6054}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[FAIL] T58-dig-after-teleport-is-acknowledged (205605ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(0, {'ok': True, 'id': 83, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3557}], 'held': 'purpur_block', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': [{'atMs': 1796581406610, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581407060, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581407110, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581407561, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581407611, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581408062, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581408112, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581408561, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581408611, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581409364, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796581406610, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581407060, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581407110, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581407261, 'packet': 'position', 'x': 396.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581407561, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581407611, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581408062, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581408112, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581408262, 'packet': 'position', 'x': 396.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581408561, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581408611, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581409021, 'packet': 'position_look', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581409314, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581409364, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581410315, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581411316, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581412319, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581413319, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581414321, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581415325, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581416325, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581417326, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581418328, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581419329, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581420331, 'packet': 'position', 'x': -1.5, 'y': -60, 'z': -7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796581403662, 'dir': 'in', 'teleportId': 41, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581403662, 'dir': 'out', 'confirmId': 41}, {'atMs': 1796581403662, 'dir': 'in', 'teleportId': 42, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581403662, 'dir': 'out', 'confirmId': 42}, {'atMs': 1796581403663, 'dir': 'in', 'teleportId': 43, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581403663, 'dir': 'out', 'confirmId': 43}, {'atMs': 1796581403663, 'dir': 'in', 'teleportId': 44, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581403663, 'dir': 'out', 'confirmId': 44}, {'atMs': 1796581403663, 'dir': 'in', 'teleportId': 45, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581403663, 'dir': 'out', 'confirmId': 45}, {'atMs': 1796581403664, 'dir': 'in', 'teleportId': 46, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581403664, 'dir': 'out', 'confirmId': 46}, {'atMs': 1796581403664, 'dir': 'in', 'teleportId': 47, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581403664, 'dir': 'out', 'confirmId': 47}, {'atMs': 1796581403665, 'dir': 'in', 'teleportId': 48, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581403665, 'dir': 'out', 'confirmId': 48}, {'atMs': 1796581404406, 'dir': 'in', 'teleportId': 49, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581404406, 'dir': 'out', 'confirmId': 49}, {'atMs': 1796581409021, 'dir': 'in', 'teleportId': 50, 'x': -1.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581409021, 'dir': 'out', 'confirmId': 50}], 'client_now': {'x': -1.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 8, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 954}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': [{'atMs': 1796581408561, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581408611, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581409364, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581444252, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581444552, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581444603, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581445103, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581445554, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581445604, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581446306, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796581444252, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581444552, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581444603, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581444903, 'packet': 'position', 'x': 396.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581445053, 'packet': 'look', 'x': 396.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581445103, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581445554, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581445604, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581445904, 'packet': 'position', 'x': 396.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581445998, 'packet': 'position_look', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581446306, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581446909, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581447910, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581448912, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581449915, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581450916, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581451916, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581452916, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581453919, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581454921, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581455921, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581456925, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581457926, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581458927, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581459928, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796581443987, 'dir': 'in', 'teleportId': 213, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581443987, 'dir': 'out', 'confirmId': 213}, {'atMs': 1796581443987, 'dir': 'in', 'teleportId': 214, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581443987, 'dir': 'out', 'confirmId': 214}, {'atMs': 1796581443987, 'dir': 'in', 'teleportId': 215, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581443987, 'dir': 'out', 'confirmId': 215}, {'atMs': 1796581443988, 'dir': 'in', 'teleportId': 216, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581443988, 'dir': 'out', 'confirmId': 216}, {'atMs': 1796581443988, 'dir': 'in', 'teleportId': 217, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581443988, 'dir': 'out', 'confirmId': 217}, {'atMs': 1796581443988, 'dir': 'in', 'teleportId': 218, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581443988, 'dir': 'out', 'confirmId': 218}, {'atMs': 1796581443989, 'dir': 'in', 'teleportId': 219, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581443989, 'dir': 'out', 'confirmId': 219}, {'atMs': 1796581443989, 'dir': 'in', 'teleportId': 220, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581443989, 'dir': 'out', 'confirmId': 220}, {'atMs': 1796581443989, 'dir': 'in', 'teleportId': 221, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581443989, 'dir': 'out', 'confirmId': 221}, {'atMs': 1796581445998, 'dir': 'in', 'teleportId': 222, 'x': 2.5, 'y': -60, 'z': -2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581445998, 'dir': 'out', 'confirmId': 222}], 'client_now': {'x': 2.5, 'y': -60, 'z': -2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 13, 'nan_unrepairable': 0}, {'attempt': 3, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3367}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': [{'atMs': 1796581483895, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581486049, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581486100, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581486550, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581486599, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581487050, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581487100, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581487549, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581487600, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581488301, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796581485500, 'packet': 'position', 'x': 396.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581486049, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581486100, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581486500, 'packet': 'position', 'x': 396.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581486550, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581486599, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581487050, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581487100, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581487500, 'packet': 'position', 'x': 396.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581487549, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581487600, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581487998, 'packet': 'position_look', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581488301, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581488501, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581489502, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581490505, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581491509, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581492511, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581493513, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581494515, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581495515, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581496517, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581497518, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581498519, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581499521, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': -0.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796581483537, 'dir': 'in', 'teleportId': 383, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581483537, 'dir': 'out', 'confirmId': 383}, {'atMs': 1796581483537, 'dir': 'in', 'teleportId': 384, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581483537, 'dir': 'out', 'confirmId': 384}, {'atMs': 1796581483538, 'dir': 'in', 'teleportId': 385, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581483538, 'dir': 'out', 'confirmId': 385}, {'atMs': 1796581483538, 'dir': 'in', 'teleportId': 386, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581483538, 'dir': 'out', 'confirmId': 386}, {'atMs': 1796581483538, 'dir': 'in', 'teleportId': 387, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581483538, 'dir': 'out', 'confirmId': 387}, {'atMs': 1796581483538, 'dir': 'in', 'teleportId': 388, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581483538, 'dir': 'out', 'confirmId': 388}, {'atMs': 1796581483539, 'dir': 'in', 'teleportId': 389, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581483539, 'dir': 'out', 'confirmId': 389}, {'atMs': 1796581483539, 'dir': 'in', 'teleportId': 390, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581483539, 'dir': 'out', 'confirmId': 390}, {'atMs': 1796581483539, 'dir': 'in', 'teleportId': 391, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581483539, 'dir': 'out', 'confirmId': 391}, {'atMs': 1796581487998, 'dir': 'in', 'teleportId': 392, 'x': 2.5, 'y': -60, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581487998, 'dir': 'out', 'confirmId': 392}], 'client_now': {'x': 2.5, 'y': -60, 'z': -0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 19, 'nan_unrepairable': 0}, {'attempt': 4, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 396.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796581523139, 'dir': 'out', 'confirmId': 585}], 'client_now': {'x': 396.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 20, 'nan_unrepairable': 0}]}), (4, {'ok': True, 'id': 124, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6054}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 400.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': [{'atMs': 1796581561010, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581566164, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581566614, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581566664, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581567164, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581567614, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581567664, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581568363, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581576923, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581576973, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796581562110, 'packet': 'position', 'x': 400.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581563111, 'packet': 'position', 'x': 400.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581564112, 'packet': 'position', 'x': 400.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581565113, 'packet': 'position', 'x': 400.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581566114, 'packet': 'position', 'x': 400.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581566164, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581566614, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581566664, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581567114, 'packet': 'position', 'x': 400.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581567164, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581567614, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581567664, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581568047, 'packet': 'position_look', 'x': 10.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581568313, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581568363, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581569317, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581570318, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581571320, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581572320, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581573321, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581574321, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581575322, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581576322, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581576923, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581576973, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796581523139, 'dir': 'in', 'teleportId': 585, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581523139, 'dir': 'out', 'confirmId': 585}, {'atMs': 1796581531871, 'dir': 'in', 'teleportId': 586, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581531871, 'dir': 'out', 'confirmId': 586}, {'atMs': 1796581532597, 'dir': 'in', 'teleportId': 587, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581532597, 'dir': 'out', 'confirmId': 587}, {'atMs': 1796581541317, 'dir': 'in', 'teleportId': 588, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581541317, 'dir': 'out', 'confirmId': 588}, {'atMs': 1796581542038, 'dir': 'in', 'teleportId': 589, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581542038, 'dir': 'out', 'confirmId': 589}, {'atMs': 1796581550766, 'dir': 'in', 'teleportId': 590, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581550766, 'dir': 'out', 'confirmId': 590}, {'atMs': 1796581551493, 'dir': 'in', 'teleportId': 591, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581551493, 'dir': 'out', 'confirmId': 591}, {'atMs': 1796581560216, 'dir': 'in', 'teleportId': 592, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581560216, 'dir': 'out', 'confirmId': 592}, {'atMs': 1796581560938, 'dir': 'in', 'teleportId': 593, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581560938, 'dir': 'out', 'confirmId': 593}, {'atMs': 1796581568047, 'dir': 'in', 'teleportId': 594, 'x': 10.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581568047, 'dir': 'out', 'confirmId': 594}], 'client_now': {'x': 7.5, 'y': -60, 'z': 0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 35, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 400.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1796581600539, 'dir': 'out', 'confirmId': 948}], 'client_now': {'x': 400.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 51, 'nan_unrepairable': 0}]})]: expected 0, got 2
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57371ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35737ms)
[PASS] T36-concurrent-actors-attribution (32425ms)
[PASS] T37-perf-counters-reconcile (507ms)
       queue depth at stop=0 peak=2958 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57589ms)
[PASS] T39-db-unavailable-spill-and-replay (155464ms)
[PASS] T40-worker-exception-spill-and-replay (79417ms)
[PASS] T41-disk-full-fails-visibly (84200ms)
[PASS] T42-sequence-monotonic-across-spill-replay (88124ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32511, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12800/27648 processed, 12800 applied, 0 skipped.', 'TestBot was slain by Zombie', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15', 'TestBot was slain by Zombie', 'TestBotB was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (88306ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Zombie']
[PASS] T50-resume-idempotent (17085ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #16 ROLLBACK RUNNING plan=27648 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87807 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was blown up by Creeper']
[PASS] T51-resume-refuses-conflict (86975ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76626ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51161ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4406 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4607 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.1s; peak=4607 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.795 us/event over 21863 samples
[PASS] T55-api-flood-backpressure (139918ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=7139 seq=7139 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112328 seq=107825 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=7139 seq=7139 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112328 seq=107825 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56] first op journal: plan=1 applied_rows=1 events=[{'id': 112328, 'seq': 107825, 'reverted': 1}]
       [t56] second op journal: plan=0 applied_rows=0 events=[]
       [t56:after repeat recovery] owner inventory: []
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=7139 seq=7139 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112328 seq=107825 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=0 client=0 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (85040ms)
       the SERVER must still hold exactly what one recovery produced; a repeat must neither duplicate nor erase the owner's items: expected 4, got 0
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=1 total=224
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=224
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=224
       [t59] non-finite values repaired this run: 224
       [t59] non-finite packets that could not be repaired: 0
       [t59] sample: [{'atMs': 1796582641964, 'packet': 'physicsTick', 'bad': 'entity.position'}, {'atMs': 1796582642717, 'packet': 'physicsTick', 'bad': 'entity.position'}, {'atMs': 1796582643218, 'packet': 'physicsTick', 'bad': 'entity.position'}]
[PASS] T59-nonfinite-movement-never-teleported (48109ms)
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1710.9s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 34/36 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T58
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47310ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=7139 seq=7139 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112328 seq=107825 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=112460 seq=107957 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=7139 seq=7139 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112328 seq=107825 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=112460 seq=107957 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56] first op journal: plan=1 applied_rows=1 events=[{'id': 112460, 'seq': 107957, 'reverted': 1}]
       [t56] second op journal: plan=0 applied_rows=0 events=[]
       [t56:after repeat recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 3
         id=7139 seq=7139 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=112328 seq=107825 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=112460 seq=107957 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=4 client=4 second_op=None
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 63 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=24 applied=104 skipped=101 plan=205
[PASS] T56-unsupported-recovery-is-refused (96305ms)
------------------------------------------------------------------------
3/3 passed, 0 failed, 0 not run in 143.6s (engine=mysql)
  [real-client] 2/2 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (54 total recorded)
```

## Plugin attachment

```
[18:17:17 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[18:17:19 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1812ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:17:26 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[18:17:28 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@60d478ca]
[18:17:28 INFO]: [WorldEdit] Default configuration file written: config.yml
[18:17:28 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:17:28 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[18:17:34 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:17:35 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[18:17:35 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[18:17:35 INFO]: [Chronicle] WorldEdit integration attached.
[18:17:35 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1197ms (backend=mysql, server-id=server-1, locale=en_US)
[18:20:14 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[18:20:17 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[18:21:46] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:37:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:37:48] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[18:38:08] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[18:39:20] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:39:35] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[18:53:20] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:53:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:53:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:53:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:53:26] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:53:28] [RCON Client /127.0.0.1 #588/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:41] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:27] [Server thread/INFO]: TestBotB lost connection: Server closed
[18:53:27] [Server thread/INFO]: TestBot lost connection: Server closed
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:18:11] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 18:17 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12731ms)
[PASS] T02-block-break-capture (8931ms)
[PASS] T03-blockstate-fidelity (10653ms)
[PASS] T04-rollback-basic (10434ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11187ms)
[PASS] T52-conflict-skip-is-reported (18614ms)
[PASS] T08-container-transactions (5953ms)
[PASS] T09-lookup-filters (30ms)
[PASS] T10-undo-journal (16964ms)
[PASS] T11-sign-text (4443ms)
[PASS] T12-multiblock-door (3488ms)
[PASS] T13-integrity-verify (3059ms)
[PASS] T14-checkpoint-roundtrip (15915ms)
[PASS] T15-permission-separation (3274ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3591ms)
[PASS] T19-inventory-restore (2154ms)
[PASS] T21-multi-click-no-double-count (5185ms)
[PASS] T22-worldedit-integration (16169ms)
[PASS] T24-hash-chain-tamper-detection (9537ms)
[PASS] T25-overwrite-permission-gate (3807ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (56032ms)
[PASS] T29-recovery-after-crash (17076ms)
[PASS] T32-undo-inventory-owner-not-requester (27505ms)
[PASS] T31-version-subcommand (66ms)
[PASS] T30-multiblock-partner-capture (14792ms)
[PASS] T57-interaction-ack-is-authoritative (24941ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (205605ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57371ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35737ms)
[PASS] T36-concurrent-actors-attribution (32425ms)
[PASS] T37-perf-counters-reconcile (507ms)
[PASS] T38-shutdown-under-load-durability (57589ms)
[PASS] T39-db-unavailable-spill-and-replay (155464ms)
[PASS] T40-worker-exception-spill-and-replay (79417ms)
[PASS] T41-disk-full-fails-visibly (84200ms)
[PASS] T42-sequence-monotonic-across-spill-replay (88124ms)
[PASS] T49-resume-after-crash (88306ms)
[PASS] T50-resume-idempotent (17085ms)
[PASS] T51-resume-refuses-conflict (86975ms)
[PASS] T53-unloaded-chunks-during-operation (76626ms)
[PASS] T54-concurrent-rollback-requests (51161ms)
[PASS] T55-api-flood-backpressure (139918ms)
[FAIL] T56-unsupported-recovery-is-refused (85040ms)
[PASS] T59-nonfinite-movement-never-teleported (48109ms)
retrying failed tests: T56 T58
[PASS] T58-dig-after-teleport-is-acknowledged (47310ms)
[PASS] T56-unsupported-recovery-is-refused (96305ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 65,
  "failed": [
    "T42-sequence-monotonic-across-spill-replay#run2",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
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
