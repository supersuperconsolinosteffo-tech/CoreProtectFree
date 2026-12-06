# Real-server integration evidence

Run: 47700878440  Commit: 841c10eaf620e0d12c975d9d4294c07f732d882d
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6624ms)
[PASS] T02-block-break-capture (2684ms)
[PASS] T03-blockstate-fidelity (3437ms)
[PASS] T04-rollback-basic (9440ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (10196ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (16979ms)
[PASS] T08-container-transactions (6265ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (15967ms)
[PASS] T11-sign-text (3496ms)
[PASS] T12-multiblock-door (3551ms)
[PASS] T13-integrity-verify (3062ms)
[PASS] T14-checkpoint-roundtrip (15936ms)
[PASS] T15-permission-separation (3288ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3607ms)
[PASS] T19-inventory-restore (2158ms)
[PASS] T21-multi-click-no-double-count (4193ms)
[PASS] T22-worldedit-integration (16702ms)
[PASS] T24-hash-chain-tamper-detection (9553ms)
[PASS] T25-overwrite-permission-gate (3785ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (61386ms)
[PASS] T29-recovery-after-crash (17195ms)
[PASS] T32-undo-inventory-owner-not-requester (25520ms)
[PASS] T31-version-subcommand (81ms)
[PASS] T30-multiblock-partner-capture (15157ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=None
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (33896ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 55, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'clientOnGround': True, 'clientPos': {'x': 312.5, 'y': -59, 'z': 314.5}, 'gameMode': 'survival', 'held': None, 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 6456}], 'elapsedMs': 15001, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1796591374629, 'packet': 'position', 'x': 305.128, 'y': -59.639, 'z': 307.13, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591374679, 'packet': 'position', 'x': 305.141, 'y': -59.364, 'z': 306.912, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591374728, 'packet': 'position', 'x': 305.153, 'y': -59.173, 'z': 306.714, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591374778, 'packet': 'position', 'x': 305.164, 'y': -59.064, 'z': 306.533, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591374829, 'packet': 'position', 'x': 305.174, 'y': -59.035, 'z': 306.369, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591374878, 'packet': 'position', 'x': 305.183, 'y': -59.086, 'z': 306.219, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591374929, 'packet': 'position', 'x': 305.191, 'y': -59.214, 'z': 306.083, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591374979, 'packet': 'position', 'x': 305.198, 'y': -59.418, 'z': 305.96, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591375028, 'packet': 'position', 'x': 305.205, 'y': -59.696, 'z': 305.847, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591375079, 'packet': 'position', 'x': 305.211, 'y': -60, 'z': 305.744, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591375130, 'packet': 'position', 'x': 305.217, 'y': -60, 'z': 305.651, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591375180, 'packet': 'position', 'x': 305.22, 'y': -60, 'z': 305.6, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591375230, 'packet': 'position', 'x': 305.22, 'y': -60, 'z': 305.572, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591375281, 'packet': 'position', 'x': 305.22, 'y': -60, 'z': 305.557, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591375330, 'packet': 'position', 'x': 305.22, 'y': -60, 'z': 305.549, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591375380, 'packet': 'position', 'x': 305.22, 'y': -60, 'z': 305.544, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591377002, 'packet': 'position_look', 'x': -4.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591377033, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796591377084, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591378034, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591379035, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591380040, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591381042, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591382042, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796591383044, 'packet': 'position', 'x': -4.5, 'y': -60, 'z': 8.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1796591293442, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591302919, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591318847, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591335366, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591336570, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591343630, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591350331, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591357954, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591368170, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796591377084, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796591350320, 'dir': 'in', 'teleportId': 34, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591350320, 'dir': 'out', 'confirmId': 34}, {'atMs': 1796591350320, 'dir': 'in', 'teleportId': 35, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591350320, 'dir': 'out', 'confirmId': 35}, {'atMs': 1796591356381, 'dir': 'in', 'teleportId': 36, 'x': 5.5, 'y': -60, 'z': -9.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591356382, 'dir': 'out', 'confirmId': 36}, {'atMs': 1796591367988, 'dir': 'in', 'teleportId': 37, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591367988, 'dir': 'out', 'confirmId': 37}, {'atMs': 1796591367991, 'dir': 'in', 'teleportId': 38, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591367991, 'dir': 'out', 'confirmId': 38}, {'atMs': 1796591367991, 'dir': 'in', 'teleportId': 39, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591367991, 'dir': 'out', 'confirmId': 39}, {'atMs': 1796591367992, 'dir': 'in', 'teleportId': 40, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591367992, 'dir': 'out', 'confirmId': 40}, {'atMs': 1796591367992, 'dir': 'in', 'teleportId': 41, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591367992, 'dir': 'out', 'confirmId': 41}, {'atMs': 1796591367992, 'dir': 'in', 'teleportId': 42, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591367992, 'dir': 'out', 'confirmId': 42}, {'atMs': 1796591375502, 'dir': 'in', 'teleportId': 43, 'x': -4.5, 'y': -60, 'z': 8.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796591375502, 'dir': 'out', 'confirmId': 43}], 'nanDrops': 0, 'nanUnrepairable': 0}, 'error': 'Digging aborted'}
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7502}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47578ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58606ms)
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35702ms)
[PASS] T36-concurrent-actors-attribution (32431ms)
[PASS] T37-perf-counters-reconcile (547ms)
       queue depth at stop=0 peak=1905 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60181ms)
