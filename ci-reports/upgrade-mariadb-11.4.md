# Upgrade regression evidence (1.2.0 -> current)

Run: 46937605239  Commit: 4dd8620efe75210032909a66fa495e7b4dffd9bd
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 237 rows, schema=4, checksum=068b240aef203dbd
[PASS] U01-upgrade-seed-populated-history (163670ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 0213fb60318c29ab over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37550ms)
       [upgrade] 237 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (37ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18641ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (35245ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 255.1s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
0213fb60318c29ab6c97afab4ce30454a28969ca8da6d2acd2e277a1a6923c8a  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13244156 Dec  2 18:20 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 18:16 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:17:02] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:17:08] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:17:09] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[18:17:09] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[18:17:09] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[18:17:09] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 873ms (backend=mysql, server-id=server-1, locale=en_US)
[18:20:26] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[18:20:26] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:20:45] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:20:51] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:20:51] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[18:20:51] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[18:20:51] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 396ms (backend=mysql, server-id=server-1, locale=en_US)
[18:21:22] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[18:21:22] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:21:39] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:21:44] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:21:45] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[18:21:45] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[18:21:45] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 358ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
