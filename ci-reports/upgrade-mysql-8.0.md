# Upgrade regression evidence (1.2.0 -> current)

Run: 47144461353  Commit: 68f69567c3d9b2a0b3cb64bd16d877539010a587
Paper: 1.21 build 130
Engine: MySQL 8.0.46

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 250 rows, schema=4, checksum=07f64c348c121e43
[PASS] U01-upgrade-seed-populated-history (160153ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37382ms)
       [upgrade] 250 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (49ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18639ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33487ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 249.7s (engine=mysql)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  3 16:00 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 15:57 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[15:57:23] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[15:57:29] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[15:57:31] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[15:57:31] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[15:57:31] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[15:57:31] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1457ms (backend=mysql, server-id=server-1, locale=en_US)
[16:00:44] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:00:44] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:01:03] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:01:09] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:01:09] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[16:01:09] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[16:01:09] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[16:01:09] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:01:09] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 501ms (backend=mysql, server-id=server-1, locale=en_US)
[16:01:40] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[16:01:40] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:01:58] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:02:01] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:02:01] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[16:02:02] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:02:02] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 659ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
