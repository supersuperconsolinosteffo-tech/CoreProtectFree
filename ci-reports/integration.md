# Real-server integration evidence

Run: 46929538016  Commit: 48c299a3e025fd5d5411df9c9ef8d1c5815e9ec3
Paper: 1.21 build 130

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6921ms)
[PASS] T02-block-break-capture (2713ms)
[PASS] T03-blockstate-fidelity (4582ms)
[PASS] T04-rollback-basic (10604ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11324ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19290ms)
[PASS] T08-container-transactions (5936ms)
[PASS] T09-lookup-filters (30ms)
[PASS] T10-undo-journal (17095ms)
[PASS] T11-sign-text (4657ms)
[PASS] T12-multiblock-door (3554ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15949ms)
[PASS] T15-permission-separation (3297ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (39ms)
[PASS] T18-italian-locale-live (3618ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (5180ms)
[PASS] T22-worldedit-integration (16720ms)
[PASS] T24-hash-chain-tamper-detection (9664ms)
[PASS] T25-overwrite-permission-gate (3793ms)
[PASS] T26-purge-safety (6080ms)
[PASS] T27-unbounded-query-refusal (2041ms)
[PASS] T28-crash-recovery (59355ms)
[PASS] T29-recovery-after-crash (11063ms)
[PASS] T32-undo-inventory-owner-not-requester (21434ms)
[PASS] T31-version-subcommand (1589ms)
[PASS] T30-multiblock-partner-capture (16419ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (160748ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 122, 'ok': True}}
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35653ms)
[PASS] T36-concurrent-actors-attribution (32451ms)
[PASS] T37-perf-counters-reconcile (539ms)
       queue depth at stop=0 peak=2956 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60164ms)
