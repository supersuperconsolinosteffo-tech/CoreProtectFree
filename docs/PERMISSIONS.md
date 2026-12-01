# Permissions

**No permission is granted by default except to operators.** Inspection never implies
the ability to change the world.

## Command permissions

Each subcommand is gated by `chronicle.<subcommand>`.

| Permission | Grants |
|---|---|
| `chronicle.help` | `/chronicle help` |
| `chronicle.inspect` | Toggle the inspector and read block history |
| `chronicle.lookup` | Query history |
| `chronicle.near` | Shortcut lookup around yourself |
| `chronicle.page` | Page through your own last result |
| `chronicle.history` | View operation history |
| `chronicle.operations` | List running/finished operations |
| `chronicle.status` | Plugin status, counters and editor-integration state |
| `chronicle.perf` | Read machine-readable pipeline performance counters | op |
| `chronicle.version` | Plugin/schema/server version report | **true** (everyone) |
| `chronicle.gui` | Open the read-only investigation GUI |
| `chronicle.save` | Save a named query |
| `chronicle.saved` | List/run saved queries |
| `chronicle.heatmap` | Aggregated activity heatmap |
| `chronicle.top` | Top-actor aggregation |
| `chronicle.verify` | Run integrity verification |
| `chronicle.rollback` | **Destructive** — reverse changes |
| `chronicle.restore` | **Destructive** — re-apply changes |
| `chronicle.undo` | **Destructive** — reverse your last operation, and resume an interrupted operation (`/chronicle resume`) |
| `chronicle.cancel` | Cancel a running operation |
| `chronicle.checkpoint` | Create/list/verify named checkpoints |
| `chronicle.checkpoint.restore` | **Destructive** — restore a checkpoint |
| `chronicle.purge` | **Destructive** — delete old history |
| `chronicle.migrate` | Import a CoreProtect database |
| `chronicle.reload` | Re-read configuration |

## Escalation permissions

These are separate from the subcommand permission and are **not** implied by it.

| Permission | Grants | Why it is separate |
|---|---|---|
| `chronicle.overwrite` | Use the `#overwrite` conflict policy | Clobbers a newer, unrelated change. Also requires `#confirm`. |
| `chronicle.global` | Use `#global` (no radius/world bound) | Turns a scoped operation into a server-wide one. |
| `chronicle.lookup.<category>` | Read a specific category | Lets you hide `chat`/`command` history from moderators who may read blocks. |

Categories: `block`, `container`, `inventory`, `item`, `entity`, `chat`, `command`,
`sign`, `session`, `username`, `interaction`, `custom`.

## Verified separation

**T15 — PASSED.** A player granted the full read-only moderator set
(`inspect`, `lookup`, `near`, `page`, `history`, `operations`, `status`, `gui`,
`heatmap`, `top`, `verify`) was **refused** `/chronicle rollback`, `/chronicle restore`,
`/chronicle purge` and `/chronicle checkpoint restore`. The test expands the real
`plugin.yml` permission graph rather than assuming it.

**T25 — PASSED.** `#overwrite` without `chronicle.overwrite` is refused, even for a
player who holds `chronicle.rollback`.

## Recommended roles

```yaml
# Moderator: investigate, never modify
chronicle.help: true
chronicle.inspect: true
chronicle.lookup: true
chronicle.near: true
chronicle.page: true
chronicle.history: true
chronicle.operations: true
chronicle.status: true
chronicle.gui: true
chronicle.lookup.block: true
chronicle.lookup.container: true
chronicle.lookup.inventory: true
# deliberately NOT: rollback, restore, purge, overwrite, global,
#                   lookup.chat, lookup.command

# Admin: everything above, plus
chronicle.rollback: true
chronicle.restore: true
chronicle.undo: true
chronicle.cancel: true
chronicle.checkpoint: true
chronicle.checkpoint.restore: true
chronicle.purge: true
chronicle.overwrite: true      # grant deliberately
chronicle.global: true         # grant deliberately
```

## Console

The console holds every permission. Note that the console **has no position**, so
radius-relative commands (`r:`, `/chronicle near`) are rejected from console; use
explicit coordinates or `#global` instead.
