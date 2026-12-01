# Upgrade regression evidence (1.2.0 -> current)

Run: 46759990749  Commit: 307bdf6c369a0dde4579ba4bf35925ae1ef1fe32
Paper: 1.21 build 130
Engine: MySQL 8.4.13

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 244 rows, schema=4, checksum=77ec4821825fa4ca
[PASS] U01-upgrade-seed-populated-history (162693ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> c0393b57f5481a35 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (49942ms)
       [upgrade] 244 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (76ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18956ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (47682ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 279.3s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
c0393b57f5481a35d04bd9efe6e779feaebfd821d6bf12ce26c134b89c1f39b7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13244159 Dec  1 22:33 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  1 22:29 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:30:14] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:30:25] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:30:25] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:30:25] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[22:30:26] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[22:30:26] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1183ms (backend=mysql, server-id=server-1, locale=en_US)
[22:33:43] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:33:43] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:34:07] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:34:19] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:34:19] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:34:20] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[22:34:20] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 745ms (backend=mysql, server-id=server-1, locale=en_US)
[22:34:52] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:34:52] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:35:13] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:35:25] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:35:25] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:35:25] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[22:35:25] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 594ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
