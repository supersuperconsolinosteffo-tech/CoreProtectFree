# Real-server integration evidence

Run: 46933689849  Commit: a5478bacb4f53e7d7b5ce76d6001e524c4518fed
Paper: 1.21 build 130

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12920ms)
[PASS] T02-block-break-capture (8924ms)
[PASS] T03-blockstate-fidelity (6972ms)
[PASS] T04-rollback-basic (10553ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11271ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19244ms)
[PASS] T08-container-transactions (6913ms)
[PASS] T09-lookup-filters (22ms)
[PASS] T10-undo-journal (17060ms)
[PASS] T11-sign-text (4599ms)
[PASS] T12-multiblock-door (3508ms)
[PASS] T13-integrity-verify (3047ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3579ms)
[PASS] T19-inventory-restore (2147ms)
[PASS] T21-multi-click-no-double-count (5172ms)
[PASS] T22-worldedit-integration (16406ms)
[PASS] T24-hash-chain-tamper-detection (9634ms)
[PASS] T25-overwrite-permission-gate (3772ms)
[PASS] T26-purge-safety (6047ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (54370ms)
[PASS] T29-recovery-after-crash (14339ms)
[PASS] T32-undo-inventory-owner-not-requester (21359ms)
[PASS] T31-version-subcommand (66ms)
[PASS] T30-multiblock-partner-capture (122351ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57595ms)
[PASS] T34-payload-format-coexistence (23ms)
[PASS] T35-burst-no-loss-and-ordering (35564ms)
[PASS] T36-concurrent-actors-attribution (32320ms)
[PASS] T37-perf-counters-reconcile (498ms)
       queue depth at stop=0 peak=2456 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55446ms)
