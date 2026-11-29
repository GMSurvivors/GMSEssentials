package net.gmsurvivors.gmsessentials;

import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

/**
 * Stores the server spawn point in a dedicated spawn.yml file instead of config.yml.
 * The spawn is global and can be used by every player.
 */
public class SpawnManager {

    private static final String SPAWN_FILE = "spawn.yml";
    private static final String SPAWN_PATH = "spawn";

    private final GmsePlugin plugin;
    private final File spawnFile;
    private FileConfiguration spawnConfig;

    public SpawnManager(GmsePlugin plugin) {
        this.plugin = plugin;
        this.spawnFile = new File(plugin.getDataFolder(), SPAWN_FILE);
        reload();
    }

    public Location getSpawn() {
        return spawnConfig.getLocation(SPAWN_PATH);
    }

    public boolean hasSpawn() {
        return getSpawn() != null;
    }

    public void setSpawn(Location location) {
        spawnConfig.set(SPAWN_PATH, location);
        save();
    }

    public void reload() {
        if (!spawnFile.exists()) {
            plugin.saveResource(SPAWN_FILE, false);
        }

        spawnConfig = YamlConfiguration.loadConfiguration(spawnFile);
    }

    public void save() {
        try {
            spawnConfig.save(spawnFile);
        } catch (IOException e) {
            plugin.getConsoleLogger().severe("Could not save " + SPAWN_FILE, e);
        }
    }
}
