// Real Minecraft client used by the Chronicle test suite.
// Joins the offline-mode Paper server as an actual player so that block breaks,
// placements, container interactions and commands generate genuine server events.
const mineflayer = require('mineflayer')

const NAME = process.env.BOT_NAME || 'TestBot'
const HOST = process.env.BOT_HOST || '127.0.0.1'
const PORT = parseInt(process.env.BOT_PORT || '25565', 10)

let bot = null
let ready = false
let quitting = false
let attempts = 0
const log = (...a) => console.log('[bot]', ...a)
const chatLog = []
// Why the last connection ended. A dig lost to a disconnect is a different failure from
// a dig the server declined, and the trace must say which happened.
let lastDisconnect = null

// ---------------------------------------------------------------------------
// Outgoing movement history.
//
// Paper kicks a client with `multiplayer.disconnect.invalid_player_movement` from
// handleMovePlayer, and the only inputs to that decision are the move packets
// themselves. When a dig dies with a kick, the packet that provoked it is the evidence,
// and once the connection is gone the client's own state cannot be asked for it. So the
// last second of movement traffic is kept in a ring buffer and reported with every
// disconnect.
//
// This is observation only. Nothing here writes, delays or reorders a packet.
const moveLog = []
const teleportLog = []
// Death is not part of mineflayer's entity state, and a death is exactly the event that
// moves a client away from an interaction in progress. Count it.
let deaths = 0
let lastDeath = null
let nanRepairs = 0
let nanUnrepairable = 0
let nanWindows = []
let lastGoodPos = null
let lastGoodVel = null
let lastGoodAim = { yaw: 0, pitch: 0 }

function badFields (p) {
  const out = []
  for (const k of ['x', 'y', 'z', 'yaw', 'pitch']) {
    const v = p[k]
    if (v === undefined) continue
    if (typeof v !== 'number' || !Number.isFinite(v)) out.push(k)
  }
  return out
}

function hasNonFinite (p) {
  return badFields(p).length > 0
}

// Remember the last values that were actually finite, for every movement field. This
// runs on EVERY packet, not only on the faulty ones -- an earlier version only recorded
// state while repairing, so it had nothing to fall back on.
function rememberGood (name, p) {
  if (!p) return
  if (Number.isFinite(p.x) && Number.isFinite(p.y) && Number.isFinite(p.z)) {
    lastGoodPos = { x: p.x, y: p.y, z: p.z, onGround: !!p.flags && !!p.flags.onGround }
  }
  if (Number.isFinite(p.yaw)) lastGoodAim.yaw = p.yaw
  if (Number.isFinite(p.pitch)) lastGoodAim.pitch = p.pitch
}

// Keep the last position that was actually valid, and put it back when the client's
// state goes non-finite. Without this the client would keep emitting NaN forever, and
// "the client is stuck" would be indistinguishable from a harness that gave up.
function repairEntity () {
  if (!bot.entity) return
  const p = bot.entity.position
  if (!p || !Number.isFinite(p.x) || !Number.isFinite(p.y) || !Number.isFinite(p.z)) {
    if (lastGoodPos) bot.entity.position.set(lastGoodPos.x, lastGoodPos.y, lastGoodPos.z)
    else if (bot.entity.position) bot.entity.position.set(0, 0, 0)
  } else {
    lastGoodPos = { x: p.x, y: p.y, z: p.z }
  }
  const v = bot.entity.velocity
  if (!v || !Number.isFinite(v.x) || !Number.isFinite(v.y) || !Number.isFinite(v.z)) {
    if (lastGoodVel) bot.entity.velocity.set(lastGoodVel.x, lastGoodVel.y, lastGoodVel.z)
    else if (bot.entity.velocity) bot.entity.velocity.set(0, 0, 0)
  } else {
    lastGoodVel = { x: v.x, y: v.y, z: v.z }
  }
  if (!Number.isFinite(bot.entity.yaw)) bot.entity.yaw = 0
  if (!Number.isFinite(bot.entity.pitch)) bot.entity.pitch = 0
}
function fmtNum (v) {
  if (v === undefined) return undefined
  if (typeof v !== 'number') return String(v)
  if (!Number.isFinite(v)) return String(v) // 'NaN', 'Infinity', '-Infinity'
  return Math.round(v * 1000) / 1000
}
const MOVE_LOG_MAX = 400
function recordMove (packet, params) {
  try {
    moveLog.push({
      atMs: Date.now(),
      packet,
      // NaN and Infinity are the ONLY values Paper's move handler kicks for
      // (containsInvalidValues -> multiplayer.disconnect.invalid_player_movement), and
      // JSON.stringify turns them into null. So they are recorded as strings that
      // survive serialisation -- losing them would lose the whole diagnosis.
      x: fmtNum(params && params.x),
      y: fmtNum(params && params.y),
      z: fmtNum(params && params.z),
      yaw: fmtNum(params && params.yaw),
      pitch: fmtNum(params && params.pitch),
      finite: params
        ? (Number.isFinite(params.x) && Number.isFinite(params.y) && Number.isFinite(params.z)
           && (params.yaw === undefined || Number.isFinite(params.yaw))
           && (params.pitch === undefined || Number.isFinite(params.pitch)))
        : null,
      onGround: params && params.flags ? !!params.flags.onGround : null,
      hasPos: params ? params.x !== undefined : null
    })
    if (moveLog.length > MOVE_LOG_MAX) moveLog.shift()
  } catch (e) { /* logging must never disturb the client */ }
}