[PASS] T39-db-unavailable-spill-and-replay (155314ms)
[PASS] T40-worker-exception-spill-and-replay (57863ms)
[PASS] T41-disk-full-fails-visibly (62206ms)
[PASS] T42-sequence-monotonic-across-spill-replay (65335ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32511, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14592/27648 processed, 14592 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15', 'TestBotB left the game', 'TestBotB joined the game']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (105511ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T50-resume-idempotent (17070ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87807 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB left the game', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (183328ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0'}
[FAIL] T53-unloaded-chunks-during-operation (184403ms)
       the whole region must really be rolled back in the world
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 18 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
[FAIL] T54-concurrent-rollback-requests (56517ms)
       each block may be rolled back at most once: applied 9216 across 2 operations for a volume of 4608
       [flood] round 1: queue=0 peak=3065 overflow=0 in_flight=0
       [flood] round 2: queue=0 peak=3979 overflow=0 in_flight=0
       [flood] round 3: queue=0 peak=3979 overflow=0 in_flight=0
       [flood] 13824 blocks in 95.8s; peak=3979 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.565 us/event over 27059 samples
[PASS] T55-api-flood-backpressure (103277ms)
       [refusal] offline reply: [Chronicle] Planning rollback...
       [refusal] 9 entity records in the window
       [refusal] entity reply: [Chronicle] Planning rollback...
       [refusal] entity op=22 applied=3 skipped=11 plan=14
[PASS] T56-unsupported-recovery-is-refused (34022ms)
------------------------------------------------------------------------
49/51 passed, 2 failed, 0 not run in 1598.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
retrying failed tests: T53 T54
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=23 {'id': 23, 'state': 'COMPLETED', 'applied': 13824, 'skipped': 6656, 'conflicts': 0, 'summary': 'rollback applied=13824 skipped=6656 conflicts=0 (4608 excluded at plan time)'}
[FAIL] T53-unloaded-chunks-during-operation (64632ms)
       every record must be applied after its chunk is loaded on demand: expected 2048, got 13824
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 24 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4352 to apply, 256 other skips', '[Chronicle]   block: 4608', '[Chronicle] Operation 25 started (4352 changes queued).']
       [concurrent] op=24 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=25 state=COMPLETED applied=4352 skipped=256 conflicts=0
[FAIL] T54-concurrent-rollback-requests (48291ms)
       each block may be rolled back at most once: applied 8960 across 2 operations for a volume of 4608
------------------------------------------------------------------------
0/2 passed, 2 failed, 0 not run in 112.9s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (51 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T17_33_16_342Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 4s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 17:33 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[17:33:30 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:33:32 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1867ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:33:39 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:33:45 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:33:45 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:33:45 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[17:33:45 INFO]: [Chronicle] WorldEdit integration attached.
[17:33:45 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 383ms (backend=sqlite, server-id=server-1, locale=en_US)
[17:36:17 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[17:36:19 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[17:48:40 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[17:48:41 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[17:48:42 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[17:48:42 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:48:57 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:49:00 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:49:00 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:49:00 INFO]: [Chronicle] [Chronicle] replayed 278 spilled records; archive kept at overflow.spill.replayed-1796233740583
[17:49:00 INFO]: [Chronicle] Recovered 278 records from the overflow spill file.
[17:49:00 INFO]: [Chronicle] WorldEdit integration attached.
[17:49:00 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 340ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:50:00 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:50:03 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:50:03 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:50:03 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:50:04 INFO]: [Chronicle] WorldEdit integration attached.
[17:50:04 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 318ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:52:02 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:52:05 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:52:06 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:52:06 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:52:06 INFO]: [Chronicle] WorldEdit integration attached.
[17:52:06 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 486ms (backend=sqlite, server-id=server-1, locale=en_US)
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
@@{"id":58,"ok":true,"ready":true,"pos":{"x":-6.573202850105606,"y":-60,"z":0.051402904776382374}}
[bot] CHAT [Rcon: Changed the block at 340, -60, 348]
[bot] CHAT [Rcon: Changed the block at 340, -59, 348]
[bot] CHAT [TestBotB: Gave 4 [Golden Carrot] to TestBotB]
[bot] CHAT [TestBotB: Teleported TestBotB to 340.500000, -59.000000, 350.500000]
@@{"id":59,"ok":true,"items":[]}
@@{"id":60,"ok":true,"items":[]}
[bot] CHAT [TestBotB: Teleported TestBotB to 340.500000, -59.000000, 350.500000]
[bot] CHAT TestBotB was slain by Slime
[bot] CHAT TestBotB left the game
@@{"id":61,"ok":true,"items":[]}
@@{"id":62,"ok":true,"items":[]}
[bot] CHAT TestBotB joined the game
@@{"id":63,"ok":true,"ready":true,"pos":{"x":-6.573202850105606,"y":-60,"z":0.051402904776382374}}
[bot] CHAT [Rcon: Marked 9 chunks in minecraft:overworld from [3874, 3874] to [3876, 3876] to be force loaded]
[bot] CHAT [TestBotB: Teleported TestBotB to 62000.500000, -59.000000, 62018.500000]
[bot] CHAT [Rcon: Unmarked 9 chunks in minecraft:overworld from [3873, 3873] to [3879, 3879] for force loading]
[bot] CHAT Teleported TestBot to 300.500000, -59.000000, 300.500000
@@{"id":64,"ok":true,"pos":{"x":300.5,"y":-60,"z":300.5}}
[bot] CHAT [TestBotB: Teleported TestBotB to 308.500000, -59.000000, 308.500000]
@@{"id":65,"ok":true,"ready":true,"pos":{"x":300.5,"y":-60,"z":300.5}}
[bot] CHAT [TestBotB: Teleported TestBotB to 64000.500000, -59.000000, 64026.500000]
[bot] CHAT TestBotB left the game
[bot] CHAT TestBotB joined the game
[bot] CHAT [TestBotB: Teleported TestBotB to 64000.500000, -59.000000, 64026.500000]
--- .testbot/bot-25581.out ---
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
[bot] spawned at (64000.39215884249, -59.72481598955059, 64026.31008197229)
[bot] CHAT Teleported TestBotB to 64000.500000, -59.000000, 64026.500000
@@{"id":81,"ok":true,"pos":{"x":64000.5,"y":-60,"z":64026.5}}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 4608 to apply
[bot] CHAT [Chronicle]   block: 4608
[bot] CHAT [Chronicle] Operation 24 started (4608 changes queued).
@@{"id":82,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 4608 to apply","[Chronicle]   block: 4608","[Chronicle] Operation 24 started (4608 changes queued)."]}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 4352 to apply, 256 other skips
[bot] CHAT [Chronicle]   block: 4608
[bot] CHAT [Chronicle] Operation 25 started (4352 changes queued).
@@{"id":83,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 4352 to apply, 256 other skips","[Chronicle]   block: 4608","[Chronicle] Operation 25 started (4352 changes queued)."]}
[bot] CHAT [Chronicle] Operation 24 finished: completed. 4608 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 24
[bot] CHAT [Chronicle] Operation 25 finished: completed. 4352 applied, 256 skipped, 0 conflicts. Reverse it with /chronicle undo 25
```

## Player connections (server view)

```
[17:58:55] [Server thread/INFO]: TestBot joined the game
[17:58:55] [Server thread/INFO]: TestBot[/127.0.0.1:35178] logged in with entity id 2920 at ([world]-6.387550179788764, -59.80871966603674, -0.11900530735050271)
[17:58:59] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[17:58:59] [Server thread/INFO]: TestBotB left the game
[17:59:01] [Server thread/INFO]: TestBotB joined the game
[17:59:01] [Server thread/INFO]: TestBotB[/127.0.0.1:59394] logged in with entity id 2993 at ([world]66000.61254340906, -59.80871966603674, 66026.49270970168)
[17:59:09] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[17:59:09] [Server thread/INFO]: TestBotB left the game
[17:59:11] [Server thread/INFO]: TestBotB joined the game
[17:59:11] [Server thread/INFO]: TestBotB[/127.0.0.1:34656] logged in with entity id 3084 at ([world]66032.30125606967, -59.80871966603674, 66026.5)
[17:59:11] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:59:11] [Server thread/INFO]: TestBot left the game
[17:59:14] [Server thread/INFO]: TestBot joined the game
[17:59:14] [Server thread/INFO]: TestBot[/127.0.0.1:34672] logged in with entity id 3159 at ([world]-6.586042850132347, -59.80871966603674, -0.1289978038168127)
[17:59:24] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[17:59:24] [Server thread/INFO]: TestBotB left the game
[17:59:25] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:59:25] [Server thread/INFO]: TestBot left the game
[17:59:26] [Server thread/INFO]: TestBotB joined the game
[17:59:26] [Server thread/INFO]: TestBotB[/127.0.0.1:33982] logged in with entity id 3237 at ([world]66032.48953849038, -59.80871966603674, 66026.43636887385)
[17:59:27] [Server thread/INFO]: TestBot joined the game
[17:59:27] [Server thread/INFO]: TestBot[/127.0.0.1:33992] logged in with entity id 3240 at ([world]-6.573202850105606, -59.8909452705935, 0.051402904776382374)
[18:00:37] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[18:00:37] [Server thread/INFO]: TestBotB left the game
[18:00:39] [Server thread/INFO]: TestBotB joined the game
[18:00:39] [Server thread/INFO]: TestBotB[/127.0.0.1:52646] logged in with entity id 3523 at ([world]-8.5, -60.0, 2.5)
[18:02:21] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[18:02:21] [Server thread/INFO]: TestBotB left the game
[18:02:23] [Server thread/INFO]: TestBotB joined the game
[18:02:23] [Server thread/INFO]: TestBotB[/127.0.0.1:47380] logged in with entity id 3861 at ([world]64000.39215884249, -59.72481598955059, 64026.31008197229)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (12920ms)
[PASS] T02-block-break-capture (8924ms)
[PASS] T03-blockstate-fidelity (6972ms)
[PASS] T04-rollback-basic (10553ms)
[PASS] T05-restore-basic (6526ms)
[PASS] T07-conflict-skip-policy (11271ms)
[PASS] T52-conflict-skip-is-reported (19244ms)
[PASS] T08-container-transactions (6913ms)
[PASS] T09-lookup-filters (22ms)
[PASS] T10-undo-journal (17060ms)
[PASS] T11-sign-text (4599ms)
[PASS] T12-multiblock-door (3508ms)
[PASS] T13-integrity-verify (3047ms)
[PASS] T14-checkpoint-roundtrip (15910ms)
[PASS] T15-permission-separation (3273ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (26ms)
[PASS] T18-italian-locale-live (3579ms)
[PASS] T19-inventory-restore (2147ms)
[PASS] T21-multi-click-no-double-count (5172ms)
[PASS] T22-worldedit-integration (16406ms)
[PASS] T24-hash-chain-tamper-detection (9634ms)
[PASS] T25-overwrite-permission-gate (3772ms)
[PASS] T26-purge-safety (6047ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (54370ms)
[PASS] T29-recovery-after-crash (14339ms)
[PASS] T32-undo-inventory-owner-not-requester (21359ms)
[PASS] T31-version-subcommand (66ms)
[PASS] T30-multiblock-partner-capture (122351ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57595ms)
[PASS] T34-payload-format-coexistence (23ms)
[PASS] T35-burst-no-loss-and-ordering (35564ms)
[PASS] T36-concurrent-actors-attribution (32320ms)
[PASS] T37-perf-counters-reconcile (498ms)
[PASS] T38-shutdown-under-load-durability (55446ms)
[PASS] T39-db-unavailable-spill-and-replay (155314ms)
[PASS] T40-worker-exception-spill-and-replay (57863ms)
[PASS] T41-disk-full-fails-visibly (62206ms)
[PASS] T42-sequence-monotonic-across-spill-replay (65335ms)
[PASS] T49-resume-after-crash (105511ms)
[PASS] T50-resume-idempotent (17070ms)
[PASS] T51-resume-refuses-conflict (183328ms)
[FAIL] T53-unloaded-chunks-during-operation (184403ms)
[FAIL] T54-concurrent-rollback-requests (56517ms)
[PASS] T55-api-flood-backpressure (103277ms)
[PASS] T56-unsupported-recovery-is-refused (34022ms)
retrying failed tests: T53 T54
[FAIL] T53-unloaded-chunks-during-operation (64632ms)
[FAIL] T54-concurrent-rollback-requests (48291ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 45,
  "failed": [
    "T53-unloaded-chunks-during-operation",
    "T54-concurrent-rollback-requests"
  ],
  "jar_sha256": [
    "0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a"
  ]
}
```
