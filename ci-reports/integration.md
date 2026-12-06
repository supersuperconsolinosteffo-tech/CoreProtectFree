# Real-server integration evidence

Run: 47676165972  Commit: 14b2db15eb39dcad62ac347df705feb322aa684b
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6717ms)
[PASS] T02-block-break-capture (2706ms)
[PASS] T03-blockstate-fidelity (4455ms)
[PASS] T04-rollback-basic (10508ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11271ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18681ms)
[PASS] T08-container-transactions (6021ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17013ms)
[PASS] T11-sign-text (5033ms)
[PASS] T12-multiblock-door (3550ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15950ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3621ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (5222ms)
[PASS] T22-worldedit-integration (18967ms)
[PASS] T24-hash-chain-tamper-detection (9599ms)
[PASS] T25-overwrite-permission-gate (3796ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (61497ms)
[PASS] T29-recovery-after-crash (17206ms)
[PASS] T32-undo-inventory-owner-not-requester (21517ms)
[PASS] T31-version-subcommand (90ms)
[PASS] T30-multiblock-partner-capture (14971ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (55638ms)
       the client must hold the in-range control block before digging it
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
[PASS] T58-dig-after-teleport-is-acknowledged (47668ms)
       [interaction] T33 minecraft:oak_slab@342,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 7.5, 'y': -60, 'z': -1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            non-finite move packets REFUSED TO THE WIRE: 6 (each one would have been an invalid_player_movement kick)
            teleport handshake: [{'atMs': 1796577042419, 'dir': 'in', 'teleportId': 78, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577042419, 'dir': 'out', 'confirmId': 78}, {'atMs': 1796577046737, 'dir': 'in', 'teleportId': 79, 'x': 7.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577046737, 'dir': 'out', 'confirmId': 79}, {'atMs': 1796577047101, 'dir': 'in', 'teleportId': 80, 'x': 7.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577047101, 'dir': 'out', 'confirmId': 80}]
            last moves: [{'atMs': 1796577053103, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796577054103, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796577055103, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796577056103, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796577057103, 'packet': 'position', 'x': 7.5, 'y': -60, 'z': -1.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}]
         #2 client_ok=False server_ack=False signal=no server block_change packet before=oak_slab observed=oak_slab server_removed=True err=no server block_change packet
            grounded(server)=False onGround(client)=False computedDigMs=15000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 15000}]
            clientPos={'x': 0, 'y': 0, 'z': 0} now={'x': 0, 'y': 0, 'z': 0, 'onGround': False, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1796577016134, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577024856, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577025708, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577037974, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577042487, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577043189, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577047000, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577047200, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577075214, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577075265, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}]
            non-finite move packets REFUSED TO THE WIRE: 7 (each one would have been an invalid_player_movement kick)
            teleport handshake: [{'atMs': 1796577074926, 'dir': 'in', 'teleportId': 141, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577074926, 'dir': 'out', 'confirmId': 141}, {'atMs': 1796577074927, 'dir': 'in', 'teleportId': 142, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577074927, 'dir': 'out', 'confirmId': 142}, {'atMs': 1796577074927, 'dir': 'in', 'teleportId': 143, 'x': 342.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577074927, 'dir': 'out', 'confirmId': 143}]
            last moves: [{'atMs': 1796577074926, 'packet': 'position_look', 'x': 342.5, 'y': -59, 'z': 322.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577074927, 'packet': 'position_look', 'x': 342.5, 'y': -59, 'z': 322.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577074927, 'packet': 'position_look', 'x': 342.5, 'y': -59, 'z': 322.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577075214, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577075265, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (170568ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (29914ms)
[PASS] T36-concurrent-actors-attribution (32385ms)
[PASS] T37-perf-counters-reconcile (529ms)
       queue depth at stop=0 peak=2666 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (62325ms)
[PASS] T39-db-unavailable-spill-and-replay (160027ms)
[PASS] T40-worker-exception-spill-and-replay (84142ms)
[PASS] T41-disk-full-fails-visibly (88351ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91277ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14592/27648 processed, 14592 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (88846ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17094ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB was slain by Slime', 'TestBot was slain by Slime']
[PASS] T51-resume-refuses-conflict (83335ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (74994ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50959ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3608 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3798 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3798 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.2s; peak=3798 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.107 us/event over 21884 samples
[PASS] T55-api-flood-backpressure (139656ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5468 seq=5468 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=105059 seq=105059 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: []
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5468 seq=5468 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=105059 seq=105059 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=0 client=0
[FAIL] T56-unsupported-recovery-is-refused (16793ms)
       the SERVER must hold exactly the four recorded items after one recovery: expected 4, got 0
       [t59] dig 0: ok=True first_attempt=True non-finite packets refused=23 total=123
       [t59] dig 1: ok=True first_attempt=True non-finite packets refused=1 total=124
       [t59] dig 2: ok=True first_attempt=True non-finite packets refused=1 total=125
       [t59] total non-finite packets refused this run: 125
       [t59] sample: [{'atMs': 1796578205257, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0}, {'atMs': 1796578205760, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0}, {'atMs': 1796578206211, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0}]
[PASS] T59-nonfinite-movement-never-teleported (67439ms)
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1643.6s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 34/36 passed, 2 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T57
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (32473ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 146, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'clientOnGround': True, 'clientPos': {'x': 312.5, 'y': -59, 'z': 314.5}, 'gameMode': 'survival', 'held': None, 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6384}], 'elapsedMs': 15000, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1796578301743, 'packet': 'position', 'x': 316.5, 'y': -59, 'z': 318.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578302744, 'packet': 'position', 'x': 316.5, 'y': -59, 'z': 318.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578303748, 'packet': 'position', 'x': 316.5, 'y': -59, 'z': 318.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578304748, 'packet': 'position', 'x': 316.5, 'y': -59, 'z': 318.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578305648, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578309528, 'packet': 'position_look', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578309549, 'packet': 'position', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578309599, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578310550, 'packet': 'position', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578310600, 'packet': 'look', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578311553, 'packet': 'position', 'x': 312.5, 'y': -59, 'z': 314.5, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578311754, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578316967, 'packet': 'position_look', 'x': 0.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578317259, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578317359, 'packet': 'position', 'x': 0, 'y': -0.078, 'z': 0, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578317360, 'packet': 'position_look', 'x': 0.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796578317459, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578318360, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578319361, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578320362, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578321367, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578322368, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578323371, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578324370, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796578325372, 'packet': 'position', 'x': 0.5, 'y': -60, 'z': -4.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1796578276060, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578283622, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578283821, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578284624, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578293484, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578305648, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578309599, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796578311754, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578317259, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796578317459, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796578293276, 'dir': 'in', 'teleportId': 511, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578293276, 'dir': 'out', 'confirmId': 511}, {'atMs': 1796578293276, 'dir': 'in', 'teleportId': 512, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578293276, 'dir': 'out', 'confirmId': 512}, {'atMs': 1796578293277, 'dir': 'in', 'teleportId': 513, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578293277, 'dir': 'out', 'confirmId': 513}, {'atMs': 1796578293277, 'dir': 'in', 'teleportId': 514, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578293277, 'dir': 'out', 'confirmId': 514}, {'atMs': 1796578293277, 'dir': 'in', 'teleportId': 515, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578293277, 'dir': 'out', 'confirmId': 515}, {'atMs': 1796578293278, 'dir': 'in', 'teleportId': 516, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578293278, 'dir': 'out', 'confirmId': 516}, {'atMs': 1796578293278, 'dir': 'in', 'teleportId': 517, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578293278, 'dir': 'out', 'confirmId': 517}, {'atMs': 1796578309528, 'dir': 'in', 'teleportId': 518, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578309528, 'dir': 'out', 'confirmId': 518}, {'atMs': 1796578316967, 'dir': 'in', 'teleportId': 519, 'x': 0.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578316967, 'dir': 'out', 'confirmId': 519}, {'atMs': 1796578317360, 'dir': 'in', 'teleportId': 520, 'x': 0.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796578317360, 'dir': 'out', 'confirmId': 520}], 'nanDrops': 128}, 'error': 'Digging aborted'}
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=5468 seq=5468 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=105059 seq=105059 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=105134 seq=105134 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=1 unavailable=0
       [t56:after first recovery] owner inventory: []
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=5468 seq=5468 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=105059 seq=105059 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=105134 seq=105134 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=1 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=0 client=0
[FAIL] T56-unsupported-recovery-is-refused (15969ms)
       the SERVER must hold exactly the four recorded items after one recovery: expected 4, got 0
------------------------------------------------------------------------
0/2 passed, 2 failed, 0 not run in 48.4s (engine=sqlite)
  [real-client] 0/2 passed, 2 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-06T17_03_07_669Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 6s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 17:03 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[17:03:26 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:03:28 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2174ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:03:38 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:03:47 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:03:47 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:03:47 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[17:03:47 INFO]: [Chronicle] WorldEdit integration attached.
[17:03:47 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 392ms (backend=sqlite, server-id=server-1, locale=en_US)
[17:06:04 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[17:06:06 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[18:01:46 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[18:01:48 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[18:01:48 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 42 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[18:01:56 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[18:02:02 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[18:02:02 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:02:22 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:02:27 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:02:28 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[18:02:28 INFO]: [Chronicle] [Chronicle] replayed 305 spilled records; archive kept at overflow.spill.replayed-1796580148209
[18:02:28 INFO]: [Chronicle] Recovered 305 records from the overflow spill file.
[18:02:28 INFO]: [Chronicle] WorldEdit integration attached.
[18:02:28 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 826ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[18:02:28] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 305 spilled records; archive kept at overflow.spill.replayed-1796580148209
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
@@{"id":100,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7525,"serverAck":true,"serverObserved":"air"}}
@@{"id":101,"ok":true,"count":0,"moves":[],"now":{"x":0,"y":0,"z":0,"onGround":false,"velocity":{"x":null,"y":null,"z":null}},"teleports":[{"atMs":1796580296369,"dir":"out","confirmId":113}],"nanDrops":41,"nanWindows":[{"atMs":1796580155530,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580156031,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580156682,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580157235,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580157938,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580158488,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580159239,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580159940,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580160490,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580169610,"packet":"position","x":"NaN","y":-59,"z":"NaN","yaw":180,"pitch":39},{"atMs":1796580171263,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580219472,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580228329,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580231186,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580234247,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580248816,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580249868,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580250869,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580252168,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580253168,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580254572,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580258233,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580259235,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580260335,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580260884,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580261535,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580262337,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580262889,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580263590,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580265045,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580265947,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580266797,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580267900,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580268901,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580269603,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580270404,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580271404,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580272404,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580274956,"packet":"position","x":"NaN","y":-59,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580286527,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580300850,"packet":"position","x":"NaN","y":-59,"z":"NaN","yaw":180,"pitch":29.25}],"lastDisconnect":null}
@@{"id":102,"ok":true,"onGround":false,"pos":{"x":0,"y":0,"z":0},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":41,"lastDisconnect":null}
@@{"id":103,"ok":true,"ready":true,"pos":{"x":0,"y":0,"z":0}}
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":104,"ok":true,"onGround":false,"pos":{"x":0,"y":0,"z":0},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":41,"lastDisconnect":null}
@@{"id":105,"ok":true,"name":"stone"}
@@{"id":106,"ok":true,"onGround":false,"pos":{"x":0,"y":0,"z":0},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":41,"lastDisconnect":null}
@@{"id":107,"ok":true,"onGround":false,"pos":{"x":0,"y":0,"z":0},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":41,"lastDisconnect":null}
@@{"id":108,"ok":true,"onGround":false,"pos":{"x":0,"y":0,"z":0},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":41,"lastDisconnect":null}
@@{"id":109,"ok":true,"onGround":false,"pos":{"x":0,"y":0,"z":0},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":41,"lastDisconnect":null}
@@{"id":110,"ok":true,"onGround":false,"pos":{"x":0,"y":0,"z":0},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":41,"lastDisconnect":null}
@@{"id":111,"ok":true,"onGround":false,"pos":{"x":0,"y":0,"z":0},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":41,"lastDisconnect":null}
@@{"id":112,"ok":true,"onGround":false,"pos":{"x":0,"y":0,"z":0},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":41,"lastDisconnect":null}
[bot] CHAT TestBot was slain by Zombie
@@{"id":113,"ok":true,"onGround":true,"pos":{"x":-8.5,"y":-62,"z":-5.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":42,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":114,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":115,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":20,"food":20}
@@{"id":116,"ok":true,"name":"stone"}
@@{"id":117,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7544,"serverAck":true,"serverObserved":"air"}}
@@{"id":118,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796580311044,"dir":"out","confirmId":218}],"nanDrops":42,"nanWindows":[{"atMs":1796580155530,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580156031,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580156682,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580157235,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580157938,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580158488,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580159239,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580159940,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580160490,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580169610,"packet":"position","x":"NaN","y":-59,"z":"NaN","yaw":180,"pitch":39},{"atMs":1796580171263,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580219472,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580228329,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580231186,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580234247,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580248816,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580249868,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580250869,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580252168,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580253168,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580254572,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580258233,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580259235,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580260335,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580260884,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580261535,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580262337,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580262889,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580263590,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580265045,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580265947,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580266797,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580267900,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580268901,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580269603,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580270404,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580271404,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580272404,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580274956,"packet":"position","x":"NaN","y":-59,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580286527,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580300850,"packet":"position","x":"NaN","y":-59,"z":"NaN","yaw":180,"pitch":29.25},{"atMs":1796580310067,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0}],"lastDisconnect":null}
@@{"id":119,"ok":true,"onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":42,"lastDisconnect":null}
@@{"id":120,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":121,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796580311044,"dir":"out","confirmId":218}],"nanDrops":42,"nanWindows":[{"atMs":1796580155530,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580156031,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580156682,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580157235,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580157938,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580158488,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580159239,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580159940,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580160490,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580169610,"packet":"position","x":"NaN","y":-59,"z":"NaN","yaw":180,"pitch":39},{"atMs":1796580171263,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580219472,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580228329,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580231186,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580234247,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580248816,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580249868,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580250869,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580252168,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580253168,"packet":"position","x":"NaN","y":-63,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580254572,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580258233,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580259235,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580260335,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580260884,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580261535,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580262337,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580262889,"packet":"position","x":"NaN","y":-60,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580263590,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580265045,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580265947,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580266797,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580267900,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580268901,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580269603,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580270404,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580271404,"packet":"position","x":"NaN","y":-62,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580272404,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580274956,"packet":"position","x":"NaN","y":-59,"z":"NaN","yaw":0,"pitch":0},{"atMs":1796580286527,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0},{"atMs":1796580300850,"packet":"position","x":"NaN","y":-59,"z":"NaN","yaw":180,"pitch":29.25},{"atMs":1796580310067,"packet":"position","x":"NaN","y":"NaN","z":"NaN","yaw":0,"pitch":0}],"lastDisconnect":null}
--- .testbot/bot-25581.out ---
[bot] CHAT [Chronicle] Records matched but none can be applied. Use #verbose to see why.
[bot] CHAT TestBotB was slain by Zombie
@@{"id":18,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 0 to apply, 1 other skips","[Chronicle]   inventory: 1","[Chronicle] Records matched but none can be applied. Use #verbose to see why.","TestBotB was slain by Zombie"]}
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBotB was blown up by Creeper
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBotB was slain by Zombie
@@{"id":19,"ok":true,"items":[]}
@@{"id":20,"ok":true,"items":[]}
@@{"id":21,"ok":true,"ready":true,"pos":{"x":5.5,"y":-63,"z":-5.5}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBot was blown up by Creeper
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBot was slain by Slime
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
```

## Player connections (server view)

```
[18:02:30] [Server thread/INFO]: TestBot joined the game
[18:02:30] [Server thread/INFO]: TestBot[/127.0.0.1:49314] logged in with entity id 267 at ([world]8.5, -63.0, 4.5)
[18:02:35] [Server thread/INFO]: TestBotB joined the game
[18:02:35] [Server thread/INFO]: TestBotB[/127.0.0.1:49324] logged in with entity id 294 at ([world]-2.5, -60.0, -5.592033290339615)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (15460ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative#run1 (32466ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run1 (240858ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (57893ms)
[PASS] T41-disk-full-fails-visibly#run1 (88446ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (92573ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (84978ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (78348ms)
[FAIL] T30-multiblock-partner-capture#run2 (22969ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (25076ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run2 (155169ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (57910ms)
[PASS] T41-disk-full-fails-visibly#run2 (88650ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (92110ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (84217ms)
[PASS] T59-nonfinite-movement-never-teleported#run2 (78331ms)
[PASS] T30-multiblock-partner-capture#run3 (15203ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run3 (25043ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run3 (47553ms)
       [interaction] T33 minecraft:oak_log@346,-59,320: 4 attempt(s)
       [interaction] T33 minecraft:dispenser@348,-59,320: 4 attempt(s)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback#run3 (263148ms)
[PASS] T41-disk-full-fails-visibly#run3 (88442ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (92538ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (84281ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (66247ms)
16/24 passed, 8 failed, 0 not run in 1977.9s (engine=sqlite)
  [real-client] 16/24 passed, 8 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6717ms)
[PASS] T02-block-break-capture (2706ms)
[PASS] T03-blockstate-fidelity (4455ms)
[PASS] T04-rollback-basic (10508ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11271ms)
[PASS] T52-conflict-skip-is-reported (18681ms)
[PASS] T08-container-transactions (6021ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17013ms)
[PASS] T11-sign-text (5033ms)
[PASS] T12-multiblock-door (3550ms)
[PASS] T13-integrity-verify (3065ms)
[PASS] T14-checkpoint-roundtrip (15950ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3621ms)
[PASS] T19-inventory-restore (2159ms)
[PASS] T21-multi-click-no-double-count (5222ms)
[PASS] T22-worldedit-integration (18967ms)
[PASS] T24-hash-chain-tamper-detection (9599ms)
[PASS] T25-overwrite-permission-gate (3796ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (61497ms)
[PASS] T29-recovery-after-crash (17206ms)
[PASS] T32-undo-inventory-owner-not-requester (21517ms)
[PASS] T31-version-subcommand (90ms)
[PASS] T30-multiblock-partner-capture (14971ms)
[FAIL] T57-interaction-ack-is-authoritative (55638ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47668ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (170568ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (29914ms)
[PASS] T36-concurrent-actors-attribution (32385ms)
[PASS] T37-perf-counters-reconcile (529ms)
[PASS] T38-shutdown-under-load-durability (62325ms)
[PASS] T39-db-unavailable-spill-and-replay (160027ms)
[PASS] T40-worker-exception-spill-and-replay (84142ms)
[PASS] T41-disk-full-fails-visibly (88351ms)
[PASS] T42-sequence-monotonic-across-spill-replay (91277ms)
[PASS] T49-resume-after-crash (88846ms)
[PASS] T50-resume-idempotent (17094ms)
[PASS] T51-resume-refuses-conflict (83335ms)
[PASS] T53-unloaded-chunks-during-operation (74994ms)
[PASS] T54-concurrent-rollback-requests (50959ms)
[PASS] T55-api-flood-backpressure (139656ms)
[FAIL] T56-unsupported-recovery-is-refused (16793ms)
[PASS] T59-nonfinite-movement-never-teleported (67439ms)
retrying failed tests: T56 T57
[FAIL] T57-interaction-ack-is-authoritative (32473ms)
[FAIL] T56-unsupported-recovery-is-refused (15969ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 64,
  "failed": [
    "T30-multiblock-partner-capture#run2",
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative",
    "T57-interaction-ack-is-authoritative#run1",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
