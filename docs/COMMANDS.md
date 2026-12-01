# Commands

Base command `/chronicle`, aliases `/chr`, `/audit`, `/ch`.
`/co` is deliberately **not** aliased, so CoreProtect can run alongside.

All subcommands support tab completion and work from console except where a player
position is required (noted below).

## Investigation

| Command | Purpose |
|---|---|
| `/chronicle help [page]` | Paginated help |
| `/chronicle inspect` | Toggle the inspector |
| `/chronicle lookup <params>` | Query history |
| `/chronicle near [radius]` | Lookup around you (**player only**) |
| `/chronicle page <n>` | Page through your last result |
| `/chronicle history [player]` | Operation history |
| `/chronicle operations` | Running and recent operations |
| `/chronicle status` | Backend, schema, queue depth, counters |
| `/chronicle gui` | Read-only investigation browser |
| `/chronicle heatmap <params>` | Aggregated activity by area |
| `/chronicle top <params>` | Most active actors |
| `/chronicle verify` | Integrity and hash-chain verification |

## Recovery (destructive)

| Command | Purpose |
|---|---|
| `/chronicle rollback <params>` | Reverse matching changes, newest first |
| `/chronicle restore <params>` | Re-apply matching changes, oldest first |
| `/chronicle undo [player]` | Reverse the last operation |
| `/chronicle resume <id> [#confirm]` | Apply the verified remainder of an interrupted operation |
| `/chronicle cancel [id]` | Cancel a running operation |

### `resume`

Requires `chronicle.undo` and an operation in state `INTERRUPTED`. Without `#confirm` it
reports the plan without touching the world.

Every block position is compared against both recorded images first:

- holds the **after** image → already applied, skipped
- holds the **before** image → pending, applied in journal order
- holds **neither** → **conflict**, and the whole resume is refused with the position and
  both expected materials named

A single conflict blocks the entire resume. Resolve it manually, or reverse the operation
with `/chronicle undo <id>`. Container, inventory and entity records cannot be verified
from one world property, so they are reported as *not verifiable* and also refuse the
resume — they are never guessed at.

Every attempt is journalled as its own `RESUME` operation, including one that applies
nothing. See [ROLLBACK_AND_RESTORE.md](ROLLBACK_AND_RESTORE.md).

## Checkpoints

| Command | Purpose |
|---|---|
| `/chronicle checkpoint create <name> <params>` | Snapshot a region |
| `/chronicle checkpoint list` | List checkpoints |
| `/chronicle checkpoint restore <name>` | Restore one (**destructive**) |
| `/chronicle checkpoint delete <name>` | Delete one |
| `/chronicle checkpoint verify <name>` | Verify its checksum |

A checkpoint is **not a backup replacement**. It stores block state for a bounded
region, not world files, player data or plugins.

## Saved queries

| Command | Purpose |
|---|---|
| `/chronicle save <name> <params>` | Store a named query |
| `/chronicle saved [name]` | List, or run a saved query |

## Administration

| Command | Purpose |
|---|---|
| `/chronicle reload` | Re-read config (safe during operations; see below) |
| `/chronicle purge t:<age>` | Delete history older than an age (**destructive**) |
| `/chronicle migrate path:<file>` | Import CoreProtect history |
| `/chronicle version` | Plugin version, schema version, storage backend, server build, active integrations |

`/chronicle version` (aliases `ver`, `v`) is readable by **everyone** by default
(`chronicle.version: true`). It exposes no player data and is the first thing to
include in a bug report. `/chronicle status` remains the operator-only view with
live pipeline and performance counters.

## Parameters

| Param | Meaning | Example |
|---|---|---|
| `u:` | Actor name(s), comma-separated | `u:Alice,Bob` |
| `t:` | Time window | `t:2h`, `t:1d6h`, `t:1h-3h` |
| `r:` | Radius around you (**player only**) | `r:20` |
| `w:` | World | `w:world_nether` |
| `a:` | Action(s) | `a:block`, `a:+block,-container` |
| `i:` | Include material/item | `i:diamond_ore` |
| `e:` | Exclude material/item | `e:stone,dirt` |
| `f:` | Text filter (chat/command) | `f:hello` |
| `s:` | Server id (shared database) | `s:server-2` |
| `l:` | Result limit | `l:500` |
| `op:` | Operation id | `op:12` |
| `q:` | Saved query name | `q:nightly` |

Time units: `mo`, `w`, `d`, `h`, `m`, `s`, combinable (`1d2h30m`). A range
`t:1h-3h` means "between one and three hours ago"; order does not matter.

## Flags

| Flag | Effect |
|---|---|
| `#preview` / `#dryrun` | Plan and summarise; change nothing |
| `#count` | Return only the match count |
| `#summary` | Group results instead of listing them |
| `#verbose` | Include full before/after detail |
| `#silent` | Suppress per-record chat output |
| `#confirm` | Required above the confirm threshold, and for purge/overwrite |
| `#global` | Drop the radius/world bound (**needs `chronicle.global`**) |
| `#skip` | Conflict policy: leave newer changes alone (default) |
| `#abort` | Conflict policy: stop at the first conflict |
| `#overwrite` | Conflict policy: clobber newer changes (**needs `chronicle.overwrite` + `#confirm`**) |

