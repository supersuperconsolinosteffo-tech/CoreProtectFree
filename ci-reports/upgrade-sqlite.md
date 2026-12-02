# Upgrade regression evidence (1.2.0 -> current)

Run: 46963905084  Commit: 9ff6b1cbb0e312f067c11a86f4ed218570dd56bd
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 249 rows, schema=4, checksum=b4eaa19d2d28ebc5
[PASS] U01-upgrade-seed-populated-history (162519ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (40595ms)
       [upgrade] 249 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (35ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18681ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (37514ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 259.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  2 20:34 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 20:30 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:30:42] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:30:49] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:30:49] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:30:49] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[20:30:50] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:30:50] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 345ms (backend=sqlite, server-id=server-1, locale=en_US)
[20:34:06] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:34:06] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:34:25] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:34:32] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:34:33] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:34:33] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[20:34:33] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[20:34:33] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:34:33] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 329ms (backend=sqlite, server-id=server-1, locale=en_US)
[20:35:04] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:35:04] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:35:21] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:35:28] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:35:29] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[20:35:29] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:35:29] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 390ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