// A protocol parse error must not take the whole client down: the server is still
// running and the next packet may be fine. Log it and keep the control API alive.
process.on('uncaughtException', e => log('UNCAUGHT', e && e.message || e))
process.on('unhandledRejection', e => log('UNHANDLED', e && e.message || e))

// ---------------------------------------------------------------------------
// Authoritative interaction acknowledgement.
//
// bot.dig() and bot.placeBlock() resolve when the CLIENT finishes its own
// digging/placing sequence. They do not wait for the server to accept the mutation,
// so `ok: true` used to be returned for an action the server never applied -- a stale
// cached target, an out-of-reach swing, or a rejected placement all looked identical
// to success. The fixed 200 ms sleep that followed was not a completion signal.
//
// The server's BlockChange packet is the real acknowledgement. It is awaited here,
// at the exact target coordinates, and the listener is attached BEFORE the action so
// a fast reply cannot be missed. If it never arrives, the interaction is reported as
// NOT acknowledged rather than as success.
const AIR = new Set(['air', 'cave_air', 'void_air'])

// mineflayer's `blockUpdate` event is NOT a server acknowledgement. digging.js
// finishDigging() runs on a CLIENT timer, sends FINISH_DIGGING and then immediately
// calls bot._updateBlockState(position, 0), which sets the local block to air and
// emits blockUpdate. Listening to that would reproduce the very defect being fixed:
// success reported from a client-side prediction.
//
// So the acknowledgement is taken from the raw protocol packets the server sends,
// `block_change` and `multi_block_change`, and the new block's name is resolved from
// the state id the server supplied -- never from the local world cache.
// Turn to face a point and PROVE the turn happened.
//
// bot.lookAt() is not reliable here: it resolves as soon as its look task finishes, and
// physics.js moves the sent rotation toward the target gradually, so the call can return
// while the client is still facing the old direction -- or be interrupted by the physics
// loop and return having changed nothing. Both appeared in the evidence as a dig that was
// aimed and still broke the wrong block.
//
// forceRotate sets the client's rotation outright; the physics loop then sends it. A
// bounded wait confirms the client really is facing the target before the swing.
async function aimAt (point, label) {
  const dx = point.x - bot.entity.position.x
  const dy = point.y - (bot.entity.position.y + (bot.entity.eyeHeight || 1.62))
  const dz = point.z - bot.entity.position.z
  const yaw = Math.atan2(-dx, -dz)
  const ground = Math.sqrt(dx * dx + dz * dz)
  const pitch = Math.atan2(dy, ground)
  try {
    await bot.look(yaw, pitch, true)
    if (typeof bot.forceRotate === 'function') bot.forceRotate(yaw, pitch)
  } catch (e) {
    return { id: null, ok: false, error: 'could not aim at the ' + label + ': '
      + ((e && e.message) || e) }
  }
  let moved = false
  const deadline = Date.now() + 5000
  while (Date.now() < deadline) {
    const dyaw = Math.abs(deltaAngle(bot.entity.yaw, yaw))
    const dpitch = Math.abs((bot.entity.pitch || 0) - pitch)
    if (dyaw < 0.25 && dpitch < 0.25) { moved = true; break }
    await sleep(50)
  }
  return { ok: true, moved, yaw, pitch }
}

function deltaAngle (a, b) {
  let d = (a - b) % (Math.PI * 2)
  if (d < -Math.PI) d += Math.PI * 2
  else if (d > Math.PI) d -= Math.PI * 2
  return d
}


function delta (a, b) {
  if (typeof a !== 'number' || typeof b !== 'number') return null
  return Math.round((a - b) * 1000) / 1000
}
let ackRegistry = null
let ackRegistryVersion = null

