# Real-server integration evidence

Run: 46426418606  Commit: 2fffe21d104d8d0a14cea1c6e9db92f8cde4ad91
Paper: 1.21 build 130

```
Chronicle real-server suite: 26 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
------------------------------------------------------------------------
[PASS] T01-block-place-capture (6987ms)
[PASS] T02-block-break-capture (2734ms)
[PASS] T03-blockstate-fidelity (4278ms)
[PASS] T04-rollback-basic (10812ms)
[PASS] T05-restore-basic (6506ms)
[PASS] T07-conflict-skip-policy (11594ms)
[PASS] T08-container-transactions (7603ms)
[PASS] T09-lookup-filters (2ms)
[PASS] T10-undo-journal (17297ms)
[PASS] T11-sign-text (4874ms)
[PASS] T12-multiblock-door (2985ms)
[PASS] T13-integrity-verify (3040ms)
[PASS] T14-checkpoint-roundtrip (16415ms)
[PASS] T15-permission-separation (3312ms)
[PASS] T16-dashboard-security (0ms)
[PASS] T17-i18n-completeness (8ms)
[PASS] T18-italian-locale-live (3625ms)
[PASS] T19-inventory-restore (2108ms)
[PASS] T21-multi-click-no-double-count (5235ms)
[PASS] T22-worldedit-integration (16184ms)
[PASS] T24-hash-chain-tamper-detection (9845ms)
[PASS] T25-overwrite-permission-gate (3797ms)
[PASS] T26-purge-safety (6009ms)
[PASS] T27-unbounded-query-refusal (2003ms)
[PASS] T31-version-subcommand (76ms)
[PASS] T30-multiblock-partner-capture (11250ms)
------------------------------------------------------------------------
26/26 passed in 158.6s
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (26 total recorded)
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-11-30T13_15_51_685Z-debug-0.log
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
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Nov 30 13:15 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[13:16:17 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.0.1.jar'...
[13:16:21 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.0.1.jar' in 3532ms.
 - Chronicle (1.0.1), WorldEdit (7.3.9+6959-7adf70b)
[13:16:38 INFO]: [Chronicle] Loading server plugin Chronicle v1.0.1
[13:16:53 INFO]: [Chronicle] Enabling Chronicle v1.0.1
[13:16:53 INFO]: [Chronicle] Chronicle schema created at version 3 (SQLITE)
[13:16:54 INFO]: [Chronicle] WorldEdit integration attached.
[13:16:54 INFO]: [Chronicle] Chronicle 1.0.1 enabled in 592ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:18:52 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:18:54 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```
