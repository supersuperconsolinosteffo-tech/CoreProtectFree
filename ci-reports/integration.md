# Real-server integration evidence

Run: 46697814368  Commit: 48657c645c90bb993573cbf95672cb8a011eb7a5
Paper: 1.21 build 130

```
Chronicle real-server suite: 42 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13263ms)
[PASS] T02-block-break-capture (8977ms)
[PASS] T03-blockstate-fidelity (4591ms)
[PASS] T04-rollback-basic (10626ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (11315ms)
[PASS] T08-container-transactions (7443ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17100ms)
[PASS] T11-sign-text (4707ms)
[PASS] T12-multiblock-door (3651ms)
[PASS] T13-integrity-verify (3081ms)
[PASS] T14-checkpoint-roundtrip (15990ms)
[PASS] T15-permission-separation (3315ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (39ms)
[PASS] T18-italian-locale-live (3648ms)
[PASS] T19-inventory-restore (2167ms)
[PASS] T21-multi-click-no-double-count (5195ms)
[PASS] T22-worldedit-integration (17003ms)
[PASS] T24-hash-chain-tamper-detection (9648ms)
[PASS] T25-overwrite-permission-gate (3812ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (67540ms)
[PASS] T29-recovery-after-crash (17356ms)
[PASS] T32-undo-inventory-owner-not-requester (29191ms)
[PASS] T31-version-subcommand (600ms)
[PASS] T30-multiblock-partner-capture (14802ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (49688ms)
       dig failed at 340,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 135, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (36ms)
[PASS] T35-burst-no-loss-and-ordering (35792ms)
[PASS] T36-concurrent-actors-attribution (32554ms)
[PASS] T37-perf-counters-reconcile (535ms)
       queue depth at stop=0 peak=2057 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (72820ms)
[PASS] T39-db-unavailable-spill-and-replay (167383ms)
[PASS] T40-worker-exception-spill-and-replay (72202ms)
[PASS] T41-disk-full-fails-visibly (79448ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86880ms)
       [crash] region 700,700 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [resume] op=12 plan=27648 applied=12288 pending=15360
       [resume] region fully air=False centre still bricks=True
       [resume] genuinely pending example: {'id': 32508, 'x': 784, 'y': -59, 'z': 787, 'target': 'minecraft:air', 'was': 'minecraft:bricks'}
       [resume] resume replies: ['Operation 12 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts, 0 not verifiable', 'Resume started as operation 13, applying 27648 verified change(s) from operation 12.', '[Chronicle] Progress: 13568/27648 processed, 13568 applied, 0 skipped.']
       [resume] resume applied=27648 of plan=27648 (flags at crash: 12288)
[PASS] T49-resume-after-crash (126955ms)
       [idempotent] resume replies: ['Operation 12 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts, 0 not verifiable', 'Only an INTERRUPTED operation can be resumed. This one is COMPLETED; use /chronicle history 12 to inspect it.']
[PASS] T50-resume-idempotent (7099ms)
       [crash] region 1200,1200 span=96 logged=27648 bricks confirmed
       [crash] rollback replies: ['TestBot joined the game']
       [crash] rollback was not accepted; making the client ready and retrying
       [crash] rollback retry replies: ['[Chronicle] Planning rollback...', 'TestBot joined the game']
       [conflict] resume replies: ['Operation 14 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts, 0 not verifiable', '  - record 87804 at world 1212,-57,1200: world holds minecraft:gold_block, expected either minecraft:bricks or minecraft:air', 'Refusing to resume: the world no longer matches the journal at the positions above. Resolve them, or roll the operation back with /chronicle undo 14.']
[PASS] T51-resume-refuses-conflict (170099ms)
------------------------------------------------------------------------
44/45 passed in 1191.2s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
retrying failed tests: T33
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58591ms)
------------------------------------------------------------------------
1/1 passed in 58.6s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (45 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T17_00_09_315Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 17:00 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[17:00:35 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[17:00:38 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 3660ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:00:51 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:01:03 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:01:03 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:01:03 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[17:01:04 INFO]: [Chronicle] WorldEdit integration attached.
[17:01:04 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 956ms (backend=sqlite, server-id=server-1, locale=en_US)
[17:03:17 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[17:03:19 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42/T49/T51)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[17:15:12 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 3 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[17:15:13 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[17:15:13 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[17:15:13 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:15:37 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:15:44 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:15:45 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:15:45 INFO]: [Chronicle] [Chronicle] replayed 348 spilled records; archive kept at overflow.spill.replayed-1796145345644
[17:15:45 INFO]: [Chronicle] Recovered 348 records from the overflow spill file.
[17:15:46 INFO]: [Chronicle] WorldEdit integration attached.
[17:15:46 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1412ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:17:06 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:17:13 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:17:13 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:17:13 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:17:13 INFO]: [Chronicle] WorldEdit integration attached.
[17:17:13 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 845ms (backend=sqlite, server-id=server-1, locale=en_US)
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:19:24 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:19:32 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:19:32 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[17:19:32 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Their journal records were preserved and nothing was replayed automatically. Use /chronicle operations to list them, /chronicle resume <id> to verify the world and apply only the missing remainder, or /chronicle undo <id> to reverse them.
[17:19:32 INFO]: [Chronicle] WorldEdit integration attached.
[17:19:33 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 941ms (backend=sqlite, server-id=server-1, locale=en_US)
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
@@{"id":59,"ok":true}
[bot] CHAT Teleported TestBot to 350.500000, -59.000000, 322.500000
@@{"id":60,"ok":true,"pos":{"x":350.5,"y":-60,"z":322.5}}
@@{"id":61,"ok":true,"pos":{"x":350.5,"y":-60,"z":322.5},"health":20,"food":20}
@@{"id":62,"ok":true,"name":"oak_stairs"}
@@{"id":63,"ok":true}
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT Teleported TestBot to 346.500000, -59.000000, 324.500000
@@{"id":64,"ok":true,"pos":{"x":346.5,"y":-60,"z":324.5}}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 6 to apply
[bot] CHAT [Chronicle]   block: 6
[bot] CHAT [Chronicle] Operation 15 started (6 changes queued).
[bot] CHAT [Chronicle] Operation 15 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15
@@{"id":65,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 6 to apply","[Chronicle]   block: 6","[Chronicle] Operation 15 started (6 changes queued).","[Chronicle] Operation 15 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 15"]}
--- .testbot/bot-25581.out ---
[bot] CHAT [Rcon: Changed the block at 344, -59, 320]
[bot] CHAT [Rcon: Changed the block at 346, -59, 320]
[bot] CHAT [Rcon: Changed the block at 346, -59, 320]
[bot] CHAT [Rcon: Changed the block at 348, -59, 320]
[bot] CHAT [Rcon: Changed the block at 348, -59, 320]
[bot] CHAT [Rcon: Changed the block at 350, -59, 320]
[bot] CHAT [Rcon: Changed the block at 350, -59, 320]
[bot] CHAT [TestBot: Teleported TestBot to 340.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 342.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 344.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 346.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 348.500000, -59.000000, 322.500000]
[bot] CHAT [TestBot: Teleported TestBot to 350.500000, -59.000000, 322.500000]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [Rcon: Changed the block at 330, -59, 330]
[bot] CHAT [TestBot: Teleported TestBot to 346.500000, -59.000000, 324.500000]
```

