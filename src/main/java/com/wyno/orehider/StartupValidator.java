package com.wyno.orehider;

import org.bukkit.Bukkit;

public final class StartupValidator {

    public static void validate(OreHiderPlugin plugin) {

        if (!Bukkit.getPluginManager().isPluginEnabled("ProtocolLib")) {
            plugin.getLogger().severe("ProtocolLib missing! Disabling OreHider.");
            Bukkit.getPluginManager().disablePlugin(plugin);
            return;
        }

        plugin.getLogger().info("ProtocolLib detected.");
        plugin.getLogger().info("Paper detected: " + Bukkit.getName());
        plugin.getLogger().warning("Ensure Paper Anti-Xray is enabled (engine-mode: 2).");
    }
}
