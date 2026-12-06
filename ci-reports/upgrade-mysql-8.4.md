# Upgrade regression evidence (1.2.0 -> current)

Run: 47684186711  Commit: f2f59b44efee8236f49372c806fa6d9e8bde172b
Paper: 1.21 build 130
Engine: MySQL 8.4.13

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 231 rows, schema=4, checksum=517e5c3224f7e6b3
[PASS] U01-upgrade-seed-populated-history (160606ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (35379ms)
       [upgrade] 231 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (43ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18600ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (30914ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 245.5s (engine=mysql)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  6 18:20 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 18:17 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:17:25] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:17:31] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:17:31] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[18:17:31] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[18:17:31] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[18:17:31] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 598ms (backend=mysql, server-id=server-1, locale=en_US)
[18:20:42] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[18:20:42] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:21:00] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:21:04] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:21:05] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[18:21:05] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[18:21:05] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[18:21:05] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[18:21:05] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 403ms (backend=mysql, server-id=server-1, locale=en_US)
[18:21:36] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[18:21:36] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[18:21:52] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[18:21:55] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[18:21:55] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.4.13 (dialect MYSQL)
[18:21:55] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[18:21:55] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 400ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