[PASS] T39-db-unavailable-spill-and-replay (160169ms)
[PASS] T40-worker-exception-spill-and-replay (64642ms)
[PASS] T41-disk-full-fails-visibly (69385ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (160178ms)
       TimeoutError: timed out
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=13 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32508, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 13 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 14, applying 27648 verified change(s) from operation 13.', '[Chronicle] Progress: 14848/27648 processed, 14848 applied, 0 skipped.', '[Chronicle] Operation 14 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 14']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (185325ms)
       [idempotent] resume replies: ['Operation 13 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 13 to inspect it.']
[PASS] T50-resume-idempotent (17102ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: []
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 15 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87804 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 15.', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (177525ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
[FAIL] T53-unloaded-chunks-during-operation (58079ms)
       the rollback must create an operation; reply: [Chronicle] Planning rollback...
       [concurrent] first: ['[Chronicle] Planning rollback...']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 17 started (4608 changes queued).', 'TestBotB was slain by Zombie']
       [concurrent] op=17 state=COMPLETED applied=4608 skipped=0 conflicts=0
[PASS] T54-concurrent-rollback-requests (43694ms)
       [flood] round 1: queue=0 peak=2721 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=2721 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=7138 overflow=0 in_flight=0
       [flood] 13824 blocks in 95.0s; peak=7138 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.826 us/event over 29380 samples
[PASS] T55-api-flood-backpressure (101257ms)
[FAIL] T56-unsupported-recovery-is-refused (24074ms)
       repeating the same recovery must not invent a second copy of the items: expected 4, got 8
------------------------------------------------------------------------
46/50 passed, 4 failed, 0 not run in 1625.8s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T33 T42 T53 T56
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (103504ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 237, 'ok': False, 'error': 'no block'}}
[FAIL] T42-sequence-monotonic-across-spill-replay (73645ms)
       post-replay place failed: {'id': 7, 'ok': False, 'error': 'Event blockUpdate:(32012, -59, 1000) did not fire within timeout of 5000ms'}
       [unload] rollback reply: [Chronicle] Planning rollback...
[FAIL] T53-unloaded-chunks-during-operation (54530ms)
       the rollback must create an operation; reply: [Chronicle] Planning rollback...
[FAIL] T56-unsupported-recovery-is-refused (24637ms)
       bot B could not open the chest: {'id': 14, 'ok': False, 'error': 'Event windowOpen did not fire within timeout of 20000ms'}
------------------------------------------------------------------------
0/4 passed, 4 failed, 0 not run in 256.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T16_53_50_993Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  2 16:53 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[16:54:09 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:54:11 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2505ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:54:21 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:54:30 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:54:30 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:54:30 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:54:31 INFO]: [Chronicle] WorldEdit integration attached.
[16:54:31 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 422ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:56:48 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:56:51 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[17:24:06 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[17:24:08 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[17:24:09 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 4 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[17:24:09 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[17:24:10 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[17:24:10 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:24:29 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:24:34 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:24:34 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:24:34 INFO]: [Chronicle] [Chronicle] replayed 289 spilled records; archive kept at overflow.spill.replayed-1796232274681
[17:24:34 INFO]: [Chronicle] Recovered 289 records from the overflow spill file.
[17:24:35 INFO]: [Chronicle] WorldEdit integration attached.
[17:24:35 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 742ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[17:24:34] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 289 spilled records; archive kept at overflow.spill.replayed-1796232274681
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
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBot joined the game
[bot] spawned at (-6.5, -60, 3.5)
[bot] CHAT TestBotB left the game
[bot] CHAT TestBotB joined the game
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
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
[bot] spawned at (-6.458065756124101, -59.8909452705935, 3.324071604190312)
--- .testbot/bot-25581.out ---
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] CHAT TestBot was slain by Zombie
[bot] spawned at (308.8497156108377, -61.80871966603674, 310.0350295649749)
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
[bot] login as TestBotB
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
[bot] spawned at (308.9608239427951, -61.80871966603674, 309.87024446633006)
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
@@{"id":14,"ok":false,"error":"Event windowOpen did not fire within timeout of 20000ms"}
```

## Player connections (server view)

```
[17:25:37] [Server thread/INFO]: TestBotB joined the game
[17:25:37] [Server thread/INFO]: TestBotB[/127.0.0.1:42902] logged in with entity id 959 at ([world]308.5, -59.84957906515584, 307.82254352063467)
[17:25:38] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:25:38] [Server thread/INFO]: TestBot left the game
[17:25:40] [Server thread/INFO]: TestBot joined the game
[17:25:40] [Server thread/INFO]: TestBot[/127.0.0.1:56606] logged in with entity id 968 at ([world]300.24726185974305, -59.80871966603674, 300.386903673663)
[17:25:43] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[17:25:43] [Server thread/INFO]: TestBotB left the game
[17:25:45] [Server thread/INFO]: TestBotB joined the game
[17:25:45] [Server thread/INFO]: TestBotB[/127.0.0.1:56608] logged in with entity id 977 at ([world]309.02581381726014, -61.80871966603674, 309.94289590196)
[17:25:50] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:25:50] [Server thread/INFO]: TestBot left the game
[17:25:52] [Server thread/INFO]: TestBot joined the game
[17:25:52] [Server thread/INFO]: TestBot[/127.0.0.1:47530] logged in with entity id 981 at ([world]300.05373866922855, -59.80871966603674, 300.3416492274854)
[17:25:53] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[17:25:53] [Server thread/INFO]: TestBotB left the game
[17:25:55] [Server thread/INFO]: TestBotB joined the game
[17:25:55] [Server thread/INFO]: TestBotB[/127.0.0.1:47542] logged in with entity id 984 at ([world]308.8497156108377, -61.80871966603674, 310.0350295649749)
[17:25:55] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:25:55] [Server thread/INFO]: TestBot left the game
[17:25:57] [Server thread/INFO]: TestBot joined the game
[17:25:57] [Server thread/INFO]: TestBot[/127.0.0.1:47544] logged in with entity id 1008 at ([world]-6.5, -60.0, 3.5)
[17:25:58] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[17:25:58] [Server thread/INFO]: TestBotB left the game
[17:26:00] [Server thread/INFO]: TestBotB joined the game
[17:26:00] [Server thread/INFO]: TestBotB[/127.0.0.1:36866] logged in with entity id 1065 at ([world]308.9608239427951, -61.80871966603674, 309.87024446633006)
[17:26:09] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:26:09] [Server thread/INFO]: TestBot left the game
[17:26:11] [Server thread/INFO]: TestBot joined the game
[17:26:11] [Server thread/INFO]: TestBot[/127.0.0.1:34688] logged in with entity id 1140 at ([world]-6.458065756124101, -59.8909452705935, 3.324071604190312)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6921ms)
[PASS] T02-block-break-capture (2713ms)
[PASS] T03-blockstate-fidelity (4582ms)
[PASS] T04-rollback-basic (10604ms)
[PASS] T05-restore-basic (6532ms)
[PASS] T07-conflict-skip-policy (11324ms)
[PASS] T52-conflict-skip-is-reported (19290ms)
[PASS] T08-container-transactions (5936ms)
[PASS] T09-lookup-filters (30ms)
[PASS] T10-undo-journal (17095ms)
[PASS] T11-sign-text (4657ms)
[PASS] T12-multiblock-door (3554ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15949ms)
[PASS] T15-permission-separation (3297ms)
[PASS] T16-dashboard-security (31ms)
[PASS] T17-i18n-completeness (39ms)
[PASS] T18-italian-locale-live (3618ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (5180ms)
[PASS] T22-worldedit-integration (16720ms)
[PASS] T24-hash-chain-tamper-detection (9664ms)
[PASS] T25-overwrite-permission-gate (3793ms)
[PASS] T26-purge-safety (6080ms)
[PASS] T27-unbounded-query-refusal (2041ms)
[PASS] T28-crash-recovery (59355ms)
[PASS] T29-recovery-after-crash (11063ms)
[PASS] T32-undo-inventory-owner-not-requester (21434ms)
[PASS] T31-version-subcommand (1589ms)
[PASS] T30-multiblock-partner-capture (16419ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (160748ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35653ms)
[PASS] T36-concurrent-actors-attribution (32451ms)
[PASS] T37-perf-counters-reconcile (539ms)
[PASS] T38-shutdown-under-load-durability (60164ms)
[PASS] T39-db-unavailable-spill-and-replay (160169ms)
[PASS] T40-worker-exception-spill-and-replay (64642ms)
[PASS] T41-disk-full-fails-visibly (69385ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (160178ms)
[PASS] T49-resume-after-crash (185325ms)
[PASS] T50-resume-idempotent (17102ms)
[PASS] T51-resume-refuses-conflict (177525ms)
[FAIL] T53-unloaded-chunks-during-operation (58079ms)
[PASS] T54-concurrent-rollback-requests (43694ms)
[PASS] T55-api-flood-backpressure (101257ms)
[FAIL] T56-unsupported-recovery-is-refused (24074ms)
retrying failed tests: T33 T42 T53 T56
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (103504ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (73645ms)
[FAIL] T53-unloaded-chunks-during-operation (54530ms)
[FAIL] T56-unsupported-recovery-is-refused (24637ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 43,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback",
    "T42-sequence-monotonic-across-spill-replay",
    "T53-unloaded-chunks-during-operation",
    "T56-unsupported-recovery-is-refused"
  ],
  "jar_sha256": [
    "39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525"
  ]
}
```
