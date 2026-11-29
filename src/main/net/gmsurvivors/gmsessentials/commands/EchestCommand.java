package net.gmsurvivors.gmsessentials.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.gmsurvivors.gmsessentials.GmsePlugin;
import net.gmsurvivors.gmsessentials.Messages;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.Collections;

public class EchestCommand implements BasicCommand {

    private final Messages messages;

    public EchestCommand(GmsePlugin plugin) {
        this.messages = plugin.getMessages();
    }

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        CommandSender sender = source.getSender();

        if (args.length == 0) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(messages.get("generic.players-only"));
                return;
            }
            player.openInventory(player.getEnderChest());
            return;
        }

        if (!sender.hasPermission("gmse.admin")) {
            sender.sendMessage(messages.get("generic.no-permission"));
            return;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage(messages.get("generic.players-only"));
            return;
        }

        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null) {
            sender.sendMessage(messages.get("generic.player-not-found"));
            return;
        }

        player.openInventory(target.getEnderChest());
        player.sendMessage(messages.get("echest.open-other", "player", target.getName()));
    }

    @Override
    public Collection<String> suggest(CommandSourceStack source, String[] args) {
        if (args.length <= 1 && source.getSender().hasPermission("gmse.admin")) {
            return CommandSuggestions.players(args);
        }
        return Collections.emptyList();
    }

    @Override
    public String permission() {
        return "gmse.echest";
    }
}
