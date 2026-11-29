package net.gmsurvivors.gmsessentials;

import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Stores global warps in a dedicated warps.yml file instead of the main config.yml.
 * Unlike homes, warps are shared by every player and are keyed by a lowercase name.
 */
public class WarpManager {

    private static final String WARPS_FILE = "warps.yml";

    private final GmsePlugin plugin;
    private final File warpsFile;
    private FileConfiguration warpsConfig;

    public WarpManager(GmsePlugin plugin) {
        this.plugin = plugin;
        this.warpsFile = new File(plugin.getDataFolder(), WARPS_FILE);
        reload();
    }

    public Location getWarp(String name) {
        return warpsConfig.getLocation(name.toLowerCase());
    }

    /**
     * Returns an unmodifiable map of every global warp, keyed by its stored name.
     */
    public Map<String, Location> getWarps() {
        Map<String, Location> warps = new LinkedHashMap<>();
        for (String name : warpsConfig.getKeys(false)) {
            Location location = warpsConfig.getLocation(name);
            if (location != null) {
                warps.put(name, location);
            }
        }

        return Collections.unmodifiableMap(warps);
    }

    public boolean hasWarp(String name) {
        return getWarp(name) != null;
    }

    /**
     * Creates or replaces a global warp. Returns false when the name is blank.
     */
    public boolean setWarp(String name, Location location) {
        if (name == null || name.isBlank()) {
            return false;
        }

        warpsConfig.set(name.toLowerCase(), location);
        save();
        return true;
    }

    /**
     * Deletes a global warp. Returns false if no warp existed under that name.
     */
    public boolean deleteWarp(String name) {
        String key = name.toLowerCase();
        if (!hasWarp(key)) {
            return false;
        }

        warpsConfig.set(key, null);
        save();
        return true;
    }

    public void reload() {
        if (!warpsFile.exists()) {
            plugin.saveResource(WARPS_FILE, false);
        }

        warpsConfig = YamlConfiguration.loadConfiguration(warpsFile);
    }

    public void save() {
        try {
            warpsConfig.save(warpsFile);
        } catch (IOException e) {
            plugin.getConsoleLogger().severe("Could not save " + WARPS_FILE, e);
        }
    }
}
