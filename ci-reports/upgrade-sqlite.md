# Upgrade regression evidence (1.2.0 -> current)

Run: 46954222353  Commit: 9a0545d26f0dd3447ecb6adaae17c2d5a65687e6
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 240 rows, schema=4, checksum=50490c63adf3a48f
[PASS] U01-upgrade-seed-populated-history (161072ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37246ms)
[FAIL] U02-upgrade-preserves-history-exactly (25ms)
       the upgrade must land on the version this build declares: expected 5, got '5'
[PASS] U03-upgrade-rollback-and-restore-old-records (18646ms)
[FAIL] U04-upgrade-restart-rechecks-cleanly (33422ms)
       a restart must not change the schema version again: expected '4', got '5'
------------------------------------------------------------------------
3/5 passed, 2 failed, 0 not run in 250.4s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  2 19:43 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 19:39 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:40:03] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:40:09] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:40:09] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:40:09] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[19:40:09] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:40:09] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 318ms (backend=sqlite, server-id=server-1, locale=en_US)
[19:43:23] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:43:23] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:43:42] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:43:48] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:43:48] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:43:48] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[19:43:48] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[19:43:48] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:43:48] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 352ms (backend=sqlite, server-id=server-1, locale=en_US)
[19:44:19] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:44:19] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:44:36] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:44:40] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:44:40] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:44:40] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:44:40] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 464ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
