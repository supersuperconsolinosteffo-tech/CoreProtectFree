## Provenance

```
commit=2e2beee1caf64e4f7a670242127f4c7ca4bcd3e2
run_id=48970149170
workflow=Integration
engine=sqlite
engine_version=not recorded by this workflow
category=both
retries=separately reported (first attempts and retries are never merged)
first_attempts=see the attempt list and per-test retry markers in this file
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
generated_at=2026-12-12T12:45:14Z
```
# Real-server integration evidence

Run: 48970149170  Commit: 2e2beee1caf64e4f7a670242127f4c7ca4bcd3e2
Paper: 1.21 build 130

```
Chronicle real-server suite: 50 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (5598ms)
[PASS] T02-block-break-capture (2693ms)
[PASS] T03-blockstate-fidelity (3423ms)
[PASS] T04-rollback-basic (9475ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (10206ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (17947ms)
[PASS] T08-container-transactions (6274ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15962ms)
[PASS] T11-sign-text (3516ms)
[PASS] T12-multiblock-door (3529ms)
[PASS] T13-integrity-verify (3060ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3604ms)
[PASS] T19-inventory-restore (2160ms)
[PASS] T21-multi-click-no-double-count (4199ms)
[PASS] T22-worldedit-integration (16208ms)
[PASS] T24-hash-chain-tamper-detection (9549ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6059ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (57000ms)
[PASS] T29-recovery-after-crash (16147ms)
[PASS] T32-undo-inventory-owner-not-requester (27783ms)
[PASS] T31-version-subcommand (85ms)
[FAIL] T30-multiblock-partner-capture (23185ms)
       lower half restored
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative (25032ms)
       [t58] dig 0: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 1}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
       [t58] dig 1: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 2: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 3: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7500}]
       [t58] dig 4: ok=True first_attempt=True attempts=1
         grounded(server)=True onGround(client)=True computedDigMs=7500 ack=True packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 7501}]
[PASS] T58-dig-after-teleport-is-acknowledged (47552ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57716ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35631ms)
[PASS] T36-concurrent-actors-attribution (32383ms)
[PASS] T37-perf-counters-reconcile (531ms)
       queue depth at stop=0 peak=2143 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60255ms)
[PASS] T39-db-unavailable-spill-and-replay (157833ms)
[PASS] T40-worker-exception-spill-and-replay (82165ms)
[PASS] T41-disk-full-fails-visibly (88314ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89185ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', 'TestBot was slain by Slime', '[Chronicle] Progress: 15104/27648 processed, 15104 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14', 'TestBot was slain by Slime', 'TestBotB was slain by Slime']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (85378ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.', 'TestBotB was slain by Slime', 'TestBotB was slain by Slime', 'TestBot was slain by Slime']
[PASS] T50-resume-idempotent (17101ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.']
[PASS] T51-resume-refuses-conflict (80085ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=16 {'id': 16, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (76479ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 18 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=ABORTED applied=0 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (55965ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=3965 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=3965 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3965 overflow=0 in_flight=0
       [flood] 13824 blocks in 138.3s; peak=3965 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 2.418 us/event over 21727 samples
[PASS] T55-api-flood-backpressure (139578ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 29, 'ok': True, 'ms': 303}
       [t56] dropped-item records present: [(104898, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 2
         id=5431 seq=5431 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=104897 seq=105178 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
         op=14 RESUME COMPLETED applied=27648 skipped=0 conflicts=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (72065ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (151695ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
50/53 passed, 3 failed, 0 not run in 1634.3s (engine=sqlite)
  [deterministic] 14/14 passed, 0 failed, 0 not run
  [real-client] 33/36 passed, 3 failed, 0 not run
    failed: T30-multiblock-partner-capture T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
retrying failed tests: T30 T56 T59
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [interaction] T30 door: 3 attempt(s)
         #1 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': -13.535970780365812, 'y': -60, 'z': -8.564379925553554, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797077545845, 'dir': 'in', 'teleportId': 428, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077545845, 'dir': 'out', 'confirmId': 428}, {'atMs': 1797077547054, 'dir': 'in', 'teleportId': 429, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077547054, 'dir': 'out', 'confirmId': 429}, {'atMs': 1797077549191, 'dir': 'in', 'teleportId': 430, 'x': -9.5, 'y': -60, 'z': -1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077549191, 'dir': 'out', 'confirmId': 430}]
            last moves: [{'atMs': 1797077562224, 'packet': 'position', 'x': -13.557, 'y': -60, 'z': -8.501, 'onGround': True, 'finite': True, 'dx': 0.02, 'dy': 0, 'dz': -0.058, 'gapMs': 50}, {'atMs': 1797077562274, 'packet': 'position', 'x': -13.545, 'y': -60, 'z': -8.532, 'onGround': True, 'finite': True, 'dx': 0.012, 'dy': 0, 'dz': -0.031, 'gapMs': 50}, {'atMs': 1797077562324, 'packet': 'position', 'x': -13.539, 'y': -60, 'z': -8.55, 'onGround': True, 'finite': True, 'dx': 0.006, 'dy': 0, 'dz': -0.018, 'gapMs': 50}, {'atMs': 1797077562374, 'packet': 'position', 'x': -13.536, 'y': -60, 'z': -8.559, 'onGround': True, 'finite': True, 'dx': 0.003, 'dy': 0, 'dz': -0.009, 'gapMs': 50}, {'atMs': 1797077562425, 'packet': 'position', 'x': -13.536, 'y': -60, 'z': -8.564, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.005, 'gapMs': 51}]
         #2 client_ok=False server_ack=False signal=None before=None observed=None server_removed=False err=no block
            grounded(server)=True onGround(client)=None computedDigMs=None held=None mode=None packets=None
            clientPos=None now={'x': 4.5, 'y': -60, 'z': 1.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            teleport handshake: [{'atMs': 1797077579930, 'dir': 'in', 'teleportId': 699, 'x': 372.5, 'y': -59, 'z': 374.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077579930, 'dir': 'out', 'confirmId': 699}, {'atMs': 1797077580237, 'dir': 'in', 'teleportId': 700, 'x': 0.5, 'y': -60, 'z': -4.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077580237, 'dir': 'out', 'confirmId': 700}, {'atMs': 1797077593187, 'dir': 'in', 'teleportId': 701, 'x': 4.5, 'y': -60, 'z': 1.5, 'flags': True, 'relative': [False, False, False]}, {'atMs': 1797077593187, 'dir': 'out', 'confirmId': 701}]
            last moves: [{'atMs': 1797077592875, 'packet': 'position', 'x': 1.153, 'y': -60, 'z': -17.93, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.006, 'gapMs': 50}, {'atMs': 1797077592925, 'packet': 'position', 'x': 1.153, 'y': -60, 'z': -17.934, 'onGround': True, 'finite': True, 'dx': 0, 'dy': 0, 'dz': -0.004, 'gapMs': 50}, {'atMs': 1797077594687, 'packet': 'position_look', 'x': 4.5, 'y': -60, 'z': 1.5, 'onGround': False, 'finite': True, 'dx': 3.347, 'dy': 0, 'dz': 19.434, 'gapMs': 1762}, {'atMs': 1797077594727, 'packet': 'position', 'x': 4.5, 'y': -60, 'z': 1.5, 'onGround': False, 'finite': True, 'dx': 0, 'dy': 0, 'dz': 0, 'gapMs': 40}, {'atMs': 1797077594776, 'packet': 'flying', 'onGround': True, 'finite': False, 'dx': None, 'dy': None, 'dz': None, 'gapMs': 49}]
         #3 client_ok=True server_ack=True signal=server block_change before=oak_door observed=air server_removed=True err=None
            grounded(server)=True onGround(client)=True computedDigMs=4550 held=None mode=survival packets=[{'dir': 'out', 'packet': 'block_dig', 'status': 0, 'atMs': 0}, {'dir': 'out', 'packet': 'block_dig', 'status': 2, 'atMs': 4550}]
            clientPos={'x': 372.5, 'y': -59, 'z': 374.5} now={'x': 372.5, 'y': -59, 'z': 374.5, 'onGround': True, 'velocity': {'x': 0, 'y': -0.0784000015258789, 'z': 0}}
            aim=0 ms took=True yaw=0 pitch=-0.511
            teleport handshake: [{'atMs': 1797077612829, 'dir': 'out', 'confirmId': 931}]
[PASS] T30-multiblock-partner-capture (80735ms)
       [fixture] drop 4 x minecraft:amethyst_shard: {'id': 44, 'ok': True, 'ms': 301}
       [t56] dropped-item records present: [(104898, 4, -4), (104905, 3, 2), (105008, 3, 2), (105073, 3, 9), (105094, 3, 3), (105098, 3, 1), (105267, 3, 2), (105271, 3, 2), (105281, 4, -4)]
       [t56] dropped entities before the recovery: 1
       [t56:before recovery] owner inventory: []
       [t56:before recovery] INVENTORY records for TestBotB: 3
         id=5431 seq=5431 action=remove amount=-7 slot=0 reverted=1 journal=[{'op': 10, 'applied': 1}, {'op': 11, 'applied': 1}] claim=[]
         id=104897 seq=105178 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         id=105280 seq=105561 action=remove amount=-4 slot=0 reverted=0 journal=[] claim=[]
         op=20 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 unavailable=0
         op=19 ROLLBACK ABORTED applied=0 skipped=0 conflicts=0 unavailable=4608
         op=18 ROLLBACK COMPLETED applied=4608 skipped=0 conflicts=0 unavailable=0
         op=17 RESTORE COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=16 ROLLBACK COMPLETED applied=2048 skipped=0 conflicts=0 unavailable=0
         op=15 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (71995ms)
       the first inventory recovery must create an operation; nothing was journalled
       [t59] dig 0: ok=True first_attempt=True non-finite values repaired=0 total=0
       [t59] dig 1: ok=True first_attempt=False non-finite values repaired=0 total=0
       [t59] dig 2: ok=True first_attempt=True non-finite values repaired=0 total=0
[FAIL] T59-nonfinite-movement-never-teleported (88110ms)
       every dig must be acknowledged on its first attempt while the non-finite repair is active; a retry here is a failure: expected 3, got 2
------------------------------------------------------------------------
1/3 passed, 2 failed, 0 not run in 240.8s (engine=sqlite)
  [real-client] 1/3 passed, 2 failed, 0 not run
    failed: T56-unsupported-recovery-is-refused T59-nonfinite-movement-never-teleported
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (53 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-12T11_44_11_591Z-debug-0.log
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

added 91 packages in 6s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec 12 11:44 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[11:44:30 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[11:44:32 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2386ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[11:44:42 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[11:44:49 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[11:44:49 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[11:44:49 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[11:44:49 INFO]: [Chronicle] WorldEdit integration attached.
[11:44:49 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 375ms (backend=sqlite, server-id=server-1, locale=en_US)
[11:46:58 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[11:47:01 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[12:42:25 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[12:42:29 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[12:42:29 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[12:42:31 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[12:42:31 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[12:42:31 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[12:42:50 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[12:42:54 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[12:42:55 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[12:42:55 INFO]: [Chronicle] [Chronicle] replayed 274 spilled records; archive kept at overflow.spill.replayed-1797079375412
[12:42:55 INFO]: [Chronicle] Recovered 274 records from the overflow spill file.
[12:42:55 INFO]: [Chronicle] WorldEdit integration attached.
[12:42:55 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 763ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[12:42:55] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 274 spilled records; archive kept at overflow.spill.replayed-1797079375412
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
@@{"id":76,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":77,"ok":true,"name":"stone"}
@@{"id":78,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":404.5,"y":-59,"z":406.5},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 405.500000, -59.000000, 406.500000
@@{"id":79,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5}}
@@{"id":80,"ok":true,"pos":{"x":405.5,"y":-59,"z":406.5},"health":13.666667938232422,"food":19}
@@{"id":81,"ok":true,"name":"stone"}
@@{"id":82,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":405,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":405.5,"y":-59,"z":406.5},"gameMode":"survival","held":"purpur_block","eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7528,"serverAck":true,"serverObserved":"air"}}
@@{"id":83,"ok":true,"count":0,"moves":[],"now":{"x":405.17886900111824,"y":-59,"z":405.9062906936978,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797079496801,"dir":"out","confirmId":51}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":84,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.17886900111824,"y":-59,"z":405.9062906936978},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":85,"ok":true,"ready":true,"pos":{"x":405.17886900111824,"y":-59,"z":405.9062906936978}}
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
@@{"id":86,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.17886900111824,"y":-59,"z":405.9062906936978},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":87,"ok":true,"name":"stone"}
@@{"id":88,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":405.17886900111824,"y":-59,"z":405.9062906936978},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Teleported TestBot to 406.500000, -59.000000, 406.500000
@@{"id":89,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5}}
@@{"id":90,"ok":true,"pos":{"x":406.5,"y":-59,"z":406.5},"health":8.666667938232422,"food":17}
@@{"id":91,"ok":true,"name":"stone"}
@@{"id":92,"ok":true,"ack":true,"before":"stone","observed":"air","signal":"server block_change","digError":null,"trace":{"target":{"x":406,"y":-59,"z":404},"aimMs":0,"aimTook":true,"yawAfterAim":0,"pitchAfterAim":-0.511,"clientOnGround":true,"clientPos":{"x":406.5,"y":-59,"z":406.5},"gameMode":"survival","held":"purpur_block","eyeInWater":false,"computedDigMs":7500,"packets":[{"dir":"out","packet":"block_dig","status":0,"atMs":0},{"dir":"out","packet":"block_dig","status":2,"atMs":7501}],"elapsedMs":7536,"serverAck":true,"serverObserved":"air"}}
@@{"id":93,"ok":true,"count":0,"moves":[],"now":{"x":407.3646189423818,"y":-60,"z":405.9659603653499,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797079505642,"dir":"out","confirmId":52}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":94,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":407.3646189423818,"y":-60,"z":405.9659603653499},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
@@{"id":95,"ok":true,"ready":true,"pos":{"x":407.3646189423818,"y":-60,"z":405.9659603653499}}
@@{"id":96,"ok":true,"count":0,"moves":[],"now":{"x":407.3646189423818,"y":-60,"z":405.9659603653499,"onGround":true,"velocity":{"x":0,"y":-0.0784000015258789,"z":0}},"teleports":[{"atMs":1797079505642,"dir":"out","confirmId":52}],"nanDrops":0,"nanRepairs":0,"nanUnrepairable":0,"nanWindows":[],"lastDisconnect":null}
@@{"id":97,"ok":true,"username":"TestBot","onGround":true,"pos":{"x":407.3646189423818,"y":-60,"z":405.9659603653499},"yaw":0,"pitch":-0.5105088062083518,"gameMode":"survival","held":"purpur_block","nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
--- .testbot/bot-25581.out ---
[bot] CHAT Teleported TestBotB to 72000.500000, -59.000000, 72002.500000
@@{"id":7,"ok":true,"pos":{"x":72000.5,"y":-59,"z":72002.5}}
@@{"id":8,"ok":true,"name":"chest"}
@@{"id":9,"ok":true,"username":"TestBotB","onGround":true,"pos":{"x":72000.5,"y":-59,"z":72002.5},"yaw":3.141592653589793,"pitch":0,"gameMode":"survival","held":null,"nanDrops":0,"nanUnrepairable":0,"lastDisconnect":null}
[bot] CHAT Gave 4 [Amethyst Shard] to TestBotB
@@{"id":10,"ok":true,"messages":["Gave 4 [Amethyst Shard] to TestBotB"]}
@@{"id":11,"ok":true,"items":[{"name":"amethyst_shard","count":4,"slot":36}]}
@@{"id":12,"ok":true,"ms":302}
@@{"id":13,"ok":true,"items":[]}
@@{"id":14,"ok":true,"items":[]}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 0 to apply, 1 other skips
[bot] CHAT [Chronicle]   item: 1
[bot] CHAT [Chronicle] Records matched but none can be applied. Use #verbose to see why.
@@{"id":15,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 0 to apply, 1 other skips","[Chronicle]   item: 1","[Chronicle] Records matched but none can be applied. Use #verbose to see why."]}
[bot] CHAT TestBotB was slain by Slime
@@{"id":16,"ok":true,"ready":true,"pos":{"x":-2.5,"y":-60,"z":4.5}}
[bot] CHAT [Rcon: Changed the block at 404, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -19.000000, 604.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [TestBot: Teleported TestBot to 404.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 405, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 405.500000, -59.000000, 406.500000]
[bot] CHAT [Rcon: Changed the block at 406, -59, 404]
[bot] CHAT [TestBot: Teleported TestBot to 406.500000, -59.000000, 406.500000]
```