function awaitBlockAck (x, y, z, wantAir, timeoutMs) {
  // Bind to THIS client. `bot` is reassigned on reconnect, so removing listeners from
  // the global bot would strip them from the new client and leak them on the old one.
  const client = bot._client
  const Vec3 = require('vec3').Vec3
  if (ackRegistry === null || ackRegistryVersion !== bot.version) {
    ackRegistry = require('minecraft-data')(bot.version)
    ackRegistryVersion = bot.version
  }
  const mcData = ackRegistry
  return new Promise(resolve => {
    let settled = false
    const cleanup = () => {
      clearTimeout(timer)
      client.removeListener('block_change', onSingle)
      client.removeListener('multi_block_change', onMulti)
      client.removeListener('end', onEnd)
    }
    const onEnd = () => finish(false, null,
      'client disconnected before acknowledgement'
      + (lastDisconnect ? ' (' + lastDisconnect + ')' : ''))
    const finish = (ack, name, why) => {
      if (settled) return
      settled = true
      cleanup()
      resolve({ ack, observed: name, why })
    }
    const consider = (px, py, pz, stateId) => {
      if (settled) return
      if (px !== x || py !== y || pz !== z) return
      const blk = mcData.blocksByStateId[stateId]
      const name = blk ? blk.name : null
      if (name === null) return
      const air = AIR.has(name)
      if (wantAir ? air : !air) finish(true, name, 'server block_change')
    }
    const onSingle = (packet) => {
      try {
        consider(packet.location.x, packet.location.y, packet.location.z, packet.type)
      } catch (e) { /* a malformed packet must not decide the outcome */ }
    }
    const onMulti = (packet) => {
      try {
        const single = bot.supportFeature('usesMultiblockSingleLong')
        const threeD = bot.supportFeature('usesMultiblock3DChunkCoords')
        const base = threeD
          ? new Vec3(packet.chunkCoordinates.x, packet.chunkCoordinates.y,
                     packet.chunkCoordinates.z)
          : new Vec3(packet.chunkX, 0, packet.chunkZ)
        for (const record of packet.records) {
          let bx, by, bz, stateId
          if (single) {
            bz = (record >> 4) & 0x0f
            bx = (record >> 8) & 0x0f
            by = record & 0x0f
            stateId = record >> 12
          } else {
            bz = record.horizontalPos & 0x0f
            bx = (record.horizontalPos >> 4) & 0x0f
            by = record.y
            stateId = record.blockId
          }
          const pt = base.scale(16).offset(bx, by, bz)
          consider(pt.x, pt.y, pt.z, stateId)
        }
      } catch (e) { /* ignore */ }
    }
    const timer = setTimeout(() => {
      let name = null
      try {
        const b = bot.blockAt(new Vec3(x, y, z))
        name = b ? b.name : null
      } catch (e) { /* the client may be gone */ }
      finish(false, name, 'no server block_change packet')
    }, timeoutMs)
    client.on('block_change', onSingle)
    client.on('multi_block_change', onMulti)
    client.on('end', onEnd)
  })
}

