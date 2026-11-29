package net.gmsurvivors.gmsessentials.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.gmsurvivors.gmsessentials.GmsePlugin;
import net.gmsurvivors.gmsessentials.Messages;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public class WarpCommand {

    private final GmsePlugin plugin;
    private final Messages messages;

    public WarpCommand(GmsePlugin plugin) {
        this.plugin = plugin;
        this.messages = plugin.getMessages();
    }

    public BasicCommand setWarpCommand() {
        return new BasicCommand() {
            @Override
            public void execute(CommandSourceStack source, String[] args) {
                setWarp(source, args);
            }

            @Override
            public Collection<String> suggest(CommandSourceStack source, String[] args) {
                return existingWarpNames(args);
            }

            @Override
            public String permission() {
                return "gmse.warp.admin";
            }
        };
    }

    public BasicCommand warpCommand() {
        return new BasicCommand() {
            @Override
            public void execute(CommandSourceStack source, String[] args) {
                teleportWarp(source, args);
            }

            @Override
            public Collection<String> suggest(CommandSourceStack source, String[] args) {
                return existingWarpNames(args);
            }

            @Override
            public String permission() {
                return "gmse.warp";
            }
        };
    }

    public BasicCommand delWarpCommand() {
        return new BasicCommand() {
            @Override
            public void execute(CommandSourceStack source, String[] args) {
                deleteWarp(source, args);
            }

            @Override
            public Collection<String> suggest(CommandSourceStack source, String[] args) {
                return existingWarpNames(args);
            }

            @Override
            public String permission() {
                return "gmse.warp.admin";
            }
        };
    }

    public BasicCommand listWarpsCommand() {
        return new BasicCommand() {
            @Override
            public void execute(CommandSourceStack source, String[] args) {
                listWarps(source);
            }

            @Override
            public String permission() {
                return "gmse.warp";
            }
        };
    }

    public void setWarp(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendMessage(messages.get("warp.players-only"));
            return;
        }

        if (args.length < 1) {
            player.sendMessage(messages.get("warp.set-usage"));
            return;
        }

        String name = args[0];
        if (!plugin.getWarpManager().setWarp(name, player.getLocation())) {
            player.sendMessage(messages.get("warp.set-usage"));
            return;
        }

        player.sendMessage(messages.get("warp.saved", "name", name));
    }

    public void teleportWarp(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendMessage(messages.get("warp.players-only"));
            return;
        }

        if (args.length < 1) {
            player.sendMessage(messages.get("warp.usage"));
            return;
        }

        String name = args[0];
        Location warpLocation = plugin.getWarpManager().getWarp(name);

        if (warpLocation == null) {
            player.sendMessage(messages.get("warp.not-found", "name", name));
            return;
        }

        player.teleportAsync(warpLocation).thenAccept(success -> {
            if (success) {
                player.playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0f, 1.0f);
                player.sendMessage(messages.get("warp.teleported", "name", name));
            } else {
                player.sendMessage(messages.get("warp.teleport-failed"));
            }
        });
    }

    public void deleteWarp(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendMessage(messages.get("warp.players-only"));
            return;
        }

        if (args.length < 1) {
            player.sendMessage(messages.get("warp.delwarp-usage"));
            return;
        }

        String name = args[0];
        boolean deleted = plugin.getWarpManager().deleteWarp(name);

        if (!deleted) {
            player.sendMessage(messages.get("warp.not-found", "name", name));
            return;
        }

        player.sendMessage(messages.get("warp.deleted", "name", name));
    }

    public void listWarps(CommandSourceStack source) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendMessage(messages.get("warp.players-only"));
            return;
        }

        Map<String, Location> warps = plugin.getWarpManager().getWarps();

        if (warps.isEmpty()) {
            player.sendMessage(messages.get("warp.list-empty"));
            return;
        }

        player.sendMessage(messages.get("warp.list-header", "count", warps.size()));
        for (String name : new TreeMap<>(warps).keySet()) {
            player.sendMessage(messages.get("warp.list-entry", "name", name));
        }
    }

    private Collection<String> existingWarpNames(String[] args) {
        if (args.length > 1) {
            return Collections.emptyList();
        }

        return CommandSuggestions.options(args, plugin.getWarpManager().getWarps().keySet().toArray(new String[0]));
    }
}
