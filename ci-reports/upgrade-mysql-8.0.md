# Upgrade regression evidence (1.2.0 -> current)

Run: 46972415251  Commit: 7229530d9575fd5afdd7e656c40ad5e780f8d975
Paper: 1.21 build 130
Engine: MySQL 8.0.46

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 247 rows, schema=4, checksum=2e79c0243ac2e10d
[PASS] U01-upgrade-seed-populated-history (162021ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (44306ms)
       [upgrade] 247 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (69ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18742ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (42095ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 267.2s (engine=mysql)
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
[21:17:26] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:17:35] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:17:35] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[21:17:35] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[21:17:36] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[21:17:36] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1112ms (backend=mysql, server-id=server-1, locale=en_US)
[21:20:52] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[21:20:52] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:21:14] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:21:23] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:21:24] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[21:21:24] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[21:21:24] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[21:21:24] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[21:21:24] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 552ms (backend=mysql, server-id=server-1, locale=en_US)
[21:21:55] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[21:21:55] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[21:22:15] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[21:22:24] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[21:22:24] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[21:22:25] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[21:22:25] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 613ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
