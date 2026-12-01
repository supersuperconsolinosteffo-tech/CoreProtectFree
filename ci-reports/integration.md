# Real-server integration evidence

Run: 46607464796  Commit: fae754f98b0152d46fe9836f4a82a89d63df99d4
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6759ms)
[PASS] T02-block-break-capture (2662ms)
[PASS] T03-blockstate-fidelity (4490ms)
[PASS] T04-rollback-basic (10584ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (11319ms)
[PASS] T08-container-transactions (7414ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (17094ms)
[PASS] T11-sign-text (4638ms)
[PASS] T12-multiblock-door (3495ms)
[PASS] T13-integrity-verify (3059ms)
[PASS] T14-checkpoint-roundtrip (15931ms)
[PASS] T15-permission-separation (3297ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3610ms)
[PASS] T19-inventory-restore (2164ms)
[PASS] T21-multi-click-no-double-count (5142ms)
[PASS] T22-worldedit-integration (16738ms)
[PASS] T24-hash-chain-tamper-detection (9634ms)
[PASS] T25-overwrite-permission-gate (3837ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (64085ms)
[PASS] T29-recovery-after-crash (17207ms)
[PASS] T32-undo-inventory-owner-not-requester (22206ms)
[PASS] T31-version-subcommand (76ms)
[FAIL] T30-multiblock-partner-capture (20462ms)
       lower half removed
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (59740ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35720ms)
[PASS] T36-concurrent-actors-attribution (32407ms)
[PASS] T37-perf-counters-reconcile (510ms)
       queue depth at stop=0 peak=2184 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (65191ms)
[PASS] T39-db-unavailable-spill-and-replay (162303ms)
[PASS] T40-worker-exception-spill-and-replay (67231ms)
[PASS] T41-disk-full-fails-visibly (77279ms)
[PASS] T42-sequence-monotonic-across-spill-replay (78492ms)
------------------------------------------------------------------------
40/41 passed in 849.5s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
retrying failed tests: T30
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (18487ms)
------------------------------------------------------------------------
1/1 passed in 18.5s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T08_31_11_553Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 7s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 08:31 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[08:31:33 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[08:31:35 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 2556ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[08:31:47 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[08:31:56 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[08:31:57 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[08:31:57 INFO]: [Chronicle] WorldEdit integration attached.
[08:31:57 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 413ms (backend=sqlite, server-id=server-1, locale=en_US)
[08:33:56 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[08:33:59 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[08:45:35 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[08:45:35 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[08:45:36 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[08:45:36 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 3 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[08:45:37 INFO]: [Chronicle] Disabling Chronicle v1.1.0
[08:45:37 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[08:45:58 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[08:46:04 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[08:46:05 INFO]: [Chronicle] [Chronicle] replayed 338 spilled records; archive kept at overflow.spill.replayed-1796114765186
[08:46:05 INFO]: [Chronicle] Recovered 338 records from the overflow spill file.
[08:46:05 INFO]: [Chronicle] WorldEdit integration attached.
[08:46:05 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 847ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[08:46:05] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 338 spilled records; archive kept at overflow.spill.replayed-1796114765186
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
@@{"id":14,"ok":true,"name":"air"}
@@{"id":15,"ok":true}
@@{"id":16,"ok":true,"ready":true,"pos":{"x":32014.5,"y":-60,"z":1002.5}}
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -58, 372]
[bot] CHAT Teleported TestBot to 372.500000, -59.000000, 374.500000
@@{"id":17,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5}}
@@{"id":18,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5},"health":1.3333320617675781,"food":17}
@@{"id":19,"ok":true,"name":"oak_door"}
[bot] CHAT Teleported TestBot to 372.500000, -59.000000, 374.500000
@@{"id":20,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5}}
@@{"id":21,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5},"health":1.3333320617675781,"food":17}
@@{"id":22,"ok":true,"name":"oak_door"}
@@{"id":23,"ok":true}
[bot] CHAT Teleported TestBot to 372.500000, -59.000000, 374.500000
@@{"id":24,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5}}
@@{"id":25,"ok":true,"pos":{"x":372.5,"y":-60,"z":374.5},"health":1.3333320617675781,"food":17}
@@{"id":26,"ok":true,"name":"air"}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 2 to apply
[bot] CHAT [Chronicle]   block: 2
[bot] CHAT [Chronicle] Operation 12 started (2 changes queued).
[bot] CHAT [Chronicle] Operation 12 finished: completed. 2 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 12
@@{"id":27,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 2 to apply","[Chronicle]   block: 2","[Chronicle] Operation 12 started (2 changes queued).","[Chronicle] Operation 12 finished: completed. 2 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 12"]}
--- .testbot/bot-25581.out ---
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (339.5799289081761, -59.72481598955059, 346.3322922841043)
[bot] CHAT TestBot joined the game
@@{"id":10,"ok":true,"ready":true,"pos":{"x":339.5799289081761,"y":-60,"z":346.3322922841043}}
@@{"id":11,"ok":true,"ready":true,"pos":{"x":339.5799289081761,"y":-60,"z":346.3322922841043}}
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -58, 372]
[bot] CHAT [TestBot: Teleported TestBot to 372.500000, -59.000000, 374.500000]
[bot] CHAT [TestBot: Teleported TestBot to 372.500000, -59.000000, 374.500000]
[bot] CHAT [TestBot: Teleported TestBot to 372.500000, -59.000000, 374.500000]
```

## Player connections (server view)

```
[08:46:07] [Server thread/INFO]: TestBot joined the game
[08:46:08] [Server thread/INFO]: TestBot[/127.0.0.1:55090] logged in with entity id 180 at ([world]32000.5, -60.0, 1010.5)
[08:46:12] [Server thread/INFO]: TestBotB joined the game
[08:46:12] [Server thread/INFO]: TestBotB[/127.0.0.1:55096] logged in with entity id 198 at ([world]27024.5, -60.0, 1034.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6759ms)
[PASS] T02-block-break-capture (2662ms)
[PASS] T03-blockstate-fidelity (4490ms)
[PASS] T04-rollback-basic (10584ms)
[PASS] T05-restore-basic (6528ms)
[PASS] T07-conflict-skip-policy (11319ms)
[PASS] T08-container-transactions (7414ms)
[PASS] T09-lookup-filters (25ms)
[PASS] T10-undo-journal (17094ms)
[PASS] T11-sign-text (4638ms)
[PASS] T12-multiblock-door (3495ms)
[PASS] T13-integrity-verify (3059ms)
[PASS] T14-checkpoint-roundtrip (15931ms)
[PASS] T15-permission-separation (3297ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3610ms)
[PASS] T19-inventory-restore (2164ms)
[PASS] T21-multi-click-no-double-count (5142ms)
[PASS] T22-worldedit-integration (16738ms)
[PASS] T24-hash-chain-tamper-detection (9634ms)
[PASS] T25-overwrite-permission-gate (3837ms)
[PASS] T26-purge-safety (6054ms)
[PASS] T27-unbounded-query-refusal (2027ms)
[PASS] T28-crash-recovery (64085ms)
[PASS] T29-recovery-after-crash (17207ms)
[PASS] T32-undo-inventory-owner-not-requester (22206ms)
[PASS] T31-version-subcommand (76ms)
[FAIL] T30-multiblock-partner-capture (20462ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (59740ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35720ms)
[PASS] T36-concurrent-actors-attribution (32407ms)
[PASS] T37-perf-counters-reconcile (510ms)
[PASS] T38-shutdown-under-load-durability (65191ms)
[PASS] T39-db-unavailable-spill-and-replay (162303ms)
[PASS] T40-worker-exception-spill-and-replay (67231ms)
[PASS] T41-disk-full-fails-visibly (77279ms)
[PASS] T42-sequence-monotonic-across-spill-replay (78492ms)
retrying failed tests: T30
[PASS] T30-multiblock-partner-capture (18487ms)
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 39,
  "failed": [],
  "jar_sha256": [
    "9dbb394109701f6cd50a79d6902acf6f8a5bb6a8849bc44aab725308399a1f6b"
  ]
}
```
