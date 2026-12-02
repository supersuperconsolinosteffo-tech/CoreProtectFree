# Real-server integration evidence

Run: 46924347880  Commit: 0387bebee39615bb6e8400ce3fa7e0378af5270a
Paper: 1.21 build 130

```
Chronicle real-server suite: 43 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6535ms)
[PASS] T02-block-break-capture (2677ms)
[PASS] T03-blockstate-fidelity (4502ms)
[PASS] T04-rollback-basic (10561ms)
[PASS] T05-restore-basic (6523ms)
[PASS] T07-conflict-skip-policy (11257ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19184ms)
[PASS] T08-container-transactions (6916ms)
[PASS] T09-lookup-filters (20ms)
[PASS] T10-undo-journal (17016ms)
[PASS] T11-sign-text (4641ms)
[PASS] T12-multiblock-door (3513ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15904ms)
[PASS] T15-permission-separation (3265ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3581ms)
[PASS] T19-inventory-restore (2145ms)
[PASS] T21-multi-click-no-double-count (5137ms)
[PASS] T22-worldedit-integration (16142ms)
[PASS] T24-hash-chain-tamper-detection (9645ms)
[PASS] T25-overwrite-permission-gate (3768ms)
[PASS] T26-purge-safety (6045ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (52144ms)
[PASS] T29-recovery-after-crash (17056ms)
[PASS] T32-undo-inventory-owner-not-requester (24370ms)
[PASS] T31-version-subcommand (60ms)
[PASS] T30-multiblock-partner-capture (15086ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (57877ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 167, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35536ms)
[PASS] T36-concurrent-actors-attribution (32326ms)
[PASS] T37-perf-counters-reconcile (507ms)
       queue depth at stop=0 peak=2260 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (55557ms)
[PASS] T39-db-unavailable-spill-and-replay (152967ms)
[PASS] T40-worker-exception-spill-and-replay (57693ms)
[PASS] T41-disk-full-fails-visibly (62559ms)
[PASS] T42-sequence-monotonic-across-spill-replay (65515ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=12 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32506, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 15104/27648 processed, 15104 applied, 0 skipped.', '[Chronicle] Operation 13 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 13']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (185492ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.']
[PASS] T50-resume-idempotent (17074ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87802 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.', 'TestBot joined the game', 'TestBotB left the game', 'TestBotB joined the game']
[PASS] T51-resume-refuses-conflict (181354ms)
------------------------------------------------------------------------
45/46 passed, 1 failed, 0 not run in 1177.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
retrying failed tests: T33
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (193972ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 190, 'ok': True}}
------------------------------------------------------------------------
0/1 passed, 1 failed, 0 not run in 194.0s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (46 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T16_19_30_629Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 5s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 16:19 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[16:19:44 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[16:19:46 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1546ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:19:53 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:19:59 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:19:59 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:19:59 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:19:59 INFO]: [Chronicle] WorldEdit integration attached.
[16:19:59 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 334ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:22:17 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[16:22:19 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[16:32:55 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[16:32:55 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[16:32:56 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:32:56 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:33:11 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:33:14 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:33:14 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:33:14 INFO]: [Chronicle] [Chronicle] replayed 296 spilled records; archive kept at overflow.spill.replayed-1796229194432
[16:33:14 INFO]: [Chronicle] Recovered 296 records from the overflow spill file.
[16:33:14 INFO]: [Chronicle] WorldEdit integration attached.
[16:33:14 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 340ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:34:13 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:34:16 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:34:16 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:34:16 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:34:16 INFO]: [Chronicle] WorldEdit integration attached.
[16:34:16 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 258ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:37:36 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:37:39 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:37:39 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:37:39 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[16:37:40 INFO]: [Chronicle] WorldEdit integration attached.
[16:37:40 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 265ms (backend=sqlite, server-id=server-1, locale=en_US)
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
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:867:47)
    at Object.ItemBookPage (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:871:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:461:48)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:466:15)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBot joined the game
[bot] spawned at (-7.5, -60, 1.5)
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
[bot] spawned at (-6.88632079514783, -59.751853703836346, 1.1489256360178037)
--- .testbot/bot-25581.out ---
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBotB was shot by Skeleton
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
[bot] spawned at (8.5, -60, -0.5)
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
```

## Player connections (server view)

