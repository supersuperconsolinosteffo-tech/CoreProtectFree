# Database end-to-end world evidence

Run: 47684186614  Commit: f2f59b44efee8236f49372c806fa6d9e8bde172b
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.0.46 (mysql:8.0.46)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6539ms)
[PASS] T02-block-break-capture (2650ms)
[PASS] T03-blockstate-fidelity (4403ms)
[PASS] T04-rollback-basic (10436ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11246ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18679ms)
[PASS] T08-container-transactions (6019ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16957ms)
[PASS] T11-sign-text (4560ms)
[PASS] T12-multiblock-door (3575ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15941ms)
[PASS] T15-permission-separation (3283ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2163ms)
[PASS] T21-multi-click-no-double-count (5230ms)
[PASS] T22-worldedit-integration (19483ms)
[PASS] T24-hash-chain-tamper-detection (9575ms)
[PASS] T25-overwrite-permission-gate (3790ms)
[PASS] T26-purge-safety (6066ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (62182ms)
[PASS] T29-recovery-after-crash (12713ms)
[PASS] T32-undo-inventory-owner-not-requester (21548ms)
[PASS] T31-version-subcommand (82ms)
[PASS] T30-multiblock-partner-capture (14916ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (32488ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 48, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'clientOnGround': True, 'clientPos': {'x': 312.5, 'y': -59, 'z': 314.5}, 'gameMode': 'adventure', 'held': None, 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3994}], 'elapsedMs': 15000, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1796581391263, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581391663, 'packet': 'position', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581391713, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581391763, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581392166, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581392216, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581392667, 'packet': 'position', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581392718, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581393170, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581393220, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581393671, 'packet': 'position', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581393722, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581394125, 'packet': 'position_look', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796581394424, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581394674, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581395675, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581396676, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581397677, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581398680, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581399683, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581400686, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581401687, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581402690, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581403690, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796581404692, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': 9.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1796581391263, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581391713, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581391763, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581392166, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581392216, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581392718, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581393170, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796581393220, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581393722, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796581394424, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796581389109, 'dir': 'in', 'teleportId': 107, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581389109, 'dir': 'out', 'confirmId': 107}, {'atMs': 1796581389109, 'dir': 'in', 'teleportId': 108, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581389109, 'dir': 'out', 'confirmId': 108}, {'atMs': 1796581389110, 'dir': 'in', 'teleportId': 109, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581389110, 'dir': 'out', 'confirmId': 109}, {'atMs': 1796581389110, 'dir': 'in', 'teleportId': 110, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581389110, 'dir': 'out', 'confirmId': 110}, {'atMs': 1796581389111, 'dir': 'in', 'teleportId': 111, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581389111, 'dir': 'out', 'confirmId': 111}, {'atMs': 1796581389111, 'dir': 'in', 'teleportId': 112, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581389111, 'dir': 'out', 'confirmId': 112}, {'atMs': 1796581389111, 'dir': 'in', 'teleportId': 113, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581389111, 'dir': 'out', 'confirmId': 113}, {'atMs': 1796581389112, 'dir': 'in', 'teleportId': 114, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581389112, 'dir': 'out', 'confirmId': 114}, {'atMs': 1796581389112, 'dir': 'in', 'teleportId': 115, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581389112, 'dir': 'out', 'confirmId': 115}, {'atMs': 1796581394125, 'dir': 'in', 'teleportId': 116, 'x': -5.5, 'y': -60, 'z': 9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796581394125, 'dir': 'out', 'confirmId': 116}], 'nanDrops': 19, 'nanUnrepairable': 0}, 'error': 'Digging aborted'}
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (69365ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57971ms)
[PASS] T34-payload-format-coexistence (45ms)
[PASS] T35-burst-no-loss-and-ordering (35946ms)
[PASS] T36-concurrent-actors-attribution (32608ms)
[PASS] T37-perf-counters-reconcile (560ms)
       queue depth at stop=0 peak=2954 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (64895ms)
[PASS] T39-db-unavailable-spill-and-replay (160624ms)
[PASS] T40-worker-exception-spill-and-replay (86964ms)
[PASS] T41-disk-full-fails-visibly (91008ms)
[PASS] T42-sequence-monotonic-across-spill-replay (93858ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', 'TestBotB was slain by Slime', '[Chronicle] Progress: 11520/27648 processed, 11520 applied, 0 skipped.', '[Chronicle] Progress: 26880/27648 processed, 26880 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (108881ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBotB was slain by Slime']
[PASS] T50-resume-idempotent (17109ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (101508ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (77817ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (52593ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4203 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.4s; peak=4203 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.912 us/event over 22192 samples
[PASS] T55-api-flood-backpressure (139860ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5517 seq=5517 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111589 seq=107086 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: []
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5517 seq=5517 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111589 seq=107086 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=0 client=0
[FAIL] T56-unsupported-recovery-is-refused (16365ms)
       the SERVER must hold exactly the four recorded items after one recovery: expected 4, got 0
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=49 total=75
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=66 total=141
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=1 total=142
[FAIL] T59-nonfinite-movement-never-teleported (149784ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1667.7s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T57 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (32525ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 229, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'clientOnGround': True, 'clientPos': {'x': 312.5, 'y': -59, 'z': 314.5}, 'gameMode': 'survival', 'held': None, 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 1012}], 'elapsedMs': 15000, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1796582779614, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796582780416, 'packet': 'position', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582780616, 'packet': 'look', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582781417, 'packet': 'position', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582781628, 'packet': 'position_look', 'x': -4.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796582781969, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796582782421, 'packet': 'position', 'x': -4.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582783422, 'packet': 'position', 'x': -4.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582784423, 'packet': 'position', 'x': -4.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582785427, 'packet': 'position', 'x': -4.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582786431, 'packet': 'position', 'x': -4.5, 'y': -62, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582786582, 'packet': 'position', 'x': -4.5, 'y': -62.078, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796582786682, 'packet': 'position', 'x': -4.5, 'y': -62.157, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796582786732, 'packet': 'position', 'x': -4.5, 'y': -62.312, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796582786782, 'packet': 'position', 'x': -4.5, 'y': -62.543, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796582786833, 'packet': 'position', 'x': -4.5, 'y': -62.847, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796582786883, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582787887, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582788891, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582789894, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582790897, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582791902, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582792906, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582793911, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796582794914, 'packet': 'position', 'x': -4.5, 'y': -63, 'z': -5.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1796582758228, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796582763435, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796582777057, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796582777107, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796582778009, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796582778059, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796582779011, 'packet': 'flying', 'finite': False, 'onGround': False, 'hasPos': False}, {'atMs': 1796582779061, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796582779614, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796582781969, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796582745416, 'dir': 'in', 'teleportId': 285, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796582745416, 'dir': 'out', 'confirmId': 285}, {'atMs': 1796582745417, 'dir': 'in', 'teleportId': 286, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796582745417, 'dir': 'out', 'confirmId': 286}, {'atMs': 1796582745417, 'dir': 'in', 'teleportId': 287, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796582745417, 'dir': 'out', 'confirmId': 287}, {'atMs': 1796582745417, 'dir': 'in', 'teleportId': 288, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796582745417, 'dir': 'out', 'confirmId': 288}, {'atMs': 1796582754308, 'dir': 'in', 'teleportId': 289, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796582754308, 'dir': 'out', 'confirmId': 289}, {'atMs': 1796582763265, 'dir': 'in', 'teleportId': 290, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796582763265, 'dir': 'out', 'confirmId': 290}, {'atMs': 1796582763267, 'dir': 'in', 'teleportId': 291, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796582763267, 'dir': 'out', 'confirmId': 291}, {'atMs': 1796582763267, 'dir': 'in', 'teleportId': 292, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796582763267, 'dir': 'out', 'confirmId': 292}, {'atMs': 1796582779560, 'dir': 'in', 'teleportId': 293, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796582779560, 'dir': 'out', 'confirmId': 293}, {'atMs': 1796582781627, 'dir': 'in', 'teleportId': 294, 'x': -4.5, 'y': -62, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796582781627, 'dir': 'out', 'confirmId': 294}], 'nanDrops': 147, 'nanUnrepairable': 0}, 'error': 'Digging aborted'}
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=5517 seq=5517 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111589 seq=107086 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=111855 seq=107352 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: []
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=5517 seq=5517 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=111589 seq=107086 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=111855 seq=107352 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=0 client=0
[FAIL] T56-unsupported-recovery-is-refused (17013ms)
       the SERVER must hold exactly the four recorded items after one recovery: expected 4, got 0
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=18 total=180
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=36 total=216
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=216
[FAIL] T59-nonfinite-movement-never-teleported (126635ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
0/3 passed, 3 failed, 0 not run in 176.2s (engine=mysql)
  [real-client] 0/3 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[18:17:27 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[18:17:29 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2150ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:17:37 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[18:17:39 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@7821aaef]
[18:17:39 INFO]: [WorldEdit] Default configuration file written: config.yml
[18:17:39 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:17:39 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[18:17:47 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:17:48 INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[18:17:48 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[18:17:48 INFO]: [Chronicle] WorldEdit integration attached.
[18:17:48 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1573ms (backend=mysql, server-id=server-1, locale=en_US)
[18:20:09 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[18:20:11 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[18:21:51] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:36:07] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:36:26] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[18:36:36] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:357)
[18:36:36] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
[18:36:47] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[18:38:12] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:38:29] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
[18:38:39] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.verifyResume(RecoveryEngine.java:357)
[18:38:39] [Paper Watchdog Thread/ERROR]: 		Chronicle-1.2.0.jar//dev.chronicle.recovery.RecoveryEngine.lambda$planResume$10(RecoveryEngine.java:334)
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
[18:53:30] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:53:34] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:53:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:53:36] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:53:36] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[18:53:38] [RCON Client /127.0.0.1 #776/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```


## Server-side disconnects and movement diagnostics

```
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:52:51] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[18:53:37] [Server thread/INFO]: TestBot lost connection: Server closed
[18:53:37] [Server thread/INFO]: TestBotB lost connection: Server closed
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:20:34] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:13] [Server thread/WARN]: TestBot moved too quickly! 405.0,44.0,613.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[19:21:14] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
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
[PASS] T01-block-place-capture (6539ms)
[PASS] T02-block-break-capture (2650ms)
[PASS] T03-blockstate-fidelity (4403ms)
[PASS] T04-rollback-basic (10436ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11246ms)
[PASS] T52-conflict-skip-is-reported (18679ms)
[PASS] T08-container-transactions (6019ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (16957ms)
[PASS] T11-sign-text (4560ms)
[PASS] T12-multiblock-door (3575ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15941ms)
[PASS] T15-permission-separation (3283ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2163ms)
[PASS] T21-multi-click-no-double-count (5230ms)
[PASS] T22-worldedit-integration (19483ms)
[PASS] T24-hash-chain-tamper-detection (9575ms)
[PASS] T25-overwrite-permission-gate (3790ms)
[PASS] T26-purge-safety (6066ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (62182ms)
[PASS] T29-recovery-after-crash (12713ms)
[PASS] T32-undo-inventory-owner-not-requester (21548ms)
[PASS] T31-version-subcommand (82ms)
[PASS] T30-multiblock-partner-capture (14916ms)
[FAIL] T57-interaction-ack-is-authoritative (32488ms)
[PASS] T58-dig-after-teleport-is-acknowledged (69365ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57971ms)
[PASS] T34-payload-format-coexistence (45ms)
[PASS] T35-burst-no-loss-and-ordering (35946ms)
[PASS] T36-concurrent-actors-attribution (32608ms)
[PASS] T37-perf-counters-reconcile (560ms)
[PASS] T38-shutdown-under-load-durability (64895ms)
[PASS] T39-db-unavailable-spill-and-replay (160624ms)
[PASS] T40-worker-exception-spill-and-replay (86964ms)
[PASS] T41-disk-full-fails-visibly (91008ms)
[PASS] T42-sequence-monotonic-across-spill-replay (93858ms)
[PASS] T49-resume-after-crash (108881ms)
[PASS] T50-resume-idempotent (17109ms)
[PASS] T51-resume-refuses-conflict (101508ms)
[PASS] T53-unloaded-chunks-during-operation (77817ms)
[PASS] T54-concurrent-rollback-requests (52593ms)
[PASS] T55-api-flood-backpressure (139860ms)
[FAIL] T56-unsupported-recovery-is-refused (16365ms)
[FAIL] T59-nonfinite-movement-never-teleported (149784ms)
retrying failed tests: T56 T57 T59
[FAIL] T57-interaction-ack-is-authoritative (32525ms)
[FAIL] T56-unsupported-recovery-is-refused (17013ms)
[FAIL] T59-nonfinite-movement-never-teleported (126635ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 59,
  "failed": [
    "T30-multiblock-partner-capture#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative",
    "T57-interaction-ack-is-authoritative#run1",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported",
    "T59-nonfinite-movement-never-teleported#run1",
    "T59-nonfinite-movement-never-teleported#run2",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
