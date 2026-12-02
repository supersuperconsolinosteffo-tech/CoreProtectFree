# Storage compatibility: MariaDB 11.4

Run: 46952336287  Commit: 476adb5d61e74daec935777c10b005998eb5efcf
Container image: `mariadb:11.4`

```
=== Chronicle storage compatibility verification ===
engine=mysql host=127.0.0.1:3306 db=chronicle workdir=/tmp/chronicle-compat
server ready after 1 attempt(s)
Dec 02, 2026 7:29:42 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 02, 2026 7:29:42 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
      engine reports: MySQL 11.4.14-MariaDB-ubu2404
PASS D01 engine identity and driver (226 ms)
      11 tables, 9 event indexes present
PASS D02 fresh schema: tables, indexes, version (12 ms)
Dec 02, 2026 7:29:42 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 02, 2026 7:29:42 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D03 initialize is idempotent (server restart) (40 ms)
PASS D04 batch write: 500 rows, distinct monotonic seq (102 ms)
PASS D05 payload fidelity: block data and tile bytes round-trip (12 ms)
PASS D06 queries: actor, box, time window, ordering, paging (22 ms)
      submitted=5000 written=5000 persisted=5000
PASS D07 pipeline: 5000 events, accounting invariant (299 ms)
      4000 events, 9501 distinct seq
PASS D08 concurrency: 8 writers + 4 readers, no loss or duplication (1797 ms)
Dec 02, 2026 7:29:44 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D09 restart persistence: close, reopen, rows and version intact (25 ms)
Dec 02, 2026 7:29:44 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 02, 2026 7:29:44 PM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 1 -> 5
Dec 02, 2026 7:29:44 PM dev.chronicle.storage.Database migrateTo2
INFO: Added operation.outcome_hash and hash_version (schema v2); pre-existing operations remain verifiable under the v1 hash formula
Dec 02, 2026 7:29:44 PM dev.chronicle.storage.Database migrateTo3
INFO: Added coordinate-leading and covering (x, time) event indexes (schema v3)
Dec 02, 2026 7:29:44 PM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_actor_seq was added and ix_event_op kept as a full index (MYSQL has no partial indexes); no rows or columns were changed
Dec 02, 2026 7:29:44 PM dev.chronicle.storage.Database migrateTo5
INFO: Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
      200 rows identical, legacy hash_version=1 preserved
PASS D10 v1 -> v4 upgrade preserves every row byte-for-byte (173 ms)
Dec 02, 2026 7:29:45 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 02, 2026 7:29:45 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
Dec 02, 2026 7:29:45 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 02, 2026 7:29:45 PM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 3 -> 5
Dec 02, 2026 7:29:45 PM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_actor_seq was added and ix_event_op kept as a full index (MYSQL has no partial indexes); no rows or columns were changed
Dec 02, 2026 7:29:45 PM dev.chronicle.storage.Database migrateTo5
INFO: Schema v5: record claims added (chr_claim) and operation.unavailable; no history rows or columns were changed
Dec 02, 2026 7:29:45 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 02, 2026 7:29:45 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D11 interrupted v3 -> v4 migration is repaired and idempotent (180 ms)
      purged 501, kept 9000
PASS D12 retention purge removes only rows older than the cutoff (134 ms)
PASS D13 transaction atomicity: a failed write leaves nothing behind (18 ms)
      ceiling 3 enforced, 30 borrow/release cycles clean, close is final
PASS D14 pool ceiling honoured and connections returned (397 ms)
      killed 1 server connections, write recovered
PASS D15 connection loss: server-killed connections are recovered (36 ms)
      rejected with: write failed: Access denied for user 'root'@'172.18.0.1' (using password: YES)
PASS D16 authentication failure is reported, not silently ignored (3 ms)
      5 operations verified; tamper detected: operation 3 hash mismatch (record was modified)
PASS D17 operation hash chain verifies, and detects tampering (53 ms)
PASS D18 interrupted operations are detected once and preserve history (15 ms)
PASS D19 corrupted payload is surfaced, not silently dropped (4 ms)
      submitted=3000 written=3000 spilled=0 dropped=0
PASS D20 shutdown mid-flight keeps the accounting invariant (106 ms)
Dec 02, 2026 7:29:45 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 02, 2026 7:29:46 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 5 (MYSQL)
Dec 02, 2026 7:29:46 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 22 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 02, 2026 7:29:46 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 500 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 02, 2026 7:29:46 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 500 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 02, 2026 7:29:47 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 178 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:250)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:215)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 02, 2026 7:29:47 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 02, 2026 7:29:47 PM dev.chronicle.storage.LoggingPipeline replaySpill
INFO: [Chronicle] replayed 1200 spilled records; archive kept at loss-spill.log.replayed-1796239787351
      spilled=1200 replayed=1200 rows=1200 distinct=1200
PASS D21 database loss spills, and replay restores without duplicates (1447 ms)
      120 planned, 61 applied, 59 pending; order and images verified
PASS D23 write-ahead plan journal yields a durable remainder (32 ms)
PASS D24 an apply-only journal has no remainder (negative control) (6 ms)
      54 slots, 15850 payload bytes verified
PASS D22 large inventory payload round-trips exactly (6 ms)
FAIL D25 two operations cannot both own the same records: dev.chronicle.storage.StorageException: write failed: connection pool is closed
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.recovery.OperationJournal.begin(OperationJournal.java:62)
	at DatabaseCompatVerify.lambda$main$41(DatabaseCompatVerify.java:998)
	at DatabaseCompatVerify.test(DatabaseCompatVerify.java:1521)
	at DatabaseCompatVerify.main(DatabaseCompatVerify.java:992)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more
FAIL D26 partial overlap protects shared records without blocking the rest: dev.chronicle.storage.StorageException: write failed: connection pool is closed
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.recovery.OperationJournal.begin(OperationJournal.java:62)
	at DatabaseCompatVerify.lambda$main$42(DatabaseCompatVerify.java:1026)
	at DatabaseCompatVerify.test(DatabaseCompatVerify.java:1521)
	at DatabaseCompatVerify.main(DatabaseCompatVerify.java:1016)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more
FAIL D27 independent selections never interfere: dev.chronicle.storage.StorageException: write failed: connection pool is closed
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.recovery.OperationJournal.begin(OperationJournal.java:62)
	at DatabaseCompatVerify.lambda$main$43(DatabaseCompatVerify.java:1055)
	at DatabaseCompatVerify.test(DatabaseCompatVerify.java:1521)
	at DatabaseCompatVerify.main(DatabaseCompatVerify.java:1045)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more
FAIL D28 eight concurrent workers own each record exactly once: dev.chronicle.storage.StorageException: write failed: connection pool is closed
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.recovery.OperationJournal.begin(OperationJournal.java:62)
	at DatabaseCompatVerify.lambda$main$44(DatabaseCompatVerify.java:1074)
	at DatabaseCompatVerify.test(DatabaseCompatVerify.java:1521)
	at DatabaseCompatVerify.main(DatabaseCompatVerify.java:1065)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more
FAIL D29 a failed operation releases its claims for the waiter: dev.chronicle.storage.StorageException: write failed: connection pool is closed
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.recovery.OperationJournal.begin(OperationJournal.java:62)
	at DatabaseCompatVerify.lambda$main$45(DatabaseCompatVerify.java:1102)
	at DatabaseCompatVerify.test(DatabaseCompatVerify.java:1521)
	at DatabaseCompatVerify.main(DatabaseCompatVerify.java:1096)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more
FAIL D30 completion releases claims and a repeat can claim again: dev.chronicle.storage.StorageException: write failed: connection pool is closed
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.recovery.OperationJournal.begin(OperationJournal.java:62)
	at DatabaseCompatVerify.lambda$main$46(DatabaseCompatVerify.java:1120)
	at DatabaseCompatVerify.test(DatabaseCompatVerify.java:1521)
	at DatabaseCompatVerify.main(DatabaseCompatVerify.java:1114)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more
FAIL D31 abandoned claims are purged, live ones are kept: dev.chronicle.storage.StorageException: write failed: connection pool is closed
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.recovery.OperationJournal.begin(OperationJournal.java:62)
	at DatabaseCompatVerify.lambda$main$47(DatabaseCompatVerify.java:1142)
	at DatabaseCompatVerify.test(DatabaseCompatVerify.java:1521)
	at DatabaseCompatVerify.main(DatabaseCompatVerify.java:1132)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more
FAIL D32 no permanent lock survives a reopen: dev.chronicle.storage.StorageException: write failed: connection pool is closed
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.recovery.OperationJournal.begin(OperationJournal.java:62)
	at DatabaseCompatVerify.lambda$main$48(DatabaseCompatVerify.java:1169)
	at DatabaseCompatVerify.test(DatabaseCompatVerify.java:1521)
	at DatabaseCompatVerify.main(DatabaseCompatVerify.java:1163)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more
FAIL D33 an empty selection claims nothing: dev.chronicle.storage.StorageException: write failed: connection pool is closed
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.recovery.OperationJournal.begin(OperationJournal.java:62)
	at DatabaseCompatVerify.lambda$main$49(DatabaseCompatVerify.java:1188)
	at DatabaseCompatVerify.test(DatabaseCompatVerify.java:1521)
	at DatabaseCompatVerify.main(DatabaseCompatVerify.java:1186)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

=== summary: 24 passed, 9 failed, 0 not run ===
failures:
  D25 two operations cannot both own the same records: dev.chronicle.storage.StorageException: write failed: connection pool is closed
  D26 partial overlap protects shared records without blocking the rest: dev.chronicle.storage.StorageException: write failed: connection pool is closed
  D27 independent selections never interfere: dev.chronicle.storage.StorageException: write failed: connection pool is closed
  D28 eight concurrent workers own each record exactly once: dev.chronicle.storage.StorageException: write failed: connection pool is closed
  D29 a failed operation releases its claims for the waiter: dev.chronicle.storage.StorageException: write failed: connection pool is closed
  D30 completion releases claims and a repeat can claim again: dev.chronicle.storage.StorageException: write failed: connection pool is closed
  D31 abandoned claims are purged, live ones are kept: dev.chronicle.storage.StorageException: write failed: connection pool is closed
  D32 no permanent lock survives a reopen: dev.chronicle.storage.StorageException: write failed: connection pool is closed
  D33 an empty selection claims nothing: dev.chronicle.storage.StorageException: write failed: connection pool is closed
NOTE: world-state application and rollback are not covered here; they require a live Paper server and are verified by the integration suite.
```

Exit code: 1
