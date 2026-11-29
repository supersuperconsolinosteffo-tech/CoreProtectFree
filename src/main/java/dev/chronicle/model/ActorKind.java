package dev.chronicle.model;

/**
 * Distinguishes human actors from environmental / mechanical causes. Chronicle never
 * attributes an environmental change to a nearby player: such events get an explicit
 * environmental actor instead.
 */
public enum ActorKind {
    PLAYER("player"),
    ENVIRONMENT("environment"),
    MECHANISM("mechanism"),
    ENTITY("entity"),
    PLUGIN("plugin"),
    SYSTEM("system");

    public final String key;

    ActorKind(String key) {
        this.key = key;
    }

    public static ActorKind parse(String s) {
        if (s == null) {
            return ENVIRONMENT;
        }
        for (ActorKind k : values()) {
            if (k.key.equalsIgnoreCase(s)) {
                return k;
            }
        }
        return ENVIRONMENT;
    }
}
