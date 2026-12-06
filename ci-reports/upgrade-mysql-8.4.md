# Upgrade regression evidence (1.2.0 -> current)

Run: 47676166000  Commit: 14b2db15eb39dcad62ac347df705feb322aa684b
Paper: 1.21 build 130
Engine: MySQL 8.4.13

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 239 rows, schema=4, checksum=3a9aded241d18e98
[PASS] U01-upgrade-seed-populated-history (159823ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (37461ms)
       [upgrade] 239 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (48ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18650ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (33311ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 249.3s (engine=mysql)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  6 17:02 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 16:58 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[16:58:52] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[16:58:58] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[16:58:58] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[16:58:58] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[16:58:58] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[16:58:58] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 691ms (backend=mysql, server-id=server-1, locale=en_US)
[17:02:11] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[17:02:11] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:02:30] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:02:36] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:02:36] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[17:02:36] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[17:02:36] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[17:02:36] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[17:02:36] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 435ms (backend=mysql, server-id=server-1, locale=en_US)
[17:03:07] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[17:03:07] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[17:03:24] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[17:03:27] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[17:03:27] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[17:03:28] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[17:03:28] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 444ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
