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
generated_at=2026-12-12T13:49:37Z
```
# Database end-to-end world evidence

Run: 48976128995  Commit: 7485c80df00d9fd990e0c1c69f5b1038a5560f3c
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5434ms)
[PASS] T02-block-break-capture (2639ms)
[PASS] T03-blockstate-fidelity (3377ms)
[PASS] T04-rollback-basic (9485ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (10207ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16938ms)
[PASS] T08-container-transactions (6300ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15966ms)
[PASS] T11-sign-text (3494ms)
[PASS] T12-multiblock-door (3511ms)
[PASS] T13-integrity-verify (3057ms)
[PASS] T14-checkpoint-roundtrip (15920ms)
[PASS] T15-permission-separation (3280ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3592ms)
[PASS] T19-inventory-restore (2163ms)
[PASS] T21-multi-click-no-double-count (4191ms)
[PASS] T22-worldedit-integration (16663ms)
[PASS] T24-hash-chain-tamper-detection (9564ms)
[PASS] T25-overwrite-permission-gate (4003ms)
[PASS] T26-purge-safety (6061ms)
[PASS] T27-unbounded-query-refusal (2033ms)
[PASS] T28-crash-recovery (59035ms)
[PASS] T29-recovery-after-crash (11592ms)
[PASS] T32-undo-inventory-owner-not-requester (21522ms)
[PASS] T31-version-subcommand (77ms)
[PASS] T30-multiblock-partner-capture (14817ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24974ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47313ms)
       [interaction] T33 minecraft:oak_log@346,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -8.5, 'y': -60, 'z': -0.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797080190087, 'dir': 'in', 'teleportId': 94, 'x': 344.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080190088, 'dir': 'out', 'confirmId': 94}, {'atMs': 1797080191593, 'dir': 'in', 'teleportId': 95, 'x': 346.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080191593, 'dir': 'out', 'confirmId': 95}, {'atMs': 1797080199693, 'dir': 'in', 'teleportId': 96, 'x': -8.5, 'y': -60, 'z': -0.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797080199693, 'dir': 'out', 'confirmId': 96}]
            last moves: [{'atMs': 1797080202222, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 951}, {'atMs': 1797080203223, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1797080204226, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797080205226, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797080206226, 'packet': 'position', 'x': -8.5, 'y': -60, 'z': -0.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_log observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 3001}]
            clientPos={'x': 346.5, 'y': -59, 'z': 322.5} now={'x': 346.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797080224279, 'dir': 'out', 'confirmId': 121}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (90151ms)
[PASS] T34-payload-format-coexistence (35ms)
[PASS] T35-burst-no-loss-and-ordering (35757ms)
[PASS] T36-concurrent-actors-attribution (32552ms)
[PASS] T37-perf-counters-reconcile (514ms)
       queue depth at stop=0 peak=2957 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57820ms)
[PASS] T39-db-unavailable-spill-and-replay (155567ms)
[PASS] T40-worker-exception-spill-and-replay (79626ms)
[PASS] T41-disk-full-fails-visibly (82491ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86619ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12544/27648 processed, 12544 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (91144ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17087ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Slime']
[PASS] T51-resume-refuses-conflict (89792ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76289ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51669ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4423 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.9s; peak=4423 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.944 us/event over 21724 samples
[PASS] T55-api-flood-backpressure (139249ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(105607, 3, 2), (105609, 3, 16), (110416, 3, 2), (110486, 3, 16), (110491, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5575 seq=5575 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110490 seq=105987 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Spider']
       [refusal] first recovery selected records: [{'id': 105607, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 105609, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110416, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110486, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110491, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (74842ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=False computedDigMs=37500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 5175}]
            clientPos={'x': 406.09509612193847, 'y': -58.44678661298478, 'z': 406.28019953982124} now={'x': -5.5, 'y': -60, 'z': 1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0.322 pitch=-0.728
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797081362227, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081391133, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081399792, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081407554, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797081390956, 'dir': 'in', 'teleportId': 376, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081390956, 'dir': 'out', 'confirmId': 376}, {'atMs': 1797081399737, 'dir': 'in', 'teleportId': 377, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081399737, 'dir': 'out', 'confirmId': 377}, {'atMs': 1797081405967, 'dir': 'in', 'teleportId': 378, 'x': -5.5, 'y': -60, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081405967, 'dir': 'out', 'confirmId': 378}]
            last moves: [{'atMs': 1797081411508, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081412510, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081413512, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081414512, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081415513, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797081439406, 'dir': 'out', 'confirmId': 521}]
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=Digging aborted
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 4531}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 9.5, 'y': -61, 'z': 2.5, 'onGround': False, 'velocity': {'x': 0, 'y': 0, 'z': 0}}
            aim=1 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797081399792, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081407554, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081439703, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081448321, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797081455386, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797081439406, 'dir': 'in', 'teleportId': 521, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081439406, 'dir': 'out', 'confirmId': 521}, {'atMs': 1797081448229, 'dir': 'in', 'teleportId': 522, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081448229, 'dir': 'out', 'confirmId': 522}, {'atMs': 1797081453816, 'dir': 'in', 'teleportId': 523, 'x': -3.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797081453816, 'dir': 'out', 'confirmId': 523}]
            last moves: [{'atMs': 1797081462243, 'packet': 'position', 'x': -0.973, 'y': -60, 'z': 8.381, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081462293, 'packet': 'position', 'x': -0.961, 'y': -60, 'z': 8.376, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081462343, 'packet': 'position', 'x': -0.954, 'y': -60, 'z': 8.376, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081462393, 'packet': 'position', 'x': -0.95, 'y': -60, 'z': 8.376, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797081463397, 'packet': 'position', 'x': -0.95, 'y': -60, 'z': 8.376, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 405.55272121687585, 'y': -59, 'z': 406.60974238352037, 'onGround': True, 'velocity': {'x': -0.01824219805324275, 'y': -0.0784000015258789, 'z': 0.0021133612730269706}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797081487956, 'dir': 'out', 'confirmId': 751}]
[FAIL] T59-nonfinite-movement-never-teleported (157657ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1652.7s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 34/36 passed, 2 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T59
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 43, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(110416, 3, 2), (110486, 3, 16), (110491, 4, -4), (110721, 3, 15), (110724, 3, 1), (110788, 3, 2), (110790, 3, 2), (110791, 3, 2), (110847, 3, 2), (110849, 3, 2), (110850, 3, 2), (110851, 3, 2), (110957, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5575 seq=5575 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=110490 seq=105987 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=110956 seq=106453 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 110416, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110486, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110491, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 110721, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110724, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110788, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110790, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110791, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110847, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110849, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110850, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110851, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 110957, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
[FAIL] T56-unsupported-recovery-is-refused (73795ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (78207ms)
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 152.0s (engine=mysql)
  [real-client] 1/2 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[12:50:01 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[12:50:03 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1889ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[12:50:09 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[12:50:11 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7d050135]
[12:50:11 INFO]: [WorldEdit] Default configuration file written: config.yml
[12:50:11 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[12:50:11 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[12:50:17 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[12:50:17 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[12:50:17 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[12:50:17 INFO]: [Chronicle] WorldEdit integration attached.
[12:50:18 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 763ms (backend=mysql, server-id=server-1, locale=en_US)
[12:52:30 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[12:52:32 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[12:54:04] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:07:33] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:07:49] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:08:10] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[13:09:25] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[13:09:39] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[13:24:23] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:24:27] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:24:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:24:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:24:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[13:24:36] [RCON Client /127.0.0.1 #608/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```


