# Dependency evidence

Run: 46980104639  Commit: 19e216981a02b9c0945348eef6868a921ed22d29

## Resolved compile/runtime tree

```
dev.chronicle:chronicle:jar:1.2.0
+- io.papermc.paper:paper-api:jar:1.21-R0.1-SNAPSHOT:provided
|  +- com.mojang:brigadier:jar:1.2.9:provided
|  +- com.google.guava:guava:jar:32.1.2-jre:provided
|  |  +- com.google.guava:failureaccess:jar:1.0.1:provided
|  |  +- com.google.guava:listenablefuture:jar:9999.0-empty-to-avoid-conflict-with-guava:provided
|  |  +- com.google.code.findbugs:jsr305:jar:3.0.2:provided
|  |  \- com.google.j2objc:j2objc-annotations:jar:2.8:provided
|  +- com.google.code.gson:gson:jar:2.10.1:provided
|  +- net.md-5:bungeecord-chat:jar:1.20-R0.2-deprecated+build.18:provided
|  +- org.yaml:snakeyaml:jar:2.2:provided
|  +- org.joml:joml:jar:1.10.5:provided
|  +- com.googlecode.json-simple:json-simple:jar:1.1.1:provided
|  +- it.unimi.dsi:fastutil:jar:8.5.6:provided
|  +- org.apache.logging.log4j:log4j-api:jar:2.17.1:provided
|  +- org.slf4j:slf4j-api:jar:2.0.9:provided
|  +- org.apache.maven:maven-resolver-provider:jar:3.9.6:provided
|  |  +- org.apache.maven:maven-model:jar:3.9.6:provided
|  |  +- org.apache.maven:maven-model-builder:jar:3.9.6:provided
|  |  |  +- org.codehaus.plexus:plexus-interpolation:jar:1.26:provided
|  |  |  +- org.apache.maven:maven-artifact:jar:3.9.6:provided
|  |  |  |  \- org.apache.commons:commons-lang3:jar:3.12.0:provided
|  |  |  +- org.apache.maven:maven-builder-support:jar:3.9.6:provided
|  |  |  \- org.eclipse.sisu:org.eclipse.sisu.inject:jar:0.9.0.M2:provided
|  |  +- org.apache.maven:maven-repository-metadata:jar:3.9.6:provided
|  |  +- org.apache.maven.resolver:maven-resolver-api:jar:1.9.18:provided
|  |  +- org.apache.maven.resolver:maven-resolver-spi:jar:1.9.18:provided
|  |  +- org.apache.maven.resolver:maven-resolver-util:jar:1.9.18:provided
|  |  +- org.apache.maven.resolver:maven-resolver-impl:jar:1.9.18:provided
|  |  |  \- org.apache.maven.resolver:maven-resolver-named-locks:jar:1.9.18:provided
|  |  +- org.codehaus.plexus:plexus-utils:jar:3.5.1:provided
|  |  \- javax.inject:javax.inject:jar:1:provided
|  +- net.kyori:adventure-api:jar:4.17.0:provided
|  |  +- net.kyori:adventure-key:jar:4.17.0:provided
|  |  +- net.kyori:examination-api:jar:1.3.0:provided
|  |  +- net.kyori:examination-string:jar:1.3.0:provided
|  |  \- org.jetbrains:annotations:jar:24.1.0:provided
|  +- net.kyori:adventure-text-minimessage:jar:4.17.0:provided
|  +- net.kyori:adventure-text-serializer-gson:jar:4.17.0:provided
|  |  +- net.kyori:adventure-text-serializer-json:jar:4.17.0:provided
|  |  |  \- net.kyori:option:jar:1.0.0:provided
|  |  \- com.google.auto.service:auto-service-annotations:jar:1.1.1:provided
|  +- net.kyori:adventure-text-serializer-legacy:jar:4.17.0:provided
|  +- net.kyori:adventure-text-serializer-plain:jar:4.17.0:provided
|  +- net.kyori:adventure-text-logger-slf4j:jar:4.17.0:provided
|  +- org.checkerframework:checker-qual:jar:3.33.0:provided
|  +- org.ow2.asm:asm:jar:9.7:provided
|  \- org.ow2.asm:asm-commons:jar:9.7:provided
|     \- org.ow2.asm:asm-tree:jar:9.7:provided
+- org.xerial:sqlite-jdbc:jar:3.41.2.2:compile
+- com.fastasyncworldedit:FastAsyncWorldEdit-Core:jar:2.16.3:provided (optional)
+- com.sk89q.worldedit:worldedit-bukkit:jar:7.4.2:provided (optional)
|  +- com.sk89q.worldedit:worldedit-core:jar:7.4.2:provided (optional)
|  |  +- com.sk89q.worldedit.worldedit-libs:core:jar:7.4.2:provided (optional)
|  |  +- org.enginehub.lin-bus:lin-bus-common:jar:0.2.0:provided (optional)
|  |  |  \- org.jspecify:jspecify:jar:0.3.0:provided (optional)
|  |  +- org.enginehub.lin-bus:lin-bus-stream:jar:0.2.0:provided (optional)
|  |  +- org.enginehub.lin-bus:lin-bus-tree:jar:0.2.0:provided (optional)
|  |  +- org.enginehub.lin-bus.format:lin-bus-format-snbt:jar:0.2.0:provided (optional)
|  |  +- org.antlr:antlr4:jar:4.13.2:provided (optional)
|  |  |  +- org.antlr:antlr-runtime:jar:3.5.3:provided (optional)
|  |  |  +- org.antlr:ST4:jar:4.3.4:provided (optional)
|  |  |  +- org.abego.treelayout:org.abego.treelayout.core:jar:1.0.3:provided (optional)
|  |  |  \- com.ibm.icu:icu4j:jar:72.1:provided (optional)
|  |  +- org.mozilla:rhino-runtime:jar:1.7.13:provided (optional)
|  |  +- com.sk89q:jchronic:jar:0.2.4a:provided (optional)
|  |  +- com.sk89q.lib:jlibnoise:jar:1.0.0:provided (optional)
|  |  \- org.antlr:antlr4-runtime:jar:4.13.2:provided (optional)
|  +- com.sk89q.worldedit.worldedit-libs:bukkit:jar:7.4.2:provided (optional)
|  +- com.google.errorprone:error_prone_annotations:jar:2.41.0:provided
|  +- io.papermc:paperlib:jar:1.0.8:provided (optional)
|  \- org.bstats:bstats-bukkit:jar:3.1.0:provided (optional)
|     \- org.bstats:bstats-base:jar:3.1.0:provided (optional)
+- com.mysql:mysql-connector-j:jar:8.4.0:test
|  \- com.google.protobuf:protobuf-java:jar:3.25.1:test
\- org.junit.jupiter:junit-jupiter:jar:5.10.2:test
   +- org.junit.jupiter:junit-jupiter-api:jar:5.10.2:test
   |  +- org.opentest4j:opentest4j:jar:1.3.0:test
   |  +- org.junit.platform:junit-platform-commons:jar:1.10.2:test
   |  \- org.apiguardian:apiguardian-api:jar:1.1.2:test
   +- org.junit.jupiter:junit-jupiter-params:jar:5.10.2:test
   \- org.junit.jupiter:junit-jupiter-engine:jar:5.10.2:test
      \- org.junit.platform:junit-platform-engine:jar:1.10.2:test
```

## Unused / undeclared analysis

```
```
