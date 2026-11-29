package net.gmsurvivors.gmsessentials;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerRespawnEvent;

/**
 * Applies the optional join/respawn teleport settings from config.yml.
 */
public class SpawnListener implements Listener {

    private final GmsePlugin plugin;

    public SpawnListener(GmsePlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (!plugin.getConfig().getBoolean("spawn.teleport-on-join", false)) {
            return;
        }

        Location spawn = plugin.getSpawnManager().getSpawn();
        if (spawn == null) {
            return;
        }

        Player player = event.getPlayer();
        player.teleportAsync(spawn);
    }

    @EventHandler
    public void onPlayerRespawn(PlayerRespawnEvent event) {
        if (!plugin.getConfig().getBoolean("spawn.teleport-on-respawn", false)) {
            return;
        }

        Location spawn = plugin.getSpawnManager().getSpawn();
        if (spawn == null) {
            return;
        }

        event.setRespawnLocation(spawn);
    }
}
