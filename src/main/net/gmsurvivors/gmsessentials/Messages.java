package net.gmsurvivors.gmsessentials;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Loads every player-facing message from config.yml (under the "messages" section),
 * falling back to a built-in default if the key is missing. Supports '&' color codes
 * and simple {placeholder} substitution. Command output can optionally be prefixed
 * with the text configured under "prefix", which uses MiniMessage tags for colors.
 */
public class Messages {

    private static final LegacyComponentSerializer LEGACY_AMPERSAND = LegacyComponentSerializer.legacyAmpersand();
    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();
    private static final String DEFAULT_PREFIX = "<dark_gray>[</dark_gray><gold>GMSEssentials</gold><dark_gray>]</dark_gray>";

    private final GmsePlugin plugin;
    private final Map<String, String> defaults = new LinkedHashMap<>();

    public Messages(GmsePlugin plugin) {
        this.plugin = plugin;
        registerDefaults();
    }

    private void registerDefaults() {
        // Generic
        defaults.put("generic.players-only", "&cOnly players can use this command.");
        defaults.put("generic.console-must-specify-player", "&cConsole must specify a player.");
        defaults.put("generic.player-not-found", "&cPlayer not found.");
        defaults.put("generic.invalid-number", "&cInvalid number format.");
        defaults.put("generic.no-permission", "&cYou do not have permission to do that.");

        // Gamemode
        defaults.put("gamemode.set-other", "Set {player}'s gamemode to {mode}.");
        defaults.put("gamemode.set-self", "Your game mode was updated to {mode}.");

        // Size
        defaults.put("size.usage", "&cUsage: /size [player] <scale> OR /size <scale>");
        defaults.put("size.console-usage", "&cConsole must specify a player: /size <player> <scale>");
        defaults.put("size.unsupported", "&cScale attribute is not supported on this entity.");
        defaults.put("size.set-other", "Set {player}'s scale to {scale}");
        defaults.put("size.set-self", "Your scale was set to {scale}");

        // Fly
        defaults.put("fly.enabled-other", "Fly enabled for {player}.");
        defaults.put("fly.disabled-other", "Fly disabled for {player}.");
        defaults.put("fly.enabled-self", "Your fly ability was enabled.");
        defaults.put("fly.disabled-self", "Your fly ability was disabled.");

        // Home
        defaults.put("home.players-only", "&cOnly players can use home commands.");
        defaults.put("home.saved", "Home '{name}' saved successfully.");
        defaults.put("home.not-set", "&cYou have not set a home yet! Use /sethome.");
        defaults.put("home.not-found", "&cYou have no home named '{name}'.");
        defaults.put("home.max-reached", "&cYou have reached the maximum of {max} homes. Delete one with /delhome <name> first.");
        defaults.put("home.teleported", "Teleported to home '{name}'.");
        defaults.put("home.teleport-failed", "&cCould not teleport you to that home.");
        defaults.put("home.deleted", "Deleted home '{name}'.");
        defaults.put("home.delhome-usage", "&cUsage: /delhome <name>");
        defaults.put("home.list-empty", "&cYou have no homes set. Use /sethome [name] to create one.");
        defaults.put("home.list-header", "Your homes ({count}/{max}):");
        defaults.put("home.list-entry", " - {name}");

        // Warp
        defaults.put("warp.players-only", "&cOnly players can use warp commands.");
        defaults.put("warp.usage", "&cUsage: /warp <name>");
        defaults.put("warp.set-usage", "&cUsage: /setwarp <name>");
        defaults.put("warp.delwarp-usage", "&cUsage: /delwarp <name>");
        defaults.put("warp.saved", "Warp '{name}' saved successfully.");
        defaults.put("warp.not-found", "&cThere is no warp named '{name}'.");
        defaults.put("warp.teleported", "Teleported to warp '{name}'.");
        defaults.put("warp.teleport-failed", "&cCould not teleport you to that warp.");
        defaults.put("warp.deleted", "Deleted warp '{name}'.");
        defaults.put("warp.list-empty", "&cThere are no warps set. Use /setwarp <name> to create one.");
        defaults.put("warp.list-header", "Warps ({count}):");
        defaults.put("warp.list-entry", " - {name}");

        // Spawn
        defaults.put("spawn.players-only", "&cOnly players can use spawn commands.");
        defaults.put("spawn.not-set", "&cNo spawn point has been set. Use /setspawn.");
        defaults.put("spawn.saved", "Spawn point set to your current location.");
        defaults.put("spawn.teleported", "Teleported to spawn.");
        defaults.put("spawn.teleport-failed", "&cCould not teleport you to spawn.");

        // Heal
        defaults.put("heal.self", "Your health was restored.");
        defaults.put("heal.other", "Restored {player}'s health.");
        defaults.put("heal.received", "{player} restored your health.");

        // Feed
        defaults.put("feed.self", "Your hunger was restored.");
        defaults.put("feed.other", "Fed {player}.");
        defaults.put("feed.received", "{player} fed you.");

        // Repair
        defaults.put("repair.self", "Repaired the item in your hand.");
        defaults.put("repair.all", "Repaired {count} item(s) in your inventory.");
        defaults.put("repair.all-nothing", "&cYou have no damaged items to repair.");
        defaults.put("repair.nothing", "&cYou are not holding a repairable item.");
        defaults.put("repair.nothing-other", "&c{player} is not holding a repairable item.");
        defaults.put("repair.other", "Repaired the item in {player}'s hand.");
        defaults.put("repair.received", "{player} repaired the item in your hand.");

        // Hat
        defaults.put("hat.players-only", "&cOnly players can use /hat.");
        defaults.put("hat.empty", "&cYou must hold an item to use /hat.");
        defaults.put("hat.swapped", "Equipped the held item as your helmet.");

        // Echest
        defaults.put("echest.open-other", "Opened {player}'s ender chest.");

        // Back / death
        defaults.put("back.death-message", "You died at {coords}. Type /back to teleport to your death coordinates.");
        defaults.put("back.no-death-location", "&cYou have no death location to teleport to.");
        defaults.put("back.teleported", "Teleported to your death location.");
        defaults.put("back.teleport-failed", "&cCould not teleport you to your death location.");

        // TPA system
        defaults.put("tpa.usage", "Usage: /{command} <player>");
        defaults.put("tpa.self-request", "&cYou cannot send a teleport request to yourself.");
        defaults.put("tpa.sent", "Teleport request sent to {player}.");
        defaults.put("tpa.received-tpa", "{player} has requested to teleport to you. Type /tpaccept or /tpacancel.");
        defaults.put("tpa.received-tpahere", "{player} has requested that you teleport to them. Type /tpaccept or /tpacancel.");
        defaults.put("tpa.expired-requester", "Your teleport request to {player} has expired.");
        defaults.put("tpa.expired-target", "The teleport request from {player} has expired.");
        defaults.put("tpa.none-pending", "&cYou have no pending teleport requests.");
        defaults.put("tpa.player-offline", "&cThat player is no longer online.");
        defaults.put("tpa.accepted-target", "Teleport request accepted.");
        defaults.put("tpa.accepted-requester", "{player} accepted your teleport request.");
        defaults.put("tpa.cancelled-target", "Teleport request cancelled.");
        defaults.put("tpa.cancelled-requester", "{player} cancelled your teleport request.");
        defaults.put("tpa.denied-target", "Teleport request denied.");
        defaults.put("tpa.denied-requester", "{player} denied your teleport request.");

        // /gmse
        defaults.put("gmse.usage", "Usage: /gmse reload");
        defaults.put("gmse.reloaded", "GMSEssentials configuration reloaded.");

        // /balance, /pay, /eco
        defaults.put("economy.disabled", "&cEconomy features are not currently enabled on this server.");
        defaults.put("economy.balance-self", "Your balance: {amount}");
        defaults.put("economy.balance-other", "{player}'s balance: {amount}");
        defaults.put("economy.pay-usage", "&cUsage: /pay <player> <amount>");
        defaults.put("economy.pay-invalid-amount", "&cEnter a valid, positive amount.");
        defaults.put("economy.pay-self", "&cYou cannot pay yourself.");
        defaults.put("economy.pay-insufficient-funds", "&cYou don't have enough money to send {amount}.");
        defaults.put("economy.pay-sent", "You paid {player} {amount}.");
        defaults.put("economy.pay-received", "{player} paid you {amount}.");
        defaults.put("economy.eco-usage", "&cUsage: /eco <give|take|set> <player> <amount>");
        defaults.put("economy.eco-invalid-amount", "&cEnter a valid, non-negative amount.");
        defaults.put("economy.eco-given", "Gave {player} {amount}. New balance: {balance}");
        defaults.put("economy.eco-taken", "Took {amount} from {player}. New balance: {balance}");
        defaults.put("economy.eco-set", "Set {player}'s balance to {amount}.");

        // Invsee
        defaults.put("invsee.players-only", "&cOnly players can use /invsee.");
        defaults.put("invsee.usage", "&cUsage: /invsee <player>");
        defaults.put("invsee.cannot-invsee-self", "&cYou cannot invsee yourself.");
        defaults.put("invsee.target-logged-off", "&cTarget player logged off.");
    }