## Examples

```
# Who broke this block?
/chronicle inspect

# Everything Alice did in the last 2 hours within 30 blocks
/chronicle lookup u:Alice t:2h r:30

# Preview a rollback before committing to it
/chronicle rollback u:Alice t:30m r:50 a:block #preview

# Roll back only Bob, leaving Alice's later work intact
/chronicle rollback u:Bob t:1h r:100 #confirm

# Container theft investigation
/chronicle lookup a:container t:6h r:20 i:diamond

# Server-wide griefing rollback, explicitly confirmed
/chronicle rollback u:Griefer t:1d a:block #global #confirm

# Save and re-run a query
/chronicle save nightly u:Alice t:1d a:block
/chronicle saved nightly
```

## Safety behaviour

- Operations above `recovery.confirm-threshold` (default 5,000 records) require
  `#confirm`. **T26** verifies an unconfirmed purge deletes nothing.
- A query with no bounding filter is refused when `query.require-bounded` is true.
  **T27** verifies this.
- `#overwrite` is refused without `chronicle.overwrite`. **T25** verifies this.
- Results are paginated and clickable; the default page size is 10.
- Every destructive operation is journaled and appears in `/chronicle history`,
  where it can be undone. **T10** verifies undo.

## Reload during operations

`/chronicle reload` re-reads messaging, logging toggles, query limits, inspector and
privacy settings immediately. Settings marked `[restart]` in `config.yml` (queue
capacity, batch size, flush interval, saturation policy, pool size, table prefix) are
**not** hot-applied, because changing them under a running writer would be unsafe;
the command reports which keys were deferred.

---

## `/chronicle perf [reset]`

Permission: `chronicle.perf` (default: op). Added in 1.1.0.

Prints one JSON object with the pipeline's exact counters, for scripts and benchmarks:

```
/chronicle perf
{"submitted":462691,"written":462691,"dropped":0,"spilled":0,"replayed":0,
 "failed_batches":0,"queue_depth":0,"queue_peak":18200,"overflow_depth":0,
 "batches":503,"enqueue_us":0.351,"enqueue_samples":154046,"enqueue_nanos":54135400,
 "batch_ms":{"count":503,"mean":8.01,"p50":7.34,"p95":24.642,"p99":31.457,"max":40.977},
 "persist_ms":{"count":503,"mean":144.171,"p50":92.275,"p95":419.43,"p99":486.539,"max":539.0},
 "alloc":{"supported":true,"capture_bytes":461517544,"writer_bytes":81282352,
          "total_bytes":542799896},
 "schema":4}
```

| Field | Meaning |
|---|---|
| `queue_depth` / `queue_peak` | Current and highest observed queue depth. The peak survives the drain, so saturation is visible after the fact. |
| `enqueue_us` | Mean producer-side `seal()` + `offer()` cost per event, in microseconds, **over the current window**. This is the work that competes with the tick loop. |
| `enqueue_samples` | Events in that window. The denominator for `enqueue_us`; it is cleared by `perf reset`, unlike the lifetime `submitted`. |
| `enqueue_nanos` | Total producer nanoseconds in that window. `enqueue_us` must equal `enqueue_nanos / enqueue_samples / 1000` — an identity you can check, and the one a lifetime denominator breaks. |
| `batch_ms` | Batch commit latency percentiles. |
| `persist_ms` | Capture-to-commit latency, **including queue wait** — what a user perceives as "how long until my action is queryable". |
| `alloc` | Exact per-thread allocated bytes from the JVM's thread-allocation counter, not JFR sampling. `supported:false` on a JVM without the extension. |
| `dropped` / `spilled` / `failed_batches` | Loss and failure accounting. Non-zero `dropped` means records were lost and is always logged. |
| `replayed` / `replay_failed` | Records recovered from the spill file on startup, and records a replay attempt could **not** re-insert. `replay_failed` is never included in `replayed`; a non-zero value means the kept archive is the only copy of those records. |
| `idle` | The plugin's own idle predicate: every submitted record has reached a durable outcome and nothing is queued or mid-commit. This is the condition `awaitIdle` waits for, not a queue-depth approximation. |

`perf reset` clears the latency windows, the peak queue depth, the allocation baseline
and `enqueue_samples`. It does **not** clear `submitted`, `written`, `dropped`, `spilled`
or `replayed`: those are lifetime counters and the durability invariant
`submitted = written + queued + spilled + dropped` is checked against them.

Because `enqueue_us` and `alloc` are windowed while `submitted`/`written` are lifetime,
**do not divide one by the other**. To get bytes/event for a window, snapshot `written`
at the reset and divide by the delta. Doing otherwise understates the result by the
number of windows already measured — the defect documented in
[METRIC-CORRECTION.md](../benchmarks/cycle2/METRIC-CORRECTION.md).
It never touches queued or stored records.

Percentiles come from a preallocated lock-free histogram (~3% bucket error) and are
clamped to the exactly-tracked maximum, so a reported percentile can never exceed the
largest observed sample.

**Caveat:** `capture_bytes` counts everything the server thread allocates, including
WorldEdit's and Paper's own work — not only Chronicle's. `writer_bytes` is Chronicle-only.
