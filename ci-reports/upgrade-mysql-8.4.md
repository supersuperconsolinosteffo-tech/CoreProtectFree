# Upgrade regression evidence (1.2.0 -> current)

Run: 46958646653  Commit: e7b1382a9fba44cc0f2ee60152df8e5902fcab40
Paper: 1.21 build 130
Engine: MySQL 8.4.13

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 254 rows, schema=4, checksum=09ce8f560d066eeb
[PASS] U01-upgrade-seed-populated-history (166429ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (42081ms)
       [upgrade] 254 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (58ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18776ms)
[FAIL] U04-upgrade-restart-rechecks-cleanly (43135ms)
       exactly one migration may run across the upgrade, and a restart must not add another: expected 1, got 0
------------------------------------------------------------------------
4/5 passed, 1 failed, 0 not run in 270.5s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  2 20:06 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  2 20:02 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:02:54] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:03:02] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:03:02] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[20:03:02] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[20:03:02] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:03:02] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 709ms (backend=mysql, server-id=server-1, locale=en_US)
[20:06:22] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:06:22] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:06:43] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:06:51] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:06:52] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[20:06:52] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[20:06:52] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[20:06:52] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:06:52] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 656ms (backend=mysql, server-id=server-1, locale=en_US)
[20:07:24] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[20:07:24] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[20:07:43] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[20:07:52] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[20:07:52] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[20:07:52] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[20:07:52] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 505ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
