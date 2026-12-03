# Upgrade regression evidence (1.2.0 -> current)

Run: 46999513043  Commit: d3f407f6b0f65d0fcdf3530d59c6f13e4f5e6d0f
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 249 rows, schema=4, checksum=b0a1446adfc020e2
[PASS] U01-upgrade-seed-populated-history (162109ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37413ms)
       [upgrade] 249 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (32ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18623ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (34022ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 252.2s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 00:04 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 00:00 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:00:40] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:00:46] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:00:46] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[00:00:46] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[00:00:47] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:00:47] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 341ms (backend=sqlite, server-id=server-1, locale=en_US)
[00:04:01] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[00:04:01] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:04:19] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:04:25] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:04:25] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[00:04:25] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[00:04:25] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[00:04:26] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:04:26] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 343ms (backend=sqlite, server-id=server-1, locale=en_US)
[00:04:58] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[00:04:58] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:05:14] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:05:18] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:05:18] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[00:05:18] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:05:18] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 314ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
