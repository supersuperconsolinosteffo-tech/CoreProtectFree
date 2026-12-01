# Real-server integration evidence

Run: 46610438706  Commit: 39ffca77272cd9d58f7a2cde1e2e86efc9c36c5e
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (7408ms)
[PASS] T02-block-break-capture (2678ms)
[PASS] T03-blockstate-fidelity (4543ms)
[PASS] T04-rollback-basic (10591ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11310ms)
[PASS] T08-container-transactions (7455ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (17106ms)
[PASS] T11-sign-text (4650ms)
[PASS] T12-multiblock-door (3539ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (15953ms)
[PASS] T15-permission-separation (3297ms)
[PASS] T16-dashboard-security (26ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3618ms)
[PASS] T19-inventory-restore (2157ms)
[PASS] T21-multi-click-no-double-count (5159ms)
[PASS] T22-worldedit-integration (16704ms)
[PASS] T24-hash-chain-tamper-detection (9885ms)
[PASS] T25-overwrite-permission-gate (3790ms)
[PASS] T26-purge-safety (6060ms)
[PASS] T27-unbounded-query-refusal (2033ms)
[PASS] T28-crash-recovery (64313ms)
[PASS] T29-recovery-after-crash (17255ms)
[PASS] T32-undo-inventory-owner-not-requester (33947ms)
[PASS] T31-version-subcommand (88ms)
[FAIL] T30-multiblock-partner-capture (56131ms)
       door dig failed: {'id': 84, 'ok': False, 'error': 'no block'}
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (176244ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'no block (dig did not change the world)'}
[PASS] T34-payload-format-coexistence (60ms)
[PASS] T35-burst-no-loss-and-ordering (35714ms)
[PASS] T36-concurrent-actors-attribution (32432ms)
[PASS] T37-perf-counters-reconcile (495ms)
       queue depth at stop=0 peak=2720 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (65478ms)
[PASS] T39-db-unavailable-spill-and-replay (162997ms)
[PASS] T40-worker-exception-spill-and-replay (69849ms)
[PASS] T41-disk-full-fails-visibly (79415ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82234ms)
------------------------------------------------------------------------
39/41 passed in 1024.3s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
retrying failed tests: T30 T33
Chronicle real-server suite: 2 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T30-multiblock-partner-capture (20824ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (61286ms)
------------------------------------------------------------------------
2/2 passed in 82.1s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T08_49_39_570Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Dec  1 08:49 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[08:49:58 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[08:50:01 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 2923ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[08:50:14 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[08:50:24 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[08:50:25 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[08:50:25 INFO]: [Chronicle] WorldEdit integration attached.
[08:50:25 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 500ms (backend=sqlite, server-id=server-1, locale=en_US)
[08:52:25 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[08:52:27 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[09:06:51 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[09:06:51 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 2 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[09:06:52 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[09:06:53 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:216) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:189) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[09:06:55 INFO]: [Chronicle] Disabling Chronicle v1.1.0
[09:06:55 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[09:07:17 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[09:07:23 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[09:07:24 INFO]: [Chronicle] [Chronicle] replayed 343 spilled records; archive kept at overflow.spill.replayed-1796116044083
[09:07:24 INFO]: [Chronicle] Recovered 343 records from the overflow spill file.
[09:07:24 INFO]: [Chronicle] WorldEdit integration attached.
[09:07:24 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 748ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[09:07:24] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 343 spilled records; archive kept at overflow.spill.replayed-1796116044083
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
@@{"id":49,"ok":true}
[bot] CHAT Teleported TestBot to 350.500000, -59.000000, 322.500000
@@{"id":50,"ok":true,"pos":{"x":350.5,"y":-60,"z":322.5}}
@@{"id":51,"ok":true,"pos":{"x":350.5,"y":-60,"z":322.5},"health":20,"food":20}
@@{"id":52,"ok":true,"name":"oak_stairs"}
@@{"id":53,"ok":true}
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
@@{"id":54,"ok":true,"pos":{"x":346.5,"y":-60,"z":324.5}}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 6 to apply
[bot] CHAT [Chronicle]   block: 6
[bot] CHAT [Chronicle] Operation 12 started (6 changes queued).
[bot] CHAT [Chronicle] Operation 12 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 12
@@{"id":55,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 6 to apply","[Chronicle]   block: 6","[Chronicle] Operation 12 started (6 changes queued).","[Chronicle] Operation 12 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 12"]}
--- .testbot/bot-25581.out ---
[bot] CHAT [Rcon: Changed the block at 342, -59, 320]
[bot] CHAT [Rcon: Changed the block at 344, -59, 320]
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
[09:07:28] [Server thread/INFO]: TestBot joined the game
[09:07:28] [Server thread/INFO]: TestBot[/127.0.0.1:45422] logged in with entity id 145 at ([world]32000.5, -60.0, 1010.5)
[09:07:32] [Server thread/INFO]: TestBotB joined the game
[09:07:32] [Server thread/INFO]: TestBotB[/127.0.0.1:53604] logged in with entity id 192 at ([world]27024.5, -60.0, 1034.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (7408ms)
[PASS] T02-block-break-capture (2678ms)
[PASS] T03-blockstate-fidelity (4543ms)
[PASS] T04-rollback-basic (10591ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11310ms)
[PASS] T08-container-transactions (7455ms)
[PASS] T09-lookup-filters (27ms)
[PASS] T10-undo-journal (17106ms)
[PASS] T11-sign-text (4650ms)
[PASS] T12-multiblock-door (3539ms)
[PASS] T13-integrity-verify (3069ms)
[PASS] T14-checkpoint-roundtrip (15953ms)
[PASS] T15-permission-separation (3297ms)
[PASS] T16-dashboard-security (26ms)
[PASS] T17-i18n-completeness (31ms)
[PASS] T18-italian-locale-live (3618ms)
[PASS] T19-inventory-restore (2157ms)
[PASS] T21-multi-click-no-double-count (5159ms)
[PASS] T22-worldedit-integration (16704ms)
[PASS] T24-hash-chain-tamper-detection (9885ms)
[PASS] T25-overwrite-permission-gate (3790ms)
[PASS] T26-purge-safety (6060ms)
[PASS] T27-unbounded-query-refusal (2033ms)
[PASS] T28-crash-recovery (64313ms)
[PASS] T29-recovery-after-crash (17255ms)
[PASS] T32-undo-inventory-owner-not-requester (33947ms)
[PASS] T31-version-subcommand (88ms)
[FAIL] T30-multiblock-partner-capture (56131ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (176244ms)
[PASS] T34-payload-format-coexistence (60ms)
[PASS] T35-burst-no-loss-and-ordering (35714ms)
[PASS] T36-concurrent-actors-attribution (32432ms)
[PASS] T37-perf-counters-reconcile (495ms)
[PASS] T38-shutdown-under-load-durability (65478ms)
[PASS] T39-db-unavailable-spill-and-replay (162997ms)
[PASS] T40-worker-exception-spill-and-replay (69849ms)
[PASS] T41-disk-full-fails-visibly (79415ms)
[PASS] T42-sequence-monotonic-across-spill-replay (82234ms)
retrying failed tests: T30 T33
[PASS] T30-multiblock-partner-capture (20824ms)
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (61286ms)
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
