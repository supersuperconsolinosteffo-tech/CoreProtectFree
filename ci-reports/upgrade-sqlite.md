# Upgrade regression evidence (1.2.0 -> current)

Run: 47132546786  Commit: 8cb294b00033eedf409bcdaff3555aaec0385882
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 249 rows, schema=4, checksum=312a4c94f01d25e7
[PASS] U01-upgrade-seed-populated-history (158526ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37608ms)
       [upgrade] 249 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (31ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18636ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33044ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 247.8s (engine=sqlite)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 15:01 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 14:57 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[14:58:00] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[14:58:06] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[14:58:06] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[14:58:06] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[14:58:06] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[14:58:06] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 421ms (backend=sqlite, server-id=server-1, locale=en_US)
[15:01:17] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[15:01:17] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:01:36] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:01:42] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:01:42] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:01:42] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[15:01:42] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[15:01:42] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[15:01:42] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 332ms (backend=sqlite, server-id=server-1, locale=en_US)
[15:02:13] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[15:02:13] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:02:30] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:02:33] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:02:33] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:02:33] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[15:02:33] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 356ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
