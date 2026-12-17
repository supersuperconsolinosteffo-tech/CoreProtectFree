# Integrations

## WorldEdit — Implemented + tested

Tested against **WorldEdit 7.3.9+6959-7adf70b** on Paper 1.21-99.

### How it works

`WorldEditIntegration` wraps the player's `EditSession` at
**`EditSession.Stage.BEFORE_CHANGE`** and records each applied block change with the
editing player as the actor and `cause = worldedit`.

The after-state is derived from `BukkitAdapter.adapt(block)` rather than by reading the
Bukkit world back, because WorldEdit may buffer and reorder writes — reading the world
at that moment can return a stale value.

### The defect this replaced

The first implementation wrapped at `Stage.BEFORE_HISTORY`. That stage does not observe
applied changes: later stages replace the writing extent. A 75-block `//set` produced
**75 rows in CoreProtect and 0 in Chronicle**. The bug was found by black-box comparison,
not by reading code, and is now covered by **T22**.

### Verified behaviour

- 4,800-block `//set` edits captured completely and attributed to the editing player.
- Before and after materials recorded correctly.
- Edits appear in `/chronicle lookup a:block` and are rollback-eligible.
- The 38,400-change benchmark confirms WorldEdit capture completeness against
  CoreProtect under identical load.

### Selection support

`WorldEditSelection` reads the player's current WorldEdit selection for use as a query
bound. It is isolated from the rest of the plugin and catches `Throwable`, returning
`null` rather than propagating a linkage error if WorldEdit is absent or incompatible.

### Commands

WorldEdit's own commands are unchanged. Note that on this build the selection commands
are literally `//pos1` / `//pos2` and coordinates must be comma-separated
(`//pos1 400,-59,400`); the space-separated form is rejected by WorldEdit itself.

## FastAsyncWorldEdit — Implemented + tested on Paper 1.21

The 1.3.0 baseline tested FAWE **2.16.3** on Paper 1.21 build 130 with real parallel
edits, capture evidence, and rollback. Chronicle installs its dedicated processor on
FAWE's shared batch-processing pipeline; FAWE is installed **instead of**, not alongside,
standalone WorldEdit. See [FAWE-INTEGRATION.md](FAWE-INTEGRATION.md) and
`ci-reports/fawe-integration.md`.

This evidence does not establish support for other Minecraft or FAWE versions. The
publisher-listed candidates for the 1.4.0 compatibility range remain pending real-server
verification in [COMPATIBILITY-MATRIX-1.4.md](COMPATIBILITY-MATRIX-1.4.md).

## CoreProtect — coexistence and import

- Chronicle does **not** alias `/co`, so both plugins can run simultaneously. This was
  exercised: Chronicle 1.0.0, CoreProtect CE 24.1 and WorldEdit 7.3.9 ran together on the
  same server throughout testing and benchmarking.
- History import is read-only and covered by **T23**. See [MIGRATION.md](MIGRATION.md).
- There is **no CoreProtect API compatibility bridge**. Implementing
  `net.coreprotect.CoreProtectAPI` would mean shipping their API surface; that was not
  done, and no claim of drop-in API compatibility is made.

## Absent integrations

| Integration | Status |
|---|---|
| Vault / economy | **Unsupported** |
| PlaceholderAPI | **Planned** |
| Discord / webhook export | **Planned** |
| LuckPerms | No special integration needed — Chronicle uses standard Bukkit permissions, which LuckPerms serves. Exercised in T15 via a real permission graph. |
| Dynmap / BlueMap | **Planned** |

## Running without any integration

The core plugin has **no required dependency**. With no WorldEdit installed, everything
except WorldEdit capture and selection bounds works normally, and startup logs that the
integration was not attached rather than failing.
