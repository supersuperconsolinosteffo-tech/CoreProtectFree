# Upgrade regression evidence (1.2.0 -> current)

Run: 46972415251  Commit: 7229530d9575fd5afdd7e656c40ad5e780f8d975
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 244 rows, schema=4, checksum=2c832d69bc0d459e
[PASS] U01-upgrade-seed-populated-history (160480ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (42070ms)
       [upgrade] 244 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (40ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18741ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (39936ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 261.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  2 21:20 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 21:16 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:16:56] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:17:03] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:17:03] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:17:03] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[21:17:03] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[21:17:03] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 364ms (backend=sqlite, server-id=server-1, locale=en_US)
[21:20:17] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[21:20:17] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:20:38] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:20:46] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:20:46] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:20:46] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[21:20:46] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[21:20:46] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[21:20:46] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 442ms (backend=sqlite, server-id=server-1, locale=en_US)
[21:21:18] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[21:21:18] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:21:37] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:21:45] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:21:45] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:21:45] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[21:21:45] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 382ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
