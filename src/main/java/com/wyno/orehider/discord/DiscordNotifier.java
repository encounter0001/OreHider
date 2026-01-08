package com.wyno.orehider.discord;

import com.wyno.orehider.OreHiderPlugin;

import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public final class DiscordNotifier {

    private static boolean enabled;
    private static String webhook;

    public static void init(OreHiderPlugin plugin) {
        reload(plugin);
        if (enabled) send("🟢 **OreHider started successfully**");
    }

    public static void reload(OreHiderPlugin plugin) {
        enabled = plugin.getConfig().getBoolean("discord.enabled");
        webhook = plugin.getConfig().getString("discord.webhook-url");
        if (webhook == null || webhook.isEmpty()) enabled = false;
    }

    public static void send(String message) {
        if (!enabled) return;
        try {
            HttpURLConnection con = (HttpURLConnection) new URL(webhook).openConnection();
            con.setRequestMethod("POST");
            con.setDoOutput(true);
            con.setRequestProperty("Content-Type", "application/json");
            con.getOutputStream().write(
                    ("{\"content\":\"" + message + "\"}")
                            .getBytes(StandardCharsets.UTF_8)
            );
            con.getInputStream().close();
        } catch (Exception ignored) {}
    }
}
