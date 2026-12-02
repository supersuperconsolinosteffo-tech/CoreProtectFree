# Upgrade regression evidence (1.2.0 -> current)

Run: 46929537485  Commit: 48c299a3e025fd5d5411df9c9ef8d1c5815e9ec3
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 238 rows, schema=4, checksum=989be2eadea752c8
[PASS] U01-upgrade-seed-populated-history (160286ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 39b219800d833676 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37282ms)
       [upgrade] 238 rows unchanged, schema=4
[PASS] U02-upgrade-preserves-history-exactly (38ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18627ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33349ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 249.6s (engine=mysql)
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
[16:54:33] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:54:39] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:54:40] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:54:40] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:54:40] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:54:40] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 552ms (backend=mysql, server-id=server-1, locale=en_US)
[16:57:54] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:57:54] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:58:13] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:58:19] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:58:19] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:58:19] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:58:19] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 368ms (backend=mysql, server-id=server-1, locale=en_US)
[16:58:50] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:58:50] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:59:07] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:59:10] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:59:10] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[16:59:10] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:59:10] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 441ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
