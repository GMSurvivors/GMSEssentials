package net.gmsurvivors.gmsessentials;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.PrintWriter;
import java.io.StringWriter;

/**
 * Logger for every message GMSEssentials writes to the server console.
 *
 * <p>Each message is prefixed with {@code [GMSEssentials]}, using dark gray for the
 * brackets and gold for the plugin name. The message itself is white. Colors are
 * applied as Adventure components so they render correctly on Paper's console.</p>
 */
public final class ConsoleLogger {

    private static final Component PREFIX = Component.text()
            .append(Component.text("[", NamedTextColor.DARK_GRAY))
            .append(Component.text("GMSEssentials", NamedTextColor.GOLD))
            .append(Component.text("]", NamedTextColor.DARK_GRAY))
            .append(Component.space())
            .build();

    private final JavaPlugin plugin;

    public ConsoleLogger(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    /** Logs a normal informational message. */
    public void info(String message) {
        log(message);
    }

    /** Logs a warning message. */
    public void warning(String message) {
        log(message);
    }

    /** Logs an error message. */
    public void severe(String message) {
        log(message);
    }

    /** Logs an error message together with the stack trace of the given exception. */
    public void severe(String message, Throwable throwable) {
        log(message + '\n' + stackTrace(throwable));
    }

    private void log(String message) {
        plugin.getServer().getConsoleSender().sendMessage(
                PREFIX.append(Component.text(message, NamedTextColor.WHITE)));
    }

    private static String stackTrace(Throwable throwable) {
        StringWriter result = new StringWriter();
        throwable.printStackTrace(new PrintWriter(result));
        return result.toString();
    }
}
