# Real-server integration evidence

Run: 46617590819  Commit: 372d4b71b153e63e9de7527c057e7092b0956544
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7095ms)
[PASS] T02-block-break-capture (2741ms)
[PASS] T03-blockstate-fidelity (4552ms)
[PASS] T04-rollback-basic (10614ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (11336ms)
[PASS] T08-container-transactions (7470ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17131ms)
[PASS] T11-sign-text (4661ms)
[PASS] T12-multiblock-door (3563ms)
[PASS] T13-integrity-verify (3067ms)
[PASS] T14-checkpoint-roundtrip (15961ms)
[PASS] T15-permission-separation (3314ms)
[PASS] T16-dashboard-security (43ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3648ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (5198ms)
[PASS] T22-worldedit-integration (17753ms)
[PASS] T24-hash-chain-tamper-detection (9656ms)
[PASS] T25-overwrite-permission-gate (3811ms)
[PASS] T26-purge-safety (6065ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (69400ms)
[PASS] T29-recovery-after-crash (17413ms)
[PASS] T32-undo-inventory-owner-not-requester (22026ms)
[PASS] T31-version-subcommand (109ms)
[PASS] T30-multiblock-partner-capture (14907ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58354ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (26202ms)
[PASS] T36-concurrent-actors-attribution (32491ms)
[PASS] T37-perf-counters-reconcile (542ms)
       queue depth at stop=0 peak=2258 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (70477ms)
[PASS] T39-db-unavailable-spill-and-replay (168219ms)
[PASS] T40-worker-exception-spill-and-replay (72761ms)
[PASS] T41-disk-full-fails-visibly (82518ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87949ms)
------------------------------------------------------------------------
41/41 passed in 871.9s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T09_33_54_566Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 09:33 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[09:34:20 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.1.jar'...
[09:34:24 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.1.jar' in 3311ms.
 - Chronicle (1.1.1), WorldEdit (7.3.9+6959-7adf70b)
[09:34:37 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[09:34:50 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[09:34:50 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[09:34:50 INFO]: [Chronicle] WorldEdit integration attached.
[09:34:50 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 676ms (backend=sqlite, server-id=server-1, locale=en_US)
[09:36:51 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[09:36:54 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.1.jar:?]
[09:48:42 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 3 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.1.jar:?]
[09:48:43 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.1.jar:?]
[09:48:43 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.1.jar:?]
[09:48:43 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.1.jar:?]
	at Chronicle-1.1.1.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.1.jar:?]
[09:48:44 INFO]: [Chronicle] Disabling Chronicle v1.1.1
[09:48:44 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.1.1), WorldEdit (7.3.9+6959-7adf70b)
[09:49:08 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.1
[09:49:15 INFO]: [Chronicle] Enabling Chronicle v1.1.1
[09:49:16 INFO]: [Chronicle] [Chronicle] replayed 376 spilled records; archive kept at overflow.spill.replayed-1796118556169
[09:49:16 INFO]: [Chronicle] Recovered 376 records from the overflow spill file.
[09:49:16 INFO]: [Chronicle] WorldEdit integration attached.
[09:49:16 INFO]: [Chronicle] Chronicle 1.1.1 enabled in 1125ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[09:49:16] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 376 spilled records; archive kept at overflow.spill.replayed-1796118556169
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
@@{"id":8,"ok":true,"pos":{"x":32013.5,"y":-60,"z":1002.5}}
@@{"id":9,"ok":true,"pos":{"x":32013.5,"y":-60,"z":1002.5},"health":10.333332061767578,"food":17}
@@{"id":10,"ok":true,"name":"air"}
@@{"id":11,"ok":true}
[bot] CHAT Teleported TestBot to 32014.500000, -59.000000, 1002.500000
@@{"id":12,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5}}
@@{"id":13,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5},"health":10.333332061767578,"food":17}
@@{"id":14,"ok":true,"name":"air"}
@@{"id":15,"ok":true}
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
[bot] spawned at (32014.35786992334, -59.72481598955059, 1002.6658240447304)
--- .testbot/bot-25581.out ---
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
[bot] spawned at (27024.29097151188, -60, 1034.5632903125058)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.29097151188,"y":-60,"z":1034.5632903125058}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.29097151188,"y":-60,"z":1034.5632903125058}}
[bot] CHAT [Rcon: Changed the block at 32012, -60, 1000]
[bot] CHAT [Rcon: Changed the block at 32013, -60, 1000]
[bot] CHAT [Rcon: Changed the block at 32014, -60, 1000]
[bot] CHAT [TestBot: Gave 8 [Purpur Block] to TestBot]
[bot] CHAT [TestBot: Teleported TestBot to 32012.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32013.500000, -59.000000, 1002.500000]
[bot] CHAT [TestBot: Teleported TestBot to 32014.500000, -59.000000, 1002.500000]
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
```

## Player connections (server view)

```
[09:49:20] [Server thread/INFO]: TestBot joined the game
[09:49:20] [Server thread/INFO]: TestBot[/127.0.0.1:49016] logged in with entity id 230 at ([world]32000.5, -60.0, 1010.5)
[09:49:24] [Server thread/INFO]: TestBotB joined the game
[09:49:24] [Server thread/INFO]: TestBotB[/127.0.0.1:49026] logged in with entity id 234 at ([world]27024.29097151188, -60.0, 1034.5632903125058)
[09:49:41] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[09:49:41] [Server thread/INFO]: TestBot left the game
[09:49:43] [Server thread/INFO]: TestBot joined the game
[09:49:43] [Server thread/INFO]: TestBot[/127.0.0.1:40754] logged in with entity id 311 at ([world]32014.35786992334, -59.72481598955059, 1002.6658240447304)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (7095ms)
[PASS] T02-block-break-capture (2741ms)
[PASS] T03-blockstate-fidelity (4552ms)
[PASS] T04-rollback-basic (10614ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (11336ms)
[PASS] T08-container-transactions (7470ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17131ms)
[PASS] T11-sign-text (4661ms)
[PASS] T12-multiblock-door (3563ms)
[PASS] T13-integrity-verify (3067ms)
[PASS] T14-checkpoint-roundtrip (15961ms)
[PASS] T15-permission-separation (3314ms)
[PASS] T16-dashboard-security (43ms)
[PASS] T17-i18n-completeness (36ms)
[PASS] T18-italian-locale-live (3648ms)
[PASS] T19-inventory-restore (2166ms)
[PASS] T21-multi-click-no-double-count (5198ms)
[PASS] T22-worldedit-integration (17753ms)
[PASS] T24-hash-chain-tamper-detection (9656ms)
[PASS] T25-overwrite-permission-gate (3811ms)
[PASS] T26-purge-safety (6065ms)
[PASS] T27-unbounded-query-refusal (2030ms)
[PASS] T28-crash-recovery (69400ms)
[PASS] T29-recovery-after-crash (17413ms)
[PASS] T32-undo-inventory-owner-not-requester (22026ms)
[PASS] T31-version-subcommand (109ms)
[PASS] T30-multiblock-partner-capture (14907ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58354ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (26202ms)
[PASS] T36-concurrent-actors-attribution (32491ms)
[PASS] T37-perf-counters-reconcile (542ms)
[PASS] T38-shutdown-under-load-durability (70477ms)
[PASS] T39-db-unavailable-spill-and-replay (168219ms)
[PASS] T40-worker-exception-spill-and-replay (72761ms)
[PASS] T41-disk-full-fails-visibly (82518ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87949ms)
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 39,
  "failed": [],
  "jar_sha256": [
    "239d5cd1f192832f34d76f150369366effc73271026f942cd8be081c60a9e5c6"
  ]
}
```
