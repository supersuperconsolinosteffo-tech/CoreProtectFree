# Upgrade regression evidence (1.2.0 -> current)

Run: 46929537485  Commit: 48c299a3e025fd5d5411df9c9ef8d1c5815e9ec3
Paper: 1.21 build 130
Engine: MySQL 8.0.46

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 249 rows, schema=4, checksum=d6603233d3850a3b
[PASS] U01-upgrade-seed-populated-history (160988ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 39b219800d833676 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (44615ms)
       [upgrade] 249 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (61ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18747ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (42018ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 266.4s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13244159 Dec  2 16:58 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 16:54 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:55:04] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:55:14] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:55:15] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[16:55:15] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:55:15] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:55:15] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1040ms (backend=mysql, server-id=server-1, locale=en_US)
[16:58:30] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:58:30] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:58:52] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:59:01] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:59:02] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[16:59:02] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:59:02] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 547ms (backend=mysql, server-id=server-1, locale=en_US)
[16:59:34] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:59:34] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:59:54] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:00:03] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:00:03] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[17:00:04] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[17:00:04] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 620ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