// The server can kick a freshly spawned client for invalid_player_movement while it
// settles, and a crash-recovery test kills the server outright. Exiting on 'end' turned
// either into a dead harness and a cascade of 'connection refused' failures, so the
// client reconnects instead. The control API stays up throughout; `ready` tracks the
// live connection so the driver can tell the difference.
function connect () {
  ready = false
  bot = mineflayer.createBot({
    host: HOST,
    port: PORT,
    username: NAME,
    version: '1.21',
    auth: 'offline',
    hideErrors: false
  })
  // Wrap the raw write once per connection: `bot` is reassigned on reconnect, so this
  // binds to the client that is actually going to send the packets.
  {
    const c = bot._client
    const orig = c.write.bind(c)
    c.write = (name, params) => {
      if (name === 'position' || name === 'position_look' || name === 'look' || name === 'flying') {
        recordMove(name, params)
        // ------------------------------------------------------------------
        // Non-finite movement guard.
        //
        // Proven on MariaDB: the client emits `position` packets whose x and z are NaN
        // while y, yaw and pitch are finite, and Paper disconnects on exactly that
        // (containsInvalidValues -> multiplayer.disconnect.invalid_player_movement). The
        // kick then kills the dig that was in flight, which is what every lost attempt
        // in T30/T57/T58 turned out to be. The NaN is produced inside the client: the
        // entity itself stays finite at all times (the trace records a valid position
        // and velocity while the wire traffic is NaN), so it is a client-side value
        // defect, not anything Chronicle or the server does.
        //
        // A packet carrying NaN cannot convey anything to the server and can only get
        // the connection closed, so it is not written. It is NOT hidden: every drop is
        // counted and reported per interaction, and the entity is repaired from the last
        // position known to be finite so the client keeps moving from a valid state.
        if (params && hasNonFinite(params)) {
          // ------------------------------------------------------------------
          // Non-finite movement repair.
          //
          // Proven on MariaDB and MySQL: the client emits `position` packets whose x and
          // z are NaN while y, yaw and pitch are finite, and Paper disconnects on exactly
          // that (containsInvalidValues -> multiplayer.disconnect.invalid_player_movement).
          // The kick killed the dig in flight, which is what every lost interaction in
          // T30/T57/T58 turned out to be. The entity itself was finite whenever it was
          // inspected, so the NaN arises inside the client's request-to-tick loop.
          //
          // Dropping such a packet is NOT acceptable: the server would never learn the
          // new position, client and server would silently drift apart, and later
          // interactions would happen at the wrong place -- which is exactly what broke
          // T56's chest open. So the packet is sent with the non-finite fields replaced by
          // the last values that were actually finite, which is the last position the
          // client legitimately held. Every repair is counted and reported; none is
          // silent.
          const bad = badFields(params)
          const repaired = Object.assign({}, params)
          if (bad.length) {
            nanRepairs++
            nanWindows.push({ atMs: Date.now(), packet: name, bad: bad.join(','),
                              x: fmtNum(params.x), y: fmtNum(params.y), z: fmtNum(params.z),
                              yaw: fmtNum(params.yaw), pitch: fmtNum(params.pitch) })
            if (nanWindows.length > 50) nanWindows.shift()
          }
          if (bad.indexOf('yaw') >= 0) repaired.yaw = lastGoodAim.yaw
          if (bad.indexOf('pitch') >= 0) repaired.pitch = lastGoodAim.pitch
          if (bad.indexOf('x') >= 0 || bad.indexOf('y') >= 0 || bad.indexOf('z') >= 0) {
            if (!lastGoodPos) {
              // Nothing finite has ever been sent, so there is no legitimate previous
              // value to fall back on. Refusing to invent one is the honest option, and
              // it is reported as an error rather than dressed up as a repair.
              nanUnrepairable++
              return undefined
            }
            repaired.x = lastGoodPos.x
            repaired.y = lastGoodPos.y
            repaired.z = lastGoodPos.z
            repaired.onGround = lastGoodPos.onGround
            if (repaired.flags) {
              repaired.flags = Object.assign({}, repaired.flags, { onGround: lastGoodPos.onGround })
            }
          }
          params = repaired
          repairEntity()
          return orig(name, params)
        }
        rememberGood(name, params)
      }
      if (name === 'teleport_confirm') {
        // Vanilla's handleAcceptTeleportPacket disconnects with
        // invalid_player_movement when a confirm arrives for an id whose position the
        // server is no longer awaiting -- i.e. a duplicate or stale confirm. Recording
        // both sides of the handshake is the only way to see that happen.
        teleportLog.push({ atMs: Date.now(), dir: 'out', confirmId: params && params.teleportId })
        if (teleportLog.length > 60) teleportLog.shift()
      }
      return orig(name, params)
    }
    c.on('position', (packet) => {
      teleportLog.push({
        atMs: Date.now(), dir: 'in',
        teleportId: packet && packet.teleportId,
        x: fmtNum(packet && packet.x), y: fmtNum(packet && packet.y), z: fmtNum(packet && packet.z),
        flags: packet && packet.flags ? true : false,
        relative: packet && packet.flags
          ? [!!packet.flags.x, !!packet.flags.y, !!packet.flags.z] : null
      })
      if (teleportLog.length > 60) teleportLog.shift()
    })
  }
  bot.on('login', () => { lastDisconnect = null; log('login as', bot.username) })
  bot.on('error', e => { lastDisconnect = 'error: ' + e.message; log('ERROR', e.message) })
  bot.on('kicked', r => {
    lastDisconnect = 'kicked: ' + JSON.stringify(r).slice(0, 200)
    const why = JSON.stringify(r)
    log('KICKED', why)
    // Another client with the same name took our place. Reconnecting would kick it
    // back and the two would fight forever, so stand down instead.
    if (/duplicate_login|logged in from another location/i.test(why)) {
      log('duplicate login; standing down')
      quitting = true
    }
  })
  bot.on('messagestr', m => {
    chatLog.push({ t: Date.now(), m })
    if (chatLog.length > 500) chatLog.shift()
    log('CHAT', m)
  })
  bot.on('end', r => {
    ready = false
    if (!lastDisconnect) lastDisconnect = 'end: ' + String(r)
    log('END', r)
    if (quitting) process.exit(0)
    if (++attempts > 40) { log('giving up after', attempts, 'attempts'); process.exit(1) }
    setTimeout(connect, 2000)
  })
  // Repair the client's own state every tick, not just when a packet is about to be
  // written: a physics state that stays non-finite produces a NaN packet every tick, and
  // repairing only at the socket would paper over the state instead of fixing it.
  bot.on('physicsTick', () => {
    const e = bot.entity
    if (!e || !e.position) return
    if (!Number.isFinite(e.position.x) || !Number.isFinite(e.position.y)
        || !Number.isFinite(e.position.z)) {
      if (lastGoodPos) e.position.set(lastGoodPos.x, lastGoodPos.y, lastGoodPos.z)
      if (e.velocity && (!Number.isFinite(e.velocity.x) || !Number.isFinite(e.velocity.y)
          || !Number.isFinite(e.velocity.z))) {
        e.velocity.set(0, 0, 0)
      }
      nanRepairs++
      nanWindows.push({ atMs: Date.now(), packet: 'physicsTick', bad: 'entity.position' })
      if (nanWindows.length > 50) nanWindows.shift()
    }
  })
  // Recorded before the one-shot spawn handler so a death during startup is not missed.
  bot.on('death', () => {
    deaths += 1
    lastDeath = { atMs: Date.now(), pos: bot.entity ? { x: bot.entity.position.x, y: bot.entity.position.y, z: bot.entity.position.z } : null }
    log('DIED at', JSON.stringify(lastDeath))
  })

  bot.once('spawn', async () => {
    ready = true
    attempts = 0
    log('spawned at', bot.entity.position.toString())
    process.stdin.resume()
  })
}
connect()

