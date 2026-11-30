# Real-server integration evidence

Run: 46515253019  Commit: 314457ee88d50525afc458bb74c04199fa0fb43c
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (10186ms)
[PASS] T02-block-break-capture (2671ms)
[PASS] T03-blockstate-fidelity (4594ms)
[PASS] T04-rollback-basic (10656ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (11338ms)
[PASS] T08-container-transactions (7453ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17134ms)
[PASS] T11-sign-text (4704ms)
[PASS] T12-multiblock-door (2810ms)
[PASS] T13-integrity-verify (3073ms)
[PASS] T14-checkpoint-roundtrip (15967ms)
[PASS] T15-permission-separation (3307ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3668ms)
[PASS] T19-inventory-restore (2165ms)
[PASS] T21-multi-click-no-double-count (5198ms)
[PASS] T22-worldedit-integration (17277ms)
[PASS] T24-hash-chain-tamper-detection (9684ms)
[PASS] T25-overwrite-permission-gate (3811ms)
[PASS] T26-purge-safety (6070ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (74157ms)
[PASS] T29-recovery-after-crash (17368ms)
[PASS] T32-undo-inventory-owner-not-requester (34447ms)
[PASS] T31-version-subcommand (96ms)
[PASS] T30-multiblock-partner-capture (23239ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (73469ms)
       timed out after 30s waiting for all six fixture digs to be recorded
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35885ms)
[PASS] T36-concurrent-actors-attribution (32521ms)
[PASS] T37-perf-counters-reconcile (522ms)
       queue depth at stop=0 peak=2865 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (74405ms)
[PASS] T39-db-unavailable-spill-and-replay (170851ms)
[PASS] T40-worker-exception-spill-and-replay (77195ms)
[PASS] T41-disk-full-fails-visibly (81174ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84743ms)
------------------------------------------------------------------------
40/41 passed in 930.5s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
retrying failed tests: T33
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (37603ms)
       dig failed at 348,-59,320: {'id': 27, 'ok': False, 'error': 'Digging aborted'}
------------------------------------------------------------------------
0/1 passed in 37.6s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-11-30T21_18_39_172Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 10s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Nov 30 21:18 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[21:19:05 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[21:19:09 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 3260ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[21:19:25 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[21:19:39 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[21:19:39 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[21:19:39 INFO]: [Chronicle] WorldEdit integration attached.
[21:19:39 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 636ms (backend=sqlite, server-id=server-1, locale=en_US)
[21:21:42 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[21:21:44 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[21:34:29 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[21:34:29 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[21:34:30 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[21:34:34 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[21:34:34 INFO]: [Chronicle] Disabling Chronicle v1.1.0
[21:34:34 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[21:35:00 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[21:35:08 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[21:35:09 INFO]: [Chronicle] [Chronicle] replayed 284 spilled records; archive kept at overflow.spill.replayed-1796074509380
[21:35:09 INFO]: [Chronicle] Recovered 284 records from the overflow spill file.
[21:35:10 INFO]: [Chronicle] WorldEdit integration attached.
[21:35:10 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 1349ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[21:35:09] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 284 spilled records; archive kept at overflow.spill.replayed-1796074509380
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
[bot] CHAT [Rcon: Changed the block at 342, -59, 320]
[bot] CHAT [Rcon: Changed the block at 342, -59, 320]
[bot] CHAT [Rcon: Changed the block at 344, -59, 320]
[bot] CHAT [Rcon: Changed the block at 346, -59, 320]
[bot] CHAT [Rcon: Changed the block at 346, -59, 320]
[bot] CHAT [Rcon: Changed the block at 348, -59, 320]
[bot] CHAT [Rcon: Changed the block at 350, -59, 320]
[bot] CHAT Teleported TestBot to 340.500000, -59.000000, 322.500000
@@{"id":18,"ok":true,"pos":{"x":340.5,"y":-60,"z":322.5}}
@@{"id":19,"ok":true}
[bot] CHAT Teleported TestBot to 342.500000, -59.000000, 322.500000
@@{"id":20,"ok":true,"pos":{"x":342.5,"y":-60,"z":322.5}}
@@{"id":21,"ok":true}
[bot] CHAT Teleported TestBot to 344.500000, -59.000000, 322.500000
@@{"id":22,"ok":true,"pos":{"x":344.5,"y":-60,"z":322.5}}
@@{"id":23,"ok":true}
[bot] CHAT Teleported TestBot to 346.500000, -59.000000, 322.500000
@@{"id":24,"ok":true,"pos":{"x":346.5,"y":-60,"z":322.5}}
[bot] CHAT TestBotB left the game
[bot] CHAT TestBotB joined the game
@@{"id":25,"ok":true}
[bot] CHAT Teleported TestBot to 348.500000, -59.000000, 322.500000
@@{"id":26,"ok":true,"pos":{"x":348.5,"y":-60,"z":322.5}}
[bot] CHAT TestBot was slain by Slime
@@{"id":27,"ok":false,"error":"Digging aborted"}
--- .testbot/bot-25581.out ---
[bot] CHAT [Rcon: Changed the block at 346, -59, 320]
[bot] CHAT [Rcon: Changed the block at 348, -59, 320]
[bot] CHAT [Rcon: Changed the block at 350, -59, 320]
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 342.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 344.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 346.500000, -59.000000, 322.500000]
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
[bot] spawned at (8.477167964639078, -59.72481598955059, 0.28293969519641393)
[bot] CHAT [TestBot: Teleported TestBot to 348.500000, -59.000000, 322.500000]
[bot] CHAT TestBot was slain by Slime
```

## Player connections (server view)

```
[21:35:14] [Server thread/INFO]: TestBot joined the game
[21:35:14] [Server thread/INFO]: TestBot[/127.0.0.1:48850] logged in with entity id 184 at ([world]32000.5, -60.0, 1010.5)
[21:35:19] [Server thread/INFO]: TestBotB joined the game
[21:35:19] [Server thread/INFO]: TestBotB[/127.0.0.1:48852] logged in with entity id 202 at ([world]8.611613771144008, -60.0, 0.11082665787676324)
[21:35:47] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[21:35:47] [Server thread/INFO]: TestBotB left the game
[21:35:49] [Server thread/INFO]: TestBotB joined the game
[21:35:49] [Server thread/INFO]: TestBotB[/127.0.0.1:49242] logged in with entity id 333 at ([world]8.477167964639078, -59.72481598955059, 0.28293969519641393)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (10186ms)
[PASS] T02-block-break-capture (2671ms)
[PASS] T03-blockstate-fidelity (4594ms)
[PASS] T04-rollback-basic (10656ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (11338ms)
[PASS] T08-container-transactions (7453ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17134ms)
[PASS] T11-sign-text (4704ms)
[PASS] T12-multiblock-door (2810ms)
[PASS] T13-integrity-verify (3073ms)
[PASS] T14-checkpoint-roundtrip (15967ms)
[PASS] T15-permission-separation (3307ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (37ms)
[PASS] T18-italian-locale-live (3668ms)
[PASS] T19-inventory-restore (2165ms)
[PASS] T21-multi-click-no-double-count (5198ms)
[PASS] T22-worldedit-integration (17277ms)
[PASS] T24-hash-chain-tamper-detection (9684ms)
[PASS] T25-overwrite-permission-gate (3811ms)
[PASS] T26-purge-safety (6070ms)
[PASS] T27-unbounded-query-refusal (2032ms)
[PASS] T28-crash-recovery (74157ms)
[PASS] T29-recovery-after-crash (17368ms)
[PASS] T32-undo-inventory-owner-not-requester (34447ms)
[PASS] T31-version-subcommand (96ms)
[PASS] T30-multiblock-partner-capture (23239ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (73469ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35885ms)
[PASS] T36-concurrent-actors-attribution (32521ms)
[PASS] T37-perf-counters-reconcile (522ms)
[PASS] T38-shutdown-under-load-durability (74405ms)
[PASS] T39-db-unavailable-spill-and-replay (170851ms)
[PASS] T40-worker-exception-spill-and-replay (77195ms)
[PASS] T41-disk-full-fails-visibly (81174ms)
[PASS] T42-sequence-monotonic-across-spill-replay (84743ms)
retrying failed tests: T33
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (37603ms)
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 38,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback"
  ],
  "jar_sha256": [
    "243ae037fc588d45d07871a1864312c644f3cb1919b87f6efbba9fd80c42e21e"
  ]
}
```
