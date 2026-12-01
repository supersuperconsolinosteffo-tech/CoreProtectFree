# Storage compatibility: MariaDB 11.4

Run: 46748157985  Commit: 8f6f0e831b48bef21be528a06124052627488177
Container image: `mariadb:11.4`

```
=== Chronicle storage compatibility verification ===
engine=mysql host=127.0.0.1:3306 db=chronicle workdir=/tmp/chronicle-compat
server ready after 1 attempt(s)
Dec 01, 2026 9:23:47 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 01, 2026 9:23:47 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 4 (MYSQL)
      engine reports: MySQL 11.4.14-MariaDB-ubu2404
PASS D01 engine identity and driver (249 ms)
      10 tables, 9 event indexes present
PASS D02 fresh schema: tables, indexes, version (23 ms)
Dec 01, 2026 9:23:47 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 01, 2026 9:23:47 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D03 initialize is idempotent (server restart) (54 ms)
PASS D04 batch write: 500 rows, distinct monotonic seq (121 ms)
PASS D05 payload fidelity: block data and tile bytes round-trip (23 ms)
PASS D06 queries: actor, box, time window, ordering, paging (53 ms)
      submitted=5000 written=5000 persisted=5000
PASS D07 pipeline: 5000 events, accounting invariant (552 ms)
      4000 events, 9501 distinct seq
PASS D08 concurrency: 8 writers + 4 readers, no loss or duplication (2945 ms)
Dec 01, 2026 9:23:50 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D09 restart persistence: close, reopen, rows and version intact (41 ms)
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 1 -> 4
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database migrateTo2
INFO: Added operation.outcome_hash and hash_version (schema v2); pre-existing operations remain verifiable under the v1 hash formula
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database migrateTo3
INFO: Added coordinate-leading and covering (x, time) event indexes (schema v3)
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_actor_seq was added and ix_event_op kept as a full index (MYSQL has no partial indexes); no rows or columns were changed
      200 rows identical, legacy hash_version=1 preserved
PASS D10 v1 -> v4 upgrade preserves every row byte-for-byte (235 ms)
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 4 (MYSQL)
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database migrate
INFO: Migrating Chronicle schema 3 -> 4
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database migrateTo4
INFO: Schema v4: ix_event_actor_seq was added and ix_event_op kept as a full index (MYSQL has no partial indexes); no rows or columns were changed
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 01, 2026 9:23:51 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
PASS D11 interrupted v3 -> v4 migration is repaired and idempotent (197 ms)
      purged 501, kept 9000
PASS D12 retention purge removes only rows older than the cutoff (140 ms)
PASS D13 transaction atomicity: a failed write leaves nothing behind (26 ms)
      ceiling 3 enforced, 30 borrow/release cycles clean, close is final
PASS D14 pool ceiling honoured and connections returned (435 ms)
      killed 1 server connections, write recovered
PASS D15 connection loss: server-killed connections are recovered (45 ms)
      rejected with: write failed: Access denied for user 'root'@'172.18.0.1' (using password: YES)
PASS D16 authentication failure is reported, not silently ignored (5 ms)
      5 operations verified; tamper detected: operation 3 hash mismatch (record was modified)
PASS D17 operation hash chain verifies, and detects tampering (81 ms)
PASS D18 interrupted operations are detected once and preserve history (18 ms)
PASS D19 corrupted payload is surfaced, not silently dropped (5 ms)
      submitted=3000 written=3000 spilled=0 dropped=0
PASS D20 shutdown mid-flight keeps the accounting invariant (123 ms)
Dec 01, 2026 9:23:52 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 01, 2026 9:23:52 PM dev.chronicle.storage.Database migrate
INFO: Chronicle schema created at version 4 (MYSQL)
Dec 01, 2026 9:23:52 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 1 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 01, 2026 9:23:52 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 500 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 01, 2026 9:23:53 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 500 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 01, 2026 9:23:53 PM dev.chronicle.storage.LoggingPipeline flushBatch
SEVERE: [Chronicle] batch write failed after 3 attempts; spilling 199 records to disk
dev.chronicle.storage.StorageException: write failed: connection pool is closed
	at dev.chronicle.storage.Database.write(Database.java:201)
	at dev.chronicle.storage.EventStore.insertBatch(EventStore.java:229)
	at dev.chronicle.storage.LoggingPipeline.flushBatch(LoggingPipeline.java:238)
	at dev.chronicle.storage.LoggingPipeline.writerLoop(LoggingPipeline.java:203)
	at java.base/java.lang.Thread.run(Thread.java:1583)
Caused by: java.sql.SQLException: connection pool is closed
	at dev.chronicle.storage.ConnectionPool.borrow(ConnectionPool.java:51)
	at dev.chronicle.storage.Database.write(Database.java:194)
	... 4 more

Dec 01, 2026 9:23:53 PM dev.chronicle.storage.Database recordEngineIdentity
INFO: Storage engine: MySQL 11.4.14-MariaDB-ubu2404 (dialect MYSQL)
Dec 01, 2026 9:23:53 PM dev.chronicle.storage.LoggingPipeline replaySpill
INFO: [Chronicle] replayed 1200 spilled records; archive kept at loss-spill.log.replayed-1796160233711
      spilled=1200 replayed=1200 rows=1200 distinct=1200
PASS D21 database loss spills, and replay restores without duplicates (1455 ms)
      120 planned, 61 applied, 59 pending; order and images verified
PASS D23 write-ahead plan journal yields a durable remainder (47 ms)
PASS D24 an apply-only journal has no remainder (negative control) (10 ms)
      54 slots, 15850 payload bytes verified
PASS D22 large inventory payload round-trips exactly (9 ms)

=== summary: 24 passed, 0 failed, 0 not run ===
NOTE: world-state application and rollback are not covered here; they require a live Paper server and are verified by the integration suite.
```

Exit code: 0