// Line protocol on stdin: one JSON command per line, one JSON result per line.
const out = obj => process.stdout.write('@@' + JSON.stringify(obj) + '\n')

async function handle(cmd) {
  const id = cmd.id
  try {
    switch (cmd.op) {
      case 'ping':
        return out({ id, ok: true, ready, pos: bot.entity ? bot.entity.position : null })
      case 'chat':
        bot.chat(cmd.text)
        return out({ id, ok: true })
      case 'cmd': {
        // Run a command as the real player, with the player's real position,
        // then return everything the server sent back within the wait window.
        const start = Date.now()
        bot.chat(cmd.text.startsWith('/') ? cmd.text : '/' + cmd.text)
        await sleep(cmd.wait || 1500)
        return out({ id, ok: true, messages: chatLog.filter(c => c.t >= start).map(c => c.m) })
      }
      case 'messages':
        return out({ id, ok: true, messages: chatLog.slice(-(cmd.limit || 50)).map(c => c.m) })
      case 'pos':
        return out({ id, ok: true, pos: bot.entity.position, health: bot.health, food: bot.food })
      case 'tp':
        bot.chat(`/tp ${bot.username} ${cmd.x} ${cmd.y} ${cmd.z}`)
        await sleep(600)
        return out({ id, ok: true, pos: bot.entity.position })
      case 'setblock':
        // Server-side setblock: does NOT fire player events. Used only to build fixtures.
        bot.chat(`/setblock ${cmd.x} ${cmd.y} ${cmd.z} ${cmd.block}`)
        await sleep(150)
        return out({ id, ok: true })
      case 'give':
        bot.chat(`/give ${bot.username} ${cmd.item} ${cmd.count || 1}`)
        await sleep(300)
        return out({ id, ok: true })
      case 'gamemode':
        bot.chat(`/gamemode ${cmd.mode} ${bot.username}`)
        await sleep(200)
        return out({ id, ok: true })
      case 'place': {
        // Genuine player block placement against a reference face.
        //
        // The reference block can be absent from the CLIENT's view while the server still
        // holds it: the chunk may not have arrived yet after a teleport, or it may not have
        // been sent at all. That is an observation failure, not a refused placement, so it
        // is reported as retryable and the driver re-establishes the client's view instead
        // of the test failing on a stale cache. It is what broke MySQL 8.4's upgrade seed
        // at the sign placement.
        const refPos = new (require('vec3').Vec3)(cmd.rx, cmd.ry, cmd.rz)
        let ref = bot.blockAt(refPos)
        if (!ref) {
          const refWait = Date.now() + 10000
          while (!ref && Date.now() < refWait) {
            await sleep(250)
            ref = bot.blockAt(refPos)
          }
        }
        if (!ref) {
          return out({ id, ok: false, retryable: true,
            error: 'no reference block (the client has not received the chunk at '
              + cmd.rx + ',' + cmd.ry + ',' + cmd.rz + ')' })
        }
        const Vec3 = require('vec3').Vec3
        const face = new Vec3(cmd.fx, cmd.fy, cmd.fz)
        const item = bot.inventory.items().find(i => i.name === cmd.item)
        if (!item) return out({ id, ok: false, error: 'item not in inventory: ' + cmd.item })
        await bot.equip(item, 'hand')
        const tx = cmd.rx + cmd.fx
        const ty = cmd.ry + cmd.fy
        const tz = cmd.rz + cmd.fz
        // Aim at the face being placed against, for the same reason the dig aims: the
        // server takes the click direction from the player's rotation, so a stale yaw
        // places against a different face or refuses the placement outright.
        const placeAim = await aimAt(new Vec3(tx + 0.5, ty + 0.5, tz + 0.5), 'placement target')
        if (!placeAim.ok) return out(placeAim)
        // A placement is confirmed by the server either with a block change or, when the
        // client's own prediction was already correct, with a sequence acknowledgement
        // that carries no block state. The packet wait is therefore an OBSERVATION with a
        // short bound; the authoritative verdict is the server-state check the driver
        // performs afterwards. Waiting 15 s here would stall every correct placement.
        const ackPromise = awaitBlockAck(tx, ty, tz, false, 5000)
        let placeError = null
        try {
          await bot.placeBlock(ref, face)
        } catch (e) {
          placeError = (e && e.message) || String(e)
        }
        const ack = await ackPromise
        return out({
          id, ok: ack.ack, ack: ack.ack, observed: ack.observed,
          signal: ack.why, placeError,
          error: ack.ack ? undefined : (placeError || ack.why)
        })
      }
      case 'dig': {
        const Vec3 = require('vec3').Vec3
        const target = bot.blockAt(new Vec3(cmd.x, cmd.y, cmd.z))
        if (!target) return out({ id, ok: false, error: 'no block' })
        // Aim at the block first. Without this the dig hits whatever the client happens to
        // be facing: after a teleport the realised yaw can lag the intended one by a whole
        // second, because physics.js walks the yaw toward its target at yawSpeed degrees
        // per tick rather than snapping to it. Every failed attempt in the traces began
        // with STATUS 1 (cancel) a few seconds in -- bot.dig() aborting because its own
        // look task was interrupted -- while the server saw no swap and sent no block
        // change. Aiming is part of the interaction procedure, not a delay.
        const aimT0 = Date.now()
        const aim = await aimAt(target.position.offset(0.5, 0.5, 0.5), 'dig')
        if (!aim.ok) return out(aim)
        const aimMs = Date.now() - aimT0
        // The aim must have TAKEN. An earlier version called lookAt and then recorded the
        // rotation, which showed aimMs=0 with the pitch it already had: lookAt returned
        // instantly without moving because its look task was interrupted, so the trace
        // looked like a successful aim that changed nothing.
        if (!aim.moved) {
          return out({ id, ok: false, retryable: true,
            error: 'the client did not turn toward the target (yaw=' + fmtNum(bot.entity.yaw)
              + ' pitch=' + fmtNum(bot.entity.pitch) + ')' })
        }
        // A cached air block is not a dig target. The client may still hold the air
        // from before the fixture was placed, and bot.dig() on air resolves happily
        // without breaking anything, reporting success for a no-op. Surface it as the
        // same retryable observation error as a missing chunk.
        if (target.name === 'air' || target.name === 'cave_air' || target.name === 'void_air') {
          return out({ id, ok: false, error: 'no block (client sees air)' })
        }
        const before = target.name
        const trace = {
          target: { x: cmd.x, y: cmd.y, z: cmd.z },
          aimMs: aimMs,
          aimTook: aim.moved,
          yawAfterAim: fmtNum(bot.entity ? bot.entity.yaw : null),
          pitchAfterAim: fmtNum(bot.entity ? bot.entity.pitch : null),
          clientOnGround: bot.entity ? !!bot.entity.onGround : null,
          clientPos: bot.entity
            ? { x: bot.entity.position.x, y: bot.entity.position.y, z: bot.entity.position.z }
            : null,
          gameMode: bot.game ? bot.game.gameMode : null,
          held: bot.heldItem ? bot.heldItem.name : null,
          eyeInWater: ['water', 'flowing_water'].includes(
            bot._getBlockAtEyeLevel && bot._getBlockAtEyeLevel()
              ? bot._getBlockAtEyeLevel().name : null),
          computedDigMs: null,
          packets: []
        }
        try { trace.computedDigMs = bot.digTime(target) } catch (e) { /* recorded as null */ }
        // Record the outgoing block_dig sequence so the evidence shows start/finish/cancel
        // and their timing, not just the final outcome.
        const client = bot._client
        const origWrite = client.write.bind(client)
        const t0 = Date.now()
        client.write = (name, params) => {
          if (name === 'block_dig') {
            trace.packets.push({ dir: 'out', packet: 'block_dig',
                                 status: params && params.status,
                                 atMs: Date.now() - t0 })
          }
          return origWrite(name, params)
        }
        const ackPromise = awaitBlockAck(cmd.x, cmd.y, cmd.z, true, 15000)
        let digError = null
        try {
          await bot.dig(target, true)
        } catch (e) {
          // "Digging aborted" is a client-side cancellation. It is recorded, but the
          // server's acknowledgement -- not this exception -- decides the outcome.
          digError = (e && e.message) || String(e)
        }
        const ack = await ackPromise
        client.write = origWrite
        trace.elapsedMs = Date.now() - t0
        trace.serverAck = ack.ack
        trace.serverObserved = ack.observed
        if (!ack.ack) {
          // A lost attempt is only diagnosable with the traffic that preceded it.
          trace.recentMoves = moveLog.slice(-25)
          trace.nonFiniteMoves = moveLog.filter(m => m.finite === false).slice(-10)
          trace.teleports = teleportLog.slice(-20)
          trace.nanDrops = nanRepairs
          trace.nanUnrepairable = nanUnrepairable
        }
        return out({
          id, ok: ack.ack, ack: ack.ack, before, observed: ack.observed,
          signal: ack.why, digError, trace,
          error: ack.ack ? undefined : (digError || ack.why)
        })
      }
      case 'movedetail': {
        // What the client actually put on the wire, newest last, with the deltas that
        // Paper's move handler and mineflayer's own onGround derivation both depend on.
        const since = cmd.sinceMs ? Date.now() - cmd.sinceMs : 0
        const rows = moveLog.filter(r => r.atMs >= since)
        const out2 = []
        for (let i = 0; i < rows.length; i++) {
          const r = rows[i]
          const p = i > 0 ? rows[i - 1] : null
          out2.push({
            atMs: r.atMs, packet: r.packet, x: r.x, y: r.y, z: r.z,
            onGround: r.onGround,
            finite: r.finite,
            dx: delta(r.x, p && p.x), dy: delta(r.y, p && p.y), dz: delta(r.z, p && p.z),
            gapMs: p ? r.atMs - p.atMs : null
          })
        }
        const e = bot.entity
        return out({
          id, ok: true, count: out2.length, moves: out2.slice(-(cmd.limit || 60)),
          now: e ? { x: e.position.x, y: e.position.y, z: e.position.z,
                     onGround: !!e.onGround, velocity: e.velocity } : null,
          teleports: teleportLog.slice(-(cmd.limit || 40)),
          nanDrops: nanRepairs, nanRepairs, nanUnrepairable, nanWindows,
          lastDisconnect
        })
      }
      case 'settled': {
        // The server divides destroy progress by 5 while a player is airborne. mineflayer
        // computes its dig duration from the CLIENT's onGround flag, so if the two disagree
        // after a teleport the client sends FINISH_DIGGING far too early and Paper declines
        // the break without ever sending a block change. The driver must be able to see the
        // client's flag and compare it with the server's authoritative one.
        const e = bot.entity
        return out({
          id, ok: true,
          username: bot.username,
          onGround: e ? !!e.onGround : null,
          pos: e ? { x: e.position.x, y: e.position.y, z: e.position.z } : null,
          yaw: e ? e.yaw : null, pitch: e ? e.pitch : null,
          gameMode: bot.game ? bot.game.gameMode : null,
          held: bot.heldItem ? bot.heldItem.name : null,
          nanDrops: nanRepairs, nanUnrepairable,
          // A client that has just died is at the respawn point, not where the driver put
          // it, and any interaction it was part way through is lost. Without this the
          // symptom is "the dig was aborted" and the cause is invisible.
          deaths, lastDeath,
          lastDisconnect
        })
      }
      case 'block': {
        const Vec3 = require('vec3').Vec3
        const b = bot.blockAt(new Vec3(cmd.x, cmd.y, cmd.z))
        return out({ id, ok: true, name: b ? b.name : null })
      }
      // Full block state, so a test can compare the captured payload against the
      // orientation actually in the world rather than just the material name.
      case 'blockstate': {
        const Vec3 = require('vec3').Vec3
        const b = bot.blockAt(new Vec3(cmd.x, cmd.y, cmd.z))
        if (!b) return out({ id, ok: false, error: 'no block' })
        let props = {}
        try { props = b.getProperties() || {} } catch (e) { props = {} }
        const keys = Object.keys(props).sort()
        const rendered = keys.length
          ? 'minecraft:' + b.name + '[' + keys.map(k => k + '=' + props[k]).join(',') + ']'
          : 'minecraft:' + b.name
        return out({ id, ok: true, name: b.name, properties: props, rendered })
      }
      case 'openContainer': {
        const Vec3 = require('vec3').Vec3
        const b = bot.blockAt(new Vec3(cmd.x, cmd.y, cmd.z))
        if (!b) return out({ id, ok: false, error: 'no block' })
        const win = await bot.openContainer(b)
        bot._chronicleWindow = win
        return out({ id, ok: true, type: win.type, slots: win.slots.length })
      }
      case 'deposit': {
        const win = bot._chronicleWindow
        if (!win) return out({ id, ok: false, error: 'no window open' })
        // `win` was captured when the container was opened and its inventory mirror is not
        // live: findInventoryItem() reads that stale snapshot. When the player's inventory
        // changes between open and deposit -- which is exactly what an upgrade seed does,
        // placing blocks in between -- it reports 'item not held' for an item the player
        // is demonstrably carrying. Ask the LIVE inventory for the slot and build the item
        // handle from it. That is still a real click on a real slot, so the server-side
        // event is genuine; only the stale client cache is bypassed.
        const held = bot.inventory.items().find(i => i.name === cmd.item)
        let item = win.findInventoryItem(
          require('minecraft-data')(bot.version).itemsByName[cmd.item].id, null)
        if (!item && held) item = held
        if (!item) {
          const names = bot.inventory.items().map(i => i.name + 'x' + i.count)
          return out({ id, ok: false, error: 'item not held (live inventory: '
            + names.join(',') + ')' })
        }
        await win.deposit(item.type, null, cmd.count || 1)
        await sleep(200)
        return out({ id, ok: true })
      }
      case 'withdraw': {
        const win = bot._chronicleWindow
        if (!win) return out({ id, ok: false, error: 'no window open' })
        const item = win.containerItems().find(i => i.name === cmd.item)
        if (!item) {
          const names = win.containerItems().map(i => i.name + 'x' + i.count)
          return out({ id, ok: false, error: 'item not in container (contents: '
            + names.join(',') + ')' })
        }
        await win.withdraw(item.type, null, cmd.count || 1)
        await sleep(200)
        return out({ id, ok: true })
      }
      case 'closeWindow':
        if (bot._chronicleWindow) { bot._chronicleWindow.close(); bot._chronicleWindow = null }
        return out({ id, ok: true })
      case 'inventory':
        return out({ id, ok: true, items: bot.inventory.items().map(i => ({ name: i.name, count: i.count, slot: i.slot })) })
      case 'drop': {
        // Timed end to end, because the driver has to distinguish "the click took a while"
        // from "nothing happened": on a slow engine the drop itself can take seconds, and
        // a dropped item exists as a real world entity with a finite lifetime.
        const dropT0 = Date.now()
        const item = bot.inventory.items().find(i => i.name === cmd.item)
        if (!item) {
          return out({ id, ok: false, error: 'not held (live inventory: '
            + bot.inventory.items().map(i => i.name + 'x' + i.count).join(',') + ')',
            ms: Date.now() - dropT0 })
        }
        try {
          await bot.toss(item.type, null, cmd.count || 1)
        } catch (e) {
          return out({ id, ok: false, error: 'toss failed: ' + ((e && e.message) || e),
                       ms: Date.now() - dropT0 })
        }
        await sleep(300)
        return out({ id, ok: true, ms: Date.now() - dropT0 })
      }
      case 'quit':
        quitting = true
        bot.quit()
        return out({ id, ok: true })
      default:
        return out({ id, ok: false, error: 'unknown op ' + cmd.op })
    }
  } catch (e) {
    return out({ id, ok: false, error: String(e && e.message || e) })
  }
}

