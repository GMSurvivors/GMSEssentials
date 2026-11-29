package net.gmsurvivors.gmsessentials.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.gmsurvivors.gmsessentials.GmsePlugin;
import net.gmsurvivors.gmsessentials.Messages;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class SpawnCommand {

    private final GmsePlugin plugin;
    private final Messages messages;

    public SpawnCommand(GmsePlugin plugin) {
        this.plugin = plugin;
        this.messages = plugin.getMessages();
    }

    public BasicCommand spawnCommand() {
        return new BasicCommand() {
            @Override
            public void execute(CommandSourceStack source, String[] args) {
                teleportSpawn(source);
            }

            @Override
            public String permission() {
                return "gmse.spawn";
            }
        };
    }

    public BasicCommand setSpawnCommand() {
        return new BasicCommand() {
            @Override
            public void execute(CommandSourceStack source, String[] args) {
                setSpawn(source);
            }

            @Override
            public String permission() {
                return "gmse.spawn.admin";
            }
        };
    }

    public void teleportSpawn(CommandSourceStack source) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendMessage(messages.get("spawn.players-only"));
            return;
        }

        Location spawn = plugin.getSpawnManager().getSpawn();
        if (spawn == null) {
            player.sendMessage(messages.get("spawn.not-set"));
            return;
        }

        player.teleportAsync(spawn).thenAccept(success -> {
            if (success) {
                player.playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.0f);
                player.sendMessage(messages.get("spawn.teleported"));
            } else {
                player.sendMessage(messages.get("spawn.teleport-failed"));
            }
        });
    }

    public void setSpawn(CommandSourceStack source) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendMessage(messages.get("spawn.players-only"));
            return;
        }

        plugin.getSpawnManager().setSpawn(player.getLocation());
        player.sendMessage(messages.get("spawn.saved"));
    }
}
