# Rollback and restore

This is the part that must not lose data. Everything here is either verified by a
real-server test or explicitly marked as untested.

## Direction and ordering

- **Rollback** walks matching records **newest first**, applying each record's
  *before* image.
- **Restore** walks **oldest first**, applying each record's *after* image.

Both use the global `seq` column, not wall-clock time, so ordering is total and stable
even when several events share a millisecond. **T06** verifies this with three actors
editing the same block: A places gold, B places iron, A places diamond.

- Rolling back **B alone** leaves diamond (A's later change survives).
- Rolling back **A** leaves iron.

## Conflicts

A record conflicts when a **later, un-reverted event at the same location that changes the
same kind of thing** exists outside the current selection. In other words: someone else
changed this block after the thing you are undoing.

### Same coordinates are not the same thing

A position holds a block. It is also where an entity happens to be standing, and where a
player's session is recorded when they log in. Comparing on coordinates alone made unrelated
happenings block a rollback.

This was measured, not theorised. A 27,648-block rollback on a real Paper server applied
27,645 blocks. The three unapplied positions each had a newer `category=ENTITY` record:
`cause=suffocation` and `cause=split`, actors `#suffocation` and `#transform`, because the
test client suffocated inside the wall it had just built. The wall was never in dispute.

`ConflictDomain` now decides what actually supersedes what:

| Target | Superseded by |
|---|---|
| block, sign | block, sign (sign text lives on the block) |
| container transaction | container transaction, block, sign: replacing the container really does invalidate an earlier deposit |
| inventory | inventory |
| entity | entity |

A later **block** change at the same position still conflicts exactly as before. The rule
only removes false positives; it does not relax the guard. `ConflictDomainTest` pins both
directions, including the negative controls that would fail if the guard had been removed
rather than corrected.

### Skipped records are always reported

Everything the planner excludes (conflicts, already-reverted records, missing worlds,
unsupported categories) is carried into the operation's final `skipped` and `conflicts`
counters and into the completion message. Previously only the applier's own counters were
reported, so an operation could finish with `skipped=0 conflicts=0` while matched records had
been left untouched. That read as full success. **T52** asserts the counters and the message
against a real superseding edit by a second player.

| Policy | Behaviour | Permission |
|---|---|---|
| `SKIP` (default) | Leave the newer change untouched; count the record as skipped | `chronicle.rollback` |
| `ABORT` | Stop the whole operation at the first conflict; keep what was already applied | `chronicle.rollback` |
| `OVERWRITE` | Apply anyway, destroying the newer change | `chronicle.overwrite` **and** `#confirm` |

**T07** verifies SKIP. **T25** verifies OVERWRITE is refused without the permission.
**T52** verifies a skipped conflict is counted and reported.

## Previews

`#preview` (or `#dryrun`) builds the identical plan and reports counts, conflicts and
affected positions without touching the world. The plan object *is* the dry run, so a
preview cannot diverge from what would actually be applied.

## Execution

- Applied in batches of `recovery.blocks-per-tick` (default 256) on the **main thread**.
- All database work happens off-thread. Bukkit state is never touched from a DB thread.
- Chunks are loaded asynchronously with a bounded timeout
  (`recovery.chunk-load-timeout-ms`, default 10 s); a position whose chunk will not load
  is **skipped and counted**, never forced.
- A plan larger than `recovery.max-blocks-per-operation` (default 250,000) is truncated
  and the truncation is reported.
- Progress is reported to the initiating player; `/chronicle cancel` stops a running
  operation.

## Journaling and crash recovery

The **whole plan** is written to `chr_operation_record` before the first block is touched,
each row with `applied = 0` and both images: the state the operation expects to find and the
state it intends to leave behind. As each change lands, its row is flagged `applied = 1`.
The operation row carries a SHA-256 chain.

This is write-ahead, and it has to be. An earlier implementation journalled a record only
*after* applying it, which meant the journal described finished work and nothing else. The
remainder of an interrupted operation existed nowhere — so `resume` read every row it could
see, found each one already satisfied by the world, and reported "nothing to do" while
thousands of blocks were still unrestored. The feature could not work, and no amount of
world verification could have fixed it. `PlanJournalTest` and storage check **D24** assert
that an apply-only journal yields an empty remainder, so the defect cannot return unnoticed.

Two consequences worth knowing:

- **Images are written once.** Flagging a row updates a single integer. The images are
  rewritten only when the state actually observed differed from what the plan expected — a
  world that drifted under an overwriting policy — so `undo` still reverses to what was
  really there, not to what was assumed.
- **Nothing is applied before the plan is durable.** The applier is scheduled only after the
  plan rows exist, so a crash in the window between "started" and "planned" cannot leave an
  operation with no record of its intent. Plan images are encoded on the server thread
  (they can fall back to `Material.createBlockData()`); only the I/O is off-thread.

On startup, any operation left `RUNNING` or `PENDING` is reconciled to `INTERRUPTED`
with an explanatory summary, and a warning is logged.

**Verified by a real `kill -9`:** T28 built a 4,800-block edit, waited until the applier
was genuinely mid-flight with durable journal rows, then killed the JVM. Result:
operation 16 interrupted with **768 durable journal records**,
`PRAGMA integrity_check = ok`. T29 confirmed after restart that the operation became
`INTERRUPTED`, nothing stayed `RUNNING`, the hash chain still verified across the crash
boundary, and a fresh rollback still worked.

### What crash recovery does *not* do

It does **not** automatically resume or auto-reverse anything on startup. It preserves the
journal and marks the state so an administrator can inspect (`/chronicle history`) and
decide. Nothing is replayed without an explicit command.

## Resuming an interrupted operation

`/chronicle resume <operation-id> [#confirm]` applies the **verified remainder** of an
interrupted operation. It requires `chronicle.undo`.

Resume verifies **every** plan row, in plan order — including rows already flagged
`applied = 1`. It does not trust the flag, because the journal and the world have different
durability: the journal commits synchronously, while Minecraft saves the world periodically.
A hard crash can therefore lose world changes that were already flagged applied, leaving the
flag *ahead* of reality. Trusting it would silently leave those positions unrestored.

This is not hypothetical. A real `kill -9` test showed the journal reporting 768 of 27,648
changes applied while the world, having reverted to its last save, had none of them. The
world is the authority; the flag is a progress marker.

For every plan row, resume reads the current world state and compares it against both
recorded images:

| Current world holds | Meaning | Action |
|---|---|---|
| the recorded **after** image | applied, but the process died before the row was flagged | **skipped**, counted as `alreadyApplied`, and the row is flagged |
| the recorded **before** image | the change never landed, or landed and was lost in the crash | applied, in journal order |
| **neither** | something else changed this position | **conflict** — the whole resume is refused |

A single conflict blocks the entire resume, with the position and both expected materials
printed. The administrator can then resolve it manually or reverse the operation with
`/chronicle undo <id>`. Overwriting an unrelated edit is never the default.

Block-entity equality compares the captured tile bytes as well as material and block data,
so a chest of the right type but the wrong contents is **not** treated as already applied.

### What resume will not do

- **Container, inventory and entity records are not resumed.** Their effect cannot be
  established from one observable world property, so they are reported as
  `not verifiable` and the resume is refused rather than guessed at. Inspect them with
  `/chronicle history <id>`.
- Records with a missing journal image are reported, not reconstructed.
- An unloaded world or an out-of-bounds coordinate is a conflict, not a silent skip.
- Only an `INTERRUPTED` operation can be resumed. Any other state is reported with a
  pointer to `/chronicle history`.

### Idempotency

Two independent layers:

1. Every attempt is journalled as its own `RESUME` operation, **including one that applies
   nothing**, so the attempt is visible in history. The original operation is closed out
   only after the remainder has been applied, so a second `resume` finds a state that is no
   longer `INTERRUPTED` and declines.
2. Even if the state were still `INTERRUPTED`, verification would find every change already
   present, report `0 pending`, and apply nothing.

A resume also flags the **original** operation's rows as they land, so if the resume is
itself interrupted, a third attempt starts from a smaller remainder rather than re-verifying
work that was already finished.

If everything is already present, `resume` marks the operation completed and says so
without touching the world.

### Threading

The journal read runs on the database executor; the world comparison runs on the server
thread. Neither waits on the other's work, and no Bukkit state is read from the executor.

## Idempotency and retry safety

Applied records are marked `reverted`, and conflict detection ignores already-reverted
events. Re-running the same rollback therefore does not re-apply or double-count.
**T10** verifies undo reverses a completed operation through the journal.

## Block-state fidelity

Restored state includes the full `BlockData` string, not just the material: facing,
half, waterlogged, powered, age, and so on. **T03** verifies facing survives capture and
restore. Block-entity contents (signs, chests, etc.) are restored through per-type
Bukkit interfaces — there is no generic NMS serialisation.

**T11** verifies sign text. **T30** verifies both halves of a door are captured and
restored; before that fix, breaking a door logged only the broken half and the partner's
history was unrecoverable.

## Reversible categories and item-category boundary

The recovery planner currently treats these categories as reversible: **block, container,
inventory, entity and sign**. This is a category boundary, not a guarantee that every event
or payload in each category can be recovered in every operation. For example, interrupted
operation resume separately refuses container, inventory and entity records when their
world effect cannot be verified from observable state.

The **item** category is deliberately not reversible. It records item events (including
world drops, pickup, consumption and item-break events) for investigation, but
`Category.ITEM` is not in the recovery engine's supported set. Chronicle does **not** claim
to restore every inventory or item event: `INVENTORY` and `ITEM` are distinct categories.

When rollback/restore matches an unsupported category, the planner marks that record
`UNSUPPORTED` with a reason such as `category item is not reversible`; it is not sent to a
world applier and is not counted as successfully restored. Unsupported or skipped matches
are included in the operation's skipped reporting. If no matched record can be applied, the
user sees **“Records matched but none can be applied. Use #verbose to see why.”** `#verbose`
shows the per-record reason. The operation does not silently report unsupported records as
successful restorations.

## Inventory restore

For supported `INVENTORY` records, the applier restores captured slots (armor, offhand,
cursor and container slots) with item components preserved via Bukkit's
`serializeAsBytes`. **T19** verifies that a dropped-item event is captured with the correct
quantity; it is not evidence that `Category.ITEM` can be restored. **T08** verifies container
transactions are stored as signed net deltas rather than whole-stack remove+add pairs, and
**T21** verifies a multi-click interaction is not double-counted. This does not make the
distinct `ITEM` category reversible.

## Known limits

| Limit | Status |
|---|---|
| Imported CoreProtect container/item metadata is preserved as raw bytes but **not restorable** | **Partial** — see [MIGRATION.md](MIGRATION.md) |
| Automatic resumption on startup | **Not implemented, by design** — resume is explicit and verified (`/chronicle resume`) |
| Resuming container/inventory/entity records | **Not implemented** — reported as not verifiable rather than guessed |
| Rollback across a world that has been unloaded mid-operation | **Implemented, untested** |
| Missing-chunk skip path | **Implemented, untested** (the timeout exists; no assertion) |
| `resolvePending` runs on the next tick rather than a true end-of-tick callback | **Partial** — see [ARCHITECTURE.md](ARCHITECTURE.md) |
