# Upgrade regression evidence (1.2.0 -> current)

Run: 47006207942  Commit: 6fde61f2801ad6c32b24008d85e16740cbc55c1b
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 250 rows, schema=4, checksum=76846d5eb9445c4a
[PASS] U01-upgrade-seed-populated-history (161762ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (39466ms)
       [upgrade] 250 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (45ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18635ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33340ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 253.2s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 00:52 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 00:48 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:48:46] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:48:53] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:48:53] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[00:48:53] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[00:48:53] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:48:53] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 379ms (backend=sqlite, server-id=server-1, locale=en_US)
[00:52:08] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[00:52:08] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:52:26] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:52:33] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:52:33] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[00:52:33] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[00:52:33] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[00:52:33] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:52:33] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 328ms (backend=sqlite, server-id=server-1, locale=en_US)
[00:53:06] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[00:53:06] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[00:53:22] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[00:53:25] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[00:53:25] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[00:53:26] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[00:53:26] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 415ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
