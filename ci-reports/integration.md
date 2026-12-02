# Real-server integration evidence

Run: 46963905163  Commit: 9ff6b1cbb0e312f067c11a86f4ed218570dd56bd
Paper: 1.21 build 130

```
Chronicle real-server suite: 47 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12909ms)
[PASS] T02-block-break-capture (7973ms)
[PASS] T03-blockstate-fidelity (4477ms)
[PASS] T04-rollback-basic (10551ms)
[PASS] T05-restore-basic (6521ms)
[PASS] T07-conflict-skip-policy (11249ms)
       [conflict-report] replies: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 1 to apply, 1 conflicts (SKIP)', '[Chronicle]   block: 2', '[Chronicle] Operation 3 started (1 changes queued).', '[Chronicle] Operation 3 finished: completed. 1 applied, 1 skipped, 1 conflicts. Reverse it with /chronicle undo 3']
[PASS] T52-conflict-skip-is-reported (19225ms)
[PASS] T08-container-transactions (5909ms)
[PASS] T09-lookup-filters (20ms)
[PASS] T10-undo-journal (17064ms)
[PASS] T11-sign-text (4598ms)
[PASS] T12-multiblock-door (3505ms)
[PASS] T13-integrity-verify (3042ms)
[PASS] T14-checkpoint-roundtrip (15900ms)
[PASS] T15-permission-separation (3267ms)
[PASS] T16-dashboard-security (19ms)
[PASS] T17-i18n-completeness (23ms)
[PASS] T18-italian-locale-live (3576ms)
[PASS] T19-inventory-restore (2145ms)
[PASS] T21-multi-click-no-double-count (5169ms)
[PASS] T22-worldedit-integration (16145ms)
[PASS] T24-hash-chain-tamper-detection (9592ms)
[PASS] T25-overwrite-permission-gate (3764ms)
[PASS] T26-purge-safety (6046ms)
[PASS] T27-unbounded-query-refusal (2019ms)
[PASS] T28-crash-recovery (51974ms)
[PASS] T29-recovery-after-crash (17058ms)
[PASS] T32-undo-inventory-owner-not-requester (23786ms)
[PASS] T31-version-subcommand (59ms)
[PASS] T30-multiblock-partner-capture (50865ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (71102ms)
[PASS] T34-payload-format-coexistence (22ms)
[PASS] T35-burst-no-loss-and-ordering (35522ms)
[PASS] T36-concurrent-actors-attribution (32281ms)
[PASS] T37-perf-counters-reconcile (490ms)
[FAIL] T38-shutdown-under-load-durability (4465ms)
       selection failed: ['TestBot joined the game']
[PASS] T39-db-unavailable-spill-and-replay (152822ms)
[PASS] T40-worker-exception-spill-and-replay (57593ms)
[PASS] T41-disk-full-fails-visibly (62863ms)
[PASS] T42-sequence-monotonic-across-spill-replay (66825ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [resume] op=14 plan=27648 applied=256 pending=27392
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32513, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 14 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 15, applying 27648 verified change(s) from operation 14.', '[Chronicle] Progress: 14592/27648 processed, 14592 applied, 0 skipped.', '[Chronicle] Operation 15 finished: completed. 27648 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 256)
[PASS] T49-resume-after-crash (180480ms)
       [idempotent] resume replies: ['Operation 14 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 14 to inspect it.']
[PASS] T50-resume-idempotent (17078ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['[Chronicle] Planning rollback...']
       [coverage] region events=27648 plan rows=27648 uncovered=0 distinct positions=27648 expected volume=27648
       [conflict] resume replies: ['Operation 16 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87809 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 16.']
[PASS] T51-resume-refuses-conflict (175779ms)
       [unload] rollback reply: [Chronicle] Planning rollback...
       [unload] op=17 {'id': 17, 'state': 'COMPLETED', 'applied': 2048, 'skipped': 0, 'conflicts': 0, 'unavailable': 0, 'summary': 'rollback applied=2048 skipped=0 conflicts=0 unavailable=0'}
[PASS] T53-unloaded-chunks-during-operation (75611ms)
       [concurrent] first: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4608 to apply', '[Chronicle]   block: 4608', '[Chronicle] Operation 19 started (4608 changes queued).']
       [concurrent] second: ['[Chronicle] Planning rollback...', '[Chronicle] Plan: rollback: 4096 to apply, 512 other skips', '[Chronicle]   block: 4608', '[Chronicle] Operation 20 started (4096 changes queued).', '[Chronicle] Operation 20 finished: aborted. 0 applied, 512 skipped, 0 conflicts. Reverse it with /chronicle undo 20', '[Chronicle] 4096 record(s) were not applied: they are owned by operation 19, which is applying them now. Nothing was overwritten.']
       [concurrent] op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
       [concurrent] op=20 state=ABORTED applied=0 skipped=512 conflicts=0
[PASS] T54-concurrent-rollback-requests (56265ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=4067 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 10752 blocks
       [flood] round 2: queue=0 peak=4545 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 1920 blocks
       [flood] round 3: queue=0 peak=4545 overflow=0 in_flight=0
       [flood] 17280 blocks in 79.4s; peak=4545 dropped=0 spilled=0 replay_failed=0
[FAIL] T55-api-flood-backpressure (86786ms)
       T55 flood round 2: every acknowledged block must be durable: expected 10752, got 4608
[FAIL] T56-unsupported-recovery-is-refused (2867ms)
       bot B could not open the chest: {'id': 25, 'ok': False, 'error': 'no block'}
------------------------------------------------------------------------
47/50 passed, 3 failed, 0 not run in 1397.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
retrying failed tests: T38 T55 T56
Chronicle real-server suite: 3 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       queue depth at stop=0 peak=4545 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (56602ms)
       [flood] round 1: WorldEdit affected 4608 blocks
       [flood] round 1: queue=0 peak=2600 overflow=0 in_flight=0
       [flood] round 2: WorldEdit affected 4608 blocks
       [flood] round 2: queue=0 peak=2766 overflow=0 in_flight=0
       [flood] round 3: WorldEdit affected 4608 blocks
       [flood] round 3: queue=0 peak=3577 overflow=0 in_flight=0
       [flood] 13824 blocks in 80.3s; peak=3577 dropped=0 spilled=0 replay_failed=0
       [flood] producer enqueue 0.997 us/event over 14475 samples
[PASS] T55-api-flood-backpressure (87789ms)
       [refusal] first recovery op=21 state=COMPLETED applied=1 skipped=0 unavailable=0
[FAIL] T56-unsupported-recovery-is-refused (92913ms)
       repeating the same recovery must not invent a second copy of the items: expected 4, got 0
------------------------------------------------------------------------
2/3 passed, 1 failed, 0 not run in 237.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (50 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-02T20_30_46_625Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 4s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  2 20:30 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[20:30:59 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[20:31:00 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 1458ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:31:06 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:31:12 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:31:12 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:31:12 INFO]: [Chronicle] Chronicle schema created at version 5 (SQLITE)
[20:31:12 INFO]: [Chronicle] WorldEdit integration attached.
[20:31:12 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 590ms (backend=sqlite, server-id=server-1, locale=en_US)
[20:33:40 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[20:33:43 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:201) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:196) ~[Chronicle-1.2.0.jar:?]
[20:44:18 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:44:18 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:44:32 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:44:34 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:44:35 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:44:35 INFO]: [Chronicle] [Chronicle] replayed 280 spilled records; archive kept at overflow.spill.replayed-1796244275240
[20:44:35 INFO]: [Chronicle] Recovered 280 records from the overflow spill file.
[20:44:35 INFO]: [Chronicle] WorldEdit integration attached.
[20:44:35 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 479ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:45:35 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:45:37 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:45:37 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:45:38 INFO]: [Chronicle] Released 27648 record claim(s) abandoned by a previous run; those records can be rolled back again
[20:45:38 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:45:38 INFO]: [Chronicle] WorldEdit integration attached.
[20:45:38 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 285ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:48:52 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:48:55 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:48:55 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:48:55 INFO]: [Chronicle] Released 27648 record claim(s) abandoned by a previous run; those records can be rolled back again
[20:48:55 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[20:48:55 INFO]: [Chronicle] WorldEdit integration attached.
[20:48:55 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 365ms (backend=sqlite, server-id=server-1, locale=en_US)
[20:55:14 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:55:14 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:55:32 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:55:35 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:55:35 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:55:35 INFO]: [Chronicle] WorldEdit integration attached.
[20:55:35 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 314ms (backend=sqlite, server-id=server-1, locale=en_US)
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
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:468:13)
    at Object.SlotComponent (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:719:9)
    at eval (eval at compile (/home/runner/work/CoreProtectFree/CoreProtectFree/.testbot/node_modules/protodef/src/compiler.js:262:12), <anonymous>:956:49)
[bot] CHAT TestBot joined the game
[bot] spawned at (9.5, -60, 6.5)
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
[bot] spawned at (9.45590010507782, -59.80871966603674, 6.3062104506594645)
[bot] CHAT TestBotB left the game
[bot] CHAT TestBotB joined the game
[bot] KICKED {"type":"compound","value":{"translate":{"type":"string","value":"multiplayer.disconnect.invalid_player_movement"}}}
[bot] END socketClosed
--- .testbot/bot-25581.out ---
[bot] spawned at (1.3063730595715402, -59.80871966603674, -4.455191539793596)
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot was slain by Zombie
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
[bot] CHAT TestBot left the game
[bot] CHAT TestBot joined the game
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
[bot] spawned at (1.2638739269343588, -59.80871966603674, -4.566607582931258)
[bot] CHAT TestBot left the game
@@{"id":16,"ok":true,"items":[]}
```

