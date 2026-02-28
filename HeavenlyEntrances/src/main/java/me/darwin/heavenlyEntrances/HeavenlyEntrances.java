package me.darwin.heavenlyEntrances;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class HeavenlyEntrances extends JavaPlugin {

   
    private final Set<UUID> disabledPlayers = new HashSet<>();
    private AnimationManager animationManager;

    @Override
    public void onEnable() {

        this.animationManager = new AnimationManager(this);


        getServer().getPluginManager().registerEvents(new ConnectionListener(this), this);

        getLogger().info("Heavenly Entrances activado correctamente.");
    }

    @Override
    public void onDisable() {

        disabledPlayers.clear();
        getLogger().info("Heavenly Entrances desactivado.");
    }


    public boolean shouldPlayEffect(Player player) {

        return player.hasPermission("heavenlyentrances.use") && !disabledPlayers.contains(player.getUniqueId());
    }


    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (command.getName().equalsIgnoreCase("heavenlytoggle")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(ChatColor.RED + "Este comando solo es para jugadores.");
                return true;
            }

            UUID uuid = player.getUniqueId();
            if (disabledPlayers.contains(uuid)) {
                disabledPlayers.remove(uuid);
                player.sendMessage(ChatColor.GREEN + "[Heavenly] ¡Efectos activados!");
            } else {
                disabledPlayers.add(uuid);
                player.sendMessage(ChatColor.RED + "[Heavenly] Efectos desactivados.");
            }
            return true;
        }
        return false;
    }

    public AnimationManager getAnimationManager() {
        return animationManager;
    }
}