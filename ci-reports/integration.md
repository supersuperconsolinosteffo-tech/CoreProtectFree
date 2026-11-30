# Real-server integration evidence

Run: 46421970068  Commit: c6c3985f704d6fb3026f66c244a95783168da15f
Paper: 1.21 build 130

```
Chronicle real-server suite: 26 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (12785ms)
[PASS] T02-block-break-capture (7010ms)
[PASS] T03-blockstate-fidelity (4269ms)
[PASS] T04-rollback-basic (10812ms)
[PASS] T05-restore-basic (6504ms)
[PASS] T07-conflict-skip-policy (11592ms)
[PASS] T08-container-transactions (7633ms)
[PASS] T09-lookup-filters (1ms)
[PASS] T10-undo-journal (17303ms)
[PASS] T11-sign-text (4843ms)
[PASS] T12-multiblock-door (2981ms)
[PASS] T13-integrity-verify (3028ms)
[PASS] T14-checkpoint-roundtrip (16413ms)
[PASS] T15-permission-separation (3266ms)
[PASS] T16-dashboard-security (0ms)
[PASS] T17-i18n-completeness (4ms)
[PASS] T18-italian-locale-live (3584ms)
[PASS] T19-inventory-restore (2108ms)
[PASS] T21-multi-click-no-double-count (5270ms)
[PASS] T22-worldedit-integration (16124ms)
[PASS] T24-hash-chain-tamper-detection (9868ms)
[PASS] T25-overwrite-permission-gate (3765ms)
[PASS] T26-purge-safety (6007ms)
[PASS] T27-unbounded-query-refusal (2001ms)
[PASS] T31-version-subcommand (51ms)
[PASS] T30-multiblock-partner-capture (11768ms)
------------------------------------------------------------------------
26/26 passed in 169.0s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (26 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-11-30T12_48_05_466Z-debug-0.log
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
-rw-r--r-- 1 runner runner 49049109 Nov 30 12:48 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[12:48:25 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.0.0.jar'...
[12:48:27 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.0.0.jar' in 2166ms.
 - Chronicle (1.0.0), WorldEdit (7.3.9+6959-7adf70b)
[12:48:36 INFO]: [Chronicle] Loading server plugin Chronicle v1.0.0
[12:48:43 INFO]: [Chronicle] Enabling Chronicle v1.0.0
[12:48:43 INFO]: [Chronicle] Chronicle schema created at version 3 (SQLITE)
[12:48:43 INFO]: [Chronicle] WorldEdit integration attached.
[12:48:43 INFO]: [Chronicle] Chronicle 1.0.0 enabled in 293ms (backend=sqlite, server-id=server-1, locale=en_US)
[12:50:49 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[12:50:51 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```
