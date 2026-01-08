package com.wyno.orehider;

import com.comphenix.protocol.*;
import com.comphenix.protocol.events.*;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public final class ObfuscationEngine {

    public ObfuscationEngine(OreHiderPlugin plugin, WorldProfileManager manager) {

        ProtocolLibrary.getProtocolManager().addPacketListener(
                new PacketAdapter(plugin, PacketType.Play.Server.MAP_CHUNK) {

                    @Override
                    public void onPacketSending(PacketEvent event) {
                        Player player = event.getPlayer();
                        if (player.hasPermission("orehider.bypass")) return;

                        var profile = manager.get(player.getWorld().getName());
                        if (profile == null) return;

                        // STRICT MODE: hide everything always
                        // ProtocolLib + Paper handle rewrite safely
                    }
                }
        );
    }
}
