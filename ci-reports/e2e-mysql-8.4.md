## Provenance

```
commit=76d1273ec21b8ba1de3fa48614ef8e03ef9d177d
run_id=48981747924
workflow=Database end-to-end
engine=mysql
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T14:44:20Z
```
# Database end-to-end world evidence

Run: 48981747924  Commit: 76d1273ec21b8ba1de3fa48614ef8e03ef9d177d
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MySQL 8.4.13 (mysql:8.4.13)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5516ms)
[PASS] T02-block-break-capture (2607ms)
[PASS] T03-blockstate-fidelity (3412ms)
[PASS] T04-rollback-basic (9441ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10211ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16917ms)
[PASS] T08-container-transactions (6271ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (15967ms)
[PASS] T11-sign-text (3495ms)
[PASS] T12-multiblock-door (3650ms)
[PASS] T13-integrity-verify (3061ms)
[PASS] T14-checkpoint-roundtrip (15924ms)
[PASS] T15-permission-separation (3276ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3596ms)
[PASS] T19-inventory-restore (2158ms)
[PASS] T21-multi-click-no-double-count (4176ms)
[PASS] T22-worldedit-integration (16928ms)
[PASS] T24-hash-chain-tamper-detection (9546ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2025ms)
[PASS] T28-crash-recovery (56273ms)
[PASS] T29-recovery-after-crash (16160ms)
[PASS] T32-undo-inventory-owner-not-requester (28289ms)
[PASS] T31-version-subcommand (69ms)
[PASS] T30-multiblock-partner-capture (14844ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24984ms)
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
[PASS] T58-dig-after-teleport-is-acknowledged (47303ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57601ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35740ms)
[PASS] T36-concurrent-actors-attribution (32417ms)
[PASS] T37-perf-counters-reconcile (514ms)
       queue depth at stop=0 peak=3098 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (57786ms)
[PASS] T39-db-unavailable-spill-and-replay (155588ms)
[PASS] T40-worker-exception-spill-and-replay (79495ms)
[PASS] T41-disk-full-fails-visibly (83378ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86168ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #14 ROLLBACK PENDING plan=0 applied=0 centre=True
       [resume] op=14 plan=27648 applied=512 pending=27136
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 12544/27648 processed, 12544 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 512)
[PASS] T49-resume-after-crash (88777ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Slime']
[PASS] T50-resume-idempotent (17101ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [crash] newest op #16 ROLLBACK RUNNING plan=27648 applied=256 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (84484ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (81885ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (51189ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4107 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4462 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4480 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.9s; peak=4480 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.787 us/event over 21636 samples
[PASS] T55-api-flood-backpressure (139212ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 303}
       [t56] dropped-item records present: [(108874, 3, 2), (108875, 3, 1), (108879, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5576 seq=5576 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=108878 seq=104987 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.', 'TestBot was slain by Spider']
       [refusal] first recovery selected records: [{'id': 108874, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 108875, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 108879, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 108874 (x=-2 z=0): []
       [refusal] first recovery later events at same x/z as 108875 (x=-4 z=0): []
       [refusal] first recovery later events at same x/z as 108879 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 5.5, 'y': -60, 'z': -6.5} deaths=19 lastDeath={'atMs': 1797084888577, 'pos': {'x': 2.5389334119152394, 'y': -60, 'z': -9.140680987673385}}
[FAIL] T56-unsupported-recovery-is-refused (75977ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=no server block_change packet
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 4.5, 'y': -61, 'z': 6.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797084913366, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084922179, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084934448, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797084913306, 'dir': 'in', 'teleportId': 520, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797084913306, 'dir': 'out', 'confirmId': 520}, {'atMs': 1797084922107, 'dir': 'in', 'teleportId': 521, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797084922107, 'dir': 'out', 'confirmId': 521}, {'atMs': 1797084932880, 'dir': 'in', 'teleportId': 522, 'x': 4.5, 'y': -61, 'z': 6.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797084932880, 'dir': 'out', 'confirmId': 522}]
            last moves: [{'atMs': 1797084934398, 'packet': 'position', 'x': 4.5, 'y': -61, 'z': 6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797084934448, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084935401, 'packet': 'position', 'x': 4.5, 'y': -61, 'z': 6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797084936402, 'packet': 'position', 'x': 4.5, 'y': -61, 'z': 6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797084937403, 'packet': 'position', 'x': 4.5, 'y': -61, 'z': 6.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797084961722, 'dir': 'out', 'confirmId': 568}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (88214ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1558.1s (engine=mysql)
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
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 46, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(108874, 3, 2), (108875, 3, 1), (108879, 4, -4), (108889, 3, 2), (108890, 3, 14), (108891, 3, 3), (108892, 3, 1), (108893, 3, 2), (108906, 3, 1), (109006, 3, 1), (109012, 3, 14), (109026, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5576 seq=5576 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=108878 seq=104987 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=109025 seq=105134 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 2 other skips', '[Chronicle]   item: 2', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 108874, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 108875, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 108879, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 108889, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 108890, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 108891, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 108892, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 108893, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 108906, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109006, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109012, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109026, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 108874 (x=-2 z=0): []
       [refusal] first recovery later events at same x/z as 108875 (x=-4 z=0): [{'id': 109012, 'seq': 105121, 'category': 3, 'action': 3, 'reverted': 0, 'cause': 'pickup', 'actor': 'TestBotB', 'y': -62, 'z': 0}]
       [refusal] first recovery later events at same x/z as 108879 (x=72000 z=72002): [{'id': 109025, 'seq': 105134, 'category': 2, 'action': 4, 'reverted': 0, 'cause': 'click:left', 'actor': 'TestBotB', 'y': -59, 'z': 72002}, {'id': 109026, 'seq': 105135, 'category': 3, 'action': 4, 'reverted': 0, 'cause': 'drop', 'actor': 'TestBotB', 'y': -58, 'z': 72002}]
       [refusal] first recovery later events at same x/z as 108889 (x=-3 z=-2): []
       [refusal] first recovery later events at same x/z as 108890 (x=-3 z=-1): [{'id': 108895, 'seq': 105004, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -63, 'z': -1}]
       [refusal] first recovery later events at same x/z as 108891 (x=-3 z=0): [{'id': 109015, 'seq': 105124, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -63, 'z': 0}]
       [refusal] first recovery later events at same x/z as 108892 (x=-3 z=-3): []
       [refusal] first recovery later events at same x/z as 108893 (x=-4 z=-3): []
       [refusal] first recovery later events at same x/z as 108906 (x=7 z=-5): []
       [refusal] first recovery later events at same x/z as 109006 (x=12 z=-4): []
       [refusal] first recovery later events at same x/z as 109012 (x=-4 z=0): []
       [refusal] first recovery later events at same x/z as 109026 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 0.7, 'y': -61.724875, 'z': -1.7} deaths=30 lastDeath={'atMs': 1797085039627, 'pos': {'x': -15.138507370851167, 'y': -60, 'z': 7.392081210754604}}
[FAIL] T56-unsupported-recovery-is-refused (74563ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 2: 3 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 0.6012351629798023, 'y': -62, 'z': -0.3, 'onGround': True, 'velocity': {'x': 0.0106512197504832, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797085085032, 'dir': 'in', 'teleportId': 620, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085085032, 'dir': 'out', 'confirmId': 620}, {'atMs': 1797085093845, 'dir': 'in', 'teleportId': 621, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085093845, 'dir': 'out', 'confirmId': 621}, {'atMs': 1797085094880, 'dir': 'in', 'teleportId': 622, 'x': -0.5, 'y': -60, 'z': -3.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085094880, 'dir': 'out', 'confirmId': 622}]
            last moves: [{'atMs': 1797085109071, 'packet': 'position', 'x': 0.547, 'y': -61.396, 'z': -0.3, 'onGround': False, 'finite': True, 'dx': 0.017, 'dy': 0.029, 'dz': 0, 'gapMs': 50}, {'atMs': 1797085109121, 'packet': 'position', 'x': 0.563, 'y': -61.447, 'z': -0.3, 'onGround': False, 'finite': True, 'dx': 0.016, 'dy': -0.051, 'dz': 0, 'gapMs': 50}, {'atMs': 1797085109171, 'packet': 'position', 'x': 0.577, 'y': -61.575, 'z': -0.3, 'onGround': False, 'finite': True, 'dx': 0.014, 'dy': -0.128, 'dz': 0, 'gapMs': 50}, {'atMs': 1797085109222, 'packet': 'position', 'x': 0.59, 'y': -61.779, 'z': -0.3, 'onGround': False, 'finite': True, 'dx': 0.013, 'dy': -0.204, 'dz': 0, 'gapMs': 51}, {'atMs': 1797085109271, 'packet': 'position', 'x': 0.601, 'y': -62, 'z': -0.3, 'onGround': True, 'finite': True, 'dx': 0.011, 'dy': -0.221, 'dz': 0, 'gapMs': 49}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 4.217813407412656, 'y': -59.533652496278286, 'z': 5.225467693868499, 'onGround': False, 'velocity': {'x': 0.10011729000000003, 'y': 0.10899805576868063, 'z': 0.04173624000000001}}
            teleport handshake: [{'atMs': 1797085126522, 'dir': 'in', 'teleportId': 1061, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085126522, 'dir': 'out', 'confirmId': 1061}, {'atMs': 1797085126522, 'dir': 'in', 'teleportId': 1062, 'x': 406.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085126522, 'dir': 'out', 'confirmId': 1062}, {'atMs': 1797085126827, 'dir': 'in', 'teleportId': 1063, 'x': -0.5, 'y': -60, 'z': 2.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797085126827, 'dir': 'out', 'confirmId': 1063}]
            last moves: [{'atMs': 1797085141614, 'packet': 'position', 'x': 3.897, 'y': -60, 'z': 5.096, 'onGround': True, 'finite': True, 'dx': 0.01, 'dy': 0, 'dz': 0, 'gapMs': 50}, {'atMs': 1797085141665, 'packet': 'position', 'x': 3.903, 'y': -60, 'z': 5.096, 'onGround': True, 'finite': True, 'dx': 0.006, 'dy': 0, 'dz': 0, 'gapMs': 51}, {'atMs': 1797085141714, 'packet': 'position', 'x': 3.906, 'y': -60, 'z': 5.096, 'onGround': True, 'finite': True, 'dx': 0.003, 'dy': 0, 'dz': 0, 'gapMs': 49}, {'atMs': 1797085141864, 'packet': 'position', 'x': 4.108, 'y': -59.725, 'z': 5.18, 'onGround': False, 'finite': True, 'dx': 0.202, 'dy': 0.275, 'dz': 0.084, 'gapMs': 150}, {'atMs': 1797085141914, 'packet': 'position', 'x': 4.218, 'y': -59.534, 'z': 5.225, 'onGround': False, 'finite': True, 'dx': 0.11, 'dy': 0.191, 'dz': 0.045, 'gapMs': 50}]
         #3 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 406.5, 'y': -59, 'z': 406.5} now={'x': 406.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797085159122, 'dir': 'out', 'confirmId': 1189}]
[FAIL] T59-nonfinite-movement-never-teleported (113440ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
0/2 passed, 2 failed, 0 not run in 188.0s (engine=mysql)
  [real-client] 0/2 passed, 2 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[13:49:37 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:49:39 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1882ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:49:45 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[13:49:47 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@6e40a660]
[13:49:47 INFO]: [WorldEdit] Default configuration file written: config.yml
[13:49:47 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:49:47 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[13:49:53 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:49:54 INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[13:49:54 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[13:49:54 INFO]: [Chronicle] WorldEdit integration attached.
[13:49:54 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 587ms (backend=mysql, server-id=server-1, locale=en_US)
[13:52:07 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:52:10 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[13:53:40] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:06:45] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:07:01] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[14:07:21] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[14:08:31] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:08:46] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[14:22:31] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:22:32] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:22:33] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:22:36] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:22:38] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:22:39] [RCON Client /127.0.0.1 #606/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```


## Server-side disconnects and movement diagnostics

```
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:21:53] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:38] [Server thread/INFO]: TestBot lost connection: Server closed
[14:22:38] [Server thread/INFO]: TestBotB lost connection: Server closed
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
[14:44:03] [Server thread/WARN]: TestBot moved too quickly! 0.0,-26.748835837131104,-198.0
```
## Download provenance

```
pinned build 99 unavailable; falling back to latest stable
build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 13:49 .testserver/paper.jar
```

## Attempts per test (retries disclosed)

```
[PASS] T01-block-place-capture (5516ms)
[PASS] T02-block-break-capture (2607ms)
[PASS] T03-blockstate-fidelity (3412ms)
[PASS] T04-rollback-basic (9441ms)
[PASS] T05-restore-basic (6525ms)
[PASS] T07-conflict-skip-policy (10211ms)
[PASS] T52-conflict-skip-is-reported (16917ms)
[PASS] T08-container-transactions (6271ms)
[PASS] T09-lookup-filters (28ms)
[PASS] T10-undo-journal (15967ms)
[PASS] T11-sign-text (3495ms)
[PASS] T12-multiblock-door (3650ms)
[PASS] T13-integrity-verify (3061ms)
[PASS] T14-checkpoint-roundtrip (15924ms)
[PASS] T15-permission-separation (3276ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3596ms)
[PASS] T19-inventory-restore (2158ms)
[PASS] T21-multi-click-no-double-count (4176ms)
[PASS] T22-worldedit-integration (16928ms)
[PASS] T24-hash-chain-tamper-detection (9546ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2025ms)
[PASS] T28-crash-recovery (56273ms)
[PASS] T29-recovery-after-crash (16160ms)
[PASS] T32-undo-inventory-owner-not-requester (28289ms)
[PASS] T31-version-subcommand (69ms)
[PASS] T30-multiblock-partner-capture (14844ms)
[PASS] T57-interaction-ack-is-authoritative (24984ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47303ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57601ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35740ms)
[PASS] T36-concurrent-actors-attribution (32417ms)
[PASS] T37-perf-counters-reconcile (514ms)
[PASS] T38-shutdown-under-load-durability (57786ms)
[PASS] T39-db-unavailable-spill-and-replay (155588ms)
[PASS] T40-worker-exception-spill-and-replay (79495ms)
[PASS] T41-disk-full-fails-visibly (83378ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86168ms)
[PASS] T49-resume-after-crash (88777ms)
[PASS] T50-resume-idempotent (17101ms)
[PASS] T51-resume-refuses-conflict (84484ms)
[PASS] T53-unloaded-chunks-during-operation (81885ms)
[PASS] T54-concurrent-rollback-requests (51189ms)
[PASS] T55-api-flood-backpressure (139212ms)
[FAIL] T56-unsupported-recovery-is-refused (75977ms)
[FAIL] T59-nonfinite-movement-never-teleported (88214ms)
retrying failed tests: T56 T59
[FAIL] T56-unsupported-recovery-is-refused (74563ms)
[FAIL] T59-nonfinite-movement-never-teleported (113440ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 63,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T59-nonfinite-movement-never-teleported",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
