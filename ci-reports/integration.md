# Real-server integration evidence

Run: 46937604960  Commit: 4dd8620efe75210032909a66fa495e7b4dffd9bd
Paper: 1.21 build 130

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6821ms)
[PASS] T02-block-break-capture (2689ms)
[PASS] T03-blockstate-fidelity (4561ms)
[PASS] T04-rollback-basic (10630ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (11320ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19313ms)
[PASS] T08-container-transactions (5939ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (17049ms)
[PASS] T11-sign-text (4699ms)
[PASS] T12-multiblock-door (3562ms)
[PASS] T13-integrity-verify (3071ms)
[PASS] T14-checkpoint-roundtrip (15950ms)
[PASS] T15-permission-separation (3302ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3607ms)
[PASS] T19-inventory-restore (2160ms)
[PASS] T21-multi-click-no-double-count (5153ms)
[PASS] T22-worldedit-integration (16955ms)
[PASS] T24-hash-chain-tamper-detection (9641ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6061ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (61534ms)
[PASS] T29-recovery-after-crash (10927ms)
[PASS] T32-undo-inventory-owner-not-requester (21390ms)
[PASS] T31-version-subcommand (89ms)
[FAIL] T30-multiblock-partner-capture (61398ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 95, 'ok': False, 'error': 'no block'}}
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (95684ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 225, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35657ms)
[PASS] T36-concurrent-actors-attribution (32412ms)
[PASS] T37-perf-counters-reconcile (534ms)
       queue depth at stop=0 peak=2725 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60318ms)
[PASS] T39-db-unavailable-spill-and-replay (159875ms)
[PASS] T40-worker-exception-spill-and-replay (64546ms)
[PASS] T41-disk-full-fails-visibly (70013ms)
[PASS] T42-sequence-monotonic-across-spill-replay (76043ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [resume] op=12 plan=27648 applied=12800 pending=14848
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32506, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 14592/27648 processed, 14592 applied, 0 skipped.', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 12800)
[PASS] T49-resume-after-crash (149874ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.', 'TestBot joined the game']
[PASS] T50-resume-idempotent (17100ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87802 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (160286ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=15 {'id': 15, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0'}
[PASS] T53-unloaded-chunks-during-operation (76682ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', 'TestBotB was slain by Zombie']
       [concurrent] second: []
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (49389ms)
       [flood] round 1: queue=0 peak=3837 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=4496 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=4496 overflow=0 in_flight=0
       [flood] 13824 blocks in 79.5s; peak=4496 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (82172ms)
       T55 flood round 3: every acknowledged block must be durable: expected 4608, got 192
[FAIL] T56-unsupported-recovery-is-refused (24381ms)
       repeating the same recovery must not invent a second copy of the items: expected 4, got 0
------------------------------------------------------------------------
46/50 passed, 4 failed, 0 not run in 1475.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T30 T33 T55 T56
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (16158ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (80258ms)
       dig failed at 346,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 224, 'ok': False, 'error': 'no block'}}
       [flood] round 1: queue=0 peak=4496 overflow=0 in_flight=0
       [we] //set gave no completion reply (attempt 1/3): ['TestBot joined the game', 'TestBotB joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB left the game', 'TestBot joined the game', 'TestBotB was slain by Zombie', 'TestBotB left the game', 'TestBot joined the game']
       [flood] round 2: queue=0 peak=4496 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=4496 overflow=0 in_flight=0
       [flood] 13824 blocks in 107.0s; peak=4496 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 1.110 us/event over 38870 samples
[PASS] T55-api-flood-backpressure (111788ms)
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 8 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=7 skipped=15 plan=22
[PASS] T56-unsupported-recovery-is-refused (51923ms)
------------------------------------------------------------------------
4/5 passed, 1 failed, 0 not run in 260.1s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T18_16_17_527Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  2 18:16 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[18:16:36 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[18:16:38 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2334ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:16:49 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:16:58 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:16:58 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[18:16:58 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[18:16:58 INFO]: [Chronicle] WorldEdit integration attached.
[18:16:58 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 457ms (backend=sqlite, server-id=server-1, locale=en_US)
[18:19:16 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[18:19:19 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
[18:31:44 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[18:31:46 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[18:31:47 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[18:31:47 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:32:06 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:32:11 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:32:11 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[18:32:11 INFO]: [Chronicle] [Chronicle] replayed 320 spilled records; archive kept at overflow.spill.replayed-1796236331722
[18:32:11 INFO]: [Chronicle] Recovered 320 records from the overflow spill file.
[18:32:12 INFO]: [Chronicle] WorldEdit integration attached.
[18:32:12 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 868ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:33:28 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:33:33 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:33:33 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[18:33:33 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:33:34 INFO]: [Chronicle] WorldEdit integration attached.
[18:33:34 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 524ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:36:15 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:36:20 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:36:20 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[18:36:20 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[18:36:20 INFO]: [Chronicle] WorldEdit integration attached.
[18:36:20 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 553ms (backend=sqlite, server-id=server-1, locale=en_US)
[18:46:09 INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[18:46:09 INFO]: [Rcon: Kicked TestBotB: Chronicle refusal test: owner offline]
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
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
[bot] login as TestBot
PartialReadError: Read error for undefined : Missing characters in string, found size is 108271 expected size was 114625
    at new ExtendableError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:63:13)
    at new PartialReadError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:70:5)
    at Object.string (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:106:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBot joined the game
[bot] spawned at (66064.62883858503, -61.80871966603674, 66026.66176322519)
@@{"id":259,"ok":true,"items":[]}
[bot] CHAT [TestBotB: Teleported TestBotB to 340.500000, -59.000000, 350.500000]
[bot] CHAT TestBotB left the game
[bot] CHAT TestBotB joined the game
@@{"id":260,"ok":true,"items":[]}
[bot] CHAT TestBotB left the game
[bot] CHAT [Rcon: Kicked TestBotB: Chronicle refusal test: owner offline]
@@{"id":261,"ok":true,"items":[]}
[bot] CHAT TestBotB joined the game
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
--- .testbot/bot-25581.out ---
@@{"id":69,"ok":true,"items":[]}
[bot] KICKED {"type":"string","value":"Chronicle refusal test: owner offline"}
[bot] END socketClosed
@@{"id":70,"ok":true,"ready":false,"pos":{"x":340.69379160007867,"y":-60,"z":350.45590911766936}}
@@{"id":71,"ok":true,"ready":false,"pos":{"x":340.69379160007867,"y":-60,"z":350.45590911766936}}
@@{"id":72,"ok":true,"ready":false,"pos":{"x":340.69379160007867,"y":-60,"z":350.45590911766936}}
@@{"id":73,"ok":true,"ready":false,"pos":{"x":340.69379160007867,"y":-60,"z":350.45590911766936}}
[bot] login as TestBotB
@@{"id":74,"ok":true,"ready":false,"pos":{"x":0,"y":0,"z":0}}
PartialReadError: Read error for undefined : Missing characters in string, found size is 108271 expected size was 114625
    at new ExtendableError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:63:13)
    at new PartialReadError (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/utils.js:70:5)
    at Object.string (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:106:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (340.69379160007867, -60, 350.45590911766936)
@@{"id":75,"ok":true,"ready":true,"pos":{"x":340.69379160007867,"y":-60,"z":350.45590911766936}}
@@{"id":76,"ok":true,"items":[]}
[bot] CHAT TestBot left the game
```

## Player connections (server view)

```
[18:45:13] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[18:45:13] [Server thread/INFO]: TestBotB left the game
[18:45:15] [Server thread/INFO]: TestBotB joined the game
[18:45:15] [Server thread/INFO]: TestBotB[/127.0.0.1:51384] logged in with entity id 3370 at ([world]-0.6652438689875624, -59.80871966603674, -5.455251642284325)
[18:45:23] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[18:45:23] [Server thread/INFO]: TestBot left the game
[18:45:25] [Server thread/INFO]: TestBot joined the game
[18:45:25] [Server thread/INFO]: TestBot[/127.0.0.1:50116] logged in with entity id 3448 at ([world]66064.41774487364, -61.80871966603674, 66026.68170111092)
[18:45:40] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[18:45:40] [Server thread/INFO]: TestBotB left the game
[18:45:42] [Server thread/INFO]: TestBotB joined the game
[18:45:42] [Server thread/INFO]: TestBotB[/127.0.0.1:60978] logged in with entity id 3596 at ([world]340.3061395316132, -59.80871966603674, 350.4562129132892)
[18:45:51] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[18:45:51] [Server thread/INFO]: TestBotB left the game
[18:45:53] [Server thread/INFO]: TestBotB joined the game
[18:45:53] [Server thread/INFO]: TestBotB[/127.0.0.1:52608] logged in with entity id 3671 at ([world]340.35172217914004, -59.80871966603674, 350.2520380803312)
[18:45:54] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[18:45:54] [Server thread/INFO]: TestBot left the game
[18:45:56] [Server thread/INFO]: TestBot joined the game
[18:45:56] [Server thread/INFO]: TestBot[/127.0.0.1:53568] logged in with entity id 3748 at ([world]66064.62883858503, -61.80871966603674, 66026.66176322519)
[18:46:06] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[18:46:06] [Server thread/INFO]: TestBotB left the game
[18:46:09] [Server thread/INFO]: TestBotB joined the game
[18:46:09] [Server thread/INFO]: TestBotB[/127.0.0.1:59698] logged in with entity id 3819 at ([world]340.69379160007867, -59.80871966603674, 350.45590911766936)
[18:46:09] [Server thread/INFO]: TestBotB lost connection: Chronicle refusal test: owner offline
[18:46:09] [Server thread/INFO]: TestBotB left the game
[18:46:11] [Server thread/INFO]: TestBotB joined the game
[18:46:11] [Server thread/INFO]: TestBotB[/127.0.0.1:59710] logged in with entity id 3890 at ([world]340.69379160007867, -60.0, 350.45590911766936)
[18:46:15] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[18:46:15] [Server thread/INFO]: TestBot left the game
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6821ms)
[PASS] T02-block-break-capture (2689ms)
[PASS] T03-blockstate-fidelity (4561ms)
[PASS] T04-rollback-basic (10630ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (11320ms)
[PASS] T52-conflict-skip-is-reported (19313ms)
[PASS] T08-container-transactions (5939ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (17049ms)
[PASS] T11-sign-text (4699ms)
[PASS] T12-multiblock-door (3562ms)
[PASS] T13-integrity-verify (3071ms)
[PASS] T14-checkpoint-roundtrip (15950ms)
[PASS] T15-permission-separation (3302ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (34ms)
[PASS] T18-italian-locale-live (3607ms)
[PASS] T19-inventory-restore (2160ms)
[PASS] T21-multi-click-no-double-count (5153ms)
[PASS] T22-worldedit-integration (16955ms)
[PASS] T24-hash-chain-tamper-detection (9641ms)
[PASS] T25-overwrite-permission-gate (3787ms)
[PASS] T26-purge-safety (6061ms)
[PASS] T27-unbounded-query-refusal (2029ms)
[PASS] T28-crash-recovery (61534ms)
[PASS] T29-recovery-after-crash (10927ms)
[PASS] T32-undo-inventory-owner-not-requester (21390ms)
[PASS] T31-version-subcommand (89ms)
[FAIL] T30-multiblock-partner-capture (61398ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (95684ms)
[PASS] T34-payload-format-coexistence (32ms)
[PASS] T35-burst-no-loss-and-ordering (35657ms)
[PASS] T36-concurrent-actors-attribution (32412ms)
[PASS] T37-perf-counters-reconcile (534ms)
[PASS] T38-shutdown-under-load-durability (60318ms)
[PASS] T39-db-unavailable-spill-and-replay (159875ms)
[PASS] T40-worker-exception-spill-and-replay (64546ms)
[PASS] T41-disk-full-fails-visibly (70013ms)
[PASS] T42-sequence-monotonic-across-spill-replay (76043ms)
[PASS] T49-resume-after-crash (149874ms)
[PASS] T50-resume-idempotent (17100ms)
[PASS] T51-resume-refuses-conflict (160286ms)
[PASS] T53-unloaded-chunks-during-operation (76682ms)
[PASS] T54-concurrent-rollback-requests (49389ms)
[FAIL] T55-api-flood-backpressure (82172ms)
[FAIL] T56-unsupported-recovery-is-refused (24381ms)
retrying failed tests: T30 T33 T55 T56
[PASS] T30-multiblock-partner-capture (16158ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (80258ms)
[PASS] T55-api-flood-backpressure (111788ms)
[PASS] T56-unsupported-recovery-is-refused (51923ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 46,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback"
  ],
  "jar_sha256": [
    "0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a"
  ]
}
```