[PASS] T39-db-unavailable-spill-and-replay (160068ms)
[PASS] T40-worker-exception-spill-and-replay (84369ms)
[PASS] T41-disk-full-fails-visibly (88327ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89054ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32516, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14336/27648 processed, 14336 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (89242ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17101ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87812 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (83497ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76102ms)
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (52968ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3355 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3856 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3856 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.4s; peak=3856 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.498 us/event over 21565 samples
[PASS] T55-api-flood-backpressure (139668ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 302}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 33, 'ok': True, 'ms': 301}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 37, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (51109ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=False non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (159808ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 1
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1635.3s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T56 T57 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative (32498ms)
       an applied dig must carry the server's block-change acknowledgement: {'id': 178, 'ok': False, 'ack': False, 'before': 'stone', 'observed': None, 'signal': 'no server block_change packet', 'digError': 'Digging aborted', 'trace': {'target': {'x': 312, 'y': -59, 'z': 312}, 'clientOnGround': True, 'clientPos': {'x': 312.5, 'y': -59, 'z': 314.5}, 'gameMode': 'survival', 'held': None, 'eyeInWater': False, 'computedDigMs': 7500, 'packets': [{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 1, 'atMs': 3011}], 'elapsedMs': 15000, 'serverAck': False, 'serverObserved': None, 'recentMoves': [{'atMs': 1796592730247, 'packet': 'position', 'x': 312.26, 'y': -58.534, 'z': 314.262, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592730297, 'packet': 'position', 'x': 312.183, 'y': -58.425, 'z': 314.186, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592730346, 'packet': 'position', 'x': 312.113, 'y': -58.396, 'z': 314.117, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592730396, 'packet': 'position', 'x': 312.049, 'y': -58.447, 'z': 314.053, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592730446, 'packet': 'position', 'x': 311.991, 'y': -58.575, 'z': 313.996, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592730497, 'packet': 'position', 'x': 311.938, 'y': -58.779, 'z': 313.944, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592730547, 'packet': 'position', 'x': 311.89, 'y': -59, 'z': 313.896, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592730597, 'packet': 'position', 'x': 311.846, 'y': -59, 'z': 313.853, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592730646, 'packet': 'position', 'x': 311.822, 'y': -59, 'z': 313.829, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592730696, 'packet': 'position', 'x': 311.809, 'y': -59, 'z': 313.816, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592730746, 'packet': 'position', 'x': 311.802, 'y': -59, 'z': 313.809, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592730797, 'packet': 'position', 'x': 311.798, 'y': -59, 'z': 313.805, 'yaw': 180, 'pitch': 29.25, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592732621, 'packet': 'position_look', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592732648, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': False, 'hasPos': True}, {'atMs': 1796592732698, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592733650, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592734652, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592735654, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592736654, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592737658, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592738659, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592739663, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592740663, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592741667, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}, {'atMs': 1796592742667, 'packet': 'position', 'x': 6.5, 'y': -60, 'z': -1.5, 'yaw': 0, 'pitch': 0, 'finite': True, 'onGround': True, 'hasPos': True}], 'nonFiniteMoves': [{'atMs': 1796592690760, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592702078, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592711016, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592727142, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}, {'atMs': 1796592732698, 'packet': 'flying', 'finite': False, 'onGround': True, 'hasPos': False}], 'teleports': [{'atMs': 1796592710777, 'dir': 'in', 'teleportId': 697, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592710777, 'dir': 'out', 'confirmId': 697}, {'atMs': 1796592710777, 'dir': 'in', 'teleportId': 698, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592710777, 'dir': 'out', 'confirmId': 698}, {'atMs': 1796592710777, 'dir': 'in', 'teleportId': 699, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592710777, 'dir': 'out', 'confirmId': 699}, {'atMs': 1796592710778, 'dir': 'in', 'teleportId': 700, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592710778, 'dir': 'out', 'confirmId': 700}, {'atMs': 1796592710778, 'dir': 'in', 'teleportId': 701, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592710778, 'dir': 'out', 'confirmId': 701}, {'atMs': 1796592710778, 'dir': 'in', 'teleportId': 702, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592710778, 'dir': 'out', 'confirmId': 702}, {'atMs': 1796592710779, 'dir': 'in', 'teleportId': 703, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592710779, 'dir': 'out', 'confirmId': 703}, {'atMs': 1796592710779, 'dir': 'in', 'teleportId': 704, 'x': 316.5, 'y': -59, 'z': 318.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592710779, 'dir': 'out', 'confirmId': 704}, {'atMs': 1796592727053, 'dir': 'in', 'teleportId': 705, 'x': 312.5, 'y': -59, 'z': 314.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592727053, 'dir': 'out', 'confirmId': 705}, {'atMs': 1796592731121, 'dir': 'in', 'teleportId': 706, 'x': 6.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1796592731121, 'dir': 'out', 'confirmId': 706}], 'nanDrops': 0, 'nanUnrepairable': 0}, 'error': 'Digging aborted'}
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 49, 'ok': True, 'ms': 301}
       [fixture] give reply=['Gave 4 [Amethyst Shard] to TestBotB', 'TestBotB was slain by Zombie'] held=0
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 56, 'ok': True, 'ms': 301}
[FAIL] T56-unsupported-recovery-is-refused (35244ms)
       the fixture must produce real dropped-item entities beside the chest; a deposit is a container event and cannot be the item record this test restores
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (87785ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
0/3 passed, 3 failed, 0 not run in 155.5s (engine=sqlite)
  [real-client] 0/3 passed, 3 failed, 0 not run
    failed: T57-interaction-ack-is-authoritative T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-06T21_03_33_568Z-debug-0.log
npm warn EBADENGINE Unsupported engine {
npm warn EBADENGINE   package: 'mineflayer@4.39.0',
npm warn EBADENGINE   required: { node: '>=22' },
npm warn EBADENGINE   current: { node: 'v20.20.2', npm: '10.8.2' }
npm warn EBADENGINE }
npm warn EBADENGINE Unsupported engine {
npm warn EBADENGINE   package: 'minecraft-protocol@1.68.0',
npm warn EBADENGINE   required: { node: '>=22' },
npm warn EBADENGINE   current: { node: 'v20.20.2', npm: '10.8.2' }
npm warn EBADENGINE }
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 91 packages in 5s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  6 21:03 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[21:03:51 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[21:03:54 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2206ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:04:04 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:04:13 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:04:13 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:04:13 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[21:04:13 INFO]: [Chronicle] WorldEdit integration attached.
[21:04:13 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 408ms (backend=sqlite, server-id=server-1, locale=en_US)
[21:06:22 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:06:25 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[21:53:46 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 254 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[21:54:07 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[21:54:07 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[21:54:13 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[21:54:25 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[21:54:25 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:54:45 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:54:50 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:54:50 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:54:50 INFO]: [Chronicle] [Chronicle] replayed 260 spilled records; archive kept at overflow.spill.replayed-1796594090610
[21:54:50 INFO]: [Chronicle] Recovered 260 records from the overflow spill file.
[21:54:50 INFO]: [Chronicle] WorldEdit integration attached.
[21:54:50 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 526ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[21:54:50] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 260 spilled records; archive kept at overflow.spill.replayed-1796594090610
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
@@{"id":169,"ok":true,"pos":{"x":-5.233600660594976,"y":-60,"z":10.342122414398911},"health":15.333334922790527,"food":20}
@@{"id":170,"ok":true,"pos":{"x":-5.233600660594976,"y":-60,"z":10.342122414398911},"health":15.333334922790527,"food":20}
@@{"id":171,"ok":true,"pos":{"x":-5.233600660594976,"y":-60,"z":10.342122414398911},"health":15.333334922790527,"food":20}
@@{"id":172,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":-5.233600660594976,"y":-60,"z":10.342122414398911},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":173,"ok":false,"error":"no block"}
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBot was slain by Zombie
@@{"id":174,"ok":true,"count":0,"moves":[],"now":{"x":-7.5,"y":-60,"z":-6.5,"onGround":false,"velocity":{"x":0,"y":0,"z":0}},"teleports":[{"atMs":1796594257571,"dir":"out","confirmId":43}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":175,"ok":true,"count":123,"moves":[{"atMs":1796594254789,"packet":"position","x":-3.254,"y":-59.447,"z":7.515,"onGround":false,"finite":true,"dx":0.036,"dy":-0.051,"dz":-0.083,"gapMs":51},{"atMs":1796594254839,"packet":"position","x":-3.222,"y":-59.575,"z":7.44,"onGround":false,"finite":true,"dx":0.032,"dy":-0.128,"dz":-0.075,"gapMs":50},{"atMs":1796594254888,"packet":"position","x":-3.193,"y":-59.779,"z":7.371,"onGround":false,"finite":true,"dx":0.029,"dy":-0.204,"dz":-0.069,"gapMs":49},{"atMs":1796594254939,"packet":"position","x":-3.166,"y":-60,"z":7.309,"onGround":true,"finite":true,"dx":0.027,"dy":-0.221,"dz":-0.062,"gapMs":51},{"atMs":1796594254989,"packet":"position","x":-3.142,"y":-60,"z":7.253,"onGround":true,"finite":true,"dx":0.024,"dy":0,"dz":-0.056,"gapMs":50},{"atMs":1796594255039,"packet":"position","x":-3.129,"y":-60,"z":7.222,"onGround":true,"finite":true,"dx":0.013,"dy":0,"dz":-0.031,"gapMs":50},{"atMs":1796594255089,"packet":"position","x":-3.122,"y":-60,"z":7.205,"onGround":true,"finite":true,"dx":0.007,"dy":0,"dz":-0.017,"gapMs":50},{"atMs":1796594255138,"packet":"position","x":-3.118,"y":-60,"z":7.196,"onGround":true,"finite":true,"dx":0.004,"dy":0,"dz":-0.009,"gapMs":49},{"atMs":1796594255188,"packet":"position","x":-3.118,"y":-60,"z":7.19,"onGround":true,"finite":true,"dx":0,"dy":0,"dz":-0.006,"gapMs":50},{"atMs":1796594255740,"packet":"position","x":-3.026,"y":-59.725,"z":6.992,"onGround":false,"finite":true,"dx":0.092,"dy":0.275,"dz":-0.198,"gapMs":552},{"atMs":1796594255789,"packet":"position","x":-2.977,"y":-59.534,"z":6.884,"onGround":false,"finite":true,"dx":0.049,"dy":0.191,"dz":-0.108,"gapMs":49},{"atMs":1796594255840,"packet":"position","x":-2.931,"y":-59.425,"z":6.785,"onGround":false,"finite":true,"dx":0.046,"dy":0.109,"dz":-0.099,"gapMs":51},{"atMs":1796594255889,"packet":"position","x":-2.89,"y":-59.396,"z":6.696,"onGround":false,"finite":true,"dx":0.041,"dy":0.029,"dz":-0.089,"gapMs":49},{"atMs":1796594255940,"packet":"position","x":-2.853,"y":-59.447,"z":6.614,"onGround":false,"finite":true,"dx":0.037,"dy":-0.051,"dz":-0.082,"gapMs":51},{"atMs":1796594255990,"packet":"position","x":-2.819,"y":-59.575,"z":6.54,"onGround":false,"finite":true,"dx":0.034,"dy":-0.128,"dz":-0.074,"gapMs":50},{"atMs":1796594256040,"packet":"position","x":-2.788,"y":-59.779,"z":6.472,"onGround":false,"finite":true,"dx":0.031,"dy":-0.204,"dz":-0.068,"gapMs":50},{"atMs":1796594256090,"packet":"position","x":-2.759,"y":-60,"z":6.411,"onGround":true,"finite":true,"dx":0.029,"dy":-0.221,"dz":-0.061,"gapMs":50},{"atMs":1796594256140,"packet":"position","x":-2.734,"y":-60,"z":6.355,"onGround":true,"finite":true,"dx":0.025,"dy":0,"dz":-0.056,"gapMs":50},{"atMs":1796594256189,"packet":"position","x":-2.72,"y":-60,"z":6.324,"onGround":true,"finite":true,"dx":0.014,"dy":0,"dz":-0.031,"gapMs":49},{"atMs":1796594256240,"packet":"position","x":-2.712,"y":-60,"z":6.307,"onGround":true,"finite":true,"dx":0.008,"dy":0,"dz":-0.017,"gapMs":51},{"atMs":1796594256290,"packet":"position","x":-2.708,"y":-60,"z":6.298,"onGround":true,"finite":true,"dx":0.004,"dy":0,"dz":-0.009,"gapMs":50},{"atMs":1796594256339,"packet":"position","x":-2.708,"y":-60,"z":6.293,"onGround":true,"finite":true,"dx":0,"dy":0,"dz":-0.005,"gapMs":49},{"atMs":1796594256590,"packet":"position","x":-2.697,"y":-59.725,"z":6.075,"onGround":false,"finite":true,"dx":0.011,"dy":0.275,"dz":-0.218,"gapMs":251},{"atMs":1796594256640,"packet":"position","x":-2.691,"y":-59.534,"z":5.956,"onGround":false,"finite":true,"dx":0.006,"dy":0.191,"dz":-0.119,"gapMs":50},{"atMs":1796594256689,"packet":"position","x":-2.685,"y":-59.425,"z":5.848,"onGround":false,"finite":true,"dx":0.006,"dy":0.109,"dz":-0.108,"gapMs":49},{"atMs":1796594256740,"packet":"position","x":-2.68,"y":-59.396,"z":5.749,"onGround":false,"finite":true,"dx":0.005,"dy":0.029,"dz":-0.099,"gapMs":51},{"atMs":1796594256789,"packet":"position","x":-2.675,"y":-59.447,"z":5.66,"onGround":false,"finite":true,"dx":0.005,"dy":-0.051,"dz":-0.089,"gapMs":49},{"atMs":1796594256839,"packet":"position","x":-2.671,"y":-59.575,"z":5.578,"onGround":false,"finite":true,"dx":0.004,"dy":-0.128,"dz":-0.082,"gapMs":50},{"atMs":1796594256890,"packet":"position","x":-2.667,"y":-59.779,"z":5.504,"onGround":false,"finite":true,"dx":0.004,"dy":-0.204,"dz":-0.074,"gapMs":51},{"atMs":1796594256939,"packet":"position","x":-2.664,"y":-60.057,"z":5.436,"onGround":false,"finite":true,"dx":0.003,"dy":-0.278,"dz":-0.068,"gapMs":49},{"atMs":1796594256989,"packet":"position","x":-2.661,"y":-60.408,"z":5.375,"onGround":false,"finite":true,"dx":0.003,"dy":-0.351,"dz":-0.061,"gapMs":50},{"atMs":1796594257040,"packet":"position","x":-2.661,"y":-60.83,"z":5.319,"onGround":false,"finite":true,"dx":0,"dy":-0.422,"dz":-0.056,"gapMs":51},{"atMs":1796594257089,"packet":"position","x":-2.661,"y":-61.322,"z":5.268,"onGround":false,"finite":true,"dx":0,"dy":-0.492,"dz":-0.051,"gapMs":49},{"atMs":1796594257139,"packet":"position","x":-2.661,"y":-61.883,"z":5.221,"onGround":false,"finite":true,"dx":0,"dy":-0.561,"dz":-0.047,"gapMs":50},{"atMs":1796594257190,"packet":"position","x":-2.661,"y":-62,"z":5.179,"onGround":true,"finite":true,"dx":0,"dy":-0.117,"dz":-0.042,"gapMs":51},{"atMs":1796594257241,"packet":"position","x":-2.661,"y":-62,"z":5.141,"onGround":true,"finite":true,"dx":0,"dy":0,"dz":-0.038,"gapMs":51},{"atMs":1796594257291,"packet":"position","x":-2.661,"y":-62,"z":5.12,"onGround":true,"finite":true,"dx":0,"dy":0,"dz":-0.021,"gapMs":50},{"atMs":1796594257341,"packet":"position","x":-2.661,"y":-62,"z":5.108,"onGround":true,"finite":true,"dx":0,"dy":0,"dz":-0.012,"gapMs":50},{"atMs":1796594257391,"packet":"position","x":-2.661,"y":-62,"z":5.102,"onGround":true,"finite":true,"dx":0,"dy":0,"dz":-0.006,"gapMs":50},{"atMs":1796594257442,"packet":"position","x":-2.661,"y":-62,"z":5.099,"onGround":true,"finite":true,"dx":0,"dy":0,"dz":-0.003,"gapMs":51}],"now":{"x":-7.5,"y":-60,"z":-6.5,"onGround":false,"velocity":{"x":0,"y":0,"z":0}},"teleports":[{"atMs":1796594190559,"dir":"in","teleportId":24,"x":404.5,"y":-59,"z":406.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594190559,"dir":"out","confirmId":24},{"atMs":1796594190559,"dir":"in","teleportId":25,"x":404.5,"y":-59,"z":406.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594190559,"dir":"out","confirmId":25},{"atMs":1796594190560,"dir":"in","teleportId":26,"x":404.5,"y":-59,"z":406.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594190560,"dir":"out","confirmId":26},{"atMs":1796594190560,"dir":"in","teleportId":27,"x":404.5,"y":-59,"z":406.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594190560,"dir":"out","confirmId":27},{"atMs":1796594190561,"dir":"in","teleportId":28,"x":404.5,"y":-59,"z":406.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594190561,"dir":"out","confirmId":28},{"atMs":1796594191280,"dir":"in","teleportId":29,"x":404.5,"y":-59,"z":406.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594191280,"dir":"out","confirmId":29},{"atMs":1796594200146,"dir":"in","teleportId":30,"x":405.5,"y":-59,"z":406.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594200146,"dir":"out","confirmId":30},{"atMs":1796594209803,"dir":"in","teleportId":31,"x":406.5,"y":-59,"z":406.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594209803,"dir":"out","confirmId":31},{"atMs":1796594211928,"dir":"in","teleportId":32,"x":-3.5,"y":-62,"z":3.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594211928,"dir":"out","confirmId":32},{"atMs":1796594241553,"dir":"in","teleportId":33,"x":406.5,"y":-19,"z":604.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594241553,"dir":"out","confirmId":33},{"atMs":1796594241558,"dir":"in","teleportId":34,"x":406.5,"y":-19,"z":604.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594241558,"dir":"out","confirmId":34},{"atMs":1796594241559,"dir":"in","teleportId":35,"x":406.5,"y":-19,"z":604.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594241559,"dir":"out","confirmId":35},{"atMs":1796594241559,"dir":"in","teleportId":36,"x":406.5,"y":-19,"z":604.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594241559,"dir":"out","confirmId":36},{"atMs":1796594241560,"dir":"in","teleportId":37,"x":406.5,"y":-19,"z":604.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594241560,"dir":"out","confirmId":37},{"atMs":1796594241560,"dir":"in","teleportId":38,"x":406.5,"y":-19,"z":604.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594241560,"dir":"out","confirmId":38},{"atMs":1796594241561,"dir":"in","teleportId":39,"x":406.5,"y":-19,"z":604.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594241561,"dir":"out","confirmId":39},{"atMs":1796594242709,"dir":"in","teleportId":40,"x":406.5,"y":-59,"z":406.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594242709,"dir":"out","confirmId":40},{"atMs":1796594242712,"dir":"in","teleportId":41,"x":406.5,"y":-59,"z":406.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594242712,"dir":"out","confirmId":41},{"atMs":1796594243019,"dir":"in","teleportId":42,"x":-4.5,"y":-60,"z":7.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594243019,"dir":"out","confirmId":42},{"atMs":1796594257571,"dir":"in","teleportId":43,"x":-7.5,"y":-60,"z":-6.5,"flags":true,"relative":[false,false,false]},{"atMs":1796594257571,"dir":"out","confirmId":43}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT Teleported TestBot to 406.500000, -19.000000, 604.500000
@@{"id":176,"ok":true,"pos":{"x":406.5,"y":-21.694561548248785,"z":604.5}}
@@{"id":177,"ok":true,"name":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":178,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":179,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":9.833333015441895,"food":20}
@@{"id":180,"ok":true,"name":"stone"}
@@{"id":181,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT TestBotB was blown up by Creeper
@@{"id":182,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":null,"eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7500}],"elapsedMs":7528,"serverAck":true,"serverObserved":"air"}}
@@{"id":183,"ok":true,"count":0,"moves":[],"now":{"x":406.5,"y":-59,"z":406.5,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1796594275661,"dir":"out","confirmId":205}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":184,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":406.5,"y":-59,"z":406.5},"yaw":1.9539925233402755e-13,"pitch":-0.5105088062083096,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":185,"ok":true,"ready":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
--- .testbot/bot-25581.out ---
@@{"id":21,"ok":true,"ready":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
[bot] CHAT TestBot was slain by Zombie Villager
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
[bot] CHAT TestBot was doomed to fall by Zombie
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBotB was slain by Zombie
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
[bot] CHAT TestBotB was blown up by Creeper
```

## Player connections (server view)

```
[21:54:52] [Server thread/INFO]: TestBot joined the game
[21:54:52] [Server thread/INFO]: TestBot[/127.0.0.1:37888] logged in with entity id 215 at ([world]32000.5, -60.0, 1010.5)
[21:54:57] [Server thread/INFO]: TestBotB joined the game
[21:54:57] [Server thread/INFO]: TestBotB[/127.0.0.1:37896] logged in with entity id 267 at ([world]-7.5, -60.0, -7.5)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
[PASS] T30-multiblock-partner-capture#run1 (15190ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
[FAIL] T57-interaction-ack-is-authoritative#run1 (55600ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run1 (47612ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (57910ms)
[PASS] T41-disk-full-fails-visibly#run1 (87399ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (93007ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (50940ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (48420ms)
[PASS] T30-multiblock-partner-capture#run2 (14946ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (25050ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run2 (87551ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (58211ms)
[PASS] T41-disk-full-fails-visibly#run2 (87949ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (89741ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (50868ms)
[PASS] T59-nonfinite-movement-never-teleported#run2 (48884ms)
[PASS] T30-multiblock-partner-capture#run3 (15710ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run3 (25039ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run3 (47549ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run3 (57868ms)
[PASS] T41-disk-full-fails-visibly#run3 (87349ms)
[FAIL] T42-sequence-monotonic-across-spill-replay#run3 (99379ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (50831ms)
[FAIL] T59-nonfinite-movement-never-teleported#run3 (114987ms)
17/24 passed, 7 failed, 0 not run in 1418.0s (engine=sqlite)
  [real-client] 17/24 passed, 7 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6624ms)
[PASS] T02-block-break-capture (2684ms)
[PASS] T03-blockstate-fidelity (3437ms)
[PASS] T04-rollback-basic (9440ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (10196ms)
[PASS] T52-conflict-skip-is-reported (16979ms)
[PASS] T08-container-transactions (6265ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (15967ms)
[PASS] T11-sign-text (3496ms)
[PASS] T12-multiblock-door (3551ms)
[PASS] T13-integrity-verify (3062ms)
[PASS] T14-checkpoint-roundtrip (15936ms)
[PASS] T15-permission-separation (3288ms)
[PASS] T16-dashboard-security (29ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3607ms)
[PASS] T19-inventory-restore (2158ms)
[PASS] T21-multi-click-no-double-count (4193ms)
[PASS] T22-worldedit-integration (16702ms)
[PASS] T24-hash-chain-tamper-detection (9553ms)
[PASS] T25-overwrite-permission-gate (3785ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (61386ms)
[PASS] T29-recovery-after-crash (17195ms)
[PASS] T32-undo-inventory-owner-not-requester (25520ms)
[PASS] T31-version-subcommand (81ms)
[PASS] T30-multiblock-partner-capture (15157ms)
[FAIL] T57-interaction-ack-is-authoritative (33896ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47578ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58606ms)
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35702ms)
[PASS] T36-concurrent-actors-attribution (32431ms)
[PASS] T37-perf-counters-reconcile (547ms)
[PASS] T38-shutdown-under-load-durability (60181ms)
[PASS] T39-db-unavailable-spill-and-replay (160068ms)
[PASS] T40-worker-exception-spill-and-replay (84369ms)
[PASS] T41-disk-full-fails-visibly (88327ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89054ms)
[PASS] T49-resume-after-crash (89242ms)
[PASS] T50-resume-idempotent (17101ms)
[PASS] T51-resume-refuses-conflict (83497ms)
[PASS] T53-unloaded-chunks-during-operation (76102ms)
[PASS] T54-concurrent-rollback-requests (52968ms)
[PASS] T55-api-flood-backpressure (139668ms)
[FAIL] T56-unsupported-recovery-is-refused (51109ms)
[FAIL] T59-nonfinite-movement-never-teleported (159808ms)
retrying failed tests: T56 T57 T59
[FAIL] T57-interaction-ack-is-authoritative (32498ms)
[FAIL] T56-unsupported-recovery-is-refused (35244ms)
[FAIL] T59-nonfinite-movement-never-teleported (87785ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 64,
  "failed": [
    "T42-sequence-monotonic-across-spill-replay#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative",
    "T57-interaction-ack-is-authoritative#run1",
    "T58-dig-after-teleport-is-acknowledged#run2",
    "T59-nonfinite-movement-never-teleported",
    "T59-nonfinite-movement-never-teleported#run3"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
