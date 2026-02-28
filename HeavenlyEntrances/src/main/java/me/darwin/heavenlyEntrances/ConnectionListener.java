package me.darwin.heavenlyEntrances;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class ConnectionListener implements Listener {

    private final HeavenlyEntrances plugin;

    public ConnectionListener(HeavenlyEntrances plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {

        if (plugin.shouldPlayEffect(event.getPlayer())) {

            plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                plugin.getAnimationManager().playJoinAnimation(event.getPlayer());
            }, 5L);
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {

        plugin.getAnimationManager().playQuitAnimation(event.getPlayer().getLocation());
    }
}