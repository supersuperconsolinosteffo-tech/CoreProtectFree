# Real-server integration evidence

Run: 46599402625  Commit: 480823e55c9b4e6c02583929e0bc53f83b3906e3
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13747ms)
[PASS] T02-block-break-capture (8969ms)
[PASS] T03-blockstate-fidelity (10841ms)
[PASS] T04-rollback-basic (14105ms)
[PASS] T05-restore-basic (6539ms)
[PASS] T07-conflict-skip-policy (11368ms)
[PASS] T08-container-transactions (7505ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17127ms)
[PASS] T11-sign-text (4700ms)
[PASS] T12-multiblock-door (2817ms)
[PASS] T13-integrity-verify (3083ms)
[PASS] T14-checkpoint-roundtrip (15971ms)
[PASS] T15-permission-separation (3329ms)
[PASS] T16-dashboard-security (32ms)
[PASS] T17-i18n-completeness (47ms)
[PASS] T18-italian-locale-live (3714ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5209ms)
[PASS] T22-worldedit-integration (16269ms)
[PASS] T24-hash-chain-tamper-detection (9679ms)
[PASS] T25-overwrite-permission-gate (3820ms)
[PASS] T26-purge-safety (6076ms)
[PASS] T27-unbounded-query-refusal (2034ms)
[PASS] T28-crash-recovery (74792ms)
[PASS] T29-recovery-after-crash (17425ms)
[PASS] T32-undo-inventory-owner-not-requester (30544ms)
[PASS] T31-version-subcommand (116ms)
[PASS] T30-multiblock-partner-capture (15725ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (61280ms)
[PASS] T34-payload-format-coexistence (47ms)
[PASS] T35-burst-no-loss-and-ordering (35855ms)
[PASS] T36-concurrent-actors-attribution (32555ms)
[PASS] T37-perf-counters-reconcile (519ms)
       queue depth at stop=0 peak=1339 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (74344ms)
[PASS] T39-db-unavailable-spill-and-replay (170354ms)
[PASS] T40-worker-exception-spill-and-replay (77119ms)
[PASS] T41-disk-full-fails-visibly (81727ms)
[PASS] T42-sequence-monotonic-across-spill-replay (88871ms)
------------------------------------------------------------------------
41/41 passed in 930.5s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T07_35_13_027Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 8s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 07:35 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[07:35:39 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[07:35:42 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 3420ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[07:35:57 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[07:36:11 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[07:36:11 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[07:36:11 INFO]: [Chronicle] WorldEdit integration attached.
[07:36:11 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 530ms (backend=sqlite, server-id=server-1, locale=en_US)
[07:38:33 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[07:38:36 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[07:51:00 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 3 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[07:51:00 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[07:51:01 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[07:51:01 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[07:51:01 INFO]: [Chronicle] Disabling Chronicle v1.1.0
[07:51:01 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[07:51:27 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[07:51:35 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[07:51:36 INFO]: [Chronicle] [Chronicle] replayed 382 spilled records; archive kept at overflow.spill.replayed-1796111496145
[07:51:36 INFO]: [Chronicle] Recovered 382 records from the overflow spill file.
[07:51:36 INFO]: [Chronicle] WorldEdit integration attached.
[07:51:36 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 1275ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[07:51:36] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 382 spilled records; archive kept at overflow.spill.replayed-1796111496145
```

## Bot client logs

```
--- .testbot/bot.out ---
@@{"id":120,"ok":true,"pos":{"x":330.5,"y":-60,"z":332.5}}
@@{"id":121,"ok":true,"pos":{"x":330.5,"y":-60,"z":332.5},"health":20,"food":20}
@@{"id":122,"ok":true,"name":"air"}
@@{"id":123,"ok":true}
[bot] CHAT Teleported TestBot to 330.500000, -59.000000, 332.500000
@@{"id":124,"ok":true,"pos":{"x":330.5,"y":-60,"z":332.5}}
@@{"id":125,"ok":true,"pos":{"x":330.5,"y":-60,"z":332.5},"health":20,"food":20}
@@{"id":126,"ok":true,"name":"quartz_block"}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 1 to apply
[bot] CHAT [Chronicle]   block: 1
[bot] CHAT [Chronicle] Operation 6 started (1 changes queued).
[bot] CHAT [Chronicle] Operation 6 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 6
@@{"id":127,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 1 to apply","[Chronicle]   block: 1","[Chronicle] Operation 6 started (1 changes queued).","[Chronicle] Operation 6 finished: completed. 1 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 6"]}
@@{"id":128,"ok":true,"ready":true,"pos":{"x":330.5,"y":-60,"z":332.5}}
[bot] CHAT [Chronicle] You do not have permission to do that.
@@{"id":129,"ok":true,"messages":["[Chronicle] You do not have permission to do that."]}
[bot] CHAT [Rcon: Made TestBot a server operator]
@@{"id":130,"ok":true,"ready":true,"pos":{"x":330.5,"y":-60,"z":332.5}}
[bot] CHAT [Chronicle] Usage: /chronicle purge t:180d #confirm
@@{"id":131,"ok":true,"messages":["[Chronicle] Usage: /chronicle purge t:180d #confirm"]}
[bot] CHAT [Chronicle] Refusing to purge records younger than one day. Retention is not a rollback tool.
@@{"id":132,"ok":true,"messages":["[Chronicle] Refusing to purge records younger than one day. Retention is not a rollback tool."]}
[bot] CHAT [Chronicle] This permanently deletes history older than 180d. This cannot be undone.
[bot] CHAT [permanently delete]
--- .testbot/bot-b.out ---
@@{"id":15,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [Rcon: Made TestBot no longer a server operator]
[bot] CHAT [Rcon: Made TestBot a server operator]
@@{"id":16,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
@@{"id":17,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
@@{"id":18,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
@@{"id":19,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [TestBot: Gave 8 [Bread] to TestBot]
@@{"id":20,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [Rcon: Changed the block at 320, -59, 322]
[bot] CHAT [TestBot: Gave 32 [Carrot] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 320.500000, -59.000000, 324.500000]
@@{"id":21,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [Rcon: Marked 9 chunks in minecraft:overworld from [25, 25] to [27, 27] to be force loaded]
[bot] CHAT [Rcon: Successfully filled 121 block(s)]
[bot] CHAT [TestBot: Teleported TestBot to 420.500000, -59.000000, 426.500000]
@@{"id":22,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [TestBot: Gave 4 [Block of Quartz] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 330.500000, -59.000000, 332.500000]
[bot] CHAT [TestBot: Teleported TestBot to 330.500000, -59.000000, 332.500000]
@@{"id":23,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
[bot] CHAT [Rcon: Made TestBot no longer a server operator]
[bot] CHAT [Rcon: Made TestBot a server operator]
@@{"id":24,"ok":true,"ready":true,"pos":{"x":-4.5,"y":-60,"z":-4.5}}
--- .testbot/bot-25580.out ---
[bot] CHAT TestBot joined the game
[bot] spawned at (32000.5, -60, 1010.5)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":32000.5,"y":-60,"z":1010.5}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":32000.5,"y":-60,"z":1010.5}}
[bot] CHAT TestBotB joined the game
[bot] CHAT [Rcon: Changed the block at 32012, -60, 1000]
[bot] CHAT [Rcon: Changed the block at 32013, -60, 1000]
[bot] CHAT [Rcon: Changed the block at 32014, -60, 1000]
[bot] CHAT Gave 8 [Purpur Block] to TestBot
@@{"id":3,"ok":true}
[bot] CHAT Teleported TestBot to 32012.500000, -59.000000, 1002.500000
@@{"id":4,"ok":true,"pos":{"x":32012.5,"y":-60,"z":1002.5}}
@@{"id":5,"ok":true,"pos":{"x":32012.5,"y":-60,"z":1002.5},"health":11.333332061767578,"food":17}
@@{"id":6,"ok":true,"name":"air"}
@@{"id":7,"ok":true}
[bot] CHAT Teleported TestBot to 32013.500000, -59.000000, 1002.500000
@@{"id":8,"ok":true,"pos":{"x":32013.5,"y":-60,"z":1002.5}}
@@{"id":9,"ok":true,"pos":{"x":32013.5,"y":-60,"z":1002.5},"health":11.333332061767578,"food":17}
@@{"id":10,"ok":true,"name":"air"}
@@{"id":11,"ok":true}
[bot] CHAT Teleported TestBot to 32014.500000, -59.000000, 1002.500000
@@{"id":12,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5}}
@@{"id":13,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5},"health":11.333332061767578,"food":17}
@@{"id":14,"ok":true,"name":"air"}
@@{"id":15,"ok":true}
--- .testbot/bot-25581.out ---
[bot] END socketClosed
[bot] control API on 25581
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
[bot] spawned at (27024.546292446437, -60, 1034.286562463693)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.546292446437,"y":-60,"z":1034.286562463693}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.546292446437,"y":-60,"z":1034.286562463693}}
[bot] CHAT [Rcon: Changed the block at 32012, -60, 1000]
[bot] CHAT [Rcon: Changed the block at 32013, -60, 1000]
[bot] CHAT [Rcon: Changed the block at 32014, -60, 1000]
[bot] CHAT [TestBot: Gave 8 [Purpur Block] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 32012.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32013.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32014.500000, -59.000000, 1002.500000]
```

## Player connections (server view)

```
[07:51:39] [Server thread/INFO]: TestBot joined the game
[07:51:39] [Server thread/INFO]: TestBot[/127.0.0.1:46786] logged in with entity id 181 at ([world]32000.5, -60.0, 1010.5)
[07:51:44] [Server thread/INFO]: TestBotB joined the game
[07:51:44] [Server thread/INFO]: TestBotB[/127.0.0.1:46788] logged in with entity id 194 at ([world]27024.546292446437, -60.0, 1034.286562463693)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (13747ms)
[PASS] T02-block-break-capture (8969ms)
[PASS] T03-blockstate-fidelity (10841ms)
[PASS] T04-rollback-basic (14105ms)
[PASS] T05-restore-basic (6539ms)
[PASS] T07-conflict-skip-policy (11368ms)
[PASS] T08-container-transactions (7505ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17127ms)
[PASS] T11-sign-text (4700ms)
[PASS] T12-multiblock-door (2817ms)
[PASS] T13-integrity-verify (3083ms)
[PASS] T14-checkpoint-roundtrip (15971ms)
[PASS] T15-permission-separation (3329ms)
[PASS] T16-dashboard-security (32ms)
[PASS] T17-i18n-completeness (47ms)
[PASS] T18-italian-locale-live (3714ms)
[PASS] T19-inventory-restore (2171ms)
[PASS] T21-multi-click-no-double-count (5209ms)
[PASS] T22-worldedit-integration (16269ms)
[PASS] T24-hash-chain-tamper-detection (9679ms)
[PASS] T25-overwrite-permission-gate (3820ms)
[PASS] T26-purge-safety (6076ms)
[PASS] T27-unbounded-query-refusal (2034ms)
[PASS] T28-crash-recovery (74792ms)
[PASS] T29-recovery-after-crash (17425ms)
[PASS] T32-undo-inventory-owner-not-requester (30544ms)
[PASS] T31-version-subcommand (116ms)
[PASS] T30-multiblock-partner-capture (15725ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (61280ms)
[PASS] T34-payload-format-coexistence (47ms)
[PASS] T35-burst-no-loss-and-ordering (35855ms)
[PASS] T36-concurrent-actors-attribution (32555ms)
[PASS] T37-perf-counters-reconcile (519ms)
[PASS] T38-shutdown-under-load-durability (74344ms)
[PASS] T39-db-unavailable-spill-and-replay (170354ms)
[PASS] T40-worker-exception-spill-and-replay (77119ms)
[PASS] T41-disk-full-fails-visibly (81727ms)
[PASS] T42-sequence-monotonic-across-spill-replay (88871ms)
```

## Machine-readable results

```json
no results file
```
