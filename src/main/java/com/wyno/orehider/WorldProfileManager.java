package com.wyno.orehider;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;

import java.util.*;

public final class WorldProfileManager {

    private final OreHiderPlugin plugin;
    private final Map<String, WorldProfile> profiles = new HashMap<>();

    public WorldProfileManager(OreHiderPlugin plugin) {
        this.plugin = plugin;
        load();
    }

    public void reload() {
        profiles.clear();
        load();
    }

    private void load() {
        for (World world : Bukkit.getWorlds()) {
            profiles.put(world.getName(),
                    new WorldProfile(
                            world.getMinHeight(),
                            world.getMaxHeight(),
                            Material.valueOf(plugin.getConfig().getString("defaults.replace-with")),
                            EnumSet.allOf(Material.class)
                    )
            );
        }
    }

    public WorldProfile get(String world) {
        return profiles.get(world);
    }

    public record WorldProfile(int minY, int maxY, Material replace, Set<Material> hidden) {}
}
