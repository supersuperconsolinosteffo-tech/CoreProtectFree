# Static analysis evidence

Run: 46748157904  Commit: 8f6f0e831b48bef21be528a06124052627488177
Tool: SpotBugs 4.8.6.4, effort=Max, threshold=Low

- Total findings: **326**

## Findings by category

```
    123 category="BAD_PRACTICE"
     89 category="MALICIOUS_CODE"
     66 category="STYLE"
     59 category="SECURITY"
     13 category="PERFORMANCE"
      4 category="MT_CORRECTNESS"
```

## Findings by type

```
    100 type="PA_PUBLIC_PRIMITIVE_ATTRIBUTE"
     56 type="EI_EXPOSE_REP2"
     36 type="SQL_PREPARED_STATEMENT_GENERATED_FROM_NONCONSTANT_STRING"
     30 type="EI_EXPOSE_REP"
     20 type="SQL_NONCONSTANT_STRING_PASSED_TO_EXECUTE"
     18 type="NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE"
     16 type="PA_PUBLIC_MUTABLE_OBJECT_ATTRIBUTE"
     11 type="URF_UNREAD_PUBLIC_OR_PROTECTED_FIELD"
      9 type="URF_UNREAD_FIELD"
      8 type="RCN_REDUNDANT_NULLCHECK_OF_NONNULL_VALUE"
      8 type="PZLA_PREFER_ZERO_LENGTH_ARRAYS"
      2 type="VO_VOLATILE_REFERENCE_TO_ARRAY"
      2 type="REC_CATCH_EXCEPTION"
      2 type="DLS_DEAD_LOCAL_STORE"
      1 type="UWF_UNWRITTEN_PUBLIC_OR_PROTECTED_FIELD"
      1 type="UPM_UNCALLED_PRIVATE_METHOD"
      1 type="UC_USELESS_OBJECT"
      1 type="UC_USELESS_CONDITION"
      1 type="RV_RETURN_VALUE_IGNORED_NO_SIDE_EFFECT"
      1 type="RV_RETURN_VALUE_IGNORED_BAD_PRACTICE"
      1 type="DE_MIGHT_IGNORE"
      1 type="DB_DUPLICATE_BRANCHES"
```

## Raw XML sample (for diagnosing the parser)

```xml
<?xml version="1.0" encoding="utf-8"?>
<BugCollection sequence='0' release='' analysisTimestamp='1796160198155' version='4.8.6' timestamp='1796160181640'><Project projectName='Chronicle'><Jar>/home/runner/work/CoreProtectFree/CoreProtectFree/target/classes</Jar><AuxClasspathEntry>/home/runner/.m2/repository/io/papermc/paper/paper-api/1.21-R0.1-SNAPSHOT/paper-api-1.21-R0.1-SNAPSHOT.jar</AuxClasspathEntry><AuxClasspathEntry>/home/runner/.m2/repository/com/mojang/brigadier/1.2.9/brigadier-1.2.9.jar</AuxClasspathEntry><AuxClasspathEntry>/home/runner/.m2/repository/com/google/guava/guava/32.1.2-jre/guava-32.1.2-jre.jar</AuxClasspathEntry><AuxClasspathEntry>/home/runner/.m2/repository/com/google/guava/failureaccess/1.0.1/failureaccess-1.0.1.jar</AuxClasspathEntry><AuxClasspathEntry>/home/runner/.m2/repository/com/google/guava/listenablefuture/9999.0-empty-to-avoid-conflict-with-guava/listenablefuture-9999.0-empty-to-avoid-conflict-with-guava.jar</AuxClasspathEntry><AuxClasspathEntry>/home/runner/.m2/repository/com/google/code/findbugs/jsr305/3.0.2/jsr305-3.0.2.jar</AuxClasspathEntry><AuxClasspathEntry>/home/runner/.m2/repository/com/google/j2objc/j2objc-annotations/2.8/j2objc-annotations-2.8.jar</AuxClasspathEntry><AuxClasspathEntry>/home/runner/.m2/repository/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar</AuxClasspathEntry><AuxClasspathEntry>/home/runner/.m2/repository/net/md-5/bungeecord-chat/1.20-R0.2-deprecated+build.18/bungeecord-chat-1.20-R0.2-deprecated+build.18.jar</AuxC
```
