# Upgrade regression evidence (1.2.0 -> current)

Run: 46924347821  Commit: 0387bebee39615bb6e8400ce3fa7e0378af5270a
Paper: 1.21 build 130
Engine: MySQL 8.4.13

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 248 rows, schema=4, checksum=647e8f87515c1058
[PASS] U01-upgrade-seed-populated-history (164271ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 39b219800d833676 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (70451ms)
       [upgrade] 248 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (41ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18628ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (31208ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 284.6s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
39b219800d83367684a41534e3e80c0b73323048dbcdc8733494256d031b7525  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13244159 Dec  2 16:23 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 16:20 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:20:16] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:20:21] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:20:21] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[16:20:21] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:20:21] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:20:21] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 547ms (backend=mysql, server-id=server-1, locale=en_US)
[16:23:37] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:23:37] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:23:53] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:23:58] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:23:58] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[16:23:59] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:23:59] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 422ms (backend=mysql, server-id=server-1, locale=en_US)
[16:25:06] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:25:06] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:25:22] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:25:24] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:25:24] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[16:25:25] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:25:25] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 405ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
