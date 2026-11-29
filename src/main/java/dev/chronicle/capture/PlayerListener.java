package dev.chronicle.capture;

import dev.chronicle.model.Action;
import dev.chronicle.model.Category;
import io.papermc.paper.event.player.AsyncChatEvent;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

/**
 * Administrative activity: sessions, chat, commands and username changes.
 *
 * <p>Chat and command logging are opt-in and default to off. Chat is captured on the async
 * chat event but only ever performs an in-memory queue offer, so it is safe off the main
 * thread.</p>
 */
public final class PlayerListener implements Listener {

    private final Recorder recorder;
    private final Map<UUID, String> lastNames = new ConcurrentHashMap<>();

    public PlayerListener(Recorder recorder) {
        this.recorder = recorder;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onJoin(PlayerJoinEvent event) {
        Player p = event.getPlayer();
        recorder.session(p, Action.LOGIN);
        String previous = lastNames.put(p.getUniqueId(), p.getName());
        if (previous != null && !previous.equals(p.getName())) {
            recorder.usernameChange(p, previous);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onQuit(PlayerQuitEvent event) {
        recorder.session(event.getPlayer(), Action.LOGOUT);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onChat(AsyncChatEvent event) {
        if (!recorder.config().logChat) {
            return;
        }
        Player p = event.getPlayer();
        String message = PlainTextComponentSerializer.plainText().serialize(event.message());
        recorder.text(ActorRef.player(p.getName(), p.getUniqueId().toString()),
                p.getLocation(), Category.CHAT, message, "chat");
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        Player p = event.getPlayer();
        String command = event.getMessage();
        if (!recorder.config().commandLogged(command)) {
            return;
        }
        recorder.text(ActorRef.player(p.getName(), p.getUniqueId().toString()),
                p.getLocation(), Category.COMMAND, command, "command");
    }

    /** Seeds the username cache so a rename is detected on the first join after restart. */
    public void remember(UUID uuid, String name) {
        lastNames.put(uuid, name);
    }

    public int trackedNames() {
        return lastNames.size();
    }
}
