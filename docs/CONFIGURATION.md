# Configuration

`plugins/Chronicle/config.yml`. Values are validated on load; out-of-range values are
clamped and reported in the server log rather than silently accepted.

Keys marked **[restart]** are not hot-applied by `/chronicle reload`, because changing
them under a running writer would be unsafe. The reload command reports which keys were
deferred.

## Top level

| Key | Default | Meaning |
|---|---|---|
| `locale` | `en_US` | Bundled: `en_US`, `it_IT`. Missing keys fall back to English. |

## `database`

| Key | Default | Notes |
|---|---|---|
| `type` | `sqlite` | `sqlite` or `mysql` (also MariaDB). Others are rejected. |
| `sqlite.file` | `chronicle.db` | Relative to `plugins/Chronicle/`. WAL enabled automatically. |
| `mysql.host/port/database/username/password/ssl` | localhost/3306/chronicle/root/""/false | |
| `pool-size` | `4` | **[restart]** Raise for a remote MySQL. |
| `table-prefix` | `chr_` | **[restart]** Change only before first start. |

## `logging`

Category toggles, all `true` unless noted:
`blocks`, `containers`, `inventories`, `items`, `entities`, `signs`, `sessions`,
`usernames`.

**Privacy-sensitive / high-volume, OFF by default:**

| Key | Default | Why |
|---|---|---|
| `chat` | `false` | Chat text can contain personal data |
| `commands` | `false` | Commands can contain passwords and private messages |
| `interactions` | `false` | Every click; very high volume |
| `entity-spawns` | `false` | Natural spawning; extremely high volume |

| Key | Default | Meaning |
|---|---|---|
| `command-prefixes` | `[]` | Only log matching commands. Empty = all. Ignored unless `commands: true`. |
| `natural.*` | all `true` | `fluids`, `gravity`, `pistons`, `explosions`, `fire`, `growth`, `decay`, `entity-grief`, `portals`, `snow` |
| `disabled-worlds` | `[]` | Nothing logged in these worlds |
| `excluded-players` | `[]` | Actions by these players are never logged |
| `excluded-materials` | `[]` | Ignored if `included-materials` is non-empty |
| `included-materials` | `[]` | Allow-list when non-empty |
| `blacklist-file` | `blacklist.txt` | Extra material blacklist, one per line, `#` comments |

## `queue`

| Key | Default | Notes |
|---|---|---|
| `capacity` | `100000` | **[restart]** Bounded; never unbounded |
| `batch-size` | `500` | **[restart]** Records per transaction |
| `flush-interval-ms` | `50` | **[restart]** Max batch wait |
| `saturation-policy` | `spill` | **[restart]** `spill` \| `block` \| `drop` |
| `block-timeout-ms` | `25` | Only for `block`. Keep small; can stall the main thread. |

## `query`

| Key | Default |
|---|---|
| `default-limit` | `100` |
| `max-limit` | `1000` |
| `max-radius` | `1000` |
| `page-size` | `10` |
| `require-bounded` | `true` |

`require-bounded` refuses a lookup with no time/player/world/radius filter. **T27**
verifies the refusal.

## `recovery`

| Key | Default | Meaning |
|---|---|---|
| `blocks-per-tick` | `256` | Higher = faster, more tick cost |
| `max-blocks-per-operation` | `250000` | Plans above this are truncated and reported |
| `confirm-threshold` | `5000` | Above this, `#confirm` is required |
| `default-conflict-policy` | `skip` | `skip` \| `abort` \| `overwrite` |
| `chunk-load-timeout-ms` | `10000` | Then skip that position |

## `retention`

| Key | Default | Meaning |
|---|---|---|
| `enabled` | `false` | Nothing is deleted unless you turn this on |
| `keep` | `180d` | Units `mo,w,d,h,m,s`, combinable |
| `schedule` | `03:30` | Local server time, HH:MM |
| `chunk-size` | `5000` | Rows per delete statement; yields between chunks |

## `inspector`

| Key | Default |
|---|---|
| `tool` | `STICK` |
| `require-tool` | `false` |
| `history-lines` | `10` |
| `gui` | `true` |

## `privacy`

| Key | Default | Meaning |
|---|---|---|
| `retention-days` | `30` | For chat/command/interaction. Only applied when `retention.enabled` is true. |
| `redact-patterns` | `[]` | Regexes replaced with `[redacted]` in logged text |

## `dashboard`

| Key | Default | Meaning |
|---|---|---|
| `enabled` | `false` | **Read-only**; no world-modifying endpoint exists |
| `bind` | `127.0.0.1` | Loopback. Put TLS in front if you bind publicly. |
| `port` | `8080` | |
| `token` | `""` | **Required, min 24 chars.** Refuses to start without it. |
| `rate-limit-per-minute` | `120` | Per IP |

Generate a token with `openssl rand -hex 32`.

## `cluster`

| Key | Default | Meaning |
|---|---|---|
| `server-id` | `server-1` | **Give each server a distinct id** when sharing a database |
| `shared-database` | `false` | Enables server-scoped filtering in lookups and recovery |

World rows are keyed by `(server, name, uuid, dimension)`, so two servers with a world
named `world` never collide.

## `checkpoints`

| Key | Default |
|---|---|
| `enabled` | `true` |
| `max-volume` | `2000000` |

## `performance`

| Key | Default |
|---|---|
| `metrics` | `true` |
| `debug` | `false` |

## Localization

`plugins/Chronicle/lang/en_US.yml` and `it_IT.yml`. Both bundles contain the same
**150 keys**; **T17** asserts every key used in code exists in both, and **T18** verifies
Italian renders on a live server. There are no hardcoded user-facing strings.

Message templates are escaped before MiniMessage parsing, so player-supplied text
cannot inject formatting or click commands.