    /**
     * Resolves a message by key, applying {placeholder} substitutions, and returns
     * it as a ready-to-send Component, including the configured prefix when enabled.
     * Falls back to the built-in default if the key is absent from config.yml.
     */
    public Component get(String key, Object... placeholders) {
        String raw = plugin.getConfig().getString("messages." + key, defaults.get(key));
        if (raw == null) {
            raw = "";
        }

        for (int i = 0; i + 1 < placeholders.length; i += 2) {
            String placeholderKey = String.valueOf(placeholders[i]);
            String value = String.valueOf(placeholders[i + 1]);

            // Money amounts are always highlighted green, regardless of the rest of
            // the message's color, then reset so any trailing text isn't affected.
            if (placeholderKey.equals("amount") || placeholderKey.equals("balance")) {
                value = "&a" + value + "&r";
            }

            raw = raw.replace("{" + placeholderKey + "}", value);
        }

        Component message = LEGACY_AMPERSAND.deserialize(raw);
        Component prefix = prefix();
        return prefix == null ? message : prefix.append(Component.space()).append(message);
    }

    /**
     * Builds the prefix from config.yml using MiniMessage, which is how colors such
     * as dark gray brackets and gold text are expressed. Returns null when the
     * prefix is disabled or empty.
     */
    private Component prefix() {
        if (!plugin.getConfig().getBoolean("prefix.enabled", true)) {
            return null;
        }

        String text = plugin.getConfig().getString("prefix.text", DEFAULT_PREFIX);
        if (text == null || text.isBlank()) {
            return null;
        }

        try {
            return MINI_MESSAGE.deserialize(text);
        } catch (RuntimeException e) {
            // Malformed user input should never stop a command from responding.
            return Component.text(text);
        }
    }

    /**
     * Returns every default key/value pair, used to populate config.yml documentation
     * and for reference. Not used at runtime.
     */
    public Map<String, String> getDefaults() {
        return defaults;
    }
}
