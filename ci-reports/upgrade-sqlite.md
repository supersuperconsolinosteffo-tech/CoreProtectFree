# Upgrade regression evidence (1.2.0 -> current)

Run: 46929537485  Commit: 48c299a3e025fd5d5411df9c9ef8d1c5815e9ec3
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 248 rows, schema=4, checksum=61ea741df55e3c12
[PASS] U01-upgrade-seed-populated-history (161373ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 39b219800d833676 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (42276ms)
       [upgrade] 248 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (58ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18833ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (39746ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 262.3s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13244159 Dec  2 16:57 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 16:54 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:54:26] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:54:33] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:54:34] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:54:34] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[16:54:34] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:54:34] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 342ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:57:50] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:57:50] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:58:12] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:58:20] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:58:20] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:58:21] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:58:21] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 379ms (backend=sqlite, server-id=server-1, locale=en_US)
[16:58:51] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:58:51] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:59:10] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:59:18] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:59:19] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[16:59:19] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:59:19] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 444ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
