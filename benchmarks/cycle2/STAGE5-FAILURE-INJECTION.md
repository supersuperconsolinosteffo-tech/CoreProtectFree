# Stage 5 — failure injection

The optimisation cycle is not allowed to buy speed with durability. This stage attacks
the running plugin with real failures and checks that it either saves the record or
says, loudly and countably, that it could not.

Nothing here is mocked. Every injection is a real mechanism acting on the real server,
the real SQLite file and the real spill file, and every assertion reads the database or
the server's own log afterwards.

## What was injected, and how

| Test | Injection | Mechanism |
|---|---|---|
| `T39` | Database unavailable | A second process holds SQLite's write lock (`BEGIN EXCLUSIVE`) while a 1,024-block WorldEdit edit is captured. To the writer this is indistinguishable from an unreachable or externally locked database: `SQLITE_BUSY` on every attempt. |
| `T40` | Worker exception | A `BEFORE INSERT` trigger on `chr_event` that does `RAISE(ABORT, 'chronicle fault injection')`. Every insert throws a genuine `SQLException` inside the writer's transaction, so the real catch/retry/spill code runs. |
| `T41` | Disk full | The spill path is symlinked to `/dev/full`, a kernel device that returns **ENOSPC** on every write, combined with the failing database. Neither sink can accept records — the worst case. |
| `T42` | Ordering across replay | A fault/replay episode followed by new captures, asserting global `seq` uniqueness before and after. |

`/dev/full` is used deliberately instead of filling a filesystem: it produces the same
`errno`, the same `IOException` and the same code path, it is portable to CI, and it
cannot damage the host. It makes the **spill sink** full. A full *database* filesystem
is a different scenario and is listed as not verified below.

## Two real bugs found

Both are pre-existing defects in the overflow path, present since 1.0.0 — not
regressions introduced by the optimisation work. They were invisible until something
actually forced the failure path, which is exactly why this stage exists.

### 1. A spill/replay restart re-issued sequence numbers

`EventStore.initialize()` seeds the capture counter from `MAX(seq)` **in the database**.
Sequence numbers are handed out at capture time, and spilled records never reached the
database — so after a restart the seed is *below* numbers already given to records
sitting in the spill file. Replaying them and then capturing more produced two rows
sharing one `seq`.

Measured on the released-before-fix jar `a55c03a09eea…`, on a live copy of the real
1.0.1 database:

```
replayed burst seq range : 95283 .. 95541   (256 records)
first capture after replay: 95283           <-- already owned by a replayed record
duplicate seq values      : 6
T42 verdict: FAILED — "a capture after replay must sort after every replayed record:
                        new seq 95283 <= replayed seq 95541"
```

An earlier exploratory run of the same episode left **619** duplicate sequence values
in the test database.

Why it matters: `seq` is the ordering key. Rollback walks `ORDER BY seq DESC`, restore
walks it ascending, and `lookup` windows filter with `seq > ?` / `seq < ?`. Duplicate
numbers make that order ambiguous and can put a row on the wrong side of a window —
a silent correctness problem in exactly the feature the plugin exists for.

**Fix.** `EventStore.advanceSequencePast(long)` raises the counter monotonically
(`accumulateAndGet(seq + 1, Math::max)`), and `replaySpill()` calls it for every decoded
record *before* anything new can be captured — whether or not the replay insert then
succeeds, because those numbers were already handed out once.

`T42` fails on the pre-fix jar with the message above and passes on the fixed jar.

### 2. A full disk counted the same records as both saved and lost

`appendSpill()` incremented `spilled` **inside** the write loop, before the buffered
stream was flushed or closed. When the flush failed — which is precisely what a full
disk does at close — the records had already been counted as spilled, and the catch
block then counted them as dropped as well. The operator saw a spill count that
included records that never reached the platter, and `submitted = written + spilled +
dropped` did not reconcile.

**Fix.** Count `spilled` only after the stream has been flushed, synced and closed
successfully; on `IOException` count `dropped` and return. The same change adds
`FileDescriptor.sync()` before acknowledging, so "spilled" now means the bytes are on
stable storage rather than in the page cache. This is on the failure path only — the
happy path never calls `appendSpill`, so the measured throughput and allocation figures
are unaffected.

`T41` asserts `spilled == 0` and `dropped >= 512` against `/dev/full`. Before the fix
both counters claimed the same records; after it, only `dropped` does.

## What the tests require

`T39` and `T40` (recoverable failure — **zero loss** is the bar):

- every blocked record spills: `spilled >= burst size`, `dropped == 0`;
- `failed_batches` increases — the failure is counted, not hidden;
- the log says `batch write failed after 3 attempts` and `spilling`;
- for `T40` the underlying `chronicle fault injection` message is logged, proving the
  exception is surfaced rather than swallowed;
- the spill file physically grows;
- the **read path keeps answering** while writes are blocked (WAL readers are
  unaffected, and the test proves it rather than assuming it);
- after a real restart, every coordinate in the burst is present **exactly once**, with
  the right material, in sequence order, and `PRAGMA integrity_check` is `ok`;
- the replay counter accounts for the records and the spill file is consumed, not left
  pending.

`T41` (unrecoverable failure — **visibility** is the bar, because the data cannot be
saved):

- every unsaveable record is counted in `dropped`;
- `spilled` stays 0 — no claim of safety for bytes that were never written;
- each loss line names the failure and the number of records lost, at `ERROR`/`SEVERE`
  (the test checks the severity *of those lines*, not that the word appears somewhere);
- the server stays up and `chronicle perf` still answers;
- after the fault is removed, capture resumes and `integrity_check` is `ok`.

`T42`: global `seq` uniqueness before and after, and every post-replay capture sorting
strictly after everything replayed.

## Honest limits

- **A full database filesystem is not tested.** `/dev/full` covers the spill sink. With
  the database itself out of space, SQLite returns `SQLITE_FULL` and the same
  retry/spill code runs, but that path was not forced end to end.
- **Power loss is not tested.** `sync()` was added so the spill is durable against
  process death and OS buffering, but no physical power-cut or `dm-flakey` experiment
  was run. `T28` covers `kill -9`, which is process death, not power loss.
- **MySQL/MariaDB** is untested; the injections above are SQLite-specific.
- `T41` proves the loss is *reported*, not that the data survives. When both sinks are
  full there is nowhere to put the record, and the plugin says so. That is the correct
  behaviour, and it is the only honest claim.
