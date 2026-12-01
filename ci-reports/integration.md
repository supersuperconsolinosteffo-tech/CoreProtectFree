# Real-server integration evidence

Run: 46602492994  Commit: e6a7d76a420de9837852a60d2820f60d7273dd6b
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13530ms)
[PASS] T02-block-break-capture (2695ms)
[PASS] T03-blockstate-fidelity (4531ms)
[PASS] T04-rollback-basic (10616ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (11819ms)
[PASS] T08-container-transactions (7415ms)
[PASS] T09-lookup-filters (35ms)
[PASS] T10-undo-journal (17098ms)
[PASS] T11-sign-text (4663ms)
[PASS] T12-multiblock-door (2794ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15943ms)
[PASS] T15-permission-separation (3321ms)
[PASS] T16-dashboard-security (26ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2160ms)
[PASS] T21-multi-click-no-double-count (5149ms)
[PASS] T22-worldedit-integration (16542ms)
[PASS] T24-hash-chain-tamper-detection (10655ms)
[PASS] T25-overwrite-permission-gate (3806ms)
[PASS] T26-purge-safety (6059ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (64156ms)
[PASS] T29-recovery-after-crash (17278ms)
[PASS] T32-undo-inventory-owner-not-requester (33996ms)
[PASS] T31-version-subcommand (87ms)
[FAIL] T30-multiblock-partner-capture (9024ms)
       lower half removed: expected 'air', got 'oak_door'
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57955ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35717ms)
[PASS] T36-concurrent-actors-attribution (32422ms)
[PASS] T37-perf-counters-reconcile (497ms)
       queue depth at stop=0 peak=2095 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (65135ms)
[PASS] T39-db-unavailable-spill-and-replay (162953ms)
[PASS] T40-worker-exception-spill-and-replay (67615ms)
[PASS] T41-disk-full-fails-visibly (73816ms)
[PASS] T42-sequence-monotonic-across-spill-replay (75116ms)
------------------------------------------------------------------------
40/41 passed in 849.9s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
retrying failed tests: T30
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[FAIL] T30-multiblock-partner-capture (8684ms)
       upper half must exist before the break: expected 'oak_door', got None
------------------------------------------------------------------------
0/1 passed in 8.7s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T07_56_42_543Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 07:56 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[07:57:05 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[07:57:07 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 2606ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[07:57:19 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[07:57:29 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[07:57:29 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[07:57:29 INFO]: [Chronicle] WorldEdit integration attached.
[07:57:29 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 679ms (backend=sqlite, server-id=server-1, locale=en_US)
[07:59:36 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[07:59:39 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[08:11:12 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[08:11:13 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[08:11:13 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[08:11:13 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[08:11:14 INFO]: [Chronicle] Disabling Chronicle v1.1.0
[08:11:14 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[08:11:35 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[08:11:40 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[08:11:41 INFO]: [Chronicle] [Chronicle] replayed 340 spilled records; archive kept at overflow.spill.replayed-1796112701639
[08:11:41 INFO]: [Chronicle] Recovered 340 records from the overflow spill file.
[08:11:42 INFO]: [Chronicle] WorldEdit integration attached.
[08:11:42 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 1112ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[08:11:41] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 340 spilled records; archive kept at overflow.spill.replayed-1796112701639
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
@@{"id":12,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5}}
@@{"id":13,"ok":true,"pos":{"x":32014.5,"y":-60,"z":1002.5},"health":19.333332061767578,"food":17}
@@{"id":14,"ok":true,"name":"air"}
@@{"id":15,"ok":true}
@@{"id":16,"ok":true,"ready":true,"pos":{"x":32014.5,"y":-60,"z":1002.5}}
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -58, 372]
@@{"id":17,"ok":true,"name":null}
@@{"id":18,"ok":true,"name":null}
@@{"id":19,"ok":true,"name":null}
@@{"id":20,"ok":true,"name":null}
@@{"id":21,"ok":true,"name":null}
@@{"id":22,"ok":true,"name":null}
@@{"id":23,"ok":true,"name":null}
@@{"id":24,"ok":true,"name":null}
@@{"id":25,"ok":true,"name":null}
@@{"id":26,"ok":true,"name":null}
@@{"id":27,"ok":true,"name":null}
@@{"id":28,"ok":true,"name":null}
@@{"id":29,"ok":true,"name":null}
@@{"id":30,"ok":true,"name":null}
@@{"id":31,"ok":true,"name":null}
@@{"id":32,"ok":true,"name":null}
@@{"id":33,"ok":true,"name":null}
--- .testbot/bot-25581.out ---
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
@@{"id":3,"ok":true,"ready":true,"pos":{"x":27024.5,"y":-60,"z":1034.5}}
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -59, 372]
[bot] CHAT [Rcon: Changed the block at 372, -58, 372]
```

## Player connections (server view)

```
[08:11:44] [Server thread/INFO]: TestBot joined the game
[08:11:44] [Server thread/INFO]: TestBot[/127.0.0.1:34392] logged in with entity id 153 at ([world]32000.5, -60.0, 1010.5)
[08:11:49] [Server thread/INFO]: TestBotB joined the game
[08:11:49] [Server thread/INFO]: TestBotB[/127.0.0.1:34396] logged in with entity id 189 at ([world]27024.5, -60.0, 1034.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (13530ms)
[PASS] T02-block-break-capture (2695ms)
[PASS] T03-blockstate-fidelity (4531ms)
[PASS] T04-rollback-basic (10616ms)
[PASS] T05-restore-basic (6530ms)
[PASS] T07-conflict-skip-policy (11819ms)
[PASS] T08-container-transactions (7415ms)
[PASS] T09-lookup-filters (35ms)
[PASS] T10-undo-journal (17098ms)
[PASS] T11-sign-text (4663ms)
[PASS] T12-multiblock-door (2794ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (15943ms)
[PASS] T15-permission-separation (3321ms)
[PASS] T16-dashboard-security (26ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3617ms)
[PASS] T19-inventory-restore (2160ms)
[PASS] T21-multi-click-no-double-count (5149ms)
[PASS] T22-worldedit-integration (16542ms)
[PASS] T24-hash-chain-tamper-detection (10655ms)
[PASS] T25-overwrite-permission-gate (3806ms)
[PASS] T26-purge-safety (6059ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (64156ms)
[PASS] T29-recovery-after-crash (17278ms)
[PASS] T32-undo-inventory-owner-not-requester (33996ms)
[PASS] T31-version-subcommand (87ms)
[FAIL] T30-multiblock-partner-capture (9024ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57955ms)
[PASS] T34-payload-format-coexistence (30ms)
[PASS] T35-burst-no-loss-and-ordering (35717ms)
[PASS] T36-concurrent-actors-attribution (32422ms)
[PASS] T37-perf-counters-reconcile (497ms)
[PASS] T38-shutdown-under-load-durability (65135ms)
[PASS] T39-db-unavailable-spill-and-replay (162953ms)
[PASS] T40-worker-exception-spill-and-replay (67615ms)
[PASS] T41-disk-full-fails-visibly (73816ms)
[PASS] T42-sequence-monotonic-across-spill-replay (75116ms)
retrying failed tests: T30
[FAIL] T30-multiblock-partner-capture (8684ms)
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 38,
  "failed": [
    "T30-multiblock-partner-capture"
  ],
  "jar_sha256": [
    "f2267af7d2b1c102460a4dc93da5e947298125b4e65f69c3f78c0b059ae20e3e"
  ]
}
```
