# Upgrade regression evidence (1.2.0 -> current)

Run: 47061914126  Commit: d2de5f714212aff6551ea160d7a370ecbddd9b5f
Paper: 1.21 build 130
Engine: MariaDB 11.4.14

```
suite produced no output
```

## Build provenance

```
57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399  /tmp/chronicle-old.jar
14e25a3905ae5166e9012a5089804624f547b98d25c81c0f8d3d6956a000b1c7  /tmp/chronicle-new.jar
-rw-r--r-- 1 runner runner 13237711 Dec  3 07:57 .testserver/plugins/chronicle-old.jar
-rw-r--r-- 1 runner runner  6108176 Dec  3 07:57 .testserver/plugins/worldedit-bukkit-7.3.9.jar
```

## Plugin startup, both builds

```
 - Chronicle (1.2.0), WorldEdit (7.3.9+6959-7adf70b)
[07:57:34] [Server thread/INFO]: [Chronicle] Loading server plugin Chronicle v1.2.0
[07:57:42] [Server thread/INFO]: [Chronicle] Enabling Chronicle v1.2.0
[07:57:42] [Server thread/INFO]: [Chronicle] Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
[07:57:42] [Server thread/INFO]: [Chronicle] Chronicle schema created at version 4 (MYSQL)
[07:57:43] [Server thread/INFO]: [Chronicle] WorldEdit integration attached.
[07:57:43] [Server thread/INFO]: [Chronicle] Chronicle 1.2.0 enabled in 988ms (backend=mysql, server-id=server-1, locale=en_US)
```

## Errors and warnings

```
```
