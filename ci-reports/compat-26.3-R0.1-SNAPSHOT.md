# Paper API compatibility: 26.3-R0.1-SNAPSHOT

Run: 50182115240  Commit: c4729fcee0f3c21487f80b050d2864af4c11c7fa

- Compiles: **FAILED**

```
[ERROR] Failed to execute goal on project chronicle: Could not resolve dependencies for project dev.chronicle:chronicle:jar:1.3.0
[ERROR] dependency: io.papermc.paper:paper-api:jar:26.3-R0.1-SNAPSHOT (provided)
[ERROR] 	Could not find artifact io.papermc.paper:paper-api:jar:26.3-R0.1-SNAPSHOT in papermc (https://repo.papermc.io/repository/maven-public/)
[ERROR] 	Could not find artifact io.papermc.paper:paper-api:jar:26.3-R0.1-SNAPSHOT in enginehub (https://maven.enginehub.org/repo/)
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/DependencyResolutionException
```

> Compiling against an API is a necessary but not sufficient condition
> for runtime support. Only Paper 1.21-99 has been exercised on a real
> server by the integration suite. See docs/COMPATIBILITY.md.
