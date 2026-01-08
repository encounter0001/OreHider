package com.wyno.orehider;

import com.wyno.orehider.command.OreHiderCommand;
import com.wyno.orehider.discord.DiscordNotifier;
import org.bukkit.plugin.java.JavaPlugin;

public final class OreHiderPlugin extends JavaPlugin {

    private static OreHiderPlugin instance;
    private WorldProfileManager worldManager;
    private ObfuscationEngine engine;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        StartupValidator.validate(this);

        worldManager = new WorldProfileManager(this);
        engine = new ObfuscationEngine(this, worldManager);

        getCommand("orehider").setExecutor(new OreHiderCommand(this));

        DiscordNotifier.init(this);

        getLogger().info("OreHider Enterprise Edition enabled | Dev: Wyno");
    }

    public void reloadPlugin() {
        reloadConfig();
        worldManager.reload();
        DiscordNotifier.reload(this);
    }

    public static OreHiderPlugin get() {
        return instance;
    }
}
