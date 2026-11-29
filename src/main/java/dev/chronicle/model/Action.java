package dev.chronicle.model;

/**
 * What happened, within a {@link Category}. Ids are persisted and must remain stable.
 */
public enum Action {
    PLACE(0, "place"),
    BREAK(1, "break"),
    CHANGE(2, "change"),
    ADD(3, "add"),
    REMOVE(4, "remove"),
    SPAWN(5, "spawn"),
    KILL(6, "kill"),
    TRANSFORM(7, "transform"),
    INTERACT(8, "interact"),
    MESSAGE(9, "message"),
    EDIT(10, "edit"),
    LOGIN(11, "login"),
    LOGOUT(12, "logout"),
    RENAME(13, "rename"),
    CUSTOM(14, "custom");

    private static final Action[] BY_ID;

    static {
        int max = 0;
        for (Action a : values()) {
            max = Math.max(max, a.id);
        }
        BY_ID = new Action[max + 1];
        for (Action a : values()) {
            BY_ID[a.id] = a;
        }
    }

    public final int id;
    public final String key;

    Action(int id, String key) {
        this.id = id;
        this.key = key;
    }

    public static Action byId(int id) {
        if (id < 0 || id >= BY_ID.length || BY_ID[id] == null) {
            return CUSTOM;
        }
        return BY_ID[id];
    }

    public static Action parse(String token) {
        if (token == null) {
            return null;
        }
        String t = token.toLowerCase(java.util.Locale.ROOT).trim();
        for (Action a : values()) {
            if (a.key.equals(t)) {
                return a;
            }
        }
        switch (t) {
            case "+":
            case "placed":
                return PLACE;
            case "-":
            case "broke":
                return BREAK;
            default:
                return null;
        }
    }

    /** True when this action adds material to the world/inventory rather than removing it. */
    public boolean isAdditive() {
        return this == PLACE || this == ADD || this == SPAWN || this == LOGIN;
    }
}