## Player connections (server view)

```
[12:42:57] [Server thread/INFO]: TestBot joined the game
[12:42:57] [Server thread/INFO]: TestBot[/127.0.0.1:35564] logged in with entity id 263 at ([world]32000.5, -60.0, 1010.5)
[12:43:02] [Server thread/INFO]: TestBotB joined the game
[12:43:02] [Server thread/INFO]: TestBotB[/127.0.0.1:35574] logged in with entity id 302 at ([world]-14.273709874982224, -60.0, 10.478289381824146)
```

## Repeated interaction runs (independent fixtures, no retry masking)

```
repeating the selected tests 3 times, each run recorded separately
       [interaction] T30 door: 2 attempt(s)
[PASS] T30-multiblock-partner-capture#run1 (54338ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run1 (25009ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run1 (47550ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run1 (58566ms)
[PASS] T41-disk-full-fails-visibly#run1 (88594ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run1 (89228ms)
[FAIL] T56-unsupported-recovery-is-refused#run1 (72069ms)
[PASS] T59-nonfinite-movement-never-teleported#run1 (48274ms)
[PASS] T30-multiblock-partner-capture#run2 (14936ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=True ack=True signal=server block_change observed=air
[PASS] T57-interaction-ack-is-authoritative#run2 (25059ms)
[PASS] T58-dig-after-teleport-is-acknowledged#run2 (47549ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback#run2 (57778ms)
[PASS] T41-disk-full-fails-visibly#run2 (87508ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run2 (87209ms)
[FAIL] T56-unsupported-recovery-is-refused#run2 (72050ms)
[PASS] T59-nonfinite-movement-never-teleported#run2 (48294ms)
       [interaction] T30 door: 2 attempt(s)
[PASS] T30-multiblock-partner-capture#run3 (47848ms)
       [ack] server-rejected dig: ok=False ack=False signal=no server block_change packet observed=air
       [ack] in-range dig: ok=False ack=False signal=no server block_change packet observed=None
[FAIL] T57-interaction-ack-is-authoritative#run3 (32499ms)
[FAIL] T58-dig-after-teleport-is-acknowledged#run3 (234100ms)
       [interaction] T33 minecraft:repeater@344,-59,320: 2 attempt(s)
       [interaction] T33 minecraft:dispenser@348,-59,320: 4 attempt(s)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback#run3 (195179ms)
[PASS] T41-disk-full-fails-visibly#run3 (85470ms)
[PASS] T42-sequence-monotonic-across-spill-replay#run3 (88258ms)
[FAIL] T56-unsupported-recovery-is-refused#run3 (72064ms)
[PASS] T59-nonfinite-movement-never-teleported#run3 (48299ms)
18/24 passed, 6 failed, 0 not run in 1727.7s (engine=sqlite)
  [real-client] 18/24 passed, 6 failed, 0 not run
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (5598ms)
[PASS] T02-block-break-capture (2693ms)
[PASS] T03-blockstate-fidelity (3423ms)
[PASS] T04-rollback-basic (9475ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (10206ms)
[PASS] T52-conflict-skip-is-reported (17947ms)
[PASS] T08-container-transactions (6274ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (15962ms)
[PASS] T11-sign-text (3516ms)
[PASS] T12-multiblock-door (3529ms)
[PASS] T13-integrity-verify (3060ms)
[PASS] T14-checkpoint-roundtrip (15947ms)
[PASS] T15-permission-separation (3289ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3604ms)
[PASS] T19-inventory-restore (2160ms)
[PASS] T21-multi-click-no-double-count (4199ms)
[PASS] T22-worldedit-integration (16208ms)
[PASS] T24-hash-chain-tamper-detection (9549ms)
[PASS] T25-overwrite-permission-gate (3789ms)
[PASS] T26-purge-safety (6059ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (57000ms)
[PASS] T29-recovery-after-crash (16147ms)
[PASS] T32-undo-inventory-owner-not-requester (27783ms)
[PASS] T31-version-subcommand (85ms)
[FAIL] T30-multiblock-partner-capture (23185ms)
[PASS] T57-interaction-ack-is-authoritative (25032ms)
[PASS] T58-dig-after-teleport-is-acknowledged (47552ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57716ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35631ms)
[PASS] T36-concurrent-actors-attribution (32383ms)
[PASS] T37-perf-counters-reconcile (531ms)
[PASS] T38-shutdown-under-load-durability (60255ms)
[PASS] T39-db-unavailable-spill-and-replay (157833ms)
[PASS] T40-worker-exception-spill-and-replay (82165ms)
[PASS] T41-disk-full-fails-visibly (88314ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89185ms)
[PASS] T49-resume-after-crash (85378ms)
[PASS] T50-resume-idempotent (17101ms)
[PASS] T51-resume-refuses-conflict (80085ms)
[PASS] T53-unloaded-chunks-during-operation (76479ms)
[PASS] T54-concurrent-rollback-requests (55965ms)
[PASS] T55-api-flood-backpressure (139578ms)
[FAIL] T56-unsupported-recovery-is-refused (72065ms)
[FAIL] T59-nonfinite-movement-never-teleported (151695ms)
retrying failed tests: T30 T56 T59
[PASS] T30-multiblock-partner-capture (80735ms)
[FAIL] T56-unsupported-recovery-is-refused (71995ms)
[FAIL] T59-nonfinite-movement-never-teleported (88110ms)
```

## Machine-readable results

```json
{
  "total": 74,
  "passed": 66,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback#run3",
    "T56-unsupported-recovery-is-refused",
    "T56-unsupported-recovery-is-refused#run1",
    "T56-unsupported-recovery-is-refused#run2",
    "T56-unsupported-recovery-is-refused#run3",
    "T57-interaction-ack-is-authoritative#run3",
    "T58-dig-after-teleport-is-acknowledged#run3",
    "T59-nonfinite-movement-never-teleported"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
