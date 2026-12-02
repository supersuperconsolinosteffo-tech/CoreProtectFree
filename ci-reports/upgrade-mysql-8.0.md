# Upgrade regression evidence (1.2.0 -> current)

Run: 46933689855  Commit: a5478bacb4f53e7d7b5ce76d6001e524c4518fed
Paper: 1.21 build 130
Engine: MySQL 8.0.46

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 245 rows, schema=4, checksum=1703e4cdda5cac30
[PASS] U01-upgrade-seed-populated-history (160789ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 0213fb60318c29ab over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37284ms)
       [upgrade] 245 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (51ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18671ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33247ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 250.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13244156 Dec  2 17:37 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 17:33 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:33:58] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:34:04] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:34:04] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[17:34:04] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[17:34:04] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[17:34:04] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 645ms (backend=mysql, server-id=server-1, locale=en_US)
[17:37:18] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[17:37:18] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:37:37] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:37:43] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:37:43] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[17:37:43] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[17:37:43] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 381ms (backend=mysql, server-id=server-1, locale=en_US)
[17:38:14] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[17:38:14] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:38:31] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:38:34] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:38:34] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[17:38:34] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[17:38:34] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 474ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
