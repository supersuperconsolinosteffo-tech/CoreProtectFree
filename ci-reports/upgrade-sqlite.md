# Upgrade regression evidence (1.2.0 -> current)

Run: 47078951698  Commit: 38fa811d55a952599ac490ad9295f81b80c92a9e
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 247 rows, schema=4, checksum=72ddd1caa5414276
[PASS] U01-upgrade-seed-populated-history (159000ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (44314ms)
       [upgrade] 247 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (40ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18760ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (42052ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 264.2s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 09:48 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 09:44 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:45:10] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:45:20] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:45:20] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[09:45:20] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[09:45:20] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[09:45:20] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 407ms (backend=sqlite, server-id=server-1, locale=en_US)
[09:48:32] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[09:48:32] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:48:55] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:49:03] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:49:04] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[09:49:04] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[09:49:04] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[09:49:04] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[09:49:04] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 466ms (backend=sqlite, server-id=server-1, locale=en_US)
[09:49:36] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[09:49:36] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[09:49:55] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[09:50:04] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[09:50:04] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[09:50:05] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[09:50:05] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 533ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
