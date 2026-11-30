# Real-server integration evidence

Run: 46479398352  Commit: 25fab168e42a34dcff6bea7d8cd7d94592aac4f2
Paper: 1.21 build 130

```
Chronicle real-server suite: 39 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13141ms)
[PASS] T02-block-break-capture (4250ms)
[PASS] T03-blockstate-fidelity (5106ms)
[PASS] T04-rollback-basic (10802ms)
[PASS] T05-restore-basic (6504ms)
[PASS] T07-conflict-skip-policy (11598ms)
[PASS] T08-container-transactions (7639ms)
[PASS] T09-lookup-filters (1ms)
[PASS] T10-undo-journal (17300ms)
[PASS] T11-sign-text (4857ms)
[PASS] T12-multiblock-door (2990ms)
[PASS] T13-integrity-verify (3036ms)
[PASS] T14-checkpoint-roundtrip (16416ms)
[PASS] T15-permission-separation (3347ms)
[PASS] T16-dashboard-security (0ms)
[PASS] T17-i18n-completeness (6ms)
[PASS] T18-italian-locale-live (3611ms)
[PASS] T19-inventory-restore (2108ms)
[PASS] T21-multi-click-no-double-count (5239ms)
[PASS] T22-worldedit-integration (16920ms)
[PASS] T24-hash-chain-tamper-detection (10838ms)
[PASS] T25-overwrite-permission-gate (3770ms)
[PASS] T26-purge-safety (6011ms)
[PASS] T27-unbounded-query-refusal (2002ms)
[PASS] T28-crash-recovery (64482ms)
[FAIL] T29-recovery-after-crash (8104ms)
       place after recovery failed: {'id': 6, 'ok': False, 'error': 'Event blockUpdate:(355, -59, 355) did not fire within timeout of 5000ms'}
[PASS] T32-undo-inventory-owner-not-requester (21437ms)
[PASS] T31-version-subcommand (64ms)
[FAIL] T30-multiblock-partner-capture (7583ms)
       RemoteDisconnected: Remote end closed connection without response
[FAIL] T33-nondefault-blockstate-fidelity-and-rollback (167ms)
       URLError: <urlopen error [Errno 111] Connection refused>
[PASS] T34-payload-format-coexistence (13ms)
[FAIL] T35-burst-no-loss-and-ordering (1440ms)
       URLError: <urlopen error [Errno 111] Connection refused>
[FAIL] T36-concurrent-actors-attribution (1096ms)
       URLError: <urlopen error [Errno 111] Connection refused>
[PASS] T37-perf-counters-reconcile (477ms)
[FAIL] T38-shutdown-under-load-durability (1082ms)
       URLError: <urlopen error [Errno 111] Connection refused>
[FAIL] T39-db-unavailable-spill-and-replay (1118ms)
       URLError: <urlopen error [Errno 111] Connection refused>
[FAIL] T40-worker-exception-spill-and-replay (1018ms)
       URLError: <urlopen error [Errno 111] Connection refused>
[FAIL] T41-disk-full-fails-visibly (1017ms)
       URLError: <urlopen error [Errno 111] Connection refused>
[FAIL] T42-sequence-monotonic-across-spill-replay (1000ms)
       URLError: <urlopen error [Errno 111] Connection refused>
------------------------------------------------------------------------
31/41 passed in 267.6s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (41 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-11-30T18_01_00_711Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Nov 30 18:01 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[18:01:21 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[18:01:24 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 2960ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[18:01:35 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[18:01:45 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[18:01:45 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[18:01:46 INFO]: [Chronicle] WorldEdit integration attached.
[18:01:46 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 547ms (backend=sqlite, server-id=server-1, locale=en_US)
[18:03:54 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[18:03:57 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```

## Restarts performed by the suite (T28/T38/T39-T42)

```
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[18:05:24 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[18:05:35 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[18:05:35 WARN]: [Chronicle] 1 recovery operation(s) were interrupted by a previous shutdown. Use /chronicle history to inspect and undo them.
[18:05:36 INFO]: [Chronicle] WorldEdit integration attached.
[18:05:36 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 641ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Failure-injection evidence

T39-T42 deliberately break the database and the spill sink. The SEVERE
lines below are the expected, required reaction, not a defect:

```
```

## Machine-readable results

```json
{
  "total": 39,
  "passed": 29,
  "failed": [
    "T29-recovery-after-crash",
    "T30-multiblock-partner-capture",
    "T33-nondefault-blockstate-fidelity-and-rollback",
    "T35-burst-no-loss-and-ordering",
    "T36-concurrent-actors-attribution",
    "T38-shutdown-under-load-durability",
    "T39-db-unavailable-spill-and-replay",
    "T40-worker-exception-spill-and-replay",
    "T41-disk-full-fails-visibly",
    "T42-sequence-monotonic-across-spill-replay"
  ],
  "jar_sha256": [
    "cc0080942c5789c9533406906d69d62a6f22c67c80a9b1fde152c3cdea330fed"
  ]
}
```
