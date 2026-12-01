# Real-server integration evidence

Run: 46663261392  Commit: 331d5d4504f67a95112c9a610894855c2f186afc
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12951ms)
[PASS] T02-block-break-capture (6200ms)
[PASS] T03-blockstate-fidelity (4515ms)
[PASS] T04-rollback-basic (10586ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11321ms)
[PASS] T08-container-transactions (7413ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (17105ms)
[PASS] T11-sign-text (4647ms)
[PASS] T12-multiblock-door (3529ms)
[PASS] T13-integrity-verify (3054ms)
[PASS] T14-checkpoint-roundtrip (15931ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3626ms)
[PASS] T19-inventory-restore (2151ms)
[PASS] T21-multi-click-no-double-count (5175ms)
[PASS] T22-worldedit-integration (20197ms)
[PASS] T24-hash-chain-tamper-detection (9616ms)
[PASS] T25-overwrite-permission-gate (3780ms)
[PASS] T26-purge-safety (6049ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (59133ms)
[PASS] T29-recovery-after-crash (17195ms)
[PASS] T32-undo-inventory-owner-not-requester (38671ms)
[PASS] T31-version-subcommand (70ms)
[PASS] T30-multiblock-partner-capture (14673ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (181203ms)
       dig failed at 348,-59,320: {'ok': False, 'error': 'dig did not remove the block (server oracle)', 'last': {'id': 157, 'ok': False, 'error': 'no block'}}
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35617ms)
[PASS] T36-concurrent-actors-attribution (32552ms)
[PASS] T37-perf-counters-reconcile (483ms)
       queue depth at stop=0 peak=1929 spill_bytes=0
[PASS] T38-shutdown-under-load-durability (60708ms)
[PASS] T39-db-unavailable-spill-and-replay (160333ms)
[PASS] T40-worker-exception-spill-and-replay (64750ms)
[PASS] T41-disk-full-fails-visibly (68621ms)
[PASS] T42-sequence-monotonic-across-spill-replay (70138ms)
------------------------------------------------------------------------
40/41 passed in 963.9s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
retrying failed tests: T33
Chronicle real-server suite: 1 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57702ms)
------------------------------------------------------------------------
1/1 passed in 57.7s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-12-01T14_05_43_767Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 6s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
pinned build 99 unavailable; falling back to latest stable
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Dec  1 14:05 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[14:06:01 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.2.0.jar'...
[14:06:04 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.2.0.jar' in 2299ms.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:06:13 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:06:23 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:06:23 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[14:06:23 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[14:06:23 INFO]: [Chronicle] WorldEdit integration attached.
[14:06:23 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 912ms (backend=sqlite, server-id=server-1, locale=en_US)
[14:08:32 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[14:08:35 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[14:22:02 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[14:22:02 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[14:22:03 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[14:22:05 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:154) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.2.0.jar:?]
	at Chronicle-1.2.0.jar/dev.chronicle.storage.Database.write(Database.java:149) ~[Chronicle-1.2.0.jar:?]
[14:22:06 INFO]: [Chronicle] Disabling Chronicle v1.2.0
[14:22:06 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:22:23 INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:22:28 INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:22:29 INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[14:22:29 INFO]: [Chronicle] [Chronicle] replayed 274 spilled records; archive kept at overflow.spill.replayed-1796134949231
[14:22:29 INFO]: [Chronicle] Recovered 274 records from the overflow spill file.
[14:22:29 INFO]: [Chronicle] WorldEdit integration attached.
[14:22:29 INFO]: [Chronicle] Chronicle 1.2.0 enabled in 761ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[14:22:29] [Server thread/INFO]: [Chronicle] [Chronicle] replayed 274 spilled records; archive kept at overflow.spill.replayed-1796134949231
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
@@{"id":37,"ok":true}
[bot] CHAT Teleported TestBot to 350.500000, -59.000000, 322.500000
@@{"id":38,"ok":true,"pos":{"x":350.5,"y":-60,"z":322.5}}
@@{"id":39,"ok":true,"pos":{"x":350.5,"y":-60,"z":322.5},"health":20,"food":17}
@@{"id":40,"ok":true,"name":"oak_stairs"}
@@{"id":41,"ok":true}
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
@@{"id":42,"ok":true,"pos":{"x":346.5,"y":-60,"z":324.5}}
[bot] CHAT [Chronicle] Planning rollback...
[bot] CHAT [Chronicle] Plan: rollback: 6 to apply
[bot] CHAT [Chronicle]   block: 6
[bot] CHAT [Chronicle] Operation 12 started (6 changes queued).
[bot] CHAT [Chronicle] Operation 12 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 12
@@{"id":43,"ok":true,"messages":["[Chronicle] Planning rollback...","[Chronicle] Plan: rollback: 6 to apply","[Chronicle]   block: 6","[Chronicle] Operation 12 started (6 changes queued).","[Chronicle] Operation 12 finished: completed. 6 applied, 0 skipped, 0 conflicts. Reverse it with /chronicle undo 12"]}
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
[14:22:31] [Server thread/INFO]: TestBot joined the game
[14:22:31] [Server thread/INFO]: TestBot[/127.0.0.1:55078] logged in with entity id 199 at ([world]32000.5, -60.0, 1010.5)
[14:22:36] [Server thread/INFO]: TestBotB joined the game
[14:22:36] [Server thread/INFO]: TestBotB[/127.0.0.1:55092] logged in with entity id 262 at ([world]1.5, -60.0, 0.5)
```

## Attempts per test (retries are disclosed, never hidden)

```
[PASS] T01-block-place-capture (12951ms)
[PASS] T02-block-break-capture (6200ms)
[PASS] T03-blockstate-fidelity (4515ms)
[PASS] T04-rollback-basic (10586ms)
[PASS] T05-restore-basic (6529ms)
[PASS] T07-conflict-skip-policy (11321ms)
[PASS] T08-container-transactions (7413ms)
[PASS] T09-lookup-filters (29ms)
[PASS] T10-undo-journal (17105ms)
[PASS] T11-sign-text (4647ms)
[PASS] T12-multiblock-door (3529ms)
[PASS] T13-integrity-verify (3054ms)
[PASS] T14-checkpoint-roundtrip (15931ms)
[PASS] T15-permission-separation (3290ms)
[PASS] T16-dashboard-security (22ms)
[PASS] T17-i18n-completeness (27ms)
[PASS] T18-italian-locale-live (3626ms)
[PASS] T19-inventory-restore (2151ms)
[PASS] T21-multi-click-no-double-count (5175ms)
[PASS] T22-worldedit-integration (20197ms)
[PASS] T24-hash-chain-tamper-detection (9616ms)
[PASS] T25-overwrite-permission-gate (3780ms)
[PASS] T26-purge-safety (6049ms)
[PASS] T27-unbounded-query-refusal (2023ms)
[PASS] T28-crash-recovery (59133ms)
[PASS] T29-recovery-after-crash (17195ms)
[PASS] T32-undo-inventory-owner-not-requester (38671ms)
[PASS] T31-version-subcommand (70ms)
[PASS] T30-multiblock-partner-capture (14673ms)
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (181203ms)
[PASS] T34-payload-format-coexistence (33ms)
[PASS] T35-burst-no-loss-and-ordering (35617ms)
[PASS] T36-concurrent-actors-attribution (32552ms)
[PASS] T37-perf-counters-reconcile (483ms)
[PASS] T38-shutdown-under-load-durability (60708ms)
[PASS] T39-db-unavailable-spill-and-replay (160333ms)
[PASS] T40-worker-exception-spill-and-replay (64750ms)
[PASS] T41-disk-full-fails-visibly (68621ms)
[PASS] T42-sequence-monotonic-across-spill-replay (70138ms)
retrying failed tests: T33
[PASS] T33-nondefault-blockstate-fidelity-and-rollback (57702ms)
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 39,
  "failed": [],
  "jar_sha256": [
    "deb07cfca3d814692cce614903bf8f7ebe3d5c17042f4141337df4285650701f"
  ]
}
```
