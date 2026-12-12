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
generated_at=2026-12-12T14:46:17Z
```
# Database end-to-end world evidence

Run: 48981747924  Commit: 76d1273ec21b8ba1de3fa48614ef8e03ef9d177d
Paper: 1.21 build 130
WorldEdit: 7.3.9 (vendored)\nEngine: MariaDB 11.4.14 (mariadb:11.4.14)

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5445ms)
[PASS] T02-block-break-capture (2627ms)
[PASS] T03-blockstate-fidelity (3345ms)
[PASS] T04-rollback-basic (9446ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (10171ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16891ms)
[PASS] T08-container-transactions (6272ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15921ms)
[PASS] T11-sign-text (3501ms)
[PASS] T12-multiblock-door (3480ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15909ms)
[PASS] T15-permission-separation (3271ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3579ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (4172ms)
[PASS] T22-worldedit-integration (16164ms)
[PASS] T24-hash-chain-tamper-detection (9538ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6052ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (55922ms)
[PASS] T29-recovery-after-crash (9817ms)
[PASS] T32-undo-inventory-owner-not-requester (21480ms)
[PASS] T31-version-subcommand (66ms)
[PASS] T30-multiblock-partner-capture (16045ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (24923ms)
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
[PASS] T58-dig-after-teleport-is-acknowledged (47201ms)
       [interaction] T33 minecraft:oak_stairs@340,-59,320: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -9.5, 'y': -60, 'z': 8.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797083739944, 'dir': 'in', 'teleportId': 135, 'x': 340.5, 'y': -59, 'z': 324.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083739944, 'dir': 'out', 'confirmId': 135}, {'atMs': 1797083743248, 'dir': 'in', 'teleportId': 136, 'x': 340.5, 'y': -59, 'z': 322.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083743248, 'dir': 'out', 'confirmId': 136}, {'atMs': 1797083750380, 'dir': 'in', 'teleportId': 137, 'x': -9.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797083750380, 'dir': 'out', 'confirmId': 137}]
            last moves: [{'atMs': 1797083753907, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1003}, {'atMs': 1797083754907, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797083755911, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1004}, {'atMs': 1797083756911, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}, {'atMs': 1797083757911, 'packet': 'position', 'x': -9.5, 'y': -60, 'z': 8.5, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 1000}]
         #2 client_ok=True server_ack=True signal=server block_change before=oak_stairs observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=3000 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 3001}]
            clientPos={'x': 340.5, 'y': -59, 'z': 322.5} now={'x': 340.5, 'y': -59, 'z': 322.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797083775820, 'dir': 'out', 'confirmId': 341}]
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (89756ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35681ms)
[PASS] T36-concurrent-actors-attribution (32413ms)
[PASS] T37-perf-counters-reconcile (503ms)
       queue depth at stop=0 peak=2949 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55454ms)
[PASS] T39-db-unavailable-spill-and-replay (152916ms)
[PASS] T40-worker-exception-spill-and-replay (77393ms)
[PASS] T41-disk-full-fails-visibly (82224ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84613ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (89094ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBot was slain by Spider']
[PASS] T50-resume-idempotent (17076ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #15 RESUME COMPLETED plan=27648 applied=27648 centre=True
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBot was slain by Zombie']
[PASS] T51-resume-refuses-conflict (79713ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75778ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (50595ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4108 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=4548 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=4548 overflow=0 in_flight=0
       [flood] 13824 blocks in 137.8s; peak=4548 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.919 us/event over 21578 samples
[PASS] T55-api-flood-backpressure (139643ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [t56] dropped-item records present: [(104723, 3, 4), (109652, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5511 seq=5511 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=109651 seq=105429 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 1 other skips', '[Chronicle]   item: 1', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 104723, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109652, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 104723 (x=-3 z=-5): []
       [refusal] first recovery later events at same x/z as 109652 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': -6.7, 'y': -61, 'z': -6.231126389684297} deaths=19 lastDeath={'atMs': 1797084867153, 'pos': {'x': 2.4608574630791233, 'y': -60, 'z': -14.753184459384547}}
[FAIL] T56-unsupported-recovery-is-refused (74746ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [interaction] T59 dig 1: 2 attempt(s)
         #1 client_ok=False server_ack=False signal=no server block_change packet before=stone observed=None server_removed=False err=no server block_change packet
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 9.5, 'y': -60, 'z': 7.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            NON-FINITE MOVE PACKETS (the only value set Paper kicks invalid_player_movement for): [{'atMs': 1797084900879, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084929289, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084930240, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084938961, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084950979, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}]
            teleport handshake: [{'atMs': 1797084930042, 'dir': 'in', 'teleportId': 390, 'x': 404.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797084930042, 'dir': 'out', 'confirmId': 390}, {'atMs': 1797084938862, 'dir': 'in', 'teleportId': 391, 'x': 405.5, 'y': -59, 'z': 406.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797084938862, 'dir': 'out', 'confirmId': 391}, {'atMs': 1797084949399, 'dir': 'in', 'teleportId': 392, 'x': 9.5, 'y': -60, 'z': 7.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797084949399, 'dir': 'out', 'confirmId': 392}]
            last moves: [{'atMs': 1797084950929, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1797084950979, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1797084951930, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797084952929, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1797084953939, 'packet': 'position', 'x': 9.5, 'y': -60, 'z': 7.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}]
         #2 client_ok=True server_ack=True signal=server block_change before=stone observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=7500 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
            clientPos={'x': 405.5, 'y': -59, 'z': 406.5} now={'x': 405.5, 'y': -59, 'z': 406.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797084978389, 'dir': 'out', 'confirmId': 788}]
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (118283ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
51/53 passed, 2 failed, 0 not run in 1584.8s (engine=mysql)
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
       [t56] dropped-item records present: [(109652, 4, -4), (109655, 3, 4), (109718, 3, 1), (109719, 3, 1), (109721, 3, 4), (109722, 3, 1), (109777, 3, 4), (109778, 3, 1), (109779, 3, 1), (109802, 3, 1), (109809, 3, 2), (109817, 3, 1), (109821, 3, 13), (109823, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5511 seq=5511 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=109651 seq=105429 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=109822 seq=105600 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=19 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=18 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=17 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=15 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
       [refusal] first recovery reply: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 0 to apply, 3 other skips', '[Chronicle]   item: 3', '[Chronicle] Records matched but none can be applied. Use #verbose to see why.']
       [refusal] first recovery selected records: [{'id': 109652, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}, {'id': 109655, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109718, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109719, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109721, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109722, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109777, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109778, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109779, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109802, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109809, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109817, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109821, 'category': 3, 'action': 3, 'reverted': 0, 'op': -1}, {'id': 109823, 'category': 3, 'action': 4, 'reverted': 0, 'op': -1}]
       [refusal] first recovery later events at same x/z as 109652 (x=72000 z=72002): [{'id': 109822, 'seq': 105600, 'category': 2, 'action': 4, 'reverted': 0, 'cause': 'click:left', 'actor': 'TestBotB', 'y': -59, 'z': 72002}, {'id': 109823, 'seq': 105601, 'category': 3, 'action': 4, 'reverted': 0, 'cause': 'drop', 'actor': 'TestBotB', 'y': -58, 'z': 72002}]
       [refusal] first recovery later events at same x/z as 109655 (x=72000 z=72006): []
       [refusal] first recovery later events at same x/z as 109718 (x=-7 z=-6): []
       [refusal] first recovery later events at same x/z as 109719 (x=-7 z=-5): [{'id': 109720, 'seq': 105498, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -62, 'z': -5}, {'id': 109780, 'seq': 105558, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#spider', 'y': -62, 'z': -5}]
       [refusal] first recovery later events at same x/z as 109721 (x=-5 z=-7): [{'id': 109771, 'seq': 105549, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -63, 'z': -7}]
       [refusal] first recovery later events at same x/z as 109722 (x=-4 z=-6): []
       [refusal] first recovery later events at same x/z as 109777 (x=-5 z=-4): [{'id': 109801, 'seq': 105579, 'category': 0, 'action': 2, 'reverted': 0, 'cause': 'spread', 'actor': '#growth', 'y': -63, 'z': -4}]
       [refusal] first recovery later events at same x/z as 109778 (x=-7 z=-4): [{'id': 109779, 'seq': 105557, 'category': 3, 'action': 3, 'reverted': 0, 'cause': 'pickup', 'actor': 'TestBotB', 'y': -61, 'z': -4}]
       [refusal] first recovery later events at same x/z as 109779 (x=-7 z=-4): []
       [refusal] first recovery later events at same x/z as 109802 (x=13 z=4): [{'id': 109804, 'seq': 105582, 'category': 4, 'action': 6, 'reverted': 0, 'cause': 'player-death:entity_attack', 'actor': '#zombie', 'y': -62, 'z': 4}]
       [refusal] first recovery later events at same x/z as 109809 (x=2 z=10): []
       [refusal] first recovery later events at same x/z as 109817 (x=2 z=-14): []
       [refusal] first recovery later events at same x/z as 109821 (x=9 z=-4): []
       [refusal] first recovery later events at same x/z as 109823 (x=72000 z=72002): []
       [refusal] first recovery no operation; client position: {'x': 72000.5, 'y': -59, 'z': 72002.5} deaths=30 lastDeath={'atMs': 1797084996048, 'pos': {'x': 3.337012183189943, 'y': -60, 'z': -12.263149255682958}}
[FAIL] T56-unsupported-recovery-is-refused (74266ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] non-finite values repaired this run: 0 (reported, not asserted to be non-zero)
       [t59] non-finite packets that could not be repaired: 0
[PASS] T59-nonfinite-movement-never-teleported (48103ms)
------------------------------------------------------------------------
1/2 passed, 1 failed, 0 not run in 122.4s (engine=mysql)
  [real-client] 1/2 passed, 1 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Plugin attachment

```
[13:49:29 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[13:49:31 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1835ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:49:37 INFO]: [WorldEdit] Loading server plugin WorldEdit v7.3.9+6959-7adf70b
[13:49:38 INFO]: Got request to register class com.sk89q.worldedit.bukkit.BukkitServerInterface with WorldEdit [com.sk89q.worldedit.extension.platform.PlatformManager@5c7945e5]
[13:49:38 INFO]: [WorldEdit] Default configuration file written: config.yml
[13:49:38 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:49:38 INFO]: [WorldEdit] Enabling WorldEdit v7.3.9+6959-7adf70b
[13:49:44 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:49:44 INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[13:49:44 INFO]: [Chronicle] Chronicle schema created at version 5 (MYSQL)
[13:49:44 INFO]: [Chronicle] WorldEdit integration attached.
[13:49:44 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 462ms (backend=mysql, server-id=server-1, locale=en_US)
[13:51:57 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:51:59 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Recovery / resume diagnostics

```
[13:53:27] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:06:42] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:06:59] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[14:07:20] [Server thread/INFO]: TestBot issued server command: /chronicle resume 14 #confirm
[14:08:23] [Server thread/WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[14:08:39] [Server thread/INFO]: TestBot issued server command: /chronicle resume 16 #confirm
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
[14:22:58] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:23:01] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:23:03] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:23:05] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:23:06] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: chronicle fault injection
Caused by: java.sql.BatchUpdateException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createBatchUpdateException(SQLError.java:214) ~[mysql-connector-j-8.4.0.jar:8.4.0]
Caused by: java.sql.SQLException: chronicle fault injection
	at com.mysql.cj.jdbc.exceptions.SQLError.createSQLException(SQLError.java:121) ~[mysql-connector-j-8.4.0.jar:8.4.0]
	at com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping.translateException(SQLExceptionsMapping.java:113) ~[mysql-connector-j-8.4.0.jar:8.4.0]
java.io.IOException: No space left on device
	Suppressed: java.io.IOException: No space left on device
		Suppressed: java.io.IOException: No space left on device
[14:23:10] [RCON Client /127.0.0.1 #608/WARN]: Unexpected exception while parsing console command "list"
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:45:49] [Server thread/WARN]: TestBot moved too quickly! 394.0,41.0,602.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
```


## Server-side disconnects and movement diagnostics

```
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:22:23] [Server thread/WARN]: TestBot moved too quickly! 30654.0,1.0,686.0
[14:23:09] [Server thread/INFO]: TestBot lost connection: Server closed
[14:23:09] [Server thread/INFO]: TestBotB lost connection: Server closed
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:44:15] [Server thread/WARN]: TestBotB moved too quickly! 72000.24105983373,1.0,72001.28569982195
[14:45:49] [Server thread/WARN]: TestBot moved too quickly! 394.0,41.0,602.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
[14:45:50] [Server thread/WARN]: TestBot moved too quickly! 0.0,-30.33293275542409,-198.0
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
[PASS] T01-block-place-capture (5445ms)
[PASS] T02-block-break-capture (2627ms)
[PASS] T03-blockstate-fidelity (3345ms)
[PASS] T04-rollback-basic (9446ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (10171ms)
[PASS] T52-conflict-skip-is-reported (16891ms)
[PASS] T08-container-transactions (6272ms)
[PASS] T09-lookup-filters (26ms)
[PASS] T10-undo-journal (15921ms)
[PASS] T11-sign-text (3501ms)
[PASS] T12-multiblock-door (3480ms)
[PASS] T13-integrity-verify (3051ms)
[PASS] T14-checkpoint-roundtrip (15909ms)
[PASS] T15-permission-separation (3271ms)
[PASS] T16-dashboard-security (21ms)
[PASS] T17-i18n-completeness (25ms)
[PASS] T18-italian-locale-live (3579ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (4172ms)
[PASS] T22-worldedit-integration (16164ms)
[PASS] T24-hash-chain-tamper-detection (9538ms)
[PASS] T25-overwrite-permission-gate (3773ms)
[PASS] T26-purge-safety (6052ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (55922ms)
[PASS] T29-recovery-after-crash (9817ms)
[PASS] T32-undo-inventory-owner-not-requester (21480ms)
[PASS] T31-version-subcommand (66ms)
[PASS] T30-multiblock-partner-capture (16045ms)
[PASS] T57-interaction-ack-is-authoritative (24923ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47201ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (89756ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35681ms)
[PASS] T36-concurrent-actors-attribution (32413ms)
[PASS] T37-perf-counters-reconcile (503ms)
[PASS] T38-shutdown-under-load-durability (55454ms)
[PASS] T39-db-unavailable-spill-and-replay (152916ms)
[PASS] T40-worker-exception-spill-and-replay (77393ms)
[PASS] T41-disk-full-fails-visibly (82224ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84613ms)
[PASS] T49-resume-after-crash (89094ms)
[PASS] T50-resume-idempotent (17076ms)
[PASS] T51-resume-refuses-conflict (79713ms)
[PASS] T53-unloaded-chunks-during-operation (75778ms)
[PASS] T54-concurrent-rollback-requests (50595ms)
[PASS] T55-api-flood-backpressure (139643ms)
[FAIL] T56-unsupported-recovery-is-refused (74746ms)
[FAIL] T59-nonfinite-movement-never-teleported (118283ms)
retrying failed tests: T56 T59
[FAIL] T56-unsupported-recovery-is-refused (74266ms)
[PASS] T59-nonfinite-movement-never-teleported (48103ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 67,
  "failed": [
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T58-dig-after-teleport-is-acknowledged#run1",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported#run2"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