```
[16:42:47] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[16:42:47] [Server thread/INFO]: TestBotB left the game
[16:42:49] [Server thread/INFO]: TestBotB joined the game
[16:42:49] [Server thread/INFO]: TestBotB[/127.0.0.1:41474] logged in with entity id 2650 at ([world]7.222978336947883, -59.80871966603674, -6.764733503956619)
[16:42:52] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[16:42:52] [Server thread/INFO]: TestBot left the game
[16:42:53] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[16:42:53] [Server thread/INFO]: TestBotB left the game
[16:42:54] [Server thread/INFO]: TestBot joined the game
[16:42:54] [Server thread/INFO]: TestBot[/127.0.0.1:44630] logged in with entity id 2656 at ([world]-10.010727719278696, -59.80871966603674, 5.320147971519566)
[16:42:55] [Server thread/INFO]: TestBotB joined the game
[16:42:55] [Server thread/INFO]: TestBotB[/127.0.0.1:44646] logged in with entity id 2658 at ([world]7.0866118869948735, -59.80871966603674, -6.9093135215695956)
[16:42:58] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[16:42:58] [Server thread/INFO]: TestBot left the game
[16:43:00] [Server thread/INFO]: TestBot joined the game
[16:43:00] [Server thread/INFO]: TestBot[/127.0.0.1:44648] logged in with entity id 2669 at ([world]-9.910789050474085, -59.80871966603674, 5.177417846987852)
[16:43:01] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[16:43:01] [Server thread/INFO]: TestBotB left the game
[16:43:03] [Server thread/INFO]: TestBotB joined the game
[16:43:03] [Server thread/INFO]: TestBotB[/127.0.0.1:44662] logged in with entity id 2678 at ([world]8.5, -60.0, -0.5)
[16:43:04] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[16:43:04] [Server thread/INFO]: TestBot left the game
[16:43:06] [Server thread/INFO]: TestBot joined the game
[16:43:06] [Server thread/INFO]: TestBot[/127.0.0.1:43946] logged in with entity id 2686 at ([world]-7.5, -60.0, 1.5)
[16:43:10] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[16:43:10] [Server thread/INFO]: TestBot left the game
[16:43:11] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[16:43:11] [Server thread/INFO]: TestBotB left the game
[16:43:12] [Server thread/INFO]: TestBot joined the game
[16:43:12] [Server thread/INFO]: TestBot[/127.0.0.1:43962] logged in with entity id 2703 at ([world]-6.88632079514783, -59.751853703836346, 1.1489256360178037)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (6535ms)
[PASS] T02-block-break-capture (2677ms)
[PASS] T03-blockstate-fidelity (4502ms)
[PASS] T04-rollback-basic (10561ms)
[PASS] T05-restore-basic (6523ms)
[PASS] T07-conflict-skip-policy (11257ms)
[PASS] T52-conflict-skip-is-reported (19184ms)
[PASS] T08-container-transactions (6916ms)
[PASS] T09-lookup-filters (20ms)
[PASS] T10-undo-journal (17016ms)
[PASS] T11-sign-text (4641ms)
[PASS] T12-multiblock-door (3513ms)
[PASS] T13-integrity-verify (3050ms)
[PASS] T14-checkpoint-roundtrip (15904ms)
[PASS] T15-permission-separation (3265ms)
[PASS] T16-dashboard-security (23ms)
[PASS] T17-i18n-completeness (28ms)
[PASS] T18-italian-locale-live (3581ms)
[PASS] T19-inventory-restore (2145ms)
[PASS] T21-multi-click-no-double-count (5137ms)
[PASS] T22-worldedit-integration (16142ms)
[PASS] T24-hash-chain-tamper-detection (9645ms)
[PASS] T25-overwrite-permission-gate (3768ms)
[PASS] T26-purge-safety (6045ms)
[PASS] T27-unbounded-query-refusal (2022ms)
[PASS] T28-crash-recovery (52144ms)
[PASS] T29-recovery-after-crash (17056ms)
[PASS] T32-undo-inventory-owner-not-requester (24370ms)
[PASS] T31-version-subcommand (60ms)
[PASS] T30-multiblock-partner-capture (15086ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (57877ms)
[PASS] T34-payload-format-coexistence (26ms)
[PASS] T35-burst-no-loss-and-ordering (35536ms)
[PASS] T36-concurrent-actors-attribution (32326ms)
[PASS] T37-perf-counters-reconcile (507ms)
[PASS] T38-shutdown-under-load-durability (55557ms)
[PASS] T39-db-unavailable-spill-and-replay (152967ms)
[PASS] T40-worker-exception-spill-and-replay (57693ms)
[PASS] T41-disk-full-fails-visibly (62559ms)
[PASS] T42-sequence-monotonic-across-spill-replay (65515ms)
[PASS] T49-resume-after-crash (185492ms)
[PASS] T50-resume-idempotent (17074ms)
[PASS] T51-resume-refuses-conflict (181354ms)
retrying failed tests: T33
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (193972ms)
```

## Machine-readable results

```json
{
  "total": 43,
  "passed": 42,
  "failed": [
    "T33-nondefault-blockstate-fidelity-and-rollback"
  ],
  "jar_sha256": [
    "39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525"
  ]
}
```
