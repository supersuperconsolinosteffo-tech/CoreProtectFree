# Real-server integration evidence

Run: 46676286284  Commit: 8c0eb13de62242330a9c90f630877b204f9644ed
Paper: 1.21 build 130

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6953ms)
[PASS] T02-block-break-capture (2718ms)
[PASS] T03-blockstate-fidelity (4539ms)
[PASS] T04-rollback-basic (10572ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11320ms)
[PASS] T08-container-transactions (7376ms)
[PASS] T09-lookup-filters (30ms)
[PASS] T10-undo-journal (17079ms)
[PASS] T11-sign-text (4659ms)
[PASS] T12-multiblock-door (3533ms)
[PASS] T13-integrity-verify (3057ms)
[PASS] T14-checkpoint-roundtrip (15936ms)
[PASS] T15-permission-separation (3287ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (33ms)
[PASS] T18-italian-locale-live (3632ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (5159ms)
[PASS] T22-worldedit-integration (16562ms)
[PASS] T24-hash-chain-tamper-detection (9650ms)
[PASS] T25-overwrite-permission-gate (3797ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (69771ms)
[PASS] T29-recovery-after-crash (17209ms)
[PASS] T32-undo-inventory-owner-not-requester (21429ms)
[PASS] T31-version-subcommand (93ms)
[FAIL] T30-multiblock-partner-capture (58963ms)
       door dig failed: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 59, 'ok': True}}
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58200ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (32758ms)
[PASS] T36-concurrent-actors-attribution (32499ms)
[PASS] T37-perf-counters-reconcile (515ms)
       queue depth at stop=0 peak=2701 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (72379ms)
[PASS] T39-db-unavailable-spill-and-replay (165353ms)
[PASS] T40-worker-exception-spill-and-replay (69417ms)
[PASS] T41-disk-full-fails-visibly (82936ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87086ms)
[FAIL] T49-resume-after-crash (70299ms)
       the region must NOT be fully rolled back yet, or resume has nothing to do
[FAIL] T50-resume-idempotent (49ms)
       T49 must have completed a resume for this test to mean anything
[FAIL] T51-resume-refuses-conflict (79409ms)
       a conflicting position must refuse the resume with an explanation. operations: #13 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796138881110 a:[block]'; #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796138810982 a:[block]'; #11 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796138237558 w:world r:24 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796138176393 w:world a:[inventory]'; #8 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796138224539 w:world r:12 a:[block]'
------------------------------------------------------------------------
41/45 passed in 1065.1s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T30 T49 T50 T51
Chronicle real-server suite: 4 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (21117ms)
[FAIL] T49-resume-after-crash (102591ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #14 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796139077198 w:world r:12 a:[block]'; #13 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796138881110 a:[block]'; #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796138810982 a:[block]'; #11 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796138237558 w:world r:24 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796138176393 w:world a:[inventory]'
[FAIL] T50-resume-idempotent (36ms)
       T49 must have completed a resume for this test to mean anything
[FAIL] T51-resume-refuses-conflict (102898ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #14 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796139077198 w:world r:12 a:[block]'; #13 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796138881110 a:[block]'; #12 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796138810982 a:[block]'; #11 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796138237558 w:world r:24 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796138176393 w:world a:[inventory]'
------------------------------------------------------------------------
1/4 passed in 226.6s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T15_13_06_549Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 15:13 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[15:13:28 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[15:13:31 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3000ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:13:43 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:13:53 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:13:54 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:13:54 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[15:13:54 INFO]: [Chronicle] WorldEdit integration attached.
[15:13:54 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 476ms (backend=sqlite, server-id=server-1, locale=en_US)
[15:15:54 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[15:15:56 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[15:28:31 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[15:28:31 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:28:54 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:29:01 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:29:02 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:29:02 INFO]: [Chronicle] [Chronicle] replayed 375 spilled records; archive kept at overflow.spill.replayed-1796138942411
[15:29:02 INFO]: [Chronicle] Recovered 375 records from the overflow spill file.
[15:29:03 INFO]: [Chronicle] WorldEdit integration attached.
[15:29:03 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1155ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:30:18 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:30:25 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:30:26 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:30:26 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:30:27 INFO]: [Chronicle] WorldEdit integration attached.
[15:30:27 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1305ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:31:30 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:31:38 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:31:38 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:31:38 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[15:31:39 INFO]: [Chronicle] WorldEdit integration attached.
[15:31:39 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1287ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:33:44 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:33:51 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:33:52 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:33:52 INFO]: [Chronicle] WorldEdit integration attached.
[15:33:52 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1041ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:35:27 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:35:34 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:35:34 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:35:35 INFO]: [Chronicle] WorldEdit integration attached.
[15:35:35 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1212ms (backend=sqlite, server-id=server-1, locale=en_US)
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
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
[bot] END socketClosed
[bot] control API on 25580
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
[bot] spawned at (800.5, -59, 800.5)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":800.5,"y":-59.23363200604248,"z":800.5}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":800.5,"y":-60,"z":800.5}}
[bot] CHAT TestBotB joined the game
--- .testbot/bot-25581.out ---
  errno: -111,
  code: 'ECONNREFUSED',
  syscall: 'connect',
  address: '127.0.0.1',
  port: 25565
}
[bot] ERROR connect ECONNREFUSED 127.0.0.1:25565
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
[bot] spawned at (27024.5, -60, 1034.5)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.5,"y":-60,"z":1034.5}}
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.5,"y":-60,"z":1034.5}}
```

## Player connections (server view)

```
[15:35:38] [Server thread/INFO]: TestBot joined the game
[15:35:38] [Server thread/INFO]: TestBot[/127.0.0.1:33850] logged in with entity id 176 at ([world]800.5, -59.0, 800.5)
[15:35:43] [Server thread/INFO]: TestBotB joined the game
[15:35:43] [Server thread/INFO]: TestBotB[/127.0.0.1:41160] logged in with entity id 200 at ([world]27024.5, -60.0, 1034.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6953ms)
[PASS] T02-block-break-capture (2718ms)
[PASS] T03-blockstate-fidelity (4539ms)
[PASS] T04-rollback-basic (10572ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11320ms)
[PASS] T08-container-transactions (7376ms)
[PASS] T09-lookup-filters (30ms)
[PASS] T10-undo-journal (17079ms)
[PASS] T11-sign-text (4659ms)
[PASS] T12-multiblock-door (3533ms)
[PASS] T13-integrity-verify (3057ms)
[PASS] T14-checkpoint-roundtrip (15936ms)
[PASS] T15-permission-separation (3287ms)
[PASS] T16-dashboard-security (24ms)
[PASS] T17-i18n-completeness (33ms)
[PASS] T18-italian-locale-live (3632ms)
[PASS] T19-inventory-restore (2156ms)
[PASS] T21-multi-click-no-double-count (5159ms)
[PASS] T22-worldedit-integration (16562ms)
[PASS] T24-hash-chain-tamper-detection (9650ms)
[PASS] T25-overwrite-permission-gate (3797ms)
[PASS] T26-purge-safety (6058ms)
[PASS] T27-unbounded-query-refusal (2026ms)
[PASS] T28-crash-recovery (69771ms)
[PASS] T29-recovery-after-crash (17209ms)
[PASS] T32-undo-inventory-owner-not-requester (21429ms)
[PASS] T31-version-subcommand (93ms)
[FAIL] T30-multiblock-partner-capture (58963ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58200ms)
[PASS] T34-payload-format-coexistence (34ms)
[PASS] T35-burst-no-loss-and-ordering (32758ms)
[PASS] T36-concurrent-actors-attribution (32499ms)
[PASS] T37-perf-counters-reconcile (515ms)
[PASS] T38-shutdown-under-load-durability (72379ms)
[PASS] T39-db-unavailable-spill-and-replay (165353ms)
[PASS] T40-worker-exception-spill-and-replay (69417ms)
[PASS] T41-disk-full-fails-visibly (82936ms)
[PASS] T42-sequence-monotonic-across-spill-replay (87086ms)
[FAIL] T49-resume-after-crash (70299ms)
[FAIL] T50-resume-idempotent (49ms)
[FAIL] T51-resume-refuses-conflict (79409ms)
retrying failed tests: T30 T49 T50 T51
[PASS] T30-multiblock-partner-capture (21117ms)
[FAIL] T49-resume-after-crash (102591ms)
[FAIL] T50-resume-idempotent (36ms)
[FAIL] T51-resume-refuses-conflict (102898ms)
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
