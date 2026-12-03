# Upgrade regression evidence (1.2.0 -> current)

Run: 47116588114  Commit: 2db1dd3b4bbce0850a0b126c8f7d3da8024a72a4
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 241 rows, schema=4, checksum=ca9ad4e07bd75c40
[PASS] U01-upgrade-seed-populated-history (163211ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37433ms)
       [upgrade] 241 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (31ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18654ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33369ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 252.7s (engine=sqlite)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 13:36 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 13:32 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:32:40] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:32:46] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:32:46] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:32:46] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[13:32:46] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[13:32:46] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 288ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:36:02] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[13:36:02] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:36:20] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:36:27] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:36:27] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:36:27] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[13:36:27] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[13:36:27] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[13:36:27] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 291ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:36:58] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[13:36:58] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[13:37:15] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[13:37:18] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[13:37:18] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[13:37:18] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[13:37:18] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 349ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
