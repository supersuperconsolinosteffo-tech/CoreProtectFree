## Provenance

```
commit=2e2beee1caf64e4f7a670242127f4c7ca4bcd3e2
run_id=48970149172
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T12:45:31Z
```
# Database end-to-end world evidence

Run: 48970149172  Commit: 2e2beee1caf64e4f7a670242127f4c7ca4bcd3e2
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (11611ms)
[PASS] T02-block-break-capture (4094ms)
[PASS] T03-blockstate-fidelity (3352ms)
[PASS] T04-rollback-basic (9405ms)
[PASS] T05-restore-basic (6522ms)
[PASS] T07-conflict-skip-policy (10166ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16899ms)
[PASS] T08-container-transactions (6233ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (15916ms)
[PASS] T11-sign-text (3487ms)
[PASS] T12-multiblock-door (3467ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3283ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3580ms)
[PASS] T19-inventory-restore (2151ms)
[PASS] T21-multi-click-no-double-count (4177ms)
[PASS] T22-worldedit-integration (20418ms)
[PASS] T24-hash-chain-tamper-detection (9515ms)
[PASS] T25-overwrite-permission-gate (3770ms)
[PASS] T26-purge-safety (6050ms)
[PASS] T27-unbounded-query-refusal (2020ms)
[PASS] T28-crash-recovery (51300ms)
[PASS] T29-recovery-after-crash (16000ms)
[PASS] T32-undo-inventory-owner-not-requester (27695ms)
[PASS] T31-version-subcommand (56ms)
       [interaction] T30 door: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=oak_door observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=4550 held=purpur_block mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 773}]
            clientPos={'x': 372.5, 'y': -59, 'z': 374.5} now={'x': -9.5, 'y': -60, 'z': 2.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797076113182, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076124465, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076132875, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076151015, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076167410, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076168561, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076171869, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797076167327, 'dir': 'in', 'teleportId': 49, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076167327, 'dir': 'out', 'confirmId': 49}, {'atMs': 1797076168484, 'dir': 'in', 'teleportId': 50, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076168484, 'dir': 'out', 'confirmId': 50}, {'atMs': 1797076170311, 'dir': 'in', 'teleportId': 51, 'x': -9.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076170311, 'dir': 'out', 'confirmId': 51}]
            last moves: [{'atMs': 1797076179830, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076180832, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076181836, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076182838, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076183839, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 2.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_door observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=4550 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4550}]
            clientPos={'x': 372.5, 'y': -59, 'z': 374.5} now={'x': 372.5, 'y': -59, 'z': 374.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797076207881, 'dir': 'out', 'confirmId': 74}]
