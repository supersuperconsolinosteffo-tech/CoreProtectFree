# Real-server integration evidence

Run: 46670715589  Commit: a8de192699560d2b0f435616b6d3460cdb4ca6db
Paper: 1.21 build 130

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13107ms)
[PASS] T02-block-break-capture (8943ms)
[PASS] T03-blockstate-fidelity (5021ms)
[PASS] T04-rollback-basic (10667ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11293ms)
[PASS] T08-container-transactions (7425ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17089ms)
[PASS] T11-sign-text (4599ms)
[PASS] T12-multiblock-door (3524ms)
[PASS] T13-integrity-verify (3064ms)
[PASS] T14-checkpoint-roundtrip (15956ms)
[PASS] T15-permission-separation (3298ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3639ms)
[PASS] T19-inventory-restore (2908ms)
[PASS] T21-multi-click-no-double-count (5178ms)
[PASS] T22-worldedit-integration (16716ms)
[PASS] T24-hash-chain-tamper-detection (10638ms)
[PASS] T25-overwrite-permission-gate (3802ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (64437ms)
[PASS] T29-recovery-after-crash (10978ms)
[PASS] T32-undo-inventory-owner-not-requester (21406ms)
[PASS] T31-version-subcommand (86ms)
[PASS] T30-multiblock-partner-capture (14754ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (99328ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 143, 'ok': False, 'error': 'Digging aborted'}}
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35708ms)
[PASS] T36-concurrent-actors-attribution (32430ms)
[PASS] T37-perf-counters-reconcile (500ms)
       queue depth at stop=0 peak=2720 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (67040ms)
[PASS] T39-db-unavailable-spill-and-replay (163612ms)
[PASS] T40-worker-exception-spill-and-replay (67603ms)
[PASS] T41-disk-full-fails-visibly (78208ms)
[PASS] T42-sequence-monotonic-across-spill-replay (77155ms)
[FAIL] T49-resume-after-crash (76604ms)
       TypeError: argument of type 'NoneType' is not a container or iterable
[FAIL] T50-resume-idempotent (28ms)
       T49 must have completed a resume for this test to mean anything
[FAIL] T51-resume-refuses-conflict (43958ms)
       the applier never reached RUNNING with durable journal records; the kill would not test resume
------------------------------------------------------------------------
41/45 passed in 1015.4s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T33 T49 T50 T51
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
       [harness] server is down; restarting
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (214476ms)
[FAIL] T49-resume-after-crash (44081ms)
       the applier never reached RUNNING with durable journal records; the kill would not test resume
       [harness] server is down; restarting
[FAIL] T50-resume-idempotent (39582ms)
       T49 must have completed a resume for this test to mean anything
[FAIL] T51-resume-refuses-conflict (43898ms)
       the applier never reached RUNNING with durable journal records; the kill would not test resume