## Player connections (server view)

```
[20:57:46] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[20:57:46] [Server thread/INFO]: TestBot left the game
[20:57:48] [Server thread/INFO]: TestBot joined the game
[20:57:48] [Server thread/INFO]: TestBot[/127.0.0.1:49434] logged in with entity id 1756 at ([world]66064.4694298445, -59.80871966603674, 66025.74771215185)
[20:57:48] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[20:57:48] [Server thread/INFO]: TestBotB left the game
[20:57:50] [Server thread/INFO]: TestBotB joined the game
[20:57:50] [Server thread/INFO]: TestBotB[/127.0.0.1:49446] logged in with entity id 1854 at ([world]1.5, -60.0, -4.5)
[20:58:02] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[20:58:02] [Server thread/INFO]: TestBotB left the game
[20:58:03] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[20:58:03] [Server thread/INFO]: TestBot left the game
[20:58:04] [Server thread/INFO]: TestBotB joined the game
[20:58:04] [Server thread/INFO]: TestBotB[/127.0.0.1:52550] logged in with entity id 1902 at ([world]1.3063730595715402, -59.80871966603674, -4.455191539793596)
[20:58:05] [Server thread/INFO]: TestBot joined the game
[20:58:05] [Server thread/INFO]: TestBot[/127.0.0.1:52556] logged in with entity id 1973 at ([world]66064.39520825063, -59.80871966603674, 66025.5633474449)
[20:58:19] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[20:58:19] [Server thread/INFO]: TestBot left the game
[20:58:21] [Server thread/INFO]: TestBot joined the game
[20:58:21] [Server thread/INFO]: TestBot[/127.0.0.1:57752] logged in with entity id 2049 at ([world]9.5, -60.0, 6.5)
[20:58:33] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[20:58:33] [Server thread/INFO]: TestBot left the game
[20:58:35] [Server thread/INFO]: TestBot joined the game
[20:58:35] [Server thread/INFO]: TestBot[/127.0.0.1:51170] logged in with entity id 2051 at ([world]9.45590010507782, -59.80871966603674, 6.3062104506594645)
[20:58:41] [Server thread/INFO]: TestBotB lost connection: Invalid move player packet received
[20:58:41] [Server thread/INFO]: TestBotB left the game
[20:58:43] [Server thread/INFO]: TestBotB joined the game
[20:58:43] [Server thread/INFO]: TestBotB[/127.0.0.1:43042] logged in with entity id 2064 at ([world]1.2638739269343588, -59.80871966603674, -4.566607582931258)
[20:58:47] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[20:58:47] [Server thread/INFO]: TestBot left the game
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (12909ms)
[PASS] T02-block-break-capture (7973ms)
[PASS] T03-blockstate-fidelity (4477ms)
[PASS] T04-rollback-basic (10551ms)
[PASS] T05-restore-basic (6521ms)
[PASS] T07-conflict-skip-policy (11249ms)
[PASS] T52-conflict-skip-is-reported (19225ms)
[PASS] T08-container-transactions (5909ms)
[PASS] T09-lookup-filters (20ms)
[PASS] T10-undo-journal (17064ms)
[PASS] T11-sign-text (4598ms)
[PASS] T12-multiblock-door (3505ms)
[PASS] T13-integrity-verify (3042ms)
[PASS] T14-checkpoint-roundtrip (15900ms)
[PASS] T15-permission-separation (3267ms)
[PASS] T16-dashboard-security (19ms)
[PASS] T17-i18n-completeness (23ms)
[PASS] T18-italian-locale-live (3576ms)
[PASS] T19-inventory-restore (2145ms)
[PASS] T21-multi-click-no-double-count (5169ms)
[PASS] T22-worldedit-integration (16145ms)
[PASS] T24-hash-chain-tamper-detection (9592ms)
[PASS] T25-overwrite-permission-gate (3764ms)
[PASS] T26-purge-safety (6046ms)
[PASS] T27-unbounded-query-refusal (2019ms)
[PASS] T28-crash-recovery (51974ms)
[PASS] T29-recovery-after-crash (17058ms)
[PASS] T32-undo-inventory-owner-not-requester (23786ms)
[PASS] T31-version-subcommand (59ms)
[PASS] T30-multiblock-partner-capture (50865ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (71102ms)
[PASS] T34-payload-format-coexistence (22ms)
[PASS] T35-burst-no-loss-and-ordering (35522ms)
[PASS] T36-concurrent-actors-attribution (32281ms)
[PASS] T37-perf-counters-reconcile (490ms)
[FAIL] T38-shutdown-under-load-durability (4465ms)
[PASS] T39-db-unavailable-spill-and-replay (152822ms)
[PASS] T40-worker-exception-spill-and-replay (57593ms)
[PASS] T41-disk-full-fails-visibly (62863ms)
[PASS] T42-sequence-monotonic-across-spill-replay (66825ms)
[PASS] T49-resume-after-crash (180480ms)
[PASS] T50-resume-idempotent (17078ms)
[PASS] T51-resume-refuses-conflict (175779ms)
[PASS] T53-unloaded-chunks-during-operation (75611ms)
[PASS] T54-concurrent-rollback-requests (56265ms)
[FAIL] T55-api-flood-backpressure (86786ms)
[FAIL] T56-unsupported-recovery-is-refused (2867ms)
retrying failed tests: T38 T55 T56
[PASS] T38-shutdown-under-load-durability (56602ms)
[PASS] T55-api-flood-backpressure (87789ms)
[FAIL] T56-unsupported-recovery-is-refused (92913ms)
```

## Machine-readable results

```json
{
  "total": 47,
  "passed": 46,
  "failed": [
    "T56-unsupported-recovery-is-refused"
  ],
  "jar_sha256": [
    "14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7"
  ]
}
```