[FAIL] T30-multiblock-partner-capture (47519ms)
       both door halves must be recorded, not just the broken one: expected [-59, -58], got [-61, -59, -58]
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24936ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 1: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=False computedDigMs=37500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 939}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=False attempts=2
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=False packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6761}]
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[FAIL] T58-dig-after-teleport-is-acknowledged (126198ms)
       every dig after a teleport must be acknowledged on the FIRST attempt: [(1, {'ok': True, 'id': 79, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': False, 'computed_dig_ms': 37500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 939}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 397.0257645, 'y': -58.364114994645114, 'z': 398.10325775}, 'aim_ms': 0, 'yaw_after_aim': -0.288, 'pitch_after_aim': -0.809, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797076168561, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076171869, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076208136, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076214802, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076231023, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076239785, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076240491, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076249404, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076250106, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076253620, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797076251409, 'packet': 'position', 'x': 396.207, 'y': -58.696, 'z': 397.419, 'yaw': 196.5, 'pitch': 46.35, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076251459, 'packet': 'position', 'x': 396.129, 'y': -59.047, 'z': 397.353, 'yaw': 196.5, 'pitch': 46.35, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076251509, 'packet': 'position', 'x': 396.057, 'y': -59.469, 'z': 397.3, 'yaw': 196.5, 'pitch': 46.35, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076251560, 'packet': 'position', 'x': 395.992, 'y': -59.961, 'z': 397.3, 'yaw': 196.5, 'pitch': 46.35, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076251610, 'packet': 'position', 'x': 395.932, 'y': -60, 'z': 397.3, 'yaw': 196.5, 'pitch': 46.35, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076251659, 'packet': 'position', 'x': 395.878, 'y': -60, 'z': 397.3, 'yaw': 196.5, 'pitch': 46.35, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076251710, 'packet': 'position', 'x': 395.849, 'y': -60, 'z': 397.3, 'yaw': 196.5, 'pitch': 46.35, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076251759, 'packet': 'position', 'x': 395.833, 'y': -60, 'z': 397.3, 'yaw': 196.5, 'pitch': 46.35, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076251809, 'packet': 'position', 'x': 395.824, 'y': -60, 'z': 397.3, 'yaw': 196.5, 'pitch': 46.35, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076251860, 'packet': 'position', 'x': 395.819, 'y': -60, 'z': 397.3, 'yaw': 196.5, 'pitch': 46.35, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076253542, 'packet': 'position_look', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076253571, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076253620, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076254572, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076255574, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076256574, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076257576, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076258580, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076259582, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076260586, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076261588, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076262590, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076263596, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076264597, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076265599, 'packet': 'position', 'x': -7.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797076239699, 'dir': 'in', 'teleportId': 84, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076239699, 'dir': 'out', 'confirmId': 84}, {'atMs': 1797076239699, 'dir': 'in', 'teleportId': 85, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076239699, 'dir': 'out', 'confirmId': 85}, {'atMs': 1797076239699, 'dir': 'in', 'teleportId': 86, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076239699, 'dir': 'out', 'confirmId': 86}, {'atMs': 1797076239699, 'dir': 'in', 'teleportId': 87, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076239699, 'dir': 'out', 'confirmId': 87}, {'atMs': 1797076239700, 'dir': 'in', 'teleportId': 88, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076239700, 'dir': 'out', 'confirmId': 88}, {'atMs': 1797076239700, 'dir': 'in', 'teleportId': 89, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076239700, 'dir': 'out', 'confirmId': 89}, {'atMs': 1797076240415, 'dir': 'in', 'teleportId': 90, 'x': 396.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076240415, 'dir': 'out', 'confirmId': 90}, {'atMs': 1797076249341, 'dir': 'in', 'teleportId': 91, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076249341, 'dir': 'out', 'confirmId': 91}, {'atMs': 1797076250047, 'dir': 'in', 'teleportId': 92, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076250047, 'dir': 'out', 'confirmId': 92}, {'atMs': 1797076252041, 'dir': 'in', 'teleportId': 93, 'x': -7.5, 'y': -60, 'z': 7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076252041, 'dir': 'out', 'confirmId': 93}], 'client_now': {'x': -7.5, 'y': -60, 'z': 7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 397.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797076289483, 'dir': 'out', 'confirmId': 236}], 'client_now': {'x': 397.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]}), (4, {'ok': True, 'id': 112, 'verified': True, 'first_attempt': False, 'attempts': [{'attempt': 1, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6761}], 'held': None, 'game_mode': 'survival', 'client_ok': False, 'server_ack': False, 'signal': 'no server block_change packet', 'client_before': 'stone', 'client_observed': None, 'client_error': 'Digging aborted', 'server_removed': False, 'client_pos_before': {'x': 400.5, 'y': -59, 'z': 398.5}, 'aim_ms': 1, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': [{'atMs': 1797076250106, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076253620, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076289744, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076298246, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076298948, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076307653, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076308354, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076317118, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076317819, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076327138, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'recent_moves': [{'atMs': 1797076324634, 'packet': 'position', 'x': 397.821, 'y': -60, 'z': 393.134, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076324684, 'packet': 'position', 'x': 397.821, 'y': -60, 'z': 393.126, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076324733, 'packet': 'position', 'x': 397.821, 'y': -60, 'z': 393.122, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076324933, 'packet': 'position', 'x': 397.749, 'y': -59.639, 'z': 392.728, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076324983, 'packet': 'position', 'x': 397.71, 'y': -59.364, 'z': 392.514, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076325033, 'packet': 'position', 'x': 397.674, 'y': -59.173, 'z': 392.318, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076325084, 'packet': 'position', 'x': 397.642, 'y': -59.064, 'z': 392.14, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076325133, 'packet': 'position', 'x': 397.613, 'y': -59.035, 'z': 391.978, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076325183, 'packet': 'position', 'x': 397.586, 'y': -59.086, 'z': 391.831, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076325233, 'packet': 'position', 'x': 397.561, 'y': -59.214, 'z': 391.697, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076325283, 'packet': 'position', 'x': 397.539, 'y': -59.418, 'z': 391.575, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076325333, 'packet': 'position', 'x': 397.519, 'y': -59.696, 'z': 391.464, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076325383, 'packet': 'position', 'x': 397.5, 'y': -60, 'z': 391.363, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076325433, 'packet': 'position', 'x': 397.484, 'y': -60, 'z': 391.271, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076325484, 'packet': 'position', 'x': 397.474, 'y': -60, 'z': 391.221, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076325534, 'packet': 'position', 'x': 397.469, 'y': -60, 'z': 391.194, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076327041, 'packet': 'position_look', 'x': -9.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076327088, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797076327138, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797076328088, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076329088, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076330088, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076331088, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076332088, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797076333088, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'teleports': [{'atMs': 1797076288381, 'dir': 'in', 'teleportId': 234, 'x': 397.5, 'y': -19, 'z': 596.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076288381, 'dir': 'out', 'confirmId': 234}, {'atMs': 1797076289481, 'dir': 'in', 'teleportId': 235, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076289481, 'dir': 'out', 'confirmId': 235}, {'atMs': 1797076289483, 'dir': 'in', 'teleportId': 236, 'x': 397.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076289483, 'dir': 'out', 'confirmId': 236}, {'atMs': 1797076298187, 'dir': 'in', 'teleportId': 237, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076298187, 'dir': 'out', 'confirmId': 237}, {'atMs': 1797076298890, 'dir': 'in', 'teleportId': 238, 'x': 398.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076298890, 'dir': 'out', 'confirmId': 238}, {'atMs': 1797076307595, 'dir': 'in', 'teleportId': 239, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076307595, 'dir': 'out', 'confirmId': 239}, {'atMs': 1797076308297, 'dir': 'in', 'teleportId': 240, 'x': 399.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076308297, 'dir': 'out', 'confirmId': 240}, {'atMs': 1797076317019, 'dir': 'in', 'teleportId': 241, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076317019, 'dir': 'out', 'confirmId': 241}, {'atMs': 1797076317723, 'dir': 'in', 'teleportId': 242, 'x': 400.5, 'y': -59, 'z': 398.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076317723, 'dir': 'out', 'confirmId': 242}, {'atMs': 1797076325540, 'dir': 'in', 'teleportId': 243, 'x': -9.5, 'y': -60, 'z': 5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076325540, 'dir': 'out', 'confirmId': 243}], 'client_now': {'x': -9.5, 'y': -60, 'z': 5.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}, {'attempt': 2, 'server_grounded_before': True, 'client_on_ground': True, 'computed_dig_ms': 7500, 'dig_packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}], 'held': None, 'game_mode': 'survival', 'client_ok': True, 'server_ack': True, 'signal': 'server block_change', 'client_before': 'stone', 'client_observed': 'air', 'client_error': None, 'server_removed': True, 'client_pos_before': {'x': 400.5, 'y': -59, 'z': 398.5}, 'aim_ms': 0, 'yaw_after_aim': 0, 'pitch_after_aim': -0.511, 'aim_took': True, 'non_finite_moves': None, 'recent_moves': [], 'teleports': [{'atMs': 1797076357131, 'dir': 'out', 'confirmId': 529}], 'client_now': {'x': 400.5, 'y': -59, 'z': 398.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}, 'nan_drops': 0, 'nan_unrepairable': 0}]})]: expected 0, got 2
       [interaction] T33 minecraft:repeater@344,-59,320: 3 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 7.5, 'y': -60, 'z': 9.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797076373988, 'dir': 'in', 'teleportId': 541, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076373988, 'dir': 'out', 'confirmId': 541}, {'atMs': 1797076378454, 'dir': 'in', 'teleportId': 542, 'x': 344.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076378454, 'dir': 'out', 'confirmId': 542}, {'atMs': 1797076380139, 'dir': 'in', 'teleportId': 543, 'x': 7.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076380139, 'dir': 'out', 'confirmId': 543}]
            last moves: [{'atMs': 1797076389647, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797076390648, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797076391650, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797076392652, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797076393652, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': 9.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 2.5, 'y': -60, 'z': 1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797076410878, 'dir': 'in', 'teleportId': 791, 'x': 344.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076410878, 'dir': 'out', 'confirmId': 791}, {'atMs': 1797076410880, 'dir': 'in', 'teleportId': 792, 'x': 344.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076410880, 'dir': 'out', 'confirmId': 792}, {'atMs': 1797076411235, 'dir': 'in', 'teleportId': 793, 'x': 2.5, 'y': -60, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797076411235, 'dir': 'out', 'confirmId': 793}]
            last moves: [{'atMs': 1797076421803, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797076422805, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797076423806, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797076424808, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1002}, {'atMs': 1797076425809, 'packet': 'position', 'x': 2.5, 'y': -60, 'z': 1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}]
         #3 client_ok=True server_ack=True signal=server block_change before=repeater observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=0 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 2}]
            clientPos={'x': 344.5, 'y': -59, 'z': 322.5} now={'x': 344.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797076443381, 'dir': 'out', 'confirmId': 845}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (122605ms)
[PASS] T34-payload-format-coexistence (29ms)
[PASS] T35-burst-no-loss-and-ordering (35702ms)
[PASS] T36-concurrent-actors-attribution (32412ms)
[PASS] T37-perf-counters-reconcile (503ms)
       queue depth at stop=0 peak=3356 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55528ms)
[PASS] T39-db-unavailable-spill-and-replay (153145ms)
[PASS] T40-worker-exception-spill-and-replay (77315ms)
[FAIL] T41-disk-full-fails-visibly (85895ms)
       capture must resume after the disk-full episode: {'id': 8, 'ok': False, 'error': 'item not in inventory: purpur_block', 'verified': False}
[PASS] T42-sequence-monotonic-across-spill-replay (82410ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14', 'TestBot was blown up by Creeper', 'TestBotB was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (82002ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBot was slain by Zombie', 'TestBotB was slain by Zombie', 'TestBot was slain by Zombie']
[PASS] T50-resume-idempotent (17079ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #14 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBotB was shot by Skeleton', 'TestBot was slain by Zombie', 'TestBotB was slain by Zombie']
[PASS] T51-resume-refuses-conflict (81293ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75756ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50533ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4524 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4606 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4606 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.8s; peak=4606 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.638 us/event over 21956 samples
[PASS] T55-api-flood-backpressure (140582ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 300}
       [t56] dropped-item records present: [(110655, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5613 seq=5613 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110654 seq=106151 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (72034ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (80741ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
48/53 passed, 5 failed, 0 not run in 1704.4s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 31/36 passed, 5 failed, 0 not run
    failed: T30-multiblock-partner-capture T58-dig-after-teleport-is-acknowledged T41-disk-full-fails-visibly T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T30 T41 T56 T58 T59
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] T30-multiblock-partner-capture (22804ms)
       lower half restored
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47026ms)
[PASS] T41-disk-full-fails-visibly (80046ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 12, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(110655, 4, -4), (110800, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5613 seq=5613 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110654 seq=106151 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=110799 seq=106296 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (72034ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48069ms)
------------------------------------------------------------------------
3/5 passed, 2 failed, 0 not run in 270.0s (engine=mysql)
  [real-client] 3/5 passed, 2 failed, 0 not run
    failed: T30-multiblock-partner-capture T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[11:44:26 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[11:44:28 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1492ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[11:44:33 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[11:44:35 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@60d478ca]
[11:44:35 INFO]: [WorldEdit] Default configuration file written: config.yml
[11:44:35 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[11:44:35 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[11:44:40 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[11:44:40 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[11:44:40 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[11:44:40 INFO]: [Chronicle] WorldEdit integration attached.
[11:44:40 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 583ms (backend=mysql, server-id=server-1, locale=en_US)
[11:47:00 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[11:47:02 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[11:48:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[12:04:17] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[12:04:33] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[12:04:53] [Server thread/INFO]: TestBot issued server command: /chronicle resume 13 #confirm
[12:06:00] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[12:06:14] [Server thread/INFO]: TestBot issued server command: /chronicle resume 15 #confirm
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
[12:15:16] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:15:18] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:15:21] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:15:22] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:15:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[12:15:28] [RCON Client /127.0.0.1 #324/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:14:41] [Server thread/WARN]: TestBot moved too quickly! 30600.0,0.0,612.0
[12:15:27] [Server thread/INFO]: TestBot lost connection: Server closed
[12:15:27] [Server thread/INFO]: TestBotB lost connection: Server closed
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[12:45:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 11:44 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (11611ms)
[PASS] T02-block-break-capture (4094ms)
[PASS] T03-blockstate-fidelity (3352ms)
[PASS] T04-rollback-basic (9405ms)
[PASS] T05-restore-basic (6522ms)
[PASS] T07-conflict-skip-policy (10166ms)
[PASS] T52-conflict-skip-is-reported (16899ms)
[PASS] T08-container-transactions (6233ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (15916ms)
[PASS] T11-sign-text (3487ms)
[PASS] T12-multiblock-door (3467ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3283ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3580ms)
[PASS] T19-inventory-restore (2151ms)
[PASS] T21-multi-click-no-double-count (4177ms)
[PASS] T22-worldedit-integration (20418ms)
[PASS] T24-hash-chain-tamper-detection (9515ms)
[PASS] T25-overwrite-permission-gate (3770ms)
[PASS] T26-purge-safety (6050ms)
[PASS] T27-unbounded-query-refusal (2020ms)
[PASS] T28-crash-recovery (51300ms)
[PASS] T29-recovery-after-crash (16000ms)
[PASS] T32-undo-inventory-owner-not-requester (27695ms)
[PASS] T31-version-subcommand (56ms)
[FAIL] T30-multiblock-partner-capture (47519ms)
[PASS] T57-interaction-ack-is-authoritative (24936ms)
[FAIL] T58-dig-after-teleport-is-acknowledged (126198ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (122605ms)
[PASS] T34-payload-format-coexistence (29ms)
[PASS] T35-burst-no-loss-and-ordering (35702ms)
[PASS] T36-concurrent-actors-attribution (32412ms)
[PASS] T37-perf-counters-reconcile (503ms)
[PASS] T38-shutdown-under-load-durability (55528ms)
[PASS] T39-db-unavailable-spill-and-replay (153145ms)
[PASS] T40-worker-exception-spill-and-replay (77315ms)
[FAIL] T41-disk-full-fails-visibly (85895ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82410ms)
[PASS] T49-resume-after-crash (82002ms)
[PASS] T50-resume-idempotent (17079ms)
[PASS] T51-resume-refuses-conflict (81293ms)
[PASS] T53-unloaded-chunks-during-operation (75756ms)
[PASS] T54-concurrent-rollback-requests (50533ms)
[PASS] T55-api-flood-backpressure (140582ms)
[FAIL] T56-unsupported-recovery-is-refused (72034ms)
[FAIL] T59-nonfinite-movement-never-teleported (80741ms)
retrying failed tests: T30 T41 T56 T58 T59
[FAIL] T30-multiblock-partner-capture (22804ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47026ms)
[PASS] T41-disk-full-fails-visibly (80046ms)
[FAIL] T56-unsupported-recovery-is-refused (72034ms)
[PASS] T59-nonfinite-movement-never-teleported (48069ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 62,
  "failed": [
    "T30-multiblock-partner-capture",
    "T30-multiblock-partner-capture#run2",
    "T30-multiblock-partner-capture#run3",
    "T33-nondefault-blockstate-fidelity-and-rollback#run2",
    "T42-sequence-monotonic-across-spill-replay#run1",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
