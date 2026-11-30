# Security

## Threat model

Chronicle assumes the server operator is trusted and the database file is protected by
filesystem permissions. It defends against **unprivileged players**, **unauthenticated
network clients** and **accidental data loss**. It does not defend against a hostile
administrator with write access to the database.

## Permission separation

Inspection never implies modification. Destructive escalation (`OVERWRITE`, `#global`,
checkpoint restore, purge) requires its own permission and, where destructive,
`#confirm`.

- **T15 — PASSED**: a full read-only moderator permission set was refused rollback,
  restore, purge and checkpoint restore. The test expands the real `plugin.yml` graph.
- **T25 — PASSED**: `#overwrite` refused without `chronicle.overwrite`.
- **T26 — PASSED**: an unconfirmed purge deleted nothing.

## Privacy-sensitive logging

Chat, commands, interactions and natural entity spawns are **off by default**.

If you enable chat or command logging:

- Tell your players. Command text frequently contains `/msg` contents, login
  passwords for auth plugins, and other personal data.
- Set `privacy.retention-days` (default 30) and enable `retention.enabled` so the data
  is actually deleted. Retention is **only applied when `retention.enabled` is true** —
  setting `retention-days` alone does nothing.
- Use `privacy.redact-patterns` to mask known sensitive shapes.
- Restrict `chronicle.lookup.chat` and `chronicle.lookup.command` to staff who need
  them; a block moderator does not.

Check your local law before enabling this. The defaults are chosen so a fresh install
does not silently start collecting personal data.

## Web dashboard

**Off by default.** Read-only by design: there is no rollback, restore, purge or any
other world-modifying endpoint, so there is no unauthenticated destructive surface to
protect in the first place.

| Control | Implementation |
|---|---|
| Authentication | Shared token, minimum 24 characters; refuses to start without one |
| Token comparison | Constant-time |
| Brute force | 5 failures per 5 minutes triggers lockout |
| Sessions | 256-bit random, `HttpOnly`, `SameSite=Strict`, 30-minute idle expiry |
| Rate limiting | Per-IP, default 120 requests/minute |
| CSRF | Double-submit cookie token on state-changing requests |
| CSP | `default-src 'none'` |
| Framing | `X-Frame-Options: DENY` |
| Transport | **Plain HTTP.** Bind loopback, or terminate TLS at a reverse proxy. |

**T16 — PASSED**: unauthenticated requests are rejected and no destructive endpoint
exists.

The dashboard speaks plain HTTP deliberately: shipping a half-configured TLS stack
would be worse than documenting that a reverse proxy is required. Never expose port
8080 directly to the internet.

## Audit integrity

Operations are chained with SHA-256. The chain covers immutable identity
(`prev_hash, uuid, kind, actor, created, params`); the mutable outcome is sealed
separately in `outcome_hash`.

**Be clear about what this buys you:** it is **tamper evidence, not tamper proofing**.
Anyone who can write the database file can recompute the entire chain. It detects
accidental corruption and casual editing, and it makes silent modification of a single
row visible. It is not a defence against a hostile operator, and it is not a substitute
for off-host, append-only log shipping.

Rows written before schema v2 keep `hash_version = 1` and are verified under the
original formula. They are **not** re-sealed under the new one, because re-sealing would
launder any modification that had already happened.

**T24** recomputes the chain independently in Python and compares; **T29** verifies it
survives a hard crash.

## Injection

- All SQL uses prepared statements. Table names come from a validated prefix, never
  from user input.
- Message templates escape player-supplied text before MiniMessage parsing, so a
  player name or sign line cannot inject a clickable command or formatting.
- The CoreProtect importer opens the source **read-only** (`open_mode=1` plus
  `setReadOnly(true)`) and issues only `SELECT`. **T23** asserts the source is untouched.

## Resource exhaustion

- The event queue is bounded; saturation behaviour is explicit and configurable.
- Queries are bounded by default (`require-bounded`) with a hard `max-limit` and
  `max-radius`. **T27** verifies an unbounded query is refused.
- Recovery plans are capped and truncation is reported.
- Checkpoints are volume-capped.

## Reporting a vulnerability

Open a GitHub security advisory on the repository rather than a public issue.
