# Database end-to-end world evidence

Run: 47676165975  Commit: 14b2db15eb39dcad62ac347df705feb322aa684b
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6504ms)
[PASS] T02-block-break-capture (2598ms)
[PASS] T03-blockstate-fidelity (4368ms)
[PASS] T04-rollback-basic (10453ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (11163ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (18554ms)
[PASS] T08-container-transactions (5951ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (16921ms)
[PASS] T11-sign-text (4495ms)
[PASS] T12-multiblock-door (3477ms)
[PASS] T13-integrity-verify (3052ms)
[PASS] T14-checkpoint-roundtrip (15916ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3584ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (5185ms)
[PASS] T22-worldedit-integration (18920ms)
[PASS] T24-hash-chain-tamper-detection (9783ms)
[PASS] T25-overwrite-permission-gate (3770ms)
[PASS] T26-purge-safety (6055ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (53758ms)
[PASS] T29-recovery-after-crash (17098ms)
[PASS] T32-undo-inventory-owner-not-requester (23751ms)
[PASS] T31-version-subcommand (62ms)
[PASS] T30-multiblock-partner-capture (15005ms)
[FAIL] T57-interaction-ack-is-authoritative (39304ms)
       the client must hold the control block before the rejected dig
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7499}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47044ms)
       [interaction] T33 minecraft:oak_stairs@340,-59,320: 3 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            non-finite move packets REFUSED TO THE WIRE: 6 (each one would have been an invalid_player_movement kick)
            teleport handshake: [{'atMs': 1796577019701, 'dir': 'in', 'teleportId': 269, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577019701, 'dir': 'out', 'confirmId': 269}, {'atMs': 1796577023211, 'dir': 'in', 'teleportId': 270, 'x': -5.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577023211, 'dir': 'out', 'confirmId': 270}, {'atMs': 1796577023804, 'dir': 'in', 'teleportId': 271, 'x': -5.5, 'y': -60, 'z': -7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577023804, 'dir': 'out', 'confirmId': 271}]
            last moves: [{'atMs': 1796577030815, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796577031815, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796577032816, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796577033816, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796577034816, 'packet': 'position', 'x': -5.5, 'y': -60, 'z': -7.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 5.5, 'y': -60, 'z': -5.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            non-finite move packets REFUSED TO THE WIRE: 8 (each one would have been an invalid_player_movement kick)
            teleport handshake: [{'atMs': 1796577052251, 'dir': 'in', 'teleportId': 450, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577052251, 'dir': 'out', 'confirmId': 450}, {'atMs': 1796577058260, 'dir': 'in', 'teleportId': 451, 'x': 5.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577058260, 'dir': 'out', 'confirmId': 451}, {'atMs': 1796577058608, 'dir': 'in', 'teleportId': 452, 'x': 5.5, 'y': -60, 'z': -5.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577058608, 'dir': 'out', 'confirmId': 452}]
            last moves: [{'atMs': 1796577063610, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796577064611, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}, {'atMs': 1796577065611, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1796577066614, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1796577067615, 'packet': 'position', 'x': 5.5, 'y': -60, 'z': -5.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1001}]
         #3 client_ok=False server_ack=False signal=no server block_change packet before=oak_stairs observed=oak_stairs server_removed=True err=no server block_change packet
            grounded(server)=False onGround(client)=False computedDigMs=15000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 15000}]
            clientPos={'x': 0, 'y': 0, 'z': 0} now={'x': 0, 'y': 0, 'z': 0, 'onGround': False, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1796577052532, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577052582, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577058507, 'packet': 'position', 'x': 'NaN', 'y': 'NaN', 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}, {'atMs': 1796577058707, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577085140, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577085190, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}]
            non-finite move packets REFUSED TO THE WIRE: 9 (each one would have been an invalid_player_movement kick)
            teleport handshake: [{'atMs': 1796577084850, 'dir': 'in', 'teleportId': 603, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577084850, 'dir': 'out', 'confirmId': 603}, {'atMs': 1796577084850, 'dir': 'in', 'teleportId': 604, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577084850, 'dir': 'out', 'confirmId': 604}, {'atMs': 1796577084851, 'dir': 'in', 'teleportId': 605, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796577084851, 'dir': 'out', 'confirmId': 605}]
            last moves: [{'atMs': 1796577084850, 'packet': 'position_look', 'x': 340.5, 'y': -59, 'z': 322.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577084850, 'packet': 'position_look', 'x': 340.5, 'y': -59, 'z': 322.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577084851, 'packet': 'position_look', 'x': 340.5, 'y': -59, 'z': 322.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796577085140, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796577085190, 'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 0, 'pitch': 0, 'finite': False, 'onGround': False, 'hasPos': True}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (183496ms)
[PASS] T34-payload-format-coexistence (27ms)
[PASS] T35-burst-no-loss-and-ordering (35678ms)
[PASS] T36-concurrent-actors-attribution (32442ms)
[PASS] T37-perf-counters-reconcile (500ms)
       queue depth at stop=0 peak=2958 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57559ms)
[PASS] T39-db-unavailable-spill-and-replay (154845ms)
[PASS] T40-worker-exception-spill-and-replay (79537ms)
[FAIL] T41-disk-full-fails-visibly (91072ms)
       capture must resume after the disk-full episode: {'id': 7, 'ok': False, 'ack': False, 'observed': 'air', 'signal': 'no server block_change packet', 'placeError': "Cannot read properties of null (reading 'type')", 'error': "Cannot read properties of null (reading 'type')", 'verified': False}
[PASS] T42-sequence-monotonic-across-spill-replay (87988ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32514, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15', 'TestBot was slain by Zombie', 'TestBotB was slain by Zombie', 'TestBot was slain by Zombie']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (83314ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Zombie']
[PASS] T50-resume-idempotent (17078ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87810 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB was slain by Zombie', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (80098ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75777ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50608ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4556 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4556 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4556 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.8s; peak=4556 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.592 us/event over 21956 samples
[PASS] T55-api-flood-backpressure (139127ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 2
         id=5510 seq=5510 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=108792 seq=105186 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 2
         id=5510 seq=5510 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=108792 seq=105186 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: []
       [t56:after repeat recovery] INVENTORY records for TestBotB: 2
         id=5510 seq=5510 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=108792 seq=105186 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=0 client=0 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (84275ms)
       the SERVER must still hold exactly what one recovery produced; a repeat must neither duplicate nor erase the owner's items: expected 4, got 0
       [t59] dig 0: ok=True first_attempt=True non-finite packets refused=1 total=132
       [t59] dig 1: ok=True first_attempt=True non-finite packets refused=0 total=132
       [t59] dig 2: ok=True first_attempt=True non-finite packets refused=0 total=132
       [t59] total non-finite packets refused this run: 132
       [t59] sample: [{'atMs': 1796578128538, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0}, {'atMs': 1796578129841, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0}, {'atMs': 1796578130843, 'packet': 'position', 'x': 'NaN', 'y': -60, 'z': 'NaN', 'yaw': 0, 'pitch': 0}]
[PASS] T59-nonfinite-movement-never-teleported (78176ms)
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1692.4s (engine=mysql)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T41-disk-full-fails-visibly T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T41 T56 T57
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24972ms)
[PASS] T41-disk-full-fails-visibly (83062ms)
       [t56:after deposit] owner inventory: []
       [t56:after deposit] INVENTORY records for TestBotB: 3
         id=5510 seq=5510 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=108792 seq=105186 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=108931 seq=105325 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery op=22 state=COMPLETED applied=1 skipped=0 unavailable=0
       [t56:after first recovery] owner inventory: [('amethyst_shard', 4, 36)]
       [t56:after first recovery] INVENTORY records for TestBotB: 3
         id=5510 seq=5510 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=108792 seq=105186 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=108931 seq=105325 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after first recovery: server=4 client=4
       [t56:after repeat recovery] owner inventory: []
       [t56:after repeat recovery] INVENTORY records for TestBotB: 3
         id=5510 seq=5510 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=108792 seq=105186 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 21, 'applied': 1}] claim=[]
         id=108931 seq=105325 action=remove amount=-4 slot=0 reverted=1 journal=[{'op': 22, 'applied': 1}] claim=[]
         op=22 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
       [t56] after repeat: server=0 client=0 second_op=None
[FAIL] T56-unsupported-recovery-is-refused (84242ms)
       the SERVER must still hold exactly what one recovery produced; a repeat must neither duplicate nor erase the owner's items: expected 4, got 0
------------------------------------------------------------------------
2/3 passed, 1 failed, 0 not run in 192.3s (engine=mysql)
  [real-client] 2/3 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[17:03:30 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:03:32 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1832ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:03:38 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[17:03:40 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@700446b7]
[17:03:40 INFO]: [WorldEdit] Default configuration file written: config.yml
[17:03:40 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:03:40 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[17:03:45 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:03:46 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[17:03:46 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[17:03:46 INFO]: [Chronicle] WorldEdit integration attached.
[17:03:46 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 513ms (backend=mysql, server-id=server-1, locale=en_US)
[17:06:05 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[17:06:08 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[17:07:39] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:23:04] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:23:19] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[17:23:39] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[17:24:44] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:24:59] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
```

## Errors and warnings (SEVERE / WARN / exception)

```
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:33:28] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:29] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:29] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:33:29] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:30] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:30] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:31] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:31] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:33:32] [Server thread/WARN]: TestBotB moved too quickly! -5.5,59.92159999847412,8.5
[17:33:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:33:35] [Server thread/WARN]: TestBotB moved too quickly! -5.5,59.92159999847412,8.5
[17:33:35] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[17:33:36] [RCON Client /127.0.0.1 #250/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
```


## Server-side disconnects and movement diagnostics

```
[17:32:50] [Server thread/WARN]: TestBot moved too quickly! 30688.0,0.0,696.0
[17:32:55] [Server thread/WARN]: TestBotB moved too quickly! -8.5,59.92159999847412,0.5
[17:32:55] [Server thread/WARN]: TestBotB moved too quickly! -8.5,59.92159999847412,0.5
[17:32:56] [Server thread/WARN]: TestBotB moved too quickly! -8.5,59.92159999847412,0.5
[17:32:56] [Server thread/WARN]: TestBotB moved too quickly! -8.5,59.92159999847412,0.5
[17:32:57] [Server thread/WARN]: TestBotB moved too quickly! -8.5,59.92159999847412,0.5
[17:32:57] [Server thread/WARN]: TestBotB moved too quickly! -8.5,59.92159999847412,0.5
[17:32:58] [Server thread/WARN]: TestBotB moved too quickly! -8.5,59.92159999847412,0.5
[17:32:58] [Server thread/WARN]: TestBotB moved too quickly! 9.5,59.92159999847412,-8.5
[17:33:01] [Server thread/WARN]: TestBotB moved too quickly! 9.5,59.92159999847412,-8.5
[17:33:01] [Server thread/WARN]: TestBotB moved too quickly! 9.5,59.92159999847412,-8.5
[17:33:02] [Server thread/WARN]: TestBotB moved too quickly! 9.5,59.92159999847412,-8.5
[17:33:02] [Server thread/WARN]: TestBotB moved too quickly! 9.5,59.92159999847412,-8.5
[17:33:03] [Server thread/WARN]: TestBotB moved too quickly! 9.5,59.92159999847412,-8.5
[17:33:04] [Server thread/WARN]: TestBotB moved too quickly! 9.5,59.92159999847412,-8.5
[17:33:04] [Server thread/WARN]: TestBotB moved too quickly! 9.5,59.92159999847412,-8.5
[17:33:05] [Server thread/WARN]: TestBotB moved too quickly! -1.5,59.92159999847412,6.5
[17:33:07] [Server thread/WARN]: TestBotB moved too quickly! -1.5,59.92159999847412,6.5
[17:33:07] [Server thread/WARN]: TestBotB moved too quickly! -1.5,59.92159999847412,6.5
[17:33:08] [Server thread/WARN]: TestBotB moved too quickly! -1.5,59.92159999847412,6.5
[17:33:08] [Server thread/WARN]: TestBotB moved too quickly! -1.5,59.92159999847412,6.5
[17:33:09] [Server thread/WARN]: TestBotB moved too quickly! -1.5,59.92159999847412,6.5
[17:33:09] [Server thread/WARN]: TestBotB moved too quickly! -1.5,59.92159999847412,6.5
[17:33:10] [Server thread/WARN]: TestBotB moved too quickly! -1.5,59.92159999847412,6.5
[17:33:10] [Server thread/WARN]: TestBotB moved too quickly! -3.5,59.92159999847412,2.5
[17:33:11] [Server thread/WARN]: TestBotB moved too quickly! -3.5,59.92159999847412,2.5
[17:33:11] [Server thread/WARN]: TestBotB moved too quickly! -3.5,59.92159999847412,2.5
[17:33:12] [Server thread/WARN]: TestBotB moved too quickly! -3.5,59.92159999847412,2.5
[17:33:12] [Server thread/WARN]: TestBotB moved too quickly! -3.5,59.92159999847412,2.5
[17:33:13] [Server thread/WARN]: TestBotB moved too quickly! -3.5,59.92159999847412,2.5
[17:33:13] [Server thread/WARN]: TestBotB moved too quickly! -3.5,59.92159999847412,2.5
[17:33:14] [Server thread/WARN]: TestBotB moved too quickly! -3.5,59.92159999847412,2.5
[17:33:15] [Server thread/WARN]: TestBotB moved too quickly! 3.5,60.92159999847412,-2.5
[17:33:15] [Server thread/WARN]: TestBotB moved too quickly! 3.5,60.92159999847412,-2.5
[17:33:16] [Server thread/WARN]: TestBotB moved too quickly! 3.5,60.92159999847412,-2.5
[17:33:16] [Server thread/WARN]: TestBotB moved too quickly! 3.5,60.92159999847412,-2.5
[17:33:17] [Server thread/WARN]: TestBotB moved too quickly! 3.5,60.92159999847412,-2.5
[17:33:17] [Server thread/WARN]: TestBotB moved too quickly! 3.5,60.92159999847412,-2.5
[17:33:18] [Server thread/WARN]: TestBotB moved too quickly! 3.5,60.92159999847412,-2.5
[17:33:18] [Server thread/WARN]: TestBotB moved too quickly! 3.5,60.92159999847412,-2.5
[17:33:19] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,-7.5
[17:33:23] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,-7.5
[17:33:24] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,-7.5
[17:33:24] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,-7.5
[17:33:25] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,-7.5
[17:33:25] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,-7.5
[17:33:26] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,-7.5
[17:33:26] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,-7.5
[17:33:27] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:28] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:29] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:29] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:30] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:30] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:31] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:31] [Server thread/WARN]: TestBotB moved too quickly! -7.5,59.92159999847412,0.5
[17:33:32] [Server thread/WARN]: TestBotB moved too quickly! -5.5,59.92159999847412,8.5
[17:33:35] [Server thread/WARN]: TestBotB moved too quickly! -5.5,59.92159999847412,8.5
[17:33:35] [Server thread/INFO]: TestBot lost connection: Server closed
[17:33:35] [Server thread/INFO]: TestBotB lost connection: Server closed
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:50] [Server thread/WARN]: TestBot moved too quickly! 396.0,41.0,606.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
[18:02:51] [Server thread/WARN]: TestBot moved too quickly! 0.0,-31.41564586078746,-198.0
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
[PASS] T01-block-place-capture (6504ms)
[PASS] T02-block-break-capture (2598ms)
[PASS] T03-blockstate-fidelity (4368ms)
[PASS] T04-rollback-basic (10453ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (11163ms)
[PASS] T52-conflict-skip-is-reported (18554ms)
[PASS] T08-container-transactions (5951ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (16921ms)
[PASS] T11-sign-text (4495ms)
[PASS] T12-multiblock-door (3477ms)
[PASS] T13-integrity-verify (3052ms)
[PASS] T14-checkpoint-roundtrip (15916ms)
[PASS] T15-permission-separation (3270ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3584ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (5185ms)
[PASS] T22-worldedit-integration (18920ms)
[PASS] T24-hash-chain-tamper-detection (9783ms)
[PASS] T25-overwrite-permission-gate (3770ms)
[PASS] T26-purge-safety (6055ms)
[PASS] T27-unbounded-query-refusal (2024ms)
[PASS] T28-crash-recovery (53758ms)
[PASS] T29-recovery-after-crash (17098ms)
[PASS] T32-undo-inventory-owner-not-requester (23751ms)
[PASS] T31-version-subcommand (62ms)
[PASS] T30-multiblock-partner-capture (15005ms)
[FAIL] T57-interaction-ack-is-authoritative (39304ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47044ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (183496ms)
[PASS] T34-payload-format-coexistence (27ms)
[PASS] T35-burst-no-loss-and-ordering (35678ms)
[PASS] T36-concurrent-actors-attribution (32442ms)
[PASS] T37-perf-counters-reconcile (500ms)
[PASS] T38-shutdown-under-load-durability (57559ms)
[PASS] T39-db-unavailable-spill-and-replay (154845ms)
[PASS] T40-worker-exception-spill-and-replay (79537ms)
[FAIL] T41-disk-full-fails-visibly (91072ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87988ms)
[PASS] T49-resume-after-crash (83314ms)
[PASS] T50-resume-idempotent (17078ms)
[PASS] T51-resume-refuses-conflict (80098ms)
[PASS] T53-unloaded-chunks-during-operation (75777ms)
[PASS] T54-concurrent-rollback-requests (50608ms)
[PASS] T55-api-flood-backpressure (139127ms)
[FAIL] T56-unsupported-recovery-is-refused (84275ms)
[PASS] T59-nonfinite-movement-never-teleported (78176ms)
retrying failed tests: T41 T56 T57
[PASS] T57-interaction-ack-is-authoritative (24972ms)
[PASS] T41-disk-full-fails-visibly (83062ms)
[FAIL] T56-unsupported-recovery-is-refused (84242ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 69,
  "failed": [
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
