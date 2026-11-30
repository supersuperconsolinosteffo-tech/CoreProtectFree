# Archived databases — manifest and regeneration

The cycle-2 measurements were taken against real SQLite databases, not synthetic
fixtures. Those files are **27–162 MB each (560 MB total)**, which is past GitHub's
100 MB per-file limit and far past what belongs in a source repository. They are
therefore **not committed** (`.gitignore`: `.dbarchive/`, `*.db`, `*.db-shm`,
`*.db-wal`). They live on the machine that produced the measurements.

This manifest is what *is* committed: the exact byte size, SHA-256, schema version,
event count and integrity result of every archived database, plus the commands that
regenerate an equivalent one. If you regenerate a database the event count will
differ slightly (session ticks and bot movement are captured too), but the schema,
the workload shape and the storage characteristics reproduce.

Every number quoted in `RESULTS.md`, `BASELINE.md`, `STAGE1-2.md` and
`STAGE3-INDEXES.md` was read from one of these files or from the JSON in `raw/`.

## Manifest

| File | Bytes | Schema | Events | `integrity_check` | SHA-256 |
|---|---:|---:|---:|---|---|
| `chronicle-1.0.1-bench.db` | 161,697,792 | v3 | 469,025 | `ok` | `858e59e1626c5a2a13655aa2778ea09c07b2fa66da221d6f5dcfdb47baad3ce6` |
| `chronicle-1.0.1-real.db` | 27,914,240 | v3 | 95,278 | `ok` | `b1a199ec7ec6f343f24b02baf7ddeb3040d71d6c6dd64789576341c3763c56d3` |
| `chronicle-inst101-fresh.db` | 161,136,640 | v3 | 463,495 | `ok` | `05a8fbd1f5f4582f9c1a8099d9067bcc0a2e0f7adcc6f0b55f69a3c5a202ffa1` |
| `chronicle-stage2-fresh.db` | 112,259,072 | v3 | 462,974 | `ok` | `b2cae86a83c09a47a54b653da1584b0938e797ee8dfa0a1d2da8b572911e82c9` |
| `chronicle-v4-suite.db` | 123,088,896 | v4 | 503,766 | `ok` | `c75d43598d732a4e4d1a77e82c4650b0ab21bd2fc21869076a4bc9d498f2b1d7` |

All five were verified `ok` by `PRAGMA integrity_check` at archive time.

## What each one is for

### `chronicle-1.0.1-bench.db`

Pristine 1.0.1 benchmark database from the three baseline repetitions (`bdd3a158…` jar). Source of the baseline storage and query-plan numbers in `BASELINE.md`.

### `chronicle-1.0.1-real.db`

**Migration source.** A real, organically accumulated Chronicle 1.0.1 database (95,278 events, schema v3, payload format v1) captured from the long-running test server before any cycle-2 change. `MigrationVerify` runs on a *copy* of this file; the original is opened read-only and its SHA-256 is re-checked afterwards.

### `chronicle-inst101-fresh.db`

Instrumented 1.0.1 (`42b6f93b…`), fresh database, three repetitions. This is the **left-hand side of every headline 1.1.0 comparison** — same counters, same workload, same harness as the v4 runs.

### `chronicle-stage2-fresh.db`

Stage-2 optimisations (`7b4f6fc8…`), fresh database, three repetitions. Intermediate checkpoint used to attribute the allocation win between stage 1 and stage 2.

### `chronicle-v4-suite.db`

Schema v4 database accumulated by the real-server integration suite (503,766 events). Used for the v4 storage report and the post-suite integrity/consistency audit.

## Regenerating them

The harness deletes both plugin data directories, so **never point it at a database
you care about**. Archive first, always:

```bash
# 0. keep whatever the test server currently holds
mkdir -p .dbarchive/cycle2
cp .testserver/plugins/Chronicle/chronicle.db .dbarchive/cycle2/my-archive.db

# 1. a fresh instrumented-1.0.1 database (the comparison baseline)
./tools/bench-config.sh chronicle          # wipes plugin data dirs
#    deploy the instrumented 1.0.1 jar, start Paper, then:
python3 tools/benchmark.py --regions 8 --dy 12 --base-x 20000 \
    --tag inst101 --out benchmarks/cycle2/raw/chronicle-inst101-r1.json
cp .testserver/plugins/Chronicle/chronicle.db .dbarchive/cycle2/chronicle-inst101-fresh.db

# 2. a fresh v4 / 1.1.0 database
./tools/bench-config.sh chronicle
#    deploy build/Chronicle-1.1.0.jar, start Paper, then:
python3 tools/benchmark.py --regions 8 --dy 12 --base-x 20000 \
    --tag v4 --out benchmarks/cycle2/raw/chronicle-v4-r1.json

# 3. storage + query plans from an archived copy (server STOPPED)
python3 tools/storage_report.py .dbarchive/cycle2/chronicle-inst101-fresh.db \
    --out benchmarks/cycle2/storage-inst101.json
python3 tools/index_study.py .dbarchive/cycle2/chronicle-stage2-fresh.db
```

Query timings must be taken with the server **stopped**, on a **copy**, after
`PRAGMA wal_checkpoint(TRUNCATE)`. Timings collected while the server is running on
this 2-vCPU box are contaminated by the server itself and are not comparable.

## Migration testing rule

`MigrationVerify` never touches an archived original:

```bash
mkdir -p /tmp/migfinal
cp .dbarchive/cycle2/chronicle-1.0.1-real.db /tmp/migfinal/copy.db
.tools/jdk21-full/bin/java -cp build/verify:build/classes:libs/sqlite-jdbc-3.46.0.0.jar:libs/slf4j-api-2.0.9.jar \
    MigrationVerify /tmp/migfinal/copy.db
```

It re-hashes the source afterwards and fails if a single byte changed. The verified
result on the manifest's `chronicle-1.0.1-real.db` is **4,864 checks, 0 failures**:
schema v3 → v4, every event row byte-identical across all 20 columns, the other eight
tables unchanged, `integrity_check ok`, 5,000 format-v1 payloads still decode, both
interrupted-migration orderings resume, and a second `initialize()` is a no-op.
