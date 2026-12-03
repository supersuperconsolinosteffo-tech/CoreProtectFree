# Upgrade regression evidence (1.2.0 -> current)

Run: 47144461353  Commit: 68f69567c3d9b2a0b3cb64bd16d877539010a587
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 247 rows, schema=4, checksum=fbec91c8a873c040
[PASS] U01-upgrade-seed-populated-history (161405ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (84729ms)
       [upgrade] 247 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (43ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18735ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (41905ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 306.8s (engine=sqlite)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 16:00 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 15:56 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:57:19] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:57:27] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:57:27] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[15:57:27] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[15:57:28] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[15:57:28] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 380ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:00:43] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:00:43] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:01:05] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:01:14] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:01:15] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:01:15] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[16:01:15] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[16:01:15] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:01:15] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 436ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:02:26] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:02:26] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:02:46] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:02:54] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:02:54] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:02:54] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:02:54] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 497ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
