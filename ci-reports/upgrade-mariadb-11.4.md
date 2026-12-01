# Upgrade regression evidence (1.2.0 -> current)

Run: 46754107333  Commit: e58c70fd2d4a088f6af468fb4659db4d2115f7a6
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 255 rows, schema=4, checksum=e4f0f17cdcd164a4
[PASS] U01-upgrade-seed-populated-history (165919ms)
[FAIL] U10-upgrade-swap-to-new-build (35ms)
       the old build must be installed before it can be replaced
       [upgrade] 255 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (55ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18864ms)
[FAIL] U04-upgrade-restart-rechecks-cleanly (55193ms)
       a restart must not add or remove seeded rows: expected 256, got 258
------------------------------------------------------------------------
3/5 passed, 2 failed, 0 not run in 240.1s (engine=mysql)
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
[21:56:49] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:57:06] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:57:07] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[21:57:07] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[21:57:07] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[21:57:07] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1169ms (backend=mysql, server-id=server-1, locale=en_US)
[22:00:50] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:00:50] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:01:16] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:01:32] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:01:32] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[22:01:32] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[22:01:32] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 756ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