## Server-side disconnects and movement diagnostics

```
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:23:50] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[13:24:35] [Server thread/INFO]: TestBotB lost connection: Server closed
[13:24:35] [Server thread/INFO]: TestBot lost connection: Server closed
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[13:49:29] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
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
[PASS] T01-block-place-capture (5434ms)
[PASS] T02-block-break-capture (2639ms)
[PASS] T03-blockstate-fidelity (3377ms)
[PASS] T04-rollback-basic (9485ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (10207ms)
[PASS] T52-conflict-skip-is-reported (16938ms)
[PASS] T08-container-transactions (6300ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15966ms)
[PASS] T11-sign-text (3494ms)
[PASS] T12-multiblock-door (3511ms)
[PASS] T13-integrity-verify (3057ms)
[PASS] T14-checkpoint-roundtrip (15920ms)
[PASS] T15-permission-separation (3280ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (29ms)
[PASS] T18-italian-locale-live (3592ms)
[PASS] T19-inventory-restore (2163ms)
[PASS] T21-multi-click-no-double-count (4191ms)
[PASS] T22-worldedit-integration (16663ms)
[PASS] T24-hash-chain-tamper-detection (9564ms)
[PASS] T25-overwrite-permission-gate (4003ms)
[PASS] T26-purge-safety (6061ms)
[PASS] T27-unbounded-query-refusal (2033ms)
[PASS] T28-crash-recovery (59035ms)
[PASS] T29-recovery-after-crash (11592ms)
[PASS] T32-undo-inventory-owner-not-requester (21522ms)
[PASS] T31-version-subcommand (77ms)
[PASS] T30-multiblock-partner-capture (14817ms)
[PASS] T57-interaction-ack-is-authoritative (24974ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47313ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (90151ms)
[PASS] T34-payload-format-coexistence (35ms)
[PASS] T35-burst-no-loss-and-ordering (35757ms)
[PASS] T36-concurrent-actors-attribution (32552ms)
[PASS] T37-perf-counters-reconcile (514ms)
[PASS] T38-shutdown-under-load-durability (57820ms)
[PASS] T39-db-unavailable-spill-and-replay (155567ms)
[PASS] T40-worker-exception-spill-and-replay (79626ms)
[PASS] T41-disk-full-fails-visibly (82491ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86619ms)
[PASS] T49-resume-after-crash (91144ms)
[PASS] T50-resume-idempotent (17087ms)
[PASS] T51-resume-refuses-conflict (89792ms)
[PASS] T53-unloaded-chunks-during-operation (76289ms)
[PASS] T54-concurrent-rollback-requests (51669ms)
[PASS] T55-api-flood-backpressure (139249ms)
[FAIL] T56-unsupported-recovery-is-refused (74842ms)
[FAIL] T59-nonfinite-movement-never-teleported (157657ms)
retrying failed tests: T56 T59
[FAIL] T56-unsupported-recovery-is-refused (73795ms)
[PASS] T59-nonfinite-movement-never-teleported (78207ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 66,
  "failed": [
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
