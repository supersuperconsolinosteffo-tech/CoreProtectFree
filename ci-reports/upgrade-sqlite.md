# Upgrade regression evidence (1.2.0 -> current)

Run: 47673147934  Commit: ce35fd33db107b8f4f5dae569f1f66ccd4b9076a
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 249 rows, schema=4, checksum=18eab131f2b2dfe1
[PASS] U01-upgrade-seed-populated-history (159032ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37785ms)
       [upgrade] 249 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (40ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18666ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (35363ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 250.9s (engine=sqlite)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  6 16:32 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 16:28 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:28:40] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:28:47] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:28:47] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:28:47] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:28:47] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:28:47] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 364ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:31:58] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:31:58] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:32:17] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:32:23] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:32:24] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:32:24] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[16:32:24] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[16:32:24] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:32:24] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 397ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:32:55] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:32:55] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:33:12] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:33:18] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:33:18] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:33:18] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:33:18] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 385ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
