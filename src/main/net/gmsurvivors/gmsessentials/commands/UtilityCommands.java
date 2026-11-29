package net.gmsurvivors.gmsessentials.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.gmsurvivors.gmsessentials.GmsePlugin;
import net.gmsurvivors.gmsessentials.Messages;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Collection;
import java.util.Collections;
import java.util.stream.Stream;

/**
 * Small administrative player utilities: /heal, /feed, /repair and /hat.
 */
public class UtilityCommands {

    private final Messages messages;

    public UtilityCommands(GmsePlugin plugin) {
        this.messages = plugin.getMessages();
    }

    public BasicCommand healCommand() {
        return new BasicCommand() {
            @Override
            public void execute(CommandSourceStack source, String[] args) {
                heal(source.getSender(), args);
            }

            @Override
            public Collection<String> suggest(CommandSourceStack source, String[] args) {
                return playerSuggestions(args);
            }

            @Override
            public String permission() {
                return "gmse.admin";
            }
        };
    }

    public BasicCommand feedCommand() {
        return new BasicCommand() {
            @Override
            public void execute(CommandSourceStack source, String[] args) {
                feed(source.getSender(), args);
            }

            @Override
            public Collection<String> suggest(CommandSourceStack source, String[] args) {
                return playerSuggestions(args);
            }

            @Override
            public String permission() {
                return "gmse.admin";
            }
        };
    }

    public BasicCommand repairCommand() {
        return new BasicCommand() {
            @Override
            public void execute(CommandSourceStack source, String[] args) {
                repair(source.getSender(), args);
            }

            @Override
            public Collection<String> suggest(CommandSourceStack source, String[] args) {
                if (args.length > 1) {
                    return Collections.emptyList();
                }

                String[] options = Stream.concat(
                        Stream.of("all"),
                        Bukkit.getOnlinePlayers().stream().map(Player::getName)
                ).toArray(String[]::new);
                return CommandSuggestions.options(args, options);
            }

            @Override
            public String permission() {
                return "gmse.admin";
            }
        };
    }

    public BasicCommand hatCommand() {
        return new BasicCommand() {
            @Override
            public void execute(CommandSourceStack source, String[] args) {
                hat(source.getSender());
            }

            @Override
            public String permission() {
                return "gmse.admin";
            }
        };
    }

    private void heal(CommandSender sender, String[] args) {
        Player target = resolveTarget(sender, args);
        if (target == null) {
            return;
        }

        target.setHealth(target.getMaxHealth());

        if (sender.equals(target)) {
            sender.sendMessage(messages.get("heal.self"));
        } else {
            sender.sendMessage(messages.get("heal.other", "player", target.getName()));
            target.sendMessage(messages.get("heal.received", "player", sender.getName()));
        }
    }

    private void feed(CommandSender sender, String[] args) {
        Player target = resolveTarget(sender, args);
        if (target == null) {
            return;
        }

        target.setFoodLevel(20);
        target.setSaturation(10);
        target.setExhaustion(0f);

        if (sender.equals(target)) {
            sender.sendMessage(messages.get("feed.self"));
        } else {
            sender.sendMessage(messages.get("feed.other", "player", target.getName()));
            target.sendMessage(messages.get("feed.received", "player", sender.getName()));
        }
    }

    private void repair(CommandSender sender, String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("all")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(messages.get("generic.console-must-specify-player"));
                return;
            }

            int repaired = 0;
            for (ItemStack item : player.getInventory().getContents()) {
                if (repairItem(item)) {
                    repaired++;
                }
            }

            if (repaired == 0) {
                player.sendMessage(messages.get("repair.all-nothing"));
            } else {
                player.sendMessage(messages.get("repair.all", "count", repaired));
            }
            return;
        }

        Player target = resolveTarget(sender, args);
        if (target == null) {
            return;
        }

        if (!repairItem(target.getInventory().getItemInMainHand())) {
            if (sender.equals(target)) {
                sender.sendMessage(messages.get("repair.nothing"));
            } else {
                sender.sendMessage(messages.get("repair.nothing-other", "player", target.getName()));
            }
            return;
        }

        if (sender.equals(target)) {
            sender.sendMessage(messages.get("repair.self"));
        } else {
            sender.sendMessage(messages.get("repair.other", "player", target.getName()));
            target.sendMessage(messages.get("repair.received", "player", sender.getName()));
        }
    }

    private void hat(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(messages.get("hat.players-only"));
            return;
        }

        ItemStack held = player.getInventory().getItemInMainHand();
        if (held.getType().isAir()) {
            player.sendMessage(messages.get("hat.empty"));
            return;
        }

        ItemStack helmet = player.getInventory().getHelmet();
        player.getInventory().setHelmet(held);
        player.getInventory().setItemInMainHand(helmet == null ? new ItemStack(Material.AIR) : helmet);
        player.sendMessage(messages.get("hat.swapped"));
    }

    private Player resolveTarget(CommandSender sender, String[] args) {
        if (args.length == 0) {
            if (sender instanceof Player player) {
                return player;
            }
            sender.sendMessage(messages.get("generic.console-must-specify-player"));
            return null;
        }

        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null) {
            sender.sendMessage(messages.get("generic.player-not-found"));
        }
        return target;
    }

    private boolean repairItem(ItemStack item) {
        if (item == null || item.getType().isAir()) {
            return false;
        }

        ItemMeta meta = item.getItemMeta();
        if (!(meta instanceof Damageable damageable) || damageable.getDamage() == 0) {
            return false;
        }

        damageable.setDamage(0);
        item.setItemMeta(meta);
        return true;
    }

    private Collection<String> playerSuggestions(String[] args) {
        if (args.length <= 1) {
            return CommandSuggestions.players(args);
        }
        return Collections.emptyList();
    }
}