------------------------------------------------------------------------
1/4 passed in 342.0s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T14_44_18_924Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 14:44 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[14:44:39 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[14:44:41 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2834ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:44:53 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:45:03 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:45:03 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[14:45:03 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[14:45:04 INFO]: [Chronicle] WorldEdit integration attached.
[14:45:04 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 938ms (backend=sqlite, server-id=server-1, locale=en_US)
[14:47:16 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[14:47:19 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[14:59:29 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[14:59:30 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[14:59:30 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:59:51 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:59:57 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:59:57 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[14:59:57 INFO]: [Chronicle] [Chronicle] replayed 321 spilled records; archive kept at overflow.spill.replayed-1796137197766
[14:59:57 INFO]: [Chronicle] Recovered 321 records from the overflow spill file.
[14:59:58 INFO]: [Chronicle] WorldEdit integration attached.
[14:59:58 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 985ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:01:04 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:01:10 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:01:10 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:01:10 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:01:11 INFO]: [Chronicle] WorldEdit integration attached.
[15:01:11 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 984ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:02:41 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:02:47 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:02:47 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:02:48 INFO]: [Chronicle] WorldEdit integration attached.
[15:02:48 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1116ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:07:00 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:07:06 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:07:06 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:07:06 INFO]: [Chronicle] WorldEdit integration attached.
[15:07:06 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 926ms (backend=sqlite, server-id=server-1, locale=en_US)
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
[bot] spawned at (800.5, -59, 800.5)
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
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
--- .testbot/bot-25581.out ---
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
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
```

## Player connections (server view)

```
[15:07:24] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[15:07:24] [Server thread/INFO]: TestBot left the game
[15:07:26] [Server thread/INFO]: TestBot joined the game
[15:07:26] [Server thread/INFO]: TestBot[/127.0.0.1:54526] logged in with entity id 269 at ([world]800.5, -59.0, 800.5)
[15:07:29] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[15:07:29] [Server thread/INFO]: TestBot left the game
[15:07:31] [Server thread/INFO]: TestBot joined the game
[15:07:31] [Server thread/INFO]: TestBot[/127.0.0.1:55090] logged in with entity id 289 at ([world]800.5, -59.0, 800.5)
[15:07:34] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[15:07:34] [Server thread/INFO]: TestBot left the game
[15:07:36] [Server thread/INFO]: TestBot joined the game
[15:07:36] [Server thread/INFO]: TestBot[/127.0.0.1:55106] logged in with entity id 305 at ([world]800.5, -59.0, 800.5)
[15:07:39] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[15:07:39] [Server thread/INFO]: TestBot left the game
[15:07:41] [Server thread/INFO]: TestBot joined the game
[15:07:41] [Server thread/INFO]: TestBot[/127.0.0.1:58188] logged in with entity id 322 at ([world]800.5, -59.0, 800.5)
[15:07:44] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[15:07:44] [Server thread/INFO]: TestBot left the game
[15:07:46] [Server thread/INFO]: TestBot joined the game
[15:07:46] [Server thread/INFO]: TestBot[/127.0.0.1:58202] logged in with entity id 337 at ([world]800.5, -59.0, 800.5)
[15:07:49] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[15:07:49] [Server thread/INFO]: TestBot left the game
[15:07:52] [Server thread/INFO]: TestBot joined the game
[15:07:52] [Server thread/INFO]: TestBot[/127.0.0.1:33090] logged in with entity id 357 at ([world]800.5, -59.0, 800.5)
[15:07:55] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[15:07:55] [Server thread/INFO]: TestBot left the game
[15:07:57] [Server thread/INFO]: TestBot joined the game
[15:07:57] [Server thread/INFO]: TestBot[/127.0.0.1:33106] logged in with entity id 369 at ([world]800.5, -59.0, 800.5)
[15:08:00] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[15:08:00] [Server thread/INFO]: TestBot left the game
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (13107ms)
[PASS] T02-block-break-capture (8943ms)
[PASS] T03-blockstate-fidelity (5021ms)
[PASS] T04-rollback-basic (10667ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11293ms)
[PASS] T08-container-transactions (7425ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17089ms)
[PASS] T11-sign-text (4599ms)
[PASS] T12-multiblock-door (3524ms)
[PASS] T13-integrity-verify (3064ms)
[PASS] T14-checkpoint-roundtrip (15956ms)
[PASS] T15-permission-separation (3298ms)
[PASS] T16-dashboard-security (27ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3639ms)
[PASS] T19-inventory-restore (2908ms)
[PASS] T21-multi-click-no-double-count (5178ms)
[PASS] T22-worldedit-integration (16716ms)
[PASS] T24-hash-chain-tamper-detection (10638ms)
[PASS] T25-overwrite-permission-gate (3802ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (64437ms)
[PASS] T29-recovery-after-crash (10978ms)
[PASS] T32-undo-inventory-owner-not-requester (21406ms)
[PASS] T31-version-subcommand (86ms)
[PASS] T30-multiblock-partner-capture (14754ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (99328ms)
[PASS] T34-payload-format-coexistence (31ms)
[PASS] T35-burst-no-loss-and-ordering (35708ms)
[PASS] T36-concurrent-actors-attribution (32430ms)
[PASS] T37-perf-counters-reconcile (500ms)
[PASS] T38-shutdown-under-load-durability (67040ms)
[PASS] T39-db-unavailable-spill-and-replay (163612ms)
[PASS] T40-worker-exception-spill-and-replay (67603ms)
[PASS] T41-disk-full-fails-visibly (78208ms)
[PASS] T42-sequence-monotonic-across-spill-replay (77155ms)
[FAIL] T49-resume-after-crash (76604ms)
[FAIL] T50-resume-idempotent (28ms)
[FAIL] T51-resume-refuses-conflict (43958ms)
retrying failed tests: T33 T49 T50 T51
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (214476ms)
[FAIL] T49-resume-after-crash (44081ms)
[FAIL] T50-resume-idempotent (39582ms)
[FAIL] T51-resume-refuses-conflict (43898ms)
```

## Machine-readable results

```json
{
  "total": 42,
  "passed": 39,
  "failed": [
    "T49-resume-after-crash",
    "T50-resume-idempotent",
    "T51-resume-refuses-conflict"
  ],
  "jar_sha256": [
    "b060194486e765fc034828aadba010fa6c188dcfb98310d11eb1a8e4b522d891"
  ]
}
```