const sleep = ms => new Promise(r => setTimeout(r, ms))

// HTTP control API so the Python test driver can issue real player actions.
const http = require('http')
const CONTROL_PORT = parseInt(process.env.BOT_CONTROL_PORT || '25580', 10)
let seq = 0
const server = http.createServer((req, res) => {
  if (req.method !== 'POST') {
    res.writeHead(405).end('POST only')
    return
  }
  let body = ''
  req.on('data', c => { body += c })
  req.on('end', async () => {
    let cmd
    try { cmd = JSON.parse(body || '{}') } catch (e) {
      res.writeHead(400).end(JSON.stringify({ ok: false, error: 'bad json' }))
      return
    }
    cmd.id = ++seq
    const chunks = []
    const capture = line => { if (line.startsWith('@@')) chunks.push(line.slice(2)) }
    const origWrite = process.stdout.write.bind(process.stdout)
    process.stdout.write = (data, ...rest) => { capture(String(data)); return origWrite(data, ...rest) }
    try {
      await handle(cmd)
    } finally {
      process.stdout.write = origWrite
    }
    const payload = chunks.length ? chunks[chunks.length - 1] : JSON.stringify({ ok: false, error: 'no result' })
    res.writeHead(200, { 'Content-Type': 'application/json' }).end(payload)
  })
})
// A second client must never come up without a control API: the driver would see the
// port answering from the old process while a new, invisible client fought it for the
// same player name. Fail fast and loudly instead.
server.on('error', e => {
  log('CONTROL API ERROR', e.message)
  process.exit(1)
})
// Pidfile so the driver can stop exactly this client rather than pattern-matching
// every process that mentions the bot.
const pidFile = require('path').join(__dirname, `bot-${CONTROL_PORT}.pid`)
server.listen(CONTROL_PORT, '0.0.0.0', () => {
  log('control API on', CONTROL_PORT)
  try { require('fs').writeFileSync(pidFile, String(process.pid)) } catch (e) {}
})
const cleanup = () => { try { require('fs').unlinkSync(pidFile) } catch (e) {} }
process.on('exit', cleanup)
process.on('SIGTERM', () => { cleanup(); process.exit(0) })
process.on('SIGINT', () => { cleanup(); process.exit(0) })
