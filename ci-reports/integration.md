# Real-server integration evidence

Run: 46740800946  Commit: ef60e28d2ac26d30cbef0fc393dcd8233316fa55
Paper: 1.21 build 130

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6843ms)
[PASS] T02-block-break-capture (2696ms)
[PASS] T03-blockstate-fidelity (4521ms)
[PASS] T04-rollback-basic (10571ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11315ms)
[PASS] T08-container-transactions (7422ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (17104ms)
[PASS] T11-sign-text (4663ms)
[PASS] T12-multiblock-door (3523ms)
[PASS] T13-integrity-verify (3062ms)
[PASS] T14-checkpoint-roundtrip (15940ms)
[PASS] T15-permission-separation (3316ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3619ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (5180ms)
[PASS] T22-worldedit-integration (18215ms)
[PASS] T24-hash-chain-tamper-detection (9648ms)
[PASS] T25-overwrite-permission-gate (3797ms)
[PASS] T26-purge-safety (6057ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64405ms)
[PASS] T29-recovery-after-crash (17246ms)
[PASS] T32-undo-inventory-owner-not-requester (21920ms)
[PASS] T31-version-subcommand (87ms)
[PASS] T30-multiblock-partner-capture (14828ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58016ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35689ms)
[PASS] T36-concurrent-actors-attribution (32491ms)
[PASS] T37-perf-counters-reconcile (496ms)
       queue depth at stop=0 peak=2128 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (64889ms)
[PASS] T39-db-unavailable-spill-and-replay (162362ms)
[PASS] T40-worker-exception-spill-and-replay (67360ms)
[PASS] T41-disk-full-fails-visibly (72190ms)
[PASS] T42-sequence-monotonic-across-spill-replay (76362ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [resume] op=12 plan=27643 applied=14080 pending=13563
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32509, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['TestBot joined the game']
       [resume] resume applied=27643 of plan=27643 (flags at crash: 14080)
[FAIL] T49-resume-after-crash (149103ms)
       resume left part of the region unrestored (whole-region comparison failed)
[FAIL] T50-resume-idempotent (51ms)
       T49 must have left the region fully rolled back
[FAIL] T51-resume-refuses-conflict (19158ms)
       need a large edit to interrupt, got 0 logged blocks
------------------------------------------------------------------------
42/45 passed, 3 failed, 0 not run in 1005.0s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T49 T50 T51
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [crash] region 700,700 span=96 logged=55291 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [resume] op=14 plan=41193 applied=10752 pending=30441
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 101345, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 41193 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 41193 verified change(s) from operation 14.', '[Chronicle] Progress: 13568/41193 processed, 13568 applied, 0 skipped.']
       [resume] resume applied=41193 of plan=41193 (flags at crash: 10752)
[FAIL] T49-resume-after-crash (260062ms)
       resume left part of the region unrestored (whole-region comparison failed)
[FAIL] T50-resume-idempotent (52ms)
       T49 must have left the region fully rolled back
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 170186 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.', 'TestBotB left the game']
[PASS] T51-resume-refuses-conflict (171194ms)
------------------------------------------------------------------------
2/4 passed, 2 failed, 0 not run in 431.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T20_43_28_163Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 20:43 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[20:43:50 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:43:53 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2877ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:44:04 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:44:15 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:44:15 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:44:15 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[20:44:16 INFO]: [Chronicle] WorldEdit integration attached.
[20:44:16 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 779ms (backend=sqlite, server-id=server-1, locale=en_US)
[20:46:16 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:46:18 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:162) ~[Chronicle-1.2.0.jar:?]
[20:57:44 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:167) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:162) ~[Chronicle-1.2.0.jar:?]
[20:57:45 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:57:45 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:58:06 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:58:12 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:58:12 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:58:13 INFO]: [Chronicle] [Chronicle] replayed 312 spilled records; archive kept at overflow.spill.replayed-1796158693092
[20:58:13 INFO]: [Chronicle] Recovered 312 records from the overflow spill file.
[20:58:13 INFO]: [Chronicle] WorldEdit integration attached.
[20:58:13 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 902ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:59:29 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:59:35 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:59:35 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:59:35 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:59:35 INFO]: [Chronicle] WorldEdit integration attached.
[20:59:35 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 696ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:02:12 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:02:17 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:02:18 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:02:18 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:02:18 INFO]: [Chronicle] WorldEdit integration attached.
[21:02:18 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 726ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:06:32 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:06:39 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:06:39 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:06:39 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[21:06:39 INFO]: [Chronicle] WorldEdit integration attached.
[21:06:39 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 750ms (backend=sqlite, server-id=server-1, locale=en_US)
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
[bot] CHAT TestBotB joined the game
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
[bot] spawned at (-5.5, -59.80871966603674, 9.698744031769387)
@@{"id":40,"ok":true,"ready":true,"pos":{"x":-5.5,"y":-60,"z":9.698744031769387}}
[bot] CHAT [Rcon: Changed the block at 1212, -57, 1200]
[bot] CHAT Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable
[bot] CHAT   - record 170186 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air
[bot] CHAT Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.
[bot] CHAT TestBotB left the game
@@{"id":41,"ok":true,"messages":["Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable","  - record 170186 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air","Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.","TestBotB left the game"]}
[bot] CHAT TestBotB joined the game
--- .testbot/bot-25581.out ---
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBotB joined the game
[bot] spawned at (27024.32047645723, -60, 1034.4780778912511)
@@{"id":1,"ok":true,"ready":true,"pos":{"x":27024.32047645723,"y":-60,"z":1034.4780778912511}}
[bot] CHAT TestBot left the game
@@{"id":2,"ok":true,"ready":true,"pos":{"x":27024.32047645723,"y":-60,"z":1034.4780778912511}}
[bot] CHAT TestBot joined the game
[bot] CHAT [Rcon: Changed the block at 1212, -57, 1200]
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
[bot] spawned at (27024.5098771065, -59.80871966603674, 1034.5382990189596)
```

## Player connections (server view)

```
[21:07:51] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:07:51] [Server thread/INFO]: TestBot left the game
[21:07:53] [Server thread/INFO]: TestBot joined the game
[21:07:53] [Server thread/INFO]: TestBot[/127.0.0.1:53020] logged in with entity id 282 at ([world]1248.5, -59.0, 1248.5)
[21:07:56] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:07:56] [Server thread/INFO]: TestBot left the game
[21:07:58] [Server thread/INFO]: TestBot joined the game
[21:07:58] [Server thread/INFO]: TestBot[/127.0.0.1:56978] logged in with entity id 284 at ([world]1248.5, -59.0, 1248.5)
[21:08:01] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:08:01] [Server thread/INFO]: TestBot left the game
[21:08:03] [Server thread/INFO]: TestBot joined the game
[21:08:03] [Server thread/INFO]: TestBot[/127.0.0.1:56988] logged in with entity id 288 at ([world]1248.5, -59.0, 1248.5)
[21:08:06] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:08:06] [Server thread/INFO]: TestBot left the game
[21:08:08] [Server thread/INFO]: TestBot joined the game
[21:08:08] [Server thread/INFO]: TestBot[/127.0.0.1:56028] logged in with entity id 292 at ([world]1248.5, -59.0, 1248.5)
[21:08:11] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:08:11] [Server thread/INFO]: TestBot left the game
[21:08:14] [Server thread/INFO]: TestBot joined the game
[21:08:14] [Server thread/INFO]: TestBot[/127.0.0.1:56032] logged in with entity id 316 at ([world]-5.5, -60.0, 9.5)
[21:08:18] [Server thread/INFO]: TestBotB joined the game
[21:08:18] [Server thread/INFO]: TestBotB[/127.0.0.1:47656] logged in with entity id 368 at ([world]27024.32047645723, -60.0, 1034.4780778912511)
[21:08:22] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[21:08:22] [Server thread/INFO]: TestBot left the game
[21:08:24] [Server thread/INFO]: TestBot joined the game
[21:08:24] [Server thread/INFO]: TestBot[/127.0.0.1:47662] logged in with entity id 407 at ([world]-5.5, -59.80871966603674, 9.698744031769387)
[21:08:30] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[21:08:30] [Server thread/INFO]: TestBotB left the game
[21:08:32] [Server thread/INFO]: TestBotB joined the game
[21:08:32] [Server thread/INFO]: TestBotB[/127.0.0.1:35516] logged in with entity id 481 at ([world]27024.5098771065, -59.80871966603674, 1034.5382990189596)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6843ms)
[PASS] T02-block-break-capture (2696ms)
[PASS] T03-blockstate-fidelity (4521ms)
[PASS] T04-rollback-basic (10571ms)
[PASS] T05-restore-basic (6533ms)
[PASS] T07-conflict-skip-policy (11315ms)
[PASS] T08-container-transactions (7422ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (17104ms)
[PASS] T11-sign-text (4663ms)
[PASS] T12-multiblock-door (3523ms)
[PASS] T13-integrity-verify (3062ms)
[PASS] T14-checkpoint-roundtrip (15940ms)
[PASS] T15-permission-separation (3316ms)
[PASS] T16-dashboard-security (28ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3619ms)
[PASS] T19-inventory-restore (2155ms)
[PASS] T21-multi-click-no-double-count (5180ms)
[PASS] T22-worldedit-integration (18215ms)
[PASS] T24-hash-chain-tamper-detection (9648ms)
[PASS] T25-overwrite-permission-gate (3797ms)
[PASS] T26-purge-safety (6057ms)
[PASS] T27-unbounded-query-refusal (2028ms)
[PASS] T28-crash-recovery (64405ms)
[PASS] T29-recovery-after-crash (17246ms)
[PASS] T32-undo-inventory-owner-not-requester (21920ms)
[PASS] T31-version-subcommand (87ms)
[PASS] T30-multiblock-partner-capture (14828ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58016ms)
[PASS] T34-payload-format-coexistence (28ms)
[PASS] T35-burst-no-loss-and-ordering (35689ms)
[PASS] T36-concurrent-actors-attribution (32491ms)
[PASS] T37-perf-counters-reconcile (496ms)
[PASS] T38-shutdown-under-load-durability (64889ms)
[PASS] T39-db-unavailable-spill-and-replay (162362ms)
[PASS] T40-worker-exception-spill-and-replay (67360ms)
[PASS] T41-disk-full-fails-visibly (72190ms)
[PASS] T42-sequence-monotonic-across-spill-replay (76362ms)
[FAIL] T49-resume-after-crash (149103ms)
[FAIL] T50-resume-idempotent (51ms)
[FAIL] T51-resume-refuses-conflict (19158ms)
retrying failed tests: T49 T50 T51
[FAIL] T49-resume-after-crash (260062ms)
[FAIL] T50-resume-idempotent (52ms)
[PASS] T51-resume-refuses-conflict (171194ms)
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
    "1221c7689bf017c30f40e290d84ac8c02b97f9b642223cb494067a995f198ae2"
  ]
}
```
