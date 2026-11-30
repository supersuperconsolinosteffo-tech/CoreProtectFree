# Real-server integration evidence

Run: 46481454958  Commit: ec62f78f2674d190d86b5b4008877832f4c9c5c8
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6952ms)
[PASS] T02-block-break-capture (2783ms)
[PASS] T03-blockstate-fidelity (5162ms)
[PASS] T04-rollback-basic (11098ms)
[PASS] T05-restore-basic (6531ms)
[PASS] T07-conflict-skip-policy (11627ms)
[PASS] T08-container-transactions (7643ms)
[PASS] T09-lookup-filters (33ms)
[PASS] T10-undo-journal (17325ms)
[PASS] T11-sign-text (4901ms)
[PASS] T12-multiblock-door (3028ms)
[PASS] T13-integrity-verify (3063ms)
[PASS] T14-checkpoint-roundtrip (16441ms)
[PASS] T15-permission-separation (3358ms)
[PASS] T16-dashboard-security (25ms)
[PASS] T17-i18n-completeness (32ms)
[PASS] T18-italian-locale-live (3701ms)
[PASS] T19-inventory-restore (2134ms)
[PASS] T21-multi-click-no-double-count (5277ms)
[PASS] T22-worldedit-integration (16200ms)
[PASS] T24-hash-chain-tamper-detection (9857ms)
[PASS] T25-overwrite-permission-gate (3796ms)
[PASS] T26-purge-safety (6037ms)
[PASS] T27-unbounded-query-refusal (2035ms)
[PASS] T28-crash-recovery (64971ms)
[FAIL] T29-recovery-after-crash (8148ms)
       place after recovery failed: {'id': 8, 'ok': False, 'error': 'Event blockUpdate:(355, -59, 355) did not fire within timeout of 5000ms'}
[FAIL] T32-undo-inventory-owner-not-requester (4380ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBotB is not in the world; reconnecting
[PASS] T31-version-subcommand (12216ms)
       [harness] TestBotB is not in the world; reconnecting
[FAIL] T30-multiblock-partner-capture (18002ms)
       RemoteDisconnected: Remote end closed connection without response
       [harness] TestBot is not in the world; reconnecting
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (12284ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[PASS] T34-payload-format-coexistence (12150ms)
       [harness] TestBot is not in the world; reconnecting
[FAIL] T35-burst-no-loss-and-ordering (13269ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[FAIL] T36-concurrent-actors-attribution (12143ms)
       second bot not running on 25581 (<urlopen error [Errno 111] Connection refused>); start BOT_NAME=TestBotB
       [harness] TestBot is not in the world; reconnecting
[PASS] T37-perf-counters-reconcile (12619ms)
       [harness] TestBot is not in the world; reconnecting
[FAIL] T38-shutdown-under-load-durability (13161ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[FAIL] T39-db-unavailable-spill-and-replay (13181ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[FAIL] T40-worker-exception-spill-and-replay (13332ms)
       URLError: <urlopen error [Errno 111] Connection refused>
       [harness] TestBot is not in the world; reconnecting
[PASS] T41-disk-full-fails-visibly (96668ms)
[FAIL] T42-sequence-monotonic-across-spill-replay (1098ms)
       URLError: <urlopen error [Errno 111] Connection refused>
------------------------------------------------------------------------
31/41 passed in 456.7s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-11-30T18_11_28_708Z-debug-0.log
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
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Nov 30 18:11 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[18:11:51 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[18:11:54 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 2776ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[18:12:07 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[18:12:17 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[18:12:18 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[18:12:18 INFO]: [Chronicle] WorldEdit integration attached.
[18:12:18 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 473ms (backend=sqlite, server-id=server-1, locale=en_US)
[18:14:21 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[18:14:23 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:266) ~[Chronicle-1.1.0.jar:?]
		at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:294) ~[Chronicle-1.1.0.jar:?]
		at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:266) ~[Chronicle-1.1.0.jar:?]
			at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:294) ~[Chronicle-1.1.0.jar:?]
			at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:266) ~[Chronicle-1.1.0.jar:?]
[18:19:17 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[18:19:17 ERROR]: [Chronicle] [Chronicle] cannot write overflow spill file; 1 records lost
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:302) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:266) ~[Chronicle-1.1.0.jar:?]
		at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:294) ~[Chronicle-1.1.0.jar:?]
		at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:266) ~[Chronicle-1.1.0.jar:?]
			at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.appendSpill(LoggingPipeline.java:294) ~[Chronicle-1.1.0.jar:?]
			at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.spillLoop(LoggingPipeline.java:266) ~[Chronicle-1.1.0.jar:?]
[18:19:18 INFO]: [Chronicle] Disabling Chronicle v1.1.0
[18:19:18 INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[18:19:40 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[18:19:53 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[18:19:54 INFO]: [Chronicle] WorldEdit integration attached.
[18:19:54 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 480ms (backend=sqlite, server-id=server-1, locale=en_US)
[18:20:17 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
[18:20:17 ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 5 records to disk
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:121) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:210) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:183) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.EventStore.lambda$insertBatch$2(EventStore.java:297) ~[Chronicle-1.1.0.jar:?]
	at Chronicle-1.1.0.jar/dev.chronicle.storage.Database.write(Database.java:116) ~[Chronicle-1.1.0.jar:?]
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
[18:20:17] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
[18:20:17] [Chronicle-Writer/ERROR]: [Chronicle] [Chronicle] batch write failed after 3 attempts; spilling 5 records to disk
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 29,
  "failed": [
    "T29-recovery-after-crash",
    "T30-multiblock-partner-capture",
    "T32-undo-inventory-owner-not-requester",
    "T33-nondefault-blockstate-fidelity-and-rollback",
    "T35-burst-no-loss-and-ordering",
    "T36-concurrent-actors-attribution",
    "T38-shutdown-under-load-durability",
    "T39-db-unavailable-spill-and-replay",
    "T40-worker-exception-spill-and-replay",
    "T42-sequence-monotonic-across-spill-replay"
  ],
  "jar_sha256": [
    "53a3794159e6a7208f1ca5e38041d1ecaf981effd057ef789a6d33ba08506964"
  ]
}
```
