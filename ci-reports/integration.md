# Real-server integration evidence

Run: 46425738838  Commit: 262a915d573cfb4804e984f54d1f205f1024afaf
Paper: 1.21 build 130

```
```

## Bot client install log

```
v20.20.2
10.8.2

npm error Invalid name: ".testbot"
npm error A complete log of this run can be found in: /home/runner/.npm/_logs/2026-11-30T13_11_15_501Z-debug-0.log
npm warn deprecated lodash.get@4.4.2: This package is deprecated. Use the optional chaining (?.) operator instead.
npm warn deprecated uuid@8.3.2: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated uuid@10.0.0: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).

added 95 packages in 6s
mineflayer loads OK
```

## Paper download log

```
== fill.papermc.io v3 ==
[{"id":130,"time":"2024-08-10T10:04:43.605Z","channel":"STABLE","commits":[{"sha":"b1b5d4c1e4b7c95afd5c932ca392bee66533a60c","time":"2024-08-10T09:55:08Z","message":"Check shooter in configurable projectile relative velocity patch\n"}],"downloads":{"server:default":{"name":"paper-1.21-130.jar","checksums":{"sha256":"ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5"},"size":49049109,"url":"https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar"}}},{"id":129,"time":"2024-08-09T21:11:58.163Z","channel":"STABLE","
v3 build=130 url=https://fill-data.papermc.io/v1/objects/ab9bb1afc3cea6978a0c03ce8448aa654fe8a9c4dddf341e7cbda1b0edaa73f5/paper-1.21-130.jar
.testserver/paper.jar: OK
-rw-r--r-- 1 runner runner 49049109 Nov 30 13:11 .testserver/paper.jar
```

## Server log (Chronicle lines)

```
[13:11:33 INFO]: [PluginRemapper] Remapping plugin 'plugins/Chronicle-1.0.1.jar'...
[13:11:36 INFO]: [PluginRemapper] Done remapping plugin 'plugins/Chronicle-1.0.1.jar' in 2400ms.
 - Chronicle (1.0.1), WorldEdit (7.3.9+6959-7adf70b)
[13:11:47 INFO]: [Chronicle] Loading server plugin Chronicle v1.0.1
[13:11:55 INFO]: [Chronicle] Enabling Chronicle v1.0.1
[13:11:55 INFO]: [Chronicle] Chronicle schema created at version 3 (SQLITE)
[13:11:55 INFO]: [Chronicle] WorldEdit integration attached.
[13:11:55 INFO]: [Chronicle] Chronicle 1.0.1 enabled in 443ms (backend=sqlite, server-id=server-1, locale=en_US)
[13:13:57 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
[13:13:59 INFO]: [Chronicle] Configuration reloaded. Queue and database settings apply on restart.
```
