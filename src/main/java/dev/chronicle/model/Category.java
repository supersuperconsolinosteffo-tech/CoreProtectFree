package dev.chronicle.model;

/**
 * High level classification of a recorded event. The numeric id is persisted, so ids must
 * never be renumbered; append new constants at the end.
 */
public enum Category {
    BLOCK(0, "block"),
    CONTAINER(1, "container"),
    INVENTORY(2, "inventory"),
    ITEM(3, "item"),
    ENTITY(4, "entity"),
    CHAT(5, "chat"),
    COMMAND(6, "command"),
    SIGN(7, "sign"),
    SESSION(8, "session"),
    USERNAME(9, "username"),
    INTERACTION(10, "click"),
    CUSTOM(11, "custom");

    private static final Category[] BY_ID;

    static {
        int max = 0;
        for (Category c : values()) {
            max = Math.max(max, c.id);
        }
        BY_ID = new Category[max + 1];
        for (Category c : values()) {
            BY_ID[c.id] = c;
        }
    }

    public final int id;
    public final String key;

    Category(int id, String key) {
        this.id = id;
        this.key = key;
    }

    public static Category byId(int id) {
        if (id < 0 || id >= BY_ID.length || BY_ID[id] == null) {
            return CUSTOM;
        }
        return BY_ID[id];
    }

    /** Resolves a user supplied token, accepting CoreProtect style action names. */
    public static Category parse(String token) {
        if (token == null) {
            return null;
        }
        String t = token.toLowerCase(java.util.Locale.ROOT).trim();
        switch (t) {
            case "block":
            case "+block":
            case "-block":
                return BLOCK;
            case "container":
            case "+container":
            case "-container":
            case "chest":
                return CONTAINER;
            case "inventory":
            case "+inventory":
            case "-inventory":
                return INVENTORY;
            case "item":
            case "+item":
            case "-item":
                return ITEM;
            case "entity":
            case "kill":
            case "spawn":
                return ENTITY;
            case "chat":
                return CHAT;
            case "command":
                return COMMAND;
            case "sign":
                return SIGN;
            case "session":
            case "+session":
            case "-session":
            case "login":
            case "logout":
                return SESSION;
            case "username":
                return USERNAME;
            case "click":
            case "interaction":
            case "interact":
                return INTERACTION;
            case "custom":
                return CUSTOM;
            default:
                for (Category c : values()) {
                    if (c.key.equals(t)) {
                        return c;
                    }
                }
                return null;
        }
    }
}
