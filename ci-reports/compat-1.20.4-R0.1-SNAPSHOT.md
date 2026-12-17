# Paper API compatibility: 1.20.4-R0.1-SNAPSHOT

Run: 50181656378  Commit: 07751e6e873dd8209198312dfaec4a04bf98903f

- Compiles: **FAILED**

```
[ERROR] COMPILATION ERROR : 
[ERROR] /home/runner/work/CoreProtectFree/CoreProtectFree/src/main/java/dev/chronicle/capture/EnvironmentListener.java:[70,61] cannot find symbol
[ERROR] /home/runner/work/CoreProtectFree/CoreProtectFree/src/main/java/dev/chronicle/capture/EnvironmentListener.java:[80,18] an enum switch case label must be the unqualified name of an enumeration constant
[ERROR] /home/runner/work/CoreProtectFree/CoreProtectFree/src/main/java/dev/chronicle/capture/EnvironmentListener.java:[83,18] an enum switch case label must be the unqualified name of an enumeration constant
[ERROR] /home/runner/work/CoreProtectFree/CoreProtectFree/src/main/java/dev/chronicle/capture/EnvironmentListener.java:[209,18] an enum switch case label must be the unqualified name of an enumeration constant
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:compile (default-compile) on project chronicle: Compilation failure: Compilation failure: 
[ERROR] /home/runner/work/CoreProtectFree/CoreProtectFree/src/main/java/dev/chronicle/capture/EnvironmentListener.java:[70,61] cannot find symbol
[ERROR]   symbol:   variable TNT
[ERROR]   location: class org.bukkit.entity.EntityType
[ERROR] /home/runner/work/CoreProtectFree/CoreProtectFree/src/main/java/dev/chronicle/capture/EnvironmentListener.java:[80,18] an enum switch case label must be the unqualified name of an enumeration constant
[ERROR] /home/runner/work/CoreProtectFree/CoreProtectFree/src/main/java/dev/chronicle/capture/EnvironmentListener.java:[83,18] an enum switch case label must be the unqualified name of an enumeration constant
[ERROR] /home/runner/work/CoreProtectFree/CoreProtectFree/src/main/java/dev/chronicle/capture/EnvironmentListener.java:[209,18] an enum switch case label must be the unqualified name of an enumeration constant
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
```

> Compiling against an API is a necessary but not sufficient condition
> for runtime support. Only Paper 1.21-99 has been exercised on a real
> server by the integration suite. See docs/COMPATIBILITY.md.
