package dev.chronicle.i18n;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

/**
 * Localization backed by MiniMessage templates.
 *
 * <p>No user facing string is hard coded in command or listener code: every message is a
 * key resolved here, with English as the guaranteed fallback so a missing translation
 * degrades to English rather than to a raw key.</p>
 */
public final class Messages {

    private final MiniMessage mini = MiniMessage.miniMessage();
    private final PlainTextComponentSerializer plain = PlainTextComponentSerializer.plainText();
    private final Map<String, String> strings = new HashMap<>();
    private final String prefix;
    private final Logger log;
    private String locale;

    public Messages(Plugin plugin, Logger log, String locale) {
        this.log = log;
        this.locale = locale;
        load(plugin, "en_US");
        if (!"en_US".equalsIgnoreCase(locale)) {
            load(plugin, locale);
        }
        this.prefix = strings.getOrDefault("prefix", "<dark_gray>[<aqua>Chronicle</aqua>]</dark_gray> ");
    }

    private void load(Plugin plugin, String loc) {
        String path = "lang/" + loc + ".yml";
        try (InputStream in = plugin.getResource(path)) {
            if (in == null) {
                log.warning("Missing language bundle " + path + "; falling back to en_US");
                return;
            }
            YamlConfiguration yaml = YamlConfiguration.loadConfiguration(
                    new InputStreamReader(in, StandardCharsets.UTF_8));
            for (String key : yaml.getKeys(true)) {
                if (!yaml.isConfigurationSection(key)) {
                    strings.put(key, yaml.getString(key, key));
                }
            }
        } catch (Exception e) {
            log.warning("Could not load language bundle " + path + ": " + e.getMessage());
        }
    }

    public String locale() {
        return locale;
    }

    public boolean has(String key) {
        return strings.containsKey(key);
    }

    /**
     * Raw template with {0} style placeholders substituted.
     *
     * <p>Substituted values are MiniMessage-escaped. This matters: arguments include player
     * names, chat lines, command text and sign text, all of which are attacker controlled.
     * Without escaping, a logged chat line containing {@code <click:run_command:...>} would
     * become a live clickable component when an administrator views the history. Templates
     * come from the trusted language bundle; arguments never do.</p>
     */
    public String raw(String key, Object... args) {
        String template = strings.get(key);
        if (template == null) {
            return key;
        }
        if (args != null) {
            for (int i = 0; i < args.length; i++) {
                template = template.replace("{" + i + "}", escape(String.valueOf(args[i])));
            }
        }
        return template;
    }

    /** Escapes MiniMessage tags in untrusted text so it renders literally. */
    public String escape(String value) {
        return value == null ? "" : mini.escapeTags(value);
    }

    public Component component(String key, Object... args) {
        return mini.deserialize(raw(key, args));
    }

    /** Message with the standard Chronicle prefix. */
    public Component prefixed(String key, Object... args) {
        return mini.deserialize(prefix + raw(key, args));
    }

    public String plain(String key, Object... args) {
        return plain.serialize(component(key, args));
    }

    public Component parse(String miniMessage) {
        return mini.deserialize(miniMessage);
    }

    public String serialize(Component component) {
        return mini.serialize(component);
    }

    public int size() {
        return strings.size();
    }
}
