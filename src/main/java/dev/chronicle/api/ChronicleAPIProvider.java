package dev.chronicle.api;

/**
 * Static access point for the public API.
 *
 * <p>Third-party plugins should depend on Chronicle with {@code scope=provided} and obtain
 * the API after Chronicle has enabled, for example from their own {@code onEnable} when
 * {@code depend: [Chronicle]} is declared, or lazily on first use.</p>
 */
public final class ChronicleAPIProvider {

    private static volatile ChronicleAPI instance;

    private ChronicleAPIProvider() {
    }

    public static void register(ChronicleAPI api) {
        instance = api;
    }

    public static void unregister() {
        instance = null;
    }

    /** Returns null when Chronicle is not enabled. */
    public static ChronicleAPI get() {
        return instance;
    }

    public static boolean isAvailable() {
        return instance != null;
    }

    public static ChronicleAPI require() {
        ChronicleAPI api = instance;
        if (api == null) {
            throw new IllegalStateException("Chronicle API is not available; is Chronicle enabled?");
        }
        return api;
    }
}
