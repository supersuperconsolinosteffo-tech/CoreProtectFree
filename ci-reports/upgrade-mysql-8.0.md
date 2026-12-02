# Upgrade regression evidence (1.2.0 -> current)

Run: 46937605239  Commit: 4dd8620efe75210032909a66fa495e7b4dffd9bd
Paper: 1.21 build 130
Engine: MySQL 8.0.46

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 250 rows, schema=4, checksum=1de8fdca2ba371a9
[PASS] U01-upgrade-seed-populated-history (159852ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 0213fb60318c29ab over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (42173ms)
       [upgrade] 250 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (58ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18731ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (39353ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 260.2s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13244156 Dec  2 18:21 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 18:17 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:17:49] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:17:57] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:17:57] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[18:17:57] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[18:17:58] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[18:17:58] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 888ms (backend=mysql, server-id=server-1, locale=en_US)
[18:21:30] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[18:21:30] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:21:51] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:21:59] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:22:00] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[18:22:00] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[18:22:00] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 552ms (backend=mysql, server-id=server-1, locale=en_US)
[18:22:32] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[18:22:32] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:22:51] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:22:56] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:22:57] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[18:22:57] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[18:22:57] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 536ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
