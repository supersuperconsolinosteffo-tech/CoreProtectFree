# Real-server integration evidence

Run: 46471972688  Commit: 3c566ad2c3204fb06548d357301ce9986cd119ef
Paper: 1.21 build 130

```
Chronicle real-server suite: 26 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (13142ms)
[PASS] T02-block-break-capture (8989ms)
[PASS] T03-blockstate-fidelity (5112ms)
[PASS] T04-rollback-basic (10798ms)
[PASS] T05-restore-basic (6504ms)
[PASS] T07-conflict-skip-policy (11542ms)
[PASS] T08-container-transactions (7632ms)
[PASS] T09-lookup-filters (2ms)
[PASS] T10-undo-journal (17290ms)
[PASS] T11-sign-text (4847ms)
[PASS] T12-multiblock-door (3005ms)
[PASS] T13-integrity-verify (3038ms)
[PASS] T14-checkpoint-roundtrip (16412ms)
[PASS] T15-permission-separation (3280ms)
[PASS] T16-dashboard-security (0ms)
[PASS] T17-i18n-completeness (8ms)
[PASS] T18-italian-locale-live (3605ms)
[PASS] T19-inventory-restore (2109ms)
[PASS] T21-multi-click-no-double-count (5221ms)
[PASS] T22-worldedit-integration (16206ms)
[PASS] T24-hash-chain-tamper-detection (9831ms)
[PASS] T25-overwrite-permission-gate (3780ms)
[PASS] T26-purge-safety (6008ms)
[PASS] T27-unbounded-query-refusal (2003ms)
[PASS] T31-version-subcommand (74ms)
[PASS] T30-multiblock-partner-capture (10984ms)
------------------------------------------------------------------------
26/26 passed in 171.4s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (26 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-11-30T17_20_18_536Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 10s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Nov 30 17:20 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[17:20:46 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.1.0.jar'...
[17:20:50 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.1.0.jar' in 3552ms.
 - Chronicle (1.1.0), WorldEdit (7.3.9+6959-7adf70b)
[17:21:05 INFO]: [Chronicle] Loading server plugin Chronicle v1.1.0
[17:21:19 INFO]: [Chronicle] Enabling Chronicle v1.1.0
[17:21:19 INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[17:21:20 INFO]: [Chronicle] WorldEdit integration attached.
[17:21:20 INFO]: [Chronicle] Chronicle 1.1.0 enabled in 545ms (backend=sqlite, server-id=server-1, locale=en_US)
[17:23:28 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[17:23:31 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```
