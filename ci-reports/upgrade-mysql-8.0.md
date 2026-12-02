# Upgrade regression evidence (1.2.0 -> current)

Run: 46956329527  Commit: df1c561155146343c9bdb81b2158f5b0d1158444
Paper: 1.21 build 130
Engine: MySQL 8.0.46

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 243 rows, schema=4, checksum=cf5f0b9b7c5b23b8
[PASS] U01-upgrade-seed-populated-history (161850ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (44303ms)
       [upgrade] 243 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (59ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18798ms)
[FAIL] U04-upgrade-restart-rechecks-cleanly (40185ms)
       TypeError: '<' not supported between instances of 'str' and 'int'
------------------------------------------------------------------------
4/5 passed, 1 failed, 0 not run in 265.2s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  2 19:54 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 19:50 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:50:44] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:50:52] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:50:52] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[19:50:52] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[19:50:52] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:50:52] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 693ms (backend=mysql, server-id=server-1, locale=en_US)
[19:54:09] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:54:09] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:54:30] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:54:39] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:54:40] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[19:54:40] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[19:54:40] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[19:54:40] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:54:40] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 630ms (backend=mysql, server-id=server-1, locale=en_US)
[19:55:12] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:55:12] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:55:31] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:55:39] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:55:39] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[19:55:40] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:55:40] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 545ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
