# Upgrade regression evidence (1.2.0 -> current)

Run: 46754107333  Commit: e58c70fd2d4a088f6af468fb4659db4d2115f7a6
Paper: 1.21 build 130
Engine: MySQL 8.4.13

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 233 rows, schema=4, checksum=7a1241f2b63d2c71
[PASS] U01-upgrade-seed-populated-history (162021ms)
[FAIL] U10-upgrade-swap-to-new-build (47ms)
       the old build must be installed before it can be replaced
       [upgrade] 233 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (63ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18765ms)
[FAIL] U04-upgrade-restart-rechecks-cleanly (52312ms)
       a restart must not add or remove seeded rows: expected 247, got 248
------------------------------------------------------------------------
3/5 passed, 2 failed, 0 not run in 233.2s (engine=mysql)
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
[21:57:11] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:57:24] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:57:25] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[21:57:25] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[21:57:25] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[21:57:25] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1139ms (backend=mysql, server-id=server-1, locale=en_US)
[22:01:03] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:01:03] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:01:29] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:01:42] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:01:43] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:01:43] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[22:01:43] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 657ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
