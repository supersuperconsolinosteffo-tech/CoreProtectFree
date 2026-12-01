# Upgrade regression evidence (1.2.0 -> current)

Run: 46754107333  Commit: e58c70fd2d4a088f6af468fb4659db4d2115f7a6
Paper: 1.21 build 130
Engine: SQLite (bundled driver)

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=sqlite:/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver/plugins/Chronicle/chronicle.db
------------------------------------------------------------------------
       [upgrade] seeded 239 rows, schema=4, checksum=0b37941e6951d369
[PASS] U01-upgrade-seed-populated-history (162987ms)
[FAIL] U10-upgrade-swap-to-new-build (37ms)
       the old build must be installed before it can be replaced
       [upgrade] 239 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (58ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18796ms)
[FAIL] U04-upgrade-restart-rechecks-cleanly (52654ms)
       a restart must not add or remove seeded rows: expected 252, got 255
------------------------------------------------------------------------
3/5 passed, 2 failed, 0 not run in 234.5s (engine=sqlite)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
fd9bf93fc9bd675ba4061086c5e80236aa75d71007a1c8a105eb8d3c3ab59f5e  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13237711 Dec  1 21:56 .testserver/plugins/chronicle-old.jar
-rw-r--r-- 1 runner runner  6108176 Dec  1 21:56 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:56:38] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:56:51] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:56:51] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[21:56:51] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (SQLITE)
[21:56:51] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[21:56:51] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 596ms (backend=sqlite, server-id=server-1, locale=en_US)
[22:00:30] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:00:30] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:00:56] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:01:09] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:01:10] [Server thread/INFO]: [Chronicle] Storage engine: SQLite 3.46.0 (dialect SQLITE)
[22:01:10] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[22:01:10] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 671ms (backend=sqlite, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
