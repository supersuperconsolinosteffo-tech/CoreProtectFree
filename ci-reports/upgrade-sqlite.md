# Upgrade regression evidence (1.2.0 -> current)

Run: 46948117744  Commit: 8bfd154fda2dfe7f61264cf761bb76390287d800
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 250 rows, schema=4, checksum=b69d104bab06aa95
[PASS] U01-upgrade-seed-populated-history (159992ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 0213fb60318c29ab over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (40001ms)
       [upgrade] 250 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (42ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18686ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (83701ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 302.4s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13244156 Dec  2 19:14 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 19:10 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:10:39] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:10:46] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:10:46] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:10:46] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[19:10:46] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:10:46] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 371ms (backend=sqlite, server-id=server-1, locale=en_US)
[19:14:00] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:14:00] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:14:19] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:14:25] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:14:26] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:14:26] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:14:26] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 302ms (backend=sqlite, server-id=server-1, locale=en_US)
[19:14:58] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:14:58] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:15:15] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:15:18] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:15:19] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[19:15:19] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:15:19] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 330ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
