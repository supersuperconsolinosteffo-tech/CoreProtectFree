# Database end-to-end world evidence

Run: 47676165975  Commit: 14b2db15eb39dcad62ac347df705feb322aa684b
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12811ms)
[PASS] T02-block-break-capture (5176ms)
[PASS] T03-blockstate-fidelity (4373ms)
[PASS] T04-rollback-basic (10495ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (11197ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18636ms)
[PASS] T08-container-transactions (5992ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (16966ms)
[PASS] T11-sign-text (4487ms)
[PASS] T12-multiblock-door (3488ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15940ms)
[PASS] T15-permission-separation (3277ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (30ms)
[PASS] T18-italian-locale-live (3595ms)
[PASS] T19-inventory-restore (2157ms)
[PASS] T21-multi-click-no-double-count (5205ms)
[PASS] T22-worldedit-integration (17189ms)
[PASS] T24-hash-chain-tamper-detection (9563ms)
[PASS] T25-overwrite-permission-gate (3783ms)
[PASS] T26-purge-safety (6060ms)
[PASS] T27-unbounded-query-refusal (2025ms)
[PASS] T28-crash-recovery (58982ms)
[PASS] T29-recovery-after-crash (10830ms)
[PASS] T32-undo-inventory-owner-not-requester (22267ms)
[PASS] T31-version-subcommand (85ms)
[PASS] T30-multiblock-partner-capture (74982ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25016ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=False attempts=3
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5312}]
         grounded(server)=True onGround(client)=None computedDigMs=None ack=False packets=None
         grounded(server)=False onGround(client)=False computedDigMs=37500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 37500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (188101ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(3, {'ok': True, 'id': 368, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5312}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 399.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': [{'atMs': 1796577044126, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577052845, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577053599, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577062315, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577063018, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577071745, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577072497, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577076356, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577079061, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577079212, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796577071672, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577071745, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577071945, 'packet': 'position', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577072425, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577072497, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577072947, 'packet': 'position', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577073500, 'packet': 'look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577073950, 'packet': 'position', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577074952, 'packet': 'position', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577075955, 'packet': 'position', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577076356, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577078796, 'packet': 'position_look', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577079061, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577079112, 'packet': 'position', 'x': 0, 'y': -0.078, 'z': 0, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577079112, 'packet': 'position_look', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577079212, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577080115, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577081118, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577082120, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577083121, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577084122, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577085125, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577086127, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577087131, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796577088136, 'packet': 'position', 'x': 10.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796577043284, 'dir': 'in', 'teleportId': 92, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577043284, 'dir': 'out', 'confirmId': 92}, {'atMs': 1796577044045, 'dir': 'in', 'teleportId': 93, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577044045, 'dir': 'out', 'confirmId': 93}, {'atMs': 1796577052774, 'dir': 'in', 'teleportId': 94, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577052774, 'dir': 'out', 'confirmId': 94}, {'atMs': 1796577053510, 'dir': 'in', 'teleportId': 95, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577053510, 'dir': 'out', 'confirmId': 95}, {'atMs': 1796577062223, 'dir': 'in', 'teleportId': 96, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577062224, 'dir': 'out', 'confirmId': 96}, {'atMs': 1796577062965, 'dir': 'in', 'teleportId': 97, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577062965, 'dir': 'out', 'confirmId': 97}, {'atMs': 1796577071672, 'dir': 'in', 'teleportId': 98, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577071672, 'dir': 'out', 'confirmId': 98}, {'atMs': 1796577072425, 'dir': 'in', 'teleportId': 99, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577072425, 'dir': 'out', 'confirmId': 99}, {'atMs': 1796577078795, 'dir': 'in', 'teleportId': 100, 'x': 10.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577078795, 'dir': 'out', 'confirmId': 100}, {'atMs': 1796577079112, 'dir': 'in', 'teleportId': 101, 'x': 10.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577079112, 'dir': 'out', 'confirmId': 101}], 'client_now': {'x': 4.5, 'y': -60, 'z': -6.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 12}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': None, 'computed_dig_ms': None, 'dig_packets': None, 'held': None, 'game_mode': None, 'client_ok': False, 'server_ack': False, 'signal': None, 'client_before': None, 'client_observed': None, 'client_error': 'no block', 'server_removed': False, 'client_pos_before': None, 'non_finite_moves': None, 'recent_moves': [{'atMs': 1796577116025, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': None}, {'atMs': 1796577117029, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1796577118032, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796577119033, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796577120039, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1006}, {'atMs': 1796577121045, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1006}, {'atMs': 1796577122047, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796577123049, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1796577124054, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1005}, {'atMs': 1796577125058, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1796577126061, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796577127061, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}], 'teleports': [{'atMs': 1796577112079, 'dir': 'in', 'teleportId': 372, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112079, 'dir': 'out', 'confirmId': 372}, {'atMs': 1796577112079, 'dir': 'in', 'teleportId': 373, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112079, 'dir': 'out', 'confirmId': 373}, {'atMs': 1796577112080, 'dir': 'in', 'teleportId': 374, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112080, 'dir': 'out', 'confirmId': 374}, {'atMs': 1796577112081, 'dir': 'in', 'teleportId': 375, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112081, 'dir': 'out', 'confirmId': 375}, {'atMs': 1796577112082, 'dir': 'in', 'teleportId': 376, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112082, 'dir': 'out', 'confirmId': 376}, {'atMs': 1796577112082, 'dir': 'in', 'teleportId': 377, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112082, 'dir': 'out', 'confirmId': 377}, {'atMs': 1796577112082, 'dir': 'in', 'teleportId': 378, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112082, 'dir': 'out', 'confirmId': 378}, {'atMs': 1796577112083, 'dir': 'in', 'teleportId': 379, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112083, 'dir': 'out', 'confirmId': 379}, {'atMs': 1796577112083, 'dir': 'in', 'teleportId': 380, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112083, 'dir': 'out', 'confirmId': 380}, {'atMs': 1796577112083, 'dir': 'in', 'teleportId': 381, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112083, 'dir': 'out', 'confirmId': 381}, {'atMs': 1796577112084, 'dir': 'in', 'teleportId': 382, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112084, 'dir': 'out', 'confirmId': 382}, {'atMs': 1796577112084, 'dir': 'in', 'teleportId': 383, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112084, 'dir': 'out', 'confirmId': 383}, {'atMs': 1796577112084, 'dir': 'in', 'teleportId': 384, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112084, 'dir': 'out', 'confirmId': 384}, {'atMs': 1796577112085, 'dir': 'in', 'teleportId': 385, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112085, 'dir': 'out', 'confirmId': 385}, {'atMs': 1796577112085, 'dir': 'in', 'teleportId': 386, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112085, 'dir': 'out', 'confirmId': 386}, {'atMs': 1796577112085, 'dir': 'in', 'teleportId': 387, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112085, 'dir': 'out', 'confirmId': 387}, {'atMs': 1796577112086, 'dir': 'in', 'teleportId': 388, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112086, 'dir': 'out', 'confirmId': 388}, {'atMs': 1796577112086, 'dir': 'in', 'teleportId': 389, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112086, 'dir': 'out', 'confirmId': 389}, {'atMs': 1796577112086, 'dir': 'in', 'teleportId': 390, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112086, 'dir': 'out', 'confirmId': 390}, {'atMs': 1796577112389, 'dir': 'in', 'teleportId': 391, 'x': -9.5, 'y': -60, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577112389, 'dir': 'out', 'confirmId': 391}], 'client_now': {'x': -9.5, 'y': -60, 'z': -0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 25}, {'attempt': 3, 'server_grounded_before': False, 'client_on_ground': False, 'computed_dig_ms': 37500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 37500}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': 'stone', 'client_error': 'no server block_change packet', 'server_removed': True, 'client_pos_before': {'x': 0, 'y': 0, 'z': 0}, 'non_finite_moves': [{'atMs': 1796577139145, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577139296, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577139648, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577139800, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577140151, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577140302, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577140853, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577141053, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577145060, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577145110, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}], 'recent_moves': [{'atMs': 1796577144779, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144780, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144780, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144780, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144780, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144780, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144781, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144781, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144781, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144781, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144781, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144782, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144782, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144782, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144782, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144783, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144783, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144783, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144783, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144783, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144784, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144784, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577144784, 'packet': 'position_look', 'x': 399.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577145060, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577145110, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}], 'teleports': [{'atMs': 1796577144782, 'dir': 'in', 'teleportId': 742, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577144782, 'dir': 'out', 'confirmId': 742}, {'atMs': 1796577144782, 'dir': 'in', 'teleportId': 743, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577144782, 'dir': 'out', 'confirmId': 743}, {'atMs': 1796577144783, 'dir': 'in', 'teleportId': 744, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577144783, 'dir': 'out', 'confirmId': 744}, {'atMs': 1796577144783, 'dir': 'in', 'teleportId': 745, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577144783, 'dir': 'out', 'confirmId': 745}, {'atMs': 1796577144783, 'dir': 'in', 'teleportId': 746, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577144783, 'dir': 'out', 'confirmId': 746}, {'atMs': 1796577144783, 'dir': 'in', 'teleportId': 747, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577144783, 'dir': 'out', 'confirmId': 747}, {'atMs': 1796577144783, 'dir': 'in', 'teleportId': 748, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577144783, 'dir': 'out', 'confirmId': 748}, {'atMs': 1796577144784, 'dir': 'in', 'teleportId': 749, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577144784, 'dir': 'out', 'confirmId': 749}, {'atMs': 1796577144784, 'dir': 'in', 'teleportId': 750, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577144784, 'dir': 'out', 'confirmId': 750}, {'atMs': 1796577144784, 'dir': 'in', 'teleportId': 751, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577144784, 'dir': 'out', 'confirmId': 751}], 'client_now': {'x': 0, 'y': 0, 'z': 0, 'onGround': False, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 42}]})]: expected 0, got 1
       [interaction] T33 minecraft:oak_stairs@340,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            non-finite move packets REFUSED TO THE WIRE: 51 (each one would have been an invalid_player_movement kick)
            teleport handshake: [{'atMs': 1796577248861, 'dir': 'in', 'teleportId': 771, 'x': 8.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577248861, 'dir': 'out', 'confirmId': 771}, {'atMs': 1796577249361, 'dir': 'in', 'teleportId': 772, 'x': 8.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577249361, 'dir': 'out', 'confirmId': 772}, {'atMs': 1796577249863, 'dir': 'in', 'teleportId': 773, 'x': 8.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577249863, 'dir': 'out', 'confirmId': 773}]
            last moves: [{'atMs': 1796577249461, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 99}, {'atMs': 1796577249812, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'onGround': False, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 351}, {'atMs': 1796577249862, 'packet': 'position', 'x': 0, 'y': -0.078, 'z': 0, 'onGround': False, 'finite': True, 'dx': None, 'dy': 59.922, 'dz': None, 'gapMs': 50}, {'atMs': 1796577249863, 'packet': 'position_look', 'x': 8.5, 'y': -60, 'z': -4.5, 'onGround': False, 'finite': True, 'dx': 8.5, 'dy': -59.922, 'dz': -4.5, 'gapMs': 1}, {'atMs': 1796577249963, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 100}]
         #2 client_ok=False server_ack=False signal=no server block_change packet before=oak_stairs observed=oak_stairs server_removed=True err=no server block_change packet
            grounded(server)=False onGround(client)=False computedDigMs=15000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 14999}]
            clientPos={'x': 0, 'y': 0, 'z': 0} now={'x': 0, 'y': 0, 'z': 0, 'onGround': False, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1796577264079, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577264230, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577264581, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577264732, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577265083, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577265234, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577265586, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577265736, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577267642, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577267691, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}]
            non-finite move packets REFUSED TO THE WIRE: 68 (each one would have been an invalid_player_movement kick)
            teleport handshake: [{'atMs': 1796577267384, 'dir': 'in', 'teleportId': 1000, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577267384, 'dir': 'out', 'confirmId': 1000}, {'atMs': 1796577267384, 'dir': 'in', 'teleportId': 1001, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577267384, 'dir': 'out', 'confirmId': 1001}, {'atMs': 1796577267385, 'dir': 'in', 'teleportId': 1002, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577267385, 'dir': 'out', 'confirmId': 1002}]
            last moves: [{'atMs': 1796577267384, 'packet': 'position_look', 'x': 340.5, 'y': -59, 'z': 322.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577267384, 'packet': 'position_look', 'x': 340.5, 'y': -59, 'z': 322.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577267385, 'packet': 'position_look', 'x': 340.5, 'y': -59, 'z': 322.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577267642, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577267691, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (171671ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35792ms)
[PASS] T36-concurrent-actors-attribution (32716ms)
[PASS] T37-perf-counters-reconcile (524ms)
       queue depth at stop=0 peak=3241 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57720ms)
[PASS] T39-db-unavailable-spill-and-replay (154918ms)
[PASS] T40-worker-exception-spill-and-replay (80058ms)
[FAIL] T41-disk-full-fails-visibly (103027ms)
       capture must resume after the disk-full episode: {'id': 45, 'ok': False, 'ack': False, 'observed': 'air', 'signal': 'no server block_change packet', 'placeError': "Cannot read properties of null (reading 'type')", 'error': "Cannot read properties of null (reading 'type')", 'verified': False}
[PASS] T42-sequence-monotonic-across-spill-replay (88103ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 10240/27648 processed, 10240 applied, 0 skipped.', '[Chronicle] Progress: 25856/27648 processed, 25856 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15', 'TestBot was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (91399ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Zombie']
[PASS] T50-resume-idempotent (17088ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', 'TestBotB was slain by Zombie']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #16 ROLLBACK RUNNING plan=0 applied=0 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (87674ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75857ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51187ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4059 overflow=0 in_flight=1
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4439 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4439 overflow=0 in_flight=2
       [flood] 13824 blocks in 137.9s; peak=4439 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.706 us/event over 22148 samples
[PASS] T55-api-flood-backpressure (143670ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=6026 seq=6026 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111783 seq=107280 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=6026 seq=6026 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111783 seq=107280 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: [('rotten_flesh', 2, 36)]
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=6026 seq=6026 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111783 seq=107280 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=0 client=0 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (84319ms)
       the SERVER must still hold exactly what one recovery produced; a repeat must neither duplicate nor erase the owner's items: expected 4, got 0
       [t59] dig 0: ok=True first_attempt=True non-finite packets refused=0 total=204
       [t59] dig 1: ok=True first_attempt=True non-finite packets refused=0 total=204
       [t59] dig 2: ok=True first_attempt=True non-finite packets refused=0 total=204
       [t59] total non-finite packets refused this run: 204
       [t59] sample: [{'atMs': 1796578370647, 'packet': 'position', 'x': 'NaN', 'y': -62, 'z': 'NaN', 'yaw': 0, 'pitch': 0}, {'atMs': 1796578390740, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0}, {'atMs': 1796578421696, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0}]
[PASS] T59-nonfinite-movement-never-teleported (78239ms)
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1906.4s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T41-disk-full-fails-visibly T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T41 T56 T58
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=False first_attempt=False attempts=4
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7131}]
         grounded(server)=False onGround(client)=False computedDigMs=37500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 15417}]
         grounded(server)=False onGround(client)=False computedDigMs=37500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3727}]
         grounded(server)=False onGround(client)=False computedDigMs=37500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 11339}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (296341ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(2, {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 499, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 398, 'y': -59, 'z': 396}, 'clientOnGround': False, 'clientPos': {'x': 0, 'y': 0, 'z': 0}, 'gameMode': 'survival', 'held': None, 'eyeInWater': False, 'computedDigMs': 37500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 11339}], 'elapsedMs': 15001, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1796578800506, 'packet': 'position', 'x': 398.5, 'y': -21.11, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800556, 'packet': 'position', 'x': 398.5, 'y': -21.695, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800606, 'packet': 'position', 'x': 398.5, 'y': -22.346, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800656, 'packet': 'position', 'x': 398.5, 'y': -23.063, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800706, 'packet': 'position', 'x': 398.5, 'y': -23.844, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800755, 'packet': 'position', 'x': 398.5, 'y': -24.688, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800805, 'packet': 'position', 'x': 398.5, 'y': -25.594, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800856, 'packet': 'position', 'x': 398.5, 'y': -26.56, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800905, 'packet': 'position', 'x': 398.5, 'y': -27.584, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800955, 'packet': 'position', 'x': 398.5, 'y': -28.667, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801006, 'packet': 'position', 'x': 398.5, 'y': -29.807, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801056, 'packet': 'position', 'x': 398.5, 'y': -31.002, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801106, 'packet': 'position', 'x': 398.5, 'y': -32.251, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801130, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801132, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801406, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578801455, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578851886, 'packet': 'position_look', 'x': 6.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852138, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852238, 'packet': 'position', 'x': 0, 'y': -0.078, 'z': 0, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852238, 'packet': 'position_look', 'x': 6.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852338, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578853240, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578854243, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578855244, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1796578723444, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578723494, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766610, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766810, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578801406, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578801455, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852138, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852338, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1326, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1326}, {'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1327, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1327}, {'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1328, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1328}, {'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1329, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1329}, {'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1330, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1330}, {'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1331, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1331}, {'atMs': 1796578801130, 'dir': 'in', 'teleportId': 1332, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578801130, 'dir': 'out', 'confirmId': 1332}, {'atMs': 1796578801132, 'dir': 'in', 'teleportId': 1333, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578801132, 'dir': 'out', 'confirmId': 1333}, {'atMs': 1796578851886, 'dir': 'in', 'teleportId': 1334, 'x': 6.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578851886, 'dir': 'out', 'confirmId': 1334}, {'atMs': 1796578852238, 'dir': 'in', 'teleportId': 1335, 'x': 6.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578852238, 'dir': 'out', 'confirmId': 1335}], 'nanDrops': 212}, 'error': 'Digging aborted'}, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 7131}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 398.5, 'y': -59, 'z': 398.5}, 'non_finite_moves': [{'atMs': 1796578567852, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578576715, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578585627, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578586329, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578595039, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578604496, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578605248, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578607700, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578613617, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578613767, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796578600793, 'packet': 'position', 'x': 397.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578601794, 'packet': 'position', 'x': 397.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578602795, 'packet': 'position', 'x': 397.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578603796, 'packet': 'position', 'x': 397.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578604416, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578604496, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578604797, 'packet': 'position', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578605152, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578605248, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578605798, 'packet': 'position', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578606249, 'packet': 'look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578606799, 'packet': 'position', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578607700, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578613339, 'packet': 'position_look', 'x': 0.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578613617, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578613667, 'packet': 'position', 'x': 0, 'y': -0.078, 'z': 0, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578613668, 'packet': 'position_look', 'x': 0.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578613767, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578614669, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578615672, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578616672, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578617673, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578618674, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578619674, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578620674, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796578576616, 'dir': 'in', 'teleportId': 582, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578576616, 'dir': 'out', 'confirmId': 582}, {'atMs': 1796578585533, 'dir': 'in', 'teleportId': 583, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578585533, 'dir': 'out', 'confirmId': 583}, {'atMs': 1796578585535, 'dir': 'in', 'teleportId': 584, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578585535, 'dir': 'out', 'confirmId': 584}, {'atMs': 1796578586272, 'dir': 'in', 'teleportId': 585, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578586272, 'dir': 'out', 'confirmId': 585}, {'atMs': 1796578594968, 'dir': 'in', 'teleportId': 586, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578594968, 'dir': 'out', 'confirmId': 586}, {'atMs': 1796578595707, 'dir': 'in', 'teleportId': 587, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578595707, 'dir': 'out', 'confirmId': 587}, {'atMs': 1796578604416, 'dir': 'in', 'teleportId': 588, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578604416, 'dir': 'out', 'confirmId': 588}, {'atMs': 1796578605152, 'dir': 'in', 'teleportId': 589, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578605152, 'dir': 'out', 'confirmId': 589}, {'atMs': 1796578613339, 'dir': 'in', 'teleportId': 590, 'x': 0.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578613339, 'dir': 'out', 'confirmId': 590}, {'atMs': 1796578613668, 'dir': 'in', 'teleportId': 591, 'x': 0.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578613668, 'dir': 'out', 'confirmId': 591}], 'client_now': {'x': 0.5, 'y': -60, 'z': 2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 206}, {'attempt': 2, 'server_grounded_before': False, 'client_on_ground': False, 'computed_dig_ms': 37500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 15417}], 'held': 'rotten_flesh', 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': 'stone', 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 0, 'y': 0, 'z': 0}, 'non_finite_moves': [{'atMs': 1796578585627, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578586329, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578595039, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578604496, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578605248, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578607700, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578613617, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578613767, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578645057, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578645108, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}], 'recent_moves': [{'atMs': 1796578644774, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644774, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644774, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644775, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644775, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644775, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644775, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644775, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644776, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644776, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644777, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644777, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644777, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644777, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644778, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644778, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644778, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644778, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644779, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644779, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644779, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644779, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578644780, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578645057, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578645108, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}], 'teleports': [{'atMs': 1796578644777, 'dir': 'in', 'teleportId': 812, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578644777, 'dir': 'out', 'confirmId': 812}, {'atMs': 1796578644778, 'dir': 'in', 'teleportId': 813, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578644778, 'dir': 'out', 'confirmId': 813}, {'atMs': 1796578644778, 'dir': 'in', 'teleportId': 814, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578644778, 'dir': 'out', 'confirmId': 814}, {'atMs': 1796578644778, 'dir': 'in', 'teleportId': 815, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578644778, 'dir': 'out', 'confirmId': 815}, {'atMs': 1796578644778, 'dir': 'in', 'teleportId': 816, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578644778, 'dir': 'out', 'confirmId': 816}, {'atMs': 1796578644779, 'dir': 'in', 'teleportId': 817, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578644779, 'dir': 'out', 'confirmId': 817}, {'atMs': 1796578644779, 'dir': 'in', 'teleportId': 818, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578644779, 'dir': 'out', 'confirmId': 818}, {'atMs': 1796578644779, 'dir': 'in', 'teleportId': 819, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578644779, 'dir': 'out', 'confirmId': 819}, {'atMs': 1796578644779, 'dir': 'in', 'teleportId': 820, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578644779, 'dir': 'out', 'confirmId': 820}, {'atMs': 1796578644780, 'dir': 'in', 'teleportId': 821, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578644780, 'dir': 'out', 'confirmId': 821}], 'client_now': {'x': -9.5, 'y': -60, 'z': 9.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 208}, {'attempt': 3, 'server_grounded_before': False, 'client_on_ground': False, 'computed_dig_ms': 37500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3727}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 0, 'y': 0, 'z': 0}, 'non_finite_moves': [{'atMs': 1796578645057, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578645108, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578699920, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578700120, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578723444, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578723494, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766610, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766810, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796578723092, 'packet': 'position', 'x': 398.5, 'y': -31.002, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578723143, 'packet': 'position', 'x': 398.5, 'y': -32.251, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578723177, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578723179, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578723179, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578723179, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578723179, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578723179, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578723444, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578723494, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766340, 'packet': 'position_look', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766610, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766710, 'packet': 'position', 'x': 0, 'y': -0.078, 'z': 0, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766711, 'packet': 'position_look', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766810, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578767712, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578768714, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578769714, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578770714, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578771715, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578772715, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578773718, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578774719, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578775721, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578776721, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796578722079, 'dir': 'in', 'teleportId': 1078, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578722079, 'dir': 'out', 'confirmId': 1078}, {'atMs': 1796578722079, 'dir': 'in', 'teleportId': 1079, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578722079, 'dir': 'out', 'confirmId': 1079}, {'atMs': 1796578723177, 'dir': 'in', 'teleportId': 1080, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578723177, 'dir': 'out', 'confirmId': 1080}, {'atMs': 1796578723179, 'dir': 'in', 'teleportId': 1081, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578723179, 'dir': 'out', 'confirmId': 1081}, {'atMs': 1796578723179, 'dir': 'in', 'teleportId': 1082, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578723179, 'dir': 'out', 'confirmId': 1082}, {'atMs': 1796578723179, 'dir': 'in', 'teleportId': 1083, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578723179, 'dir': 'out', 'confirmId': 1083}, {'atMs': 1796578723179, 'dir': 'in', 'teleportId': 1084, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578723179, 'dir': 'out', 'confirmId': 1084}, {'atMs': 1796578723179, 'dir': 'in', 'teleportId': 1085, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578723179, 'dir': 'out', 'confirmId': 1085}, {'atMs': 1796578766340, 'dir': 'in', 'teleportId': 1086, 'x': -4.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578766340, 'dir': 'out', 'confirmId': 1086}, {'atMs': 1796578766711, 'dir': 'in', 'teleportId': 1087, 'x': -4.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578766711, 'dir': 'out', 'confirmId': 1087}], 'client_now': {'x': -4.5, 'y': -60, 'z': 2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 210}, {'attempt': 4, 'server_grounded_before': False, 'client_on_ground': False, 'computed_dig_ms': 37500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 11339}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 0, 'y': 0, 'z': 0}, 'non_finite_moves': [{'atMs': 1796578723444, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578723494, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766610, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578766810, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578801406, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578801455, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852138, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852338, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1796578800506, 'packet': 'position', 'x': 398.5, 'y': -21.11, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800556, 'packet': 'position', 'x': 398.5, 'y': -21.695, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800606, 'packet': 'position', 'x': 398.5, 'y': -22.346, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800656, 'packet': 'position', 'x': 398.5, 'y': -23.063, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800706, 'packet': 'position', 'x': 398.5, 'y': -23.844, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800755, 'packet': 'position', 'x': 398.5, 'y': -24.688, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800805, 'packet': 'position', 'x': 398.5, 'y': -25.594, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800856, 'packet': 'position', 'x': 398.5, 'y': -26.56, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800905, 'packet': 'position', 'x': 398.5, 'y': -27.584, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578800955, 'packet': 'position', 'x': 398.5, 'y': -28.667, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801006, 'packet': 'position', 'x': 398.5, 'y': -29.807, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801056, 'packet': 'position', 'x': 398.5, 'y': -31.002, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801106, 'packet': 'position', 'x': 398.5, 'y': -32.251, 'z': 596.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801130, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801132, 'packet': 'position_look', 'x': 398.5, 'y': -59, 'z': 398.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578801406, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578801455, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578851886, 'packet': 'position_look', 'x': 6.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852138, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852238, 'packet': 'position', 'x': 0, 'y': -0.078, 'z': 0, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852238, 'packet': 'position_look', 'x': 6.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578852338, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578853240, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578854243, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578855244, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1326, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1326}, {'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1327, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1327}, {'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1328, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1328}, {'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1329, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1329}, {'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1330, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1330}, {'atMs': 1796578800029, 'dir': 'in', 'teleportId': 1331, 'x': 398.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578800029, 'dir': 'out', 'confirmId': 1331}, {'atMs': 1796578801130, 'dir': 'in', 'teleportId': 1332, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578801130, 'dir': 'out', 'confirmId': 1332}, {'atMs': 1796578801132, 'dir': 'in', 'teleportId': 1333, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578801132, 'dir': 'out', 'confirmId': 1333}, {'atMs': 1796578851886, 'dir': 'in', 'teleportId': 1334, 'x': 6.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578851886, 'dir': 'out', 'confirmId': 1334}, {'atMs': 1796578852238, 'dir': 'in', 'teleportId': 1335, 'x': 6.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578852238, 'dir': 'out', 'confirmId': 1335}], 'client_now': {'x': 9.5, 'y': -60, 'z': -5.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 221}], 'first_attempt': False})]: expected 0, got 1
[PASS] T41-disk-full-fails-visibly (82661ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=6026 seq=6026 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111783 seq=107280 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=112015 seq=107512 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=6026 seq=6026 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111783 seq=107280 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=112015 seq=107512 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: []
       [t56:after repeat recovery] INVENTORY records for TestBotB: 3
         id=6026 seq=6026 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111783 seq=107280 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=112015 seq=107512 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=0 client=0 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (84345ms)
       the SERVER must still hold exactly what one recovery produced; a repeat must neither duplicate nor erase the owner's items: expected 4, got 0
------------------------------------------------------------------------
1/3 passed, 2 failed, 0 not run in 463.3s (engine=mysql)
  [real-client] 1/3 passed, 2 failed, 0 not run
    failed: T58-dig-after-teleport-is-acknowledged T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[17:03:53 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:03:55 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1926ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:04:02 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[17:04:04 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@76799603]
[17:04:04 INFO]: [WorldEdit] Default configuration file written: config.yml
[17:04:04 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:04:04 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[17:04:10 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:04:11 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[17:04:11 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[17:04:11 INFO]: [Chronicle] WorldEdit integration attached.
[17:04:11 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1279ms (backend=mysql, server-id=server-1, locale=en_US)
[17:06:41 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[17:06:43 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[17:08:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:26:49] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:27:07] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[17:27:27] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[17:28:40] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:28:54] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
[17:41:56] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:42:00] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:42:00] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:42:01] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:01] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:02] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:02] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:03] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:03] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:04] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:04] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:42:05] [Server thread/WARN]: TestBotB moved too quickly! -1.5,59.92159999847412,5.5
[17:42:06] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:42:08] [RCON Client /127.0.0.1 #598/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:37] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:38] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:39] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:40] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:41] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:42] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:43] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:44] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:45] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:47] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:50] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:51] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:52] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:53] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:53] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:54] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
```


## Server-side disconnects and movement diagnostics

```
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:22] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[17:41:25] [Server thread/WARN]: TestBotB moved too quickly! 1.5,62.92159999847412,4.5
[17:41:25] [Server thread/WARN]: TestBotB moved too quickly! 1.5,62.92159999847412,4.5
[17:41:26] [Server thread/WARN]: TestBotB moved too quickly! 1.5,62.92159999847412,4.5
[17:41:26] [Server thread/WARN]: TestBotB moved too quickly! 1.5,62.92159999847412,4.5
[17:41:27] [Server thread/WARN]: TestBotB moved too quickly! 1.5,62.92159999847412,4.5
[17:41:28] [Server thread/WARN]: TestBotB moved too quickly! 1.5,62.92159999847412,4.5
[17:41:28] [Server thread/WARN]: TestBotB moved too quickly! 1.5,62.92159999847412,4.5
[17:41:29] [Server thread/WARN]: TestBotB moved too quickly! -9.5,59.92159999847412,-5.5
[17:41:32] [Server thread/WARN]: TestBotB moved too quickly! -9.5,59.92159999847412,-5.5
[17:41:32] [Server thread/WARN]: TestBotB moved too quickly! -9.5,59.92159999847412,-5.5
[17:41:33] [Server thread/WARN]: TestBotB moved too quickly! -9.5,59.92159999847412,-5.5
[17:41:33] [Server thread/WARN]: TestBotB moved too quickly! -9.5,59.92159999847412,-5.5
[17:41:34] [Server thread/WARN]: TestBotB moved too quickly! -9.5,59.92159999847412,-5.5
[17:41:34] [Server thread/WARN]: TestBotB moved too quickly! -9.5,59.92159999847412,-5.5
[17:41:35] [Server thread/WARN]: TestBotB moved too quickly! -9.5,59.92159999847412,-5.5
[17:41:36] [Server thread/WARN]: TestBotB moved too quickly! 4.5,59.92159999847412,3.5
[17:41:43] [Server thread/WARN]: TestBotB moved too quickly! 4.5,59.92159999847412,3.5
[17:41:43] [Server thread/WARN]: TestBotB moved too quickly! 4.5,59.92159999847412,3.5
[17:41:44] [Server thread/WARN]: TestBotB moved too quickly! 4.5,59.92159999847412,3.5
[17:41:44] [Server thread/WARN]: TestBotB moved too quickly! 4.5,59.92159999847412,3.5
[17:41:45] [Server thread/WARN]: TestBotB moved too quickly! 4.5,59.92159999847412,3.5
[17:41:45] [Server thread/WARN]: TestBotB moved too quickly! 4.5,59.92159999847412,3.5
[17:41:46] [Server thread/WARN]: TestBotB moved too quickly! 4.5,59.92159999847412,3.5
[17:41:47] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,3.5
[17:41:51] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,3.5
[17:41:52] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,3.5
[17:41:52] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,3.5
[17:41:52] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,3.5
[17:41:53] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,3.5
[17:41:53] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,3.5
[17:41:54] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,3.5
[17:41:55] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:01] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:01] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:02] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:02] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:03] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:03] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:04] [Server thread/WARN]: TestBotB moved too quickly! 7.5,59.92159999847412,-5.5
[17:42:05] [Server thread/WARN]: TestBotB moved too quickly! -1.5,59.92159999847412,5.5
[17:42:07] [Server thread/INFO]: TestBot lost connection: Server closed
[17:42:07] [Server thread/INFO]: TestBotB lost connection: Server closed
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBot moved too quickly! 412.0,2.0,397.0
[18:13:37] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:37] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:38] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:39] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:40] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:41] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:42] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:43] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:44] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:45] [Server thread/WARN]: TestBotB moved too quickly! -4.5,59.92159999847412,6.5
[18:13:47] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:50] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:51] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:52] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:53] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:53] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
[18:13:54] [Server thread/WARN]: TestBotB moved too quickly! -10.5,60.92159999847412,-0.5
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 17:03 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (12811ms)
[PASS] T02-block-break-capture (5176ms)
[PASS] T03-blockstate-fidelity (4373ms)
[PASS] T04-rollback-basic (10495ms)
[PASS] T05-restore-basic (6527ms)
[PASS] T07-conflict-skip-policy (11197ms)
[PASS] T52-conflict-skip-is-reported (18636ms)
[PASS] T08-container-transactions (5992ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (16966ms)
[PASS] T11-sign-text (4487ms)
[PASS] T12-multiblock-door (3488ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15940ms)
[PASS] T15-permission-separation (3277ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (30ms)
[PASS] T18-italian-locale-live (3595ms)
[PASS] T19-inventory-restore (2157ms)
[PASS] T21-multi-click-no-double-count (5205ms)
[PASS] T22-worldedit-integration (17189ms)
[PASS] T24-hash-chain-tamper-detection (9563ms)
[PASS] T25-overwrite-permission-gate (3783ms)
[PASS] T26-purge-safety (6060ms)
[PASS] T27-unbounded-query-refusal (2025ms)
[PASS] T28-crash-recovery (58982ms)
[PASS] T29-recovery-after-crash (10830ms)
[PASS] T32-undo-inventory-owner-not-requester (22267ms)
[PASS] T31-version-subcommand (85ms)
[PASS] T30-multiblock-partner-capture (74982ms)
[PASS] T57-interaction-ack-is-authoritative (25016ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (188101ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (171671ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35792ms)
[PASS] T36-concurrent-actors-attribution (32716ms)
[PASS] T37-perf-counters-reconcile (524ms)
[PASS] T38-shutdown-under-load-durability (57720ms)
[PASS] T39-db-unavailable-spill-and-replay (154918ms)
[PASS] T40-worker-exception-spill-and-replay (80058ms)
[FAIL] T41-disk-full-fails-visibly (103027ms)
[PASS] T42-sequence-monotonic-across-spill-replay (88103ms)
[PASS] T49-resume-after-crash (91399ms)
[PASS] T50-resume-idempotent (17088ms)
[PASS] T51-resume-refuses-conflict (87674ms)
[PASS] T53-unloaded-chunks-during-operation (75857ms)
[PASS] T54-concurrent-rollback-requests (51187ms)
[PASS] T55-api-flood-backpressure (143670ms)
[FAIL] T56-unsupported-recovery-is-refused (84319ms)
[PASS] T59-nonfinite-movement-never-teleported (78239ms)
retrying failed tests: T41 T56 T58
[FAIL] T58-dig-after-teleport-is-acknowledged (296341ms)
[PASS] T41-disk-full-fails-visibly (82661ms)
[FAIL] T56-unsupported-recovery-is-refused (84345ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 66,
  "failed": [
    "T30-multiblock-partner-capture#run1",
    "T30-multiblock-partner-capture#run2",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T58-dig-after-teleport-is-acknowledged",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run1"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
