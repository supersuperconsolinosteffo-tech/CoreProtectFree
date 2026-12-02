# Upgrade regression evidence (1.2.0 -> current)

Run: 46983455152  Commit: 7b4959a98bfa0956d7dc6f38105d1d04e8ffff8c
Paper: 1.21 build 130
Engine: MySQL 8.4.13

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 243 rows, schema=4, checksum=f3e4c9ce372cbddb
[PASS] U01-upgrade-seed-populated-history (160646ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (39606ms)
       [upgrade] 243 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (51ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18650ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (35224ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 254.2s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  2 22:22 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 22:18 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:19:13] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:19:20] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:19:20] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:19:20] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[22:19:21] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[22:19:21] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 669ms (backend=mysql, server-id=server-1, locale=en_US)
[22:22:35] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:22:35] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:22:54] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:23:01] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:23:01] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:23:01] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[22:23:01] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[22:23:01] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[22:23:01] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 485ms (backend=mysql, server-id=server-1, locale=en_US)
[22:23:33] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[22:23:33] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:23:50] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:23:56] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:23:57] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[22:23:57] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[22:23:57] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 549ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
