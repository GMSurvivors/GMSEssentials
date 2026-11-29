package net.gmsurvivors.gmsessentials;

import net.gmsurvivors.gmsessentials.commands.BackCommand;
import net.gmsurvivors.gmsessentials.commands.EchestCommand;
import net.gmsurvivors.gmsessentials.commands.EconomyCommands;
import net.gmsurvivors.gmsessentials.commands.FlyCommand;
import net.gmsurvivors.gmsessentials.commands.GamemodeCommand;
import net.gmsurvivors.gmsessentials.commands.GmseCommand;
import net.gmsurvivors.gmsessentials.commands.HomeCommand;
import net.gmsurvivors.gmsessentials.commands.InvseeCommand;
import net.gmsurvivors.gmsessentials.commands.SizeCommand;
import net.gmsurvivors.gmsessentials.commands.SpawnCommand;
import net.gmsurvivors.gmsessentials.commands.TPASystem;
import net.gmsurvivors.gmsessentials.commands.UtilityCommands;
import net.gmsurvivors.gmsessentials.commands.WarpCommand;
import net.gmsurvivors.gmsessentials.commands.WorkbenchCommand;
import org.bukkit.GameMode;
import org.bukkit.plugin.java.JavaPlugin;

public class GmsePlugin extends JavaPlugin {

    private final ConsoleLogger consoleLogger = new ConsoleLogger(this);

    private HomeManager homeManager;
    private WarpManager warpManager;
    private SpawnManager spawnManager;
    private Messages messages;
    private EconomyManager economyManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        homeManager = new HomeManager(this);
        warpManager = new WarpManager(this);
        spawnManager = new SpawnManager(this);
        messages = new Messages(this);
        economyManager = new EconomyManager(this);

        // Commands are registered with Paper's Brigadier API instead of plugin.yml.
        registerCommand("size", "Change a player's scale attribute.", new SizeCommand(this));

        registerCommand("gms", "Shortcut for Survival mode.", new GamemodeCommand(this, GameMode.SURVIVAL, "Survival"));
        registerCommand("gmc", "Shortcut for Creative mode.", new GamemodeCommand(this, GameMode.CREATIVE, "Creative"));
        registerCommand("gma", "Shortcut for Adventure mode.", new GamemodeCommand(this, GameMode.ADVENTURE, "Adventure"));
        registerCommand("gmsp", "Shortcut for Spectator mode.", new GamemodeCommand(this, GameMode.SPECTATOR, "Spectator"));

        HomeCommand homeCommand = new HomeCommand(this);
        registerCommand("sethome", "Sets a home location.", homeCommand.setHomeCommand());
        registerCommand("home", "Teleports you to a home location.", homeCommand.homeCommand());
        registerCommand("delhome", "Deletes a home location.", homeCommand.delHomeCommand());
        registerCommand("homes", "Lists your saved home locations.", homeCommand.listHomesCommand());

        WarpCommand warpCommand = new WarpCommand(this);
        registerCommand("warp", "Teleports you to a global warp.", warpCommand.warpCommand());
        registerCommand("warps", "Lists all global warps.", warpCommand.listWarpsCommand());
        registerCommand("setwarp", "Creates a global warp at your location.", warpCommand.setWarpCommand());
        registerCommand("delwarp", "Deletes a global warp.", warpCommand.delWarpCommand());

        SpawnCommand spawnCommand = new SpawnCommand(this);
        registerCommand("spawn", "Teleports you to the server spawn.", spawnCommand.spawnCommand());
        registerCommand("setspawn", "Sets the server spawn point.", spawnCommand.setSpawnCommand());
        getServer().getPluginManager().registerEvents(new SpawnListener(this), this);

        InvseeCommand invseeCommand = new InvseeCommand(this);
        registerCommand("invsee", "Inspect and manage another player's inventory.", invseeCommand);
        getServer().getPluginManager().registerEvents(invseeCommand, this);

        registerCommand("fly", "Toggle fly ability for yourself or another player.", new FlyCommand(this));

        registerCommand("echest", "Open your own ender chest.", new EchestCommand(this));

        registerCommand("workbench", "Open a portable crafting table.", new WorkbenchCommand(this));

        UtilityCommands utilityCommands = new UtilityCommands(this);
        registerCommand("heal", "Restore a player's health.", utilityCommands.healCommand());
        registerCommand("feed", "Restore a player's hunger.", utilityCommands.feedCommand());
        registerCommand("repair", "Repair a held item, another player's item, or all items.", utilityCommands.repairCommand());
        registerCommand("hat", "Equip your held item as your helmet.", utilityCommands.hatCommand());

        BackCommand backCommand = new BackCommand(this);
        registerCommand("back", "Teleports you to your last death location.", backCommand);
        getServer().getPluginManager().registerEvents(backCommand, this);

        registerCommand("gmse", "GMSEssentials management command.", new GmseCommand(this));

        TPASystem tpaSystem = new TPASystem(this);
        registerCommand("tpa", "Request to teleport to another player.", tpaSystem.command(TPASystem.Action.TPA));
        registerCommand("tpahere", "Request that another player teleports to you.", tpaSystem.command(TPASystem.Action.TPAHERE));
        registerCommand("tpaccept", "Accept a pending teleport request.", tpaSystem.command(TPASystem.Action.ACCEPT));
        registerCommand("tpacancel", "Cancel a pending teleport request.", tpaSystem.command(TPASystem.Action.CANCEL));
        registerCommand("tpdeny", "Deny a pending teleport request.", tpaSystem.command(TPASystem.Action.DENY));

        EconomyCommands economyCommands = new EconomyCommands(this);
        registerCommand("balance", "Check your or another player's balance.", economyCommands.balanceCommand());
        registerCommand("bal", "Check your or another player's balance.", economyCommands.balanceCommand());
        registerCommand("pay", "Pay another player.", economyCommands.payCommand());
        registerCommand("eco", "Give, take, or set a player's balance.", economyCommands.ecoCommand());

        consoleLogger.info("GMSEssentials has been enabled!");
    }

    @Override
    public void onDisable() {
        if (homeManager != null) {
            homeManager.save();
        }
        if (warpManager != null) {
            warpManager.save();
        }
        if (spawnManager != null) {
            spawnManager.save();
        }
        if (economyManager != null) {
            economyManager.save();
        }
        consoleLogger.info("GMSEssentials has been disabled!");
    }

    public ConsoleLogger getConsoleLogger() {
        return consoleLogger;
    }

    public HomeManager getHomeManager() {
        return homeManager;
    }

    public WarpManager getWarpManager() {
        return warpManager;
    }

    public SpawnManager getSpawnManager() {
        return spawnManager;
    }

    public Messages getMessages() {
        return messages;
    }

    public EconomyManager getEconomyManager() {
        return economyManager;
    }
}
