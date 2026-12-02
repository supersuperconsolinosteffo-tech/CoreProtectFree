# Unit test evidence

Run: 46952336267  Commit: 476adb5d61e74daec935777c10b005998eb5efcf
JDK: 21 (Temurin)

```
openjdk version "21.0.13.1" 2026-11-17 LTS
OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS, mixed mode, sharing)
Apache Maven 3.9.15 (98b2cdbfdb5f1ac8781f537ea9acccaed7922349)
```

## Surefire results

```
-------------------------------------------------------------------------------
Test set: dev.chronicle.command.TimeParserTest
-------------------------------------------------------------------------------
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.008 s -- in dev.chronicle.command.TimeParserTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PayloadCodecTest
-------------------------------------------------------------------------------
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.016 s -- in dev.chronicle.model.PayloadCodecTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PayloadFormatCompatTest
-------------------------------------------------------------------------------
Tests run: 19, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.155 s -- in dev.chronicle.model.PayloadFormatCompatTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.model.PersistedIdTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.008 s -- in dev.chronicle.model.PersistedIdTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.recovery.ConflictDomainTest
-------------------------------------------------------------------------------
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.039 s -- in dev.chronicle.recovery.ConflictDomainTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.recovery.OperationJournalHashTest
-------------------------------------------------------------------------------
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.027 s -- in dev.chronicle.recovery.OperationJournalHashTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.recovery.PlanJournalTest
-------------------------------------------------------------------------------
Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.203 s -- in dev.chronicle.recovery.PlanJournalTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.DialectPortabilityTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 0.014 s <<< FAILURE! -- in dev.chronicle.storage.DialectPortabilityTest
dev.chronicle.storage.DialectPortabilityTest.bothDialectsDeclareTheSameIndexSet -- Time elapsed: 0.007 s <<< FAILURE!
org.opentest4j.AssertionFailedError: index set changed; update the compatibility evidence ==> expected: <11> but was: <12>
	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:151)
	at org.junit.jupiter.api.AssertionFailureBuilder.buildAndThrow(AssertionFailureBuilder.java:132)
	at org.junit.jupiter.api.AssertEquals.failNotEqual(AssertEquals.java:197)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:150)
	at org.junit.jupiter.api.Assertions.assertEquals(Assertions.java:563)
	at dev.chronicle.storage.DialectPortabilityTest.bothDialectsDeclareTheSameIndexSet(DialectPortabilityTest.java:81)
	at java.base/java.lang.reflect.Method.invoke(Method.java:580)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)

-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.MysqlSessionWaitsTest
-------------------------------------------------------------------------------
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.004 s -- in dev.chronicle.storage.MysqlSessionWaitsTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.PerfWindowTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.022 s -- in dev.chronicle.storage.PerfWindowTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.PipelineIdleTest
-------------------------------------------------------------------------------
Tests run: 2, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.479 s -- in dev.chronicle.storage.PipelineIdleTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.PipelineSettlementTest
-------------------------------------------------------------------------------
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 1.304 s -- in dev.chronicle.storage.PipelineSettlementTest
-------------------------------------------------------------------------------
Test set: dev.chronicle.storage.RecordClaimTest
-------------------------------------------------------------------------------
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.091 s -- in dev.chronicle.storage.RecordClaimTest
```

## Totals

- Tests run: **83**
- Failures: **1**
- Errors: **0**
- Skipped: **0**
- Result: **FAILED**

## Artifact

```
```