## Player connections (server view)

```
[17:20:24] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:20:24] [Server thread/INFO]: TestBot left the game
[17:20:26] [Server thread/INFO]: TestBot joined the game
[17:20:26] [Server thread/INFO]: TestBot[/127.0.0.1:42198] logged in with entity id 226 at ([world]1248.5, -59.0, 1248.5)
[17:20:29] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:20:29] [Server thread/INFO]: TestBot left the game
[17:20:32] [Server thread/INFO]: TestBot joined the game
[17:20:32] [Server thread/INFO]: TestBot[/127.0.0.1:42214] logged in with entity id 233 at ([world]1248.5, -59.0, 1248.5)
[17:20:35] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:20:35] [Server thread/INFO]: TestBot left the game
[17:20:37] [Server thread/INFO]: TestBot joined the game
[17:20:37] [Server thread/INFO]: TestBot[/127.0.0.1:39574] logged in with entity id 240 at ([world]1248.5, -59.0, 1248.5)
[17:20:40] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:20:40] [Server thread/INFO]: TestBot left the game
[17:20:42] [Server thread/INFO]: TestBot joined the game
[17:20:42] [Server thread/INFO]: TestBot[/127.0.0.1:39584] logged in with entity id 243 at ([world]1248.5, -59.0, 1248.5)
[17:20:45] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:20:45] [Server thread/INFO]: TestBot left the game
[17:20:47] [Server thread/INFO]: TestBot joined the game
[17:20:47] [Server thread/INFO]: TestBot[/127.0.0.1:60306] logged in with entity id 248 at ([world]1248.5, -59.0, 1248.5)
[17:20:50] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:20:50] [Server thread/INFO]: TestBot left the game
[17:20:52] [Server thread/INFO]: TestBot joined the game
[17:20:52] [Server thread/INFO]: TestBot[/127.0.0.1:60320] logged in with entity id 252 at ([world]1248.5, -59.0, 1248.5)
[17:20:55] [Server thread/INFO]: TestBot lost connection: Invalid move player packet received
[17:20:55] [Server thread/INFO]: TestBot left the game
[17:20:57] [Server thread/INFO]: TestBot joined the game
[17:20:57] [Server thread/INFO]: TestBot[/127.0.0.1:59732] logged in with entity id 257 at ([world]1248.5, -59.0, 1248.5)
[17:21:01] [Server thread/INFO]: TestBotB joined the game
[17:21:01] [Server thread/INFO]: TestBotB[/127.0.0.1:59738] logged in with entity id 262 at ([world]27023.82095429334, -60.0, 1034.4691751492687)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (13263ms)
[PASS] T02-block-break-capture (8977ms)
[PASS] T03-blockstate-fidelity (4591ms)
[PASS] T04-rollback-basic (10626ms)
[PASS] T05-restore-basic (6534ms)
[PASS] T07-conflict-skip-policy (11315ms)
[PASS] T08-container-transactions (7443ms)
[PASS] T09-lookup-filters (32ms)
[PASS] T10-undo-journal (17100ms)
[PASS] T11-sign-text (4707ms)
[PASS] T12-multiblock-door (3651ms)
[PASS] T13-integrity-verify (3081ms)
[PASS] T14-checkpoint-roundtrip (15990ms)
[PASS] T15-permission-separation (3315ms)
[PASS] T16-dashboard-security (30ms)
[PASS] T17-i18n-completeness (39ms)
[PASS] T18-italian-locale-live (3648ms)
[PASS] T19-inventory-restore (2167ms)
[PASS] T21-multi-click-no-double-count (5195ms)
[PASS] T22-worldedit-integration (17003ms)
[PASS] T24-hash-chain-tamper-detection (9648ms)
[PASS] T25-overwrite-permission-gate (3812ms)
[PASS] T26-purge-safety (6068ms)
[PASS] T27-unbounded-query-refusal (2031ms)
[PASS] T28-crash-recovery (67540ms)
[PASS] T29-recovery-after-crash (17356ms)
[PASS] T32-undo-inventory-owner-not-requester (29191ms)
[PASS] T31-version-subcommand (600ms)
[PASS] T30-multiblock-partner-capture (14802ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (49688ms)
[PASS] T34-payload-format-coexistence (36ms)
[PASS] T35-burst-no-loss-and-ordering (35792ms)
[PASS] T36-concurrent-actors-attribution (32554ms)
[PASS] T37-perf-counters-reconcile (535ms)
[PASS] T38-shutdown-under-load-durability (72820ms)
[PASS] T39-db-unavailable-spill-and-replay (167383ms)
[PASS] T40-worker-exception-spill-and-replay (72202ms)
[PASS] T41-disk-full-fails-visibly (79448ms)
[PASS] T42-sequence-monotonic-across-spill-replay (86880ms)
[PASS] T49-resume-after-crash (126955ms)
[PASS] T50-resume-idempotent (7099ms)
[PASS] T51-resume-refuses-conflict (170099ms)
retrying failed tests: T33
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (58591ms)
```

## Machine-readable results

```json
{
  "total": 42,
  "passed": 42,
  "failed": [],
  "jar_sha256": [
    "57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399"
  ]
}
```
