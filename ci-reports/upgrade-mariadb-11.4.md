# Upgrade regression evidence (1.2.0 -> current)

Run: 46759990749  Commit: 307bdf6c369a0dde4579ba4bf35925ae1ef1fe32
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
Chronicle real-server suite: 5 tests
server=/home/runner/work/CoreProtectFree/CoreProtectFree/.testserver
bot=http://127.0.0.1:25580
database=mysql://root@127.0.0.1:3306/chronicle
------------------------------------------------------------------------
[FAIL] U01-upgrade-seed-populated-history (121896ms)
       seed sign placement failed: {'id': 77, 'ok': False, 'error': 'item not in inventory: oak_sign'}
[FAIL] U10-upgrade-swap-to-new-build (34ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U02-upgrade-preserves-history-exactly (34ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U03-upgrade-rollback-and-restore-old-records (34ms)
       no upgrade marker: the seed phase must run under the old build first
[FAIL] U04-upgrade-restart-rechecks-cleanly (33ms)
       no upgrade marker: the seed phase must run under the old build first
------------------------------------------------------------------------
0/5 passed, 5 failed, 0 not run in 122.0s (engine=mysql)
results written to /home/runner/work/CoreProtectFree/CoreProtectFree/build/test-results.json (5 total recorded)
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
c0393b57f5481a35d04bd9efe6e779feaebfd821d6bf12ce26c134b89c1f39b7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13237711 Dec  1 22:29 .testserver/plugins/chronicle-old.jar
-rw-r--r-- 1 runner runner  6108176 Dec  1 22:29 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[22:29:45] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[22:30:00] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[22:30:01] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[22:30:01] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[22:30:01] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[22:30:01] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 1060ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
```
