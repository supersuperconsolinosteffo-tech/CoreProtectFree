# Storage compatibility: MySQL 8.0

Run: 46660461375  Commit: e2cae18997d3cac349f3ef3b36d8929be978ab13
Container image: `mysql:8.0`

```
=== Chronicle storage compatibility verification ===
engine=mysql host=127.0.0.1:3306 db=chronicle workdir=/tmp/chronicle-compat
server ready after 1 attempt(s)
Dec 01, 2026 1:50:37 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
Dec 01, 2026 1:50:37 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 4 (MYSQL)
      engine reports: MySQL 8.0.46
PASS D01 engine identity and driver (400 ms)
      10 tables, 9 event indexes present
PASS D02 fresh schema: tables, indexes, version (34 ms)
Dec 01, 2026 1:50:37 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
Dec 01, 2026 1:50:37 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
PASS D03 initialize is idempotent (server restart) (87 ms)
PASS D04 batch write: 500 rows, distinct monotonic seq (154 ms)
PASS D05 payload fidelity: block data and tile bytes round-trip (24 ms)
PASS D06 queries: actor, box, time window, ordering, paging (52 ms)
      submitted=5000 written=5000 persisted=5000
PASS D07 pipeline: 5000 events, accounting invariant (501 ms)
      4000 events, 9501 distinct seq
PASS D08 concurrency: 8 writers + 4 readers, no loss or duplication (4949 ms)
Dec 01, 2026 1:50:43 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
PASS D09 restart persistence: close, reopen, rows and version intact (57 ms)
Dec 01, 2026 1:50:43 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
Dec 01, 2026 1:50:43 PM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 1 -> 4
Dec 01, 2026 1:50:43 PM dev.chronicle.storage.Database migrateTo2
INFO: Added operation.outcome_hash and hash_version (schema v2); pre-existing operations remain verifiable under the v1 hash formula
Dec 01, 2026 1:50:43 PM dev.chronicle.storage.Database migrateTo3
INFO: Added coordinate-leading and covering (x, time) event indexes (schema v3)
Dec 01, 2026 1:50:43 PM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_actor_seq was added and ix_event_op kept as a full index (MYSQL has no partial indexes); no rows or columns were changed
      200 rows identical, legacy hash_version=1 preserved
PASS D10 v1 -> v4 upgrade preserves every row byte-for-byte (376 ms)
Dec 01, 2026 1:50:43 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
Dec 01, 2026 1:50:43 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 4 (MYSQL)
Dec 01, 2026 1:50:44 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
Dec 01, 2026 1:50:44 PM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 3 -> 4
Dec 01, 2026 1:50:44 PM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_actor_seq was added and ix_event_op kept as a full index (MYSQL has no partial indexes); no rows or columns were changed
Dec 01, 2026 1:50:44 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
Dec 01, 2026 1:50:44 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
PASS D11 interrupted v3 -> v4 migration is repaired and idempotent (411 ms)
      purged 501, kept 9000
PASS D12 retention purge removes only rows older than the cutoff (148 ms)
PASS D13 transaction atomicity: a failed write leaves nothing behind (24 ms)
      ceiling 3 enforced, 30 borrow/release cycles clean, close is final
PASS D14 pool ceiling honoured and connections returned (461 ms)
      killed 1 server connections, write recovered
PASS D15 connection loss: server-killed connections are recovered (50 ms)
      rejected with: write failed: Access denied for user 'root'@'172.18.0.1' (using password: YES)
PASS D16 authentication failure is reported, not silently ignored (20 ms)
      5 operations verified; tamper detected: operation 3 hash mismatch (record was modified)
PASS D17 operation hash chain verifies, and detects tampering (113 ms)
PASS D18 interrupted operations are detected once and preserve history (29 ms)
PASS D19 corrupted payload is surfaced, not silently dropped (7 ms)
      submitted=3000 written=3000 spilled=0 dropped=0
PASS D20 shutdown mid-flight keeps the accounting invariant (166 ms)
Dec 01, 2026 1:50:45 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
Dec 01, 2026 1:50:45 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 4 (MYSQL)
Dec 01, 2026 1:50:45 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 18 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:154)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:147)
	... 4 more

Dec 01, 2026 1:50:46 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 500 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:154)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:147)
	... 4 more

Dec 01, 2026 1:50:46 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 500 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:154)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:147)
	... 4 more

Dec 01, 2026 1:50:46 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 182 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:154)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:147)
	... 4 more

Dec 01, 2026 1:50:46 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 8.0.46 (dialect MYSQL)
Dec 01, 2026 1:50:46 PM dev.chronicle.storage.LoggingPipeline replaySpill
INFO: [Chronicle] replayed 1200 spilled records; archive kept at loss-spill.log.replayed-1796133046833
      spilled=1200 replayed=1200 rows=1200 distinct=1200
PASS D21 database loss spills, and replay restores without duplicates (1667 ms)
      54 slots, 15850 payload bytes verified
PASS D22 large inventory payload round-trips exactly (10 ms)

=== summary: 22 passed, 0 failed, 0 not run ===
NOTE: world-state application and rollback are not covered here; they require a live Paper server and are verified by the integration suite.
```

Exit code: 0
