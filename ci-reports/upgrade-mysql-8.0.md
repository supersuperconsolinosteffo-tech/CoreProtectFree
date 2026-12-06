# Upgrade regression evidence (1.2.0 -> current)

Run: 47691743100  Commit: 21b077eb828a8a82f5057d953e80d8a9a039a12a
Paper: 1.21 build 130
Engine: MySQL 8.0.46

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
       [upgrade] seeded 233 rows, schema=4, checksum=f1e54650f9603e7d
[PASS] U01-upgrade-seed-populated-history (156592ms)
       [upgrade] replaced ['chronicle-old.jar'] with chronicle-new.jar
       [upgrade] 57fc365714c804b1 -> 14e25a3905ae5166 over the same database (plugin reports 1.2.0)
[PASS] U10-upgrade-swap-to-new-build (44294ms)
       [upgrade] 233 rows unchanged, schema=5
[PASS] U02-upgrade-preserves-history-exactly (59ms)
[PASS] U03-upgrade-rollback-and-restore-old-records (18757ms)
[PASS] U04-upgrade-restart-rechecks-cleanly (39778ms)
------------------------------------------------------------------------
5/5 passed, 0 failed, 0 not run in 259.5s (engine=mysql)
  [deterministic] 2/2 passed, 0 failed, 0 not run
  [real-client] 3/3 passed, 0 failed, 0 not run
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13247500 Dec  6 19:34 .testserver/plugins/chronicle-new.jar
-rw-r--r-- 1 runner runner  6108176 Dec  6 19:30 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:30:52] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:31:00] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:31:01] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[19:31:01] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[19:31:01] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:31:01] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 927ms (backend=mysql, server-id=server-1, locale=en_US)
[19:34:11] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:34:11] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:34:34] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:34:42] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:34:42] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[19:34:42] [Server thread/INFO]: [Chronicle] Migrating Chronicle schema 4 -> 5
[19:34:42] [Server thread/INFO]: [Chronicle] Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
[19:34:43] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:34:43] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 608ms (backend=mysql, server-id=server-1, locale=en_US)
[19:35:14] [Server thread/INFO]: [Chronicle] Disabling Chronicle v1.2.0
[19:35:14] [Server thread/INFO]: [Chronicle] Chronicle disabled; pending records flushed.
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[19:35:34] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[19:35:40] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[19:35:40] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 8.0.46 (dialect MYSQL)
[19:35:40] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[19:35:40] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 615ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
java.lang.IllegalStateException: Asynchronous Command Dispatched Async: list!
```
