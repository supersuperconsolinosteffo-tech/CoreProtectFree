package dev.chronicle.capture;

import dev.chronicle.model.ActorKind;

/**
 * An resolved cause for a change. Environmental actors carry a {@code #name} and an empty
 * UUID, which keeps them clearly distinguishable from players in every query and report.
 */
public record ActorRef(ActorKind kind, String name, String uuid) {

    public static final ActorRef TNT = env("#tnt");
    public static final ActorRef CREEPER = env("#creeper");
    public static final ActorRef GHAST = env("#ghast");
    public static final ActorRef ENDER_CRYSTAL = env("#endercrystal");
    public static final ActorRef EXPLOSION = env("#explosion");
    public static final ActorRef WATER = env("#water");
    public static final ActorRef LAVA = env("#lava");
    public static final ActorRef FIRE = env("#fire");
    public static final ActorRef GRAVITY = env("#gravity");
    public static final ActorRef PISTON = mech("#piston");
    public static final ActorRef HOPPER = mech("#hopper");
    public static final ActorRef DISPENSER = mech("#dispenser");
    public static final ActorRef DROPPER = mech("#dropper");
    public static final ActorRef CRAFTER = mech("#crafter");
    public static final ActorRef GROWTH = env("#growth");
    public static final ActorRef DECAY = env("#decay");
    public static final ActorRef ENDERMAN = env("#enderman");
    public static final ActorRef ENDER_DRAGON = env("#enderdragon");
    public static final ActorRef PORTAL = env("#portal");
    public static final ActorRef SNOW = env("#snow");
    public static final ActorRef SCULK = env("#sculk");
    public static final ActorRef FROST_WALKER = env("#frostwalker");
    public static final ActorRef LIGHTNING = env("#lightning");
    public static final ActorRef SYSTEM = new ActorRef(ActorKind.SYSTEM, "#chronicle", "");
    public static final ActorRef UNKNOWN = env("#unknown");

    public static ActorRef env(String name) {
        return new ActorRef(ActorKind.ENVIRONMENT, name, "");
    }

    public static ActorRef mech(String name) {
        return new ActorRef(ActorKind.MECHANISM, name, "");
    }

    public static ActorRef player(String name, String uuid) {
        return new ActorRef(ActorKind.PLAYER, name, uuid == null ? "" : uuid);
    }

    public static ActorRef plugin(String name) {
        return new ActorRef(ActorKind.PLUGIN, name, "");
    }

    public boolean isPlayer() {
        return kind == ActorKind.PLAYER;
    }
}
