# Real-server integration evidence

Run: 46692355878  Commit: db98f6b3c5d3c672e7d3f56abdf4466d6f3fb57a
Paper: 1.21 build 130

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6993ms)
[PASS] T02-block-break-capture (2756ms)
[PASS] T03-blockstate-fidelity (4597ms)
[PASS] T04-rollback-basic (10610ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (11326ms)
[PASS] T08-container-transactions (7471ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17122ms)
[PASS] T11-sign-text (4678ms)
[PASS] T12-multiblock-door (3861ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (16001ms)
[PASS] T15-permission-separation (3321ms)
[PASS] T16-dashboard-security (37ms)
[PASS] T17-i18n-completeness (45ms)
[PASS] T18-italian-locale-live (3666ms)
[PASS] T19-inventory-restore (2167ms)
[PASS] T21-multi-click-no-double-count (5200ms)
[PASS] T22-worldedit-integration (16251ms)
[PASS] T24-hash-chain-tamper-detection (9725ms)
[PASS] T25-overwrite-permission-gate (3833ms)
[PASS] T26-purge-safety (6073ms)
[PASS] T27-unbounded-query-refusal (2035ms)
[PASS] T28-crash-recovery (71899ms)
[PASS] T29-recovery-after-crash (11187ms)
[PASS] T32-undo-inventory-owner-not-requester (22298ms)
[PASS] T31-version-subcommand (125ms)
[PASS] T30-multiblock-partner-capture (14808ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (104042ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35816ms)
[PASS] T36-concurrent-actors-attribution (32565ms)
[PASS] T37-perf-counters-reconcile (524ms)
       queue depth at stop=0 peak=2004 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (72084ms)
[PASS] T39-db-unavailable-spill-and-replay (170499ms)
[PASS] T40-worker-exception-spill-and-replay (75074ms)
[PASS] T41-disk-full-fails-visibly (82554ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89153ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...', '[Chronicle] No records matched; nothing to do.']
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
       [crash] newest op #12 ROLLBACK COMPLETED plan=6 applied=6 centre=True
[FAIL] T49-resume-after-crash (159328ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #12 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796143076446 w:world r:24 a:[block]'; #11 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796143098041 w:world r:12 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796143012832 w:world a:[inventory]'; #8 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796143060879 w:world r:12 a:[block]'; #7 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796142880102 a:[block]'
[FAIL] T50-resume-idempotent (43ms)
       T49 must have completed a resume for this test to mean anything
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [conflict] resume replies: ['Operation 13 (INTERRUPTED): 27641 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 32509 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 13.', 'TestBot joined the game']
[PASS] T51-resume-refuses-conflict (90844ms)
------------------------------------------------------------------------
42/44 passed in 1180.3s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (44 total recorded)
retrying failed tests: T49 T50
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
       [crash] newest op #13 ROLLBACK INTERRUPTED plan=27642 applied=256 centre=True
[FAIL] T49-resume-after-crash (165692ms)
       the applier never reached RUNNING with applied journal records; the kill would not test resume. operations: #13 ROLLBACK INTERRUPTED applied=0 skipped=0 conflicts=0 params='u:TestBot since:1796143828858 w:world r:104 a:[block]'; #12 ROLLBACK COMPLETED applied=6 skipped=0 conflicts=0 params='u:TestBot since:1796143076446 w:world r:24 a:[block]'; #11 ROLLBACK COMPLETED applied=2 skipped=0 conflicts=0 params='u:TestBot since:1796143098041 w:world r:12 a:[block]'; #10 UNDO COMPLETED applied=1 skipped=0 conflicts=0 params='undo-of:9'; #9 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBotB since:1796143012832 w:world a:[inventory]'; #8 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 params='u:TestBot since:1796143060879 w:world r:12 a:[block]'
[FAIL] T50-resume-idempotent (36ms)
       T49 must have completed a resume for this test to mean anything
------------------------------------------------------------------------
0/2 passed in 165.7s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (44 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T16_33_33_685Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 16:33 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[16:34:01 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:34:04 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3413ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:34:18 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:34:32 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:34:33 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:34:33 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:34:33 INFO]: [Chronicle] WorldEdit integration attached.
[16:34:33 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 565ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:36:34 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:36:36 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[16:49:22 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[16:49:23 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:49:23 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:49:49 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:49:57 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:49:57 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:49:58 INFO]: [Chronicle] [Chronicle] replayed 351 spilled records; archive kept at overflow.spill.replayed-1796143798143
[16:49:58 INFO]: [Chronicle] Recovered 351 records from the overflow spill file.
[16:49:58 INFO]: [Chronicle] WorldEdit integration attached.
[16:49:58 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1660ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:52:41 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:52:48 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:52:48 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:52:49 INFO]: [Chronicle] WorldEdit integration attached.
[16:52:49 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 750ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:54:01 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:54:08 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:54:08 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:54:09 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:54:09 INFO]: [Chronicle] WorldEdit integration attached.
[16:54:09 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 920ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:56:57 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:57:04 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:57:05 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:57:05 INFO]: [Chronicle] WorldEdit integration attached.
[16:57:05 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 989ms (backend=sqlite, server-id=server-1, locale=en_US)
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
@@{"id":1,"ok":true,"ready":false,"pos":{"x":748.5,"y":-59,"z":748.5}}
[bot] spawned at (748.5, -59, 748.5)
@@{"id":2,"ok":true,"ready":true,"pos":{"x":748.5,"y":-59,"z":748.5}}
[bot] CHAT TestBot suffocated in a wall
@@{"id":3,"ok":true,"ready":true,"pos":{"x":2.5,"y":-60,"z":4.5}}
[bot] CHAT TestBotB joined the game
@@{"id":4,"ok":true,"ready":true,"pos":{"x":2.5,"y":-60,"z":4.5}}
@@{"id":5,"ok":true,"ready":true,"pos":{"x":2.5,"y":-60,"z":4.5}}
--- .testbot/bot-25581.out ---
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
@@{"id":3,"ok":true,"ready":true,"pos":{"x":27024.5,"y":-60,"z":1034.5}}
```

## Player connections (server view)

```
[16:57:08] [Server thread/INFO]: TestBot joined the game
[16:57:09] [Server thread/INFO]: TestBot[/127.0.0.1:58454] logged in with entity id 180 at ([world]748.5, -59.0, 748.5)
[16:57:15] [Server thread/INFO]: TestBotB joined the game
[16:57:15] [Server thread/INFO]: TestBotB[/127.0.0.1:58458] logged in with entity id 210 at ([world]27024.5, -60.0, 1034.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6993ms)
[PASS] T02-block-break-capture (2756ms)
[PASS] T03-blockstate-fidelity (4597ms)
[PASS] T04-rollback-basic (10610ms)
[PASS] T05-restore-basic (6535ms)
[PASS] T07-conflict-skip-policy (11326ms)
[PASS] T08-container-transactions (7471ms)
[PASS] T09-lookup-filters (34ms)
[PASS] T10-undo-journal (17122ms)
[PASS] T11-sign-text (4678ms)
[PASS] T12-multiblock-door (3861ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (16001ms)
[PASS] T15-permission-separation (3321ms)
[PASS] T16-dashboard-security (37ms)
[PASS] T17-i18n-completeness (45ms)
[PASS] T18-italian-locale-live (3666ms)
[PASS] T19-inventory-restore (2167ms)
[PASS] T21-multi-click-no-double-count (5200ms)
[PASS] T22-worldedit-integration (16251ms)
[PASS] T24-hash-chain-tamper-detection (9725ms)
[PASS] T25-overwrite-permission-gate (3833ms)
[PASS] T26-purge-safety (6073ms)
[PASS] T27-unbounded-query-refusal (2035ms)
[PASS] T28-crash-recovery (71899ms)
[PASS] T29-recovery-after-crash (11187ms)
[PASS] T32-undo-inventory-owner-not-requester (22298ms)
[PASS] T31-version-subcommand (125ms)
[PASS] T30-multiblock-partner-capture (14808ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (104042ms)
[PASS] T34-payload-format-coexistence (39ms)
[PASS] T35-burst-no-loss-and-ordering (35816ms)
[PASS] T36-concurrent-actors-attribution (32565ms)
[PASS] T37-perf-counters-reconcile (524ms)
[PASS] T38-shutdown-under-load-durability (72084ms)
[PASS] T39-db-unavailable-spill-and-replay (170499ms)
[PASS] T40-worker-exception-spill-and-replay (75074ms)
[PASS] T41-disk-full-fails-visibly (82554ms)
[PASS] T42-sequence-monotonic-across-spill-replay (89153ms)
[FAIL] T49-resume-after-crash (159328ms)
[FAIL] T50-resume-idempotent (43ms)
[PASS] T51-resume-refuses-conflict (90844ms)
retrying failed tests: T49 T50
[FAIL] T49-resume-after-crash (165692ms)
[FAIL] T50-resume-idempotent (36ms)
```

## Machine-readable results

```json
{
  "total": 42,
  "passed": 40,
  "failed": [
    "T49-resume-after-crash",
    "T50-resume-idempotent"
  ],
  "jar_sha256": [
    "57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399"
  ]
}
```
