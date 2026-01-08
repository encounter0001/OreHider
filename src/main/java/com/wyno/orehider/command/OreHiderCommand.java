package com.wyno.orehider.command;

import com.wyno.orehider.OreHiderPlugin;
import org.bukkit.command.*;

public class OreHiderCommand implements CommandExecutor {

    private final OreHiderPlugin plugin;

    public OreHiderCommand(OreHiderPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!sender.hasPermission("orehider.admin")) {
            sender.sendMessage("§cNo permission.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage("§eOreHider Enterprise Edition");
            sender.sendMessage("§7/orehider reload");
            sender.sendMessage("§7/orehider status");
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            plugin.reloadPlugin();
            sender.sendMessage("§aOreHider reloaded.");
        }

        if (args[0].equalsIgnoreCase("status")) {
            sender.sendMessage("§aOreHider active | Dev: Wyno");
        }

        return true;
    }
}
