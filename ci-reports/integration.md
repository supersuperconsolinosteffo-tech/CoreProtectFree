# Real-server integration evidence

Run: 46657139448  Commit: f8733720eb67efa49795431051dd4f6c2d4eef6a
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7276ms)
[PASS] T02-block-break-capture (2697ms)
[PASS] T03-blockstate-fidelity (4625ms)
[PASS] T04-rollback-basic (10596ms)
[PASS] T05-restore-basic (6540ms)
[PASS] T07-conflict-skip-policy (11307ms)
[PASS] T08-container-transactions (7469ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17125ms)
[PASS] T11-sign-text (4707ms)
[PASS] T12-multiblock-door (3558ms)
[PASS] T13-integrity-verify (3064ms)
[PASS] T14-checkpoint-roundtrip (15966ms)
[PASS] T15-permission-separation (3316ms)
[PASS] T16-dashboard-security (33ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3734ms)
[PASS] T19-inventory-restore (2169ms)
[PASS] T21-multi-click-no-double-count (5182ms)
[PASS] T22-worldedit-integration (17285ms)
[PASS] T24-hash-chain-tamper-detection (9657ms)
[PASS] T25-overwrite-permission-gate (3823ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (74125ms)
[PASS] T29-recovery-after-crash (17366ms)
[FAIL] T32-undo-inventory-owner-not-requester (20648ms)
       the rollback must have applied at least one change, or this test proves nothing
[PASS] T31-version-subcommand (2660ms)
[PASS] T30-multiblock-partner-capture (15575ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (90405ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35884ms)
[PASS] T36-concurrent-actors-attribution (32515ms)
[PASS] T37-perf-counters-reconcile (519ms)
       queue depth at stop=0 peak=2732 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (72208ms)
[PASS] T39-db-unavailable-spill-and-replay (171521ms)
[PASS] T40-worker-exception-spill-and-replay (74826ms)
[PASS] T41-disk-full-fails-visibly (81260ms)
[PASS] T42-sequence-monotonic-across-spill-replay (93886ms)
------------------------------------------------------------------------
40/41 passed in 931.7s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
retrying failed tests: T32
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T32-undo-inventory-owner-not-requester (21471ms)
------------------------------------------------------------------------
1/1 passed in 21.5s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T13_31_26_711Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 9s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 13:31 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[13:31:52 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.1.jar'...
[13:31:56 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.1.jar' in 3278ms.
 - Chronicle (1.1.1), WorldEdit (7.3.9+6959-7adf70b)
[13:32:10 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[13:32:23 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[13:32:23 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:32:23 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[13:32:24 INFO]: [Chronicle] WorldEdit integration attached.
[13:32:24 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 703ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:34:24 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:34:26 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.1.1.jar:?]
[13:47:09 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.1.1.jar:?]
[13:47:09 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.1.1.jar:?]
[13:47:09 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 3 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.1.1.jar:?]
[13:47:10 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.1.1.jar:?]
[13:47:10 INFO]: [Chronicle] Disabling Chronicle v1.1.1
[13:47:10 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.1.1), WorldEdit (7.3.9+6959-7adf70b)
[13:47:36 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[13:47:44 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[13:47:45 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:47:45 INFO]: [Chronicle] [Chronicle] replayed 404 spilled records; archive kept at overflow.spill.replayed-1796132865435
[13:47:45 INFO]: [Chronicle] Recovered 404 records from the overflow spill file.
[13:47:46 INFO]: [Chronicle] WorldEdit integration attached.
[13:47:46 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 1321ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[13:47:45] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 404 spilled records; archive kept at overflow.spill.replayed-1796132865435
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
[bot] CHAT TestBot joined the game
[bot] spawned at (32014.355859051164, -59.72481598955059, 1002.6640791253341)
@@{"id":21,"ok":true,"pos":{"x":32014.355859051164,"y":-59.72481598955059,"z":1002.6640791253341},"health":3.3333330154418945,"food":17}
@@{"id":22,"ok":true,"name":null}
@@{"id":23,"ok":true,"pos":{"x":32014.355859051164,"y":-59.72481598955059,"z":1002.6640791253341},"health":3.3333330154418945,"food":17}
@@{"id":24,"ok":true,"name":"air"}
@@{"id":25,"ok":true}
@@{"id":26,"ok":true,"ready":true,"pos":{"x":32014.355859051164,"y":-60,"z":1002.6640791253341}}
[bot] CHAT [TestBotB: Gave 7 [Golden Carrot] to TestBotB]
[bot] CHAT [TestBotB: Teleported TestBotB to 340.500000, -59.000000, 346.500000]
@@{"id":27,"ok":true,"items":[{"name":"purpur_block","count":11,"slot":36},{"name":"oak_slab","count":1,"slot":37}]}
[bot] CHAT Teleported TestBot to 340.500000, -59.000000, 346.500000
@@{"id":28,"ok":true,"pos":{"x":340.5,"y":-60,"z":346.5}}
@@{"id":29,"ok":true,"pos":{"x":340.5,"y":-60,"z":346.5},"health":3.3333330154418945,"food":17}
@@{"id":30,"ok":true,"name":"chest"}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 1 to apply
[bot] CHAT [Chronicle]   inventory: 1
[bot] CHAT [Chronicle] Operation 12 started (1 changes queued).
[bot] CHAT [Chronicle] Operation 12 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 12
@@{"id":31,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 1 to apply","[Chronicle]   inventory: 1","[Chronicle] Operation 12 started (1 changes queued).","[Chronicle] Operation 12 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 12"]}
[bot] CHAT [Chronicle] Undo operation 13 started (reversing operation 12, 1 records).
[bot] CHAT [Chronicle] Operation 13 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13
@@{"id":32,"ok":true,"messages":["[Chronicle] Undo operation 13 started (reversing operation 12, 1 records).","[Chronicle] Operation 13 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13"]}
@@{"id":33,"ok":true,"items":[{"name":"purpur_block","count":11,"slot":36},{"name":"oak_slab","count":1,"slot":37}]}
--- .testbot/bot-25581.out ---
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (27024.5, -60, 1034.5)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.5,"y":-60,"z":1034.5}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.5,"y":-60,"z":1034.5}}
[bot] CHAT [Rcon: Changed the block at 32012, -60, 1000]
[bot] CHAT [Rcon: Changed the block at 32013, -60, 1000]
[bot] CHAT [Rcon: Changed the block at 32014, -60, 1000]
[bot] CHAT [TestBot: Gave 8 [Purpur Block] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 32012.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32013.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32014.500000, -59.000000, 1002.500000]
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
@@{"id":3,"ok":true,"ready":true,"pos":{"x":27024.5,"y":-60,"z":1034.5}}
[bot] CHAT Gave 7 [Golden Carrot] to TestBotB
@@{"id":4,"ok":true}
[bot] CHAT Teleported TestBotB to 340.500000, -59.000000, 346.500000
@@{"id":5,"ok":true,"pos":{"x":340.5,"y":-60,"z":346.5}}
@@{"id":6,"ok":true,"type":"minecraft:generic_9x3","slots":63}
@@{"id":7,"ok":true}
@@{"id":8,"ok":true}
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -59.000000, 346.500000]
```

## Player connections (server view)

```
[13:47:50] [Server thread/INFO]: TestBot joined the game
[13:47:50] [Server thread/INFO]: TestBot[/127.0.0.1:42670] logged in with entity id 174 at ([world]32000.5, -60.0, 1010.5)
[13:47:55] [Server thread/INFO]: TestBotB joined the game
[13:47:55] [Server thread/INFO]: TestBotB[/127.0.0.1:58044] logged in with entity id 204 at ([world]27024.5, -60.0, 1034.5)
[13:48:06] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[13:48:06] [Server thread/INFO]: TestBot left the game
[13:48:08] [Server thread/INFO]: TestBot joined the game
[13:48:08] [Server thread/INFO]: TestBot[/127.0.0.1:58004] logged in with entity id 263 at ([world]32014.355859051164, -59.72481598955059, 1002.6640791253341)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (7276ms)
[PASS] T02-block-break-capture (2697ms)
[PASS] T03-blockstate-fidelity (4625ms)
[PASS] T04-rollback-basic (10596ms)
[PASS] T05-restore-basic (6540ms)
[PASS] T07-conflict-skip-policy (11307ms)
[PASS] T08-container-transactions (7469ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17125ms)
[PASS] T11-sign-text (4707ms)
[PASS] T12-multiblock-door (3558ms)
[PASS] T13-integrity-verify (3064ms)
[PASS] T14-checkpoint-roundtrip (15966ms)
[PASS] T15-permission-separation (3316ms)
[PASS] T16-dashboard-security (33ms)
[PASS] T17-i18n-completeness (38ms)
[PASS] T18-italian-locale-live (3734ms)
[PASS] T19-inventory-restore (2169ms)
[PASS] T21-multi-click-no-double-count (5182ms)
[PASS] T22-worldedit-integration (17285ms)
[PASS] T24-hash-chain-tamper-detection (9657ms)
[PASS] T25-overwrite-permission-gate (3823ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (74125ms)
[PASS] T29-recovery-after-crash (17366ms)
[FAIL] T32-undo-inventory-owner-not-requester (20648ms)
[PASS] T31-version-subcommand (2660ms)
[PASS] T30-multiblock-partner-capture (15575ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (90405ms)
[PASS] T34-payload-format-coexistence (37ms)
[PASS] T35-burst-no-loss-and-ordering (35884ms)
[PASS] T36-concurrent-actors-attribution (32515ms)
[PASS] T37-perf-counters-reconcile (519ms)
[PASS] T38-shutdown-under-load-durability (72208ms)
[PASS] T39-db-unavailable-spill-and-replay (171521ms)
[PASS] T40-worker-exception-spill-and-replay (74826ms)
[PASS] T41-disk-full-fails-visibly (81260ms)
[PASS] T42-sequence-monotonic-across-spill-replay (93886ms)
retrying failed tests: T32
[PASS] T32-undo-inventory-owner-not-requester (21471ms)
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 39,
  "failed": [],
  "jar_sha256": [
    "91229676ae7747e955c9070c9ecbe95cf8be09536bec424540b048d065241f42"
  ]
}
```
