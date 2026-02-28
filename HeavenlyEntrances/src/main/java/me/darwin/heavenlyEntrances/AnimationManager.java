package me.darwin.heavenlyEntrances;

import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.Random;

public class AnimationManager {

    private final HeavenlyEntrances plugin;
    private final Random random = new Random();

    public AnimationManager(HeavenlyEntrances plugin) {
        this.plugin = plugin;
    }


    public void playJoinAnimation(Player player) {
        final Location center = player.getLocation().add(0, 1, 0);
        player.setInvisible(true);

        new BukkitRunnable() {
            double radius = 5.0;
            double rotation = 0;
            int ticks = 0;

            @Override
            public void run() {
                if (!player.isOnline() || ticks > 10) {
                    this.cancel();
                    playImpact(player, center);
                    return;
                }


                for (int arm = 0; arm < 2; arm++) {
                    double armOffset = arm * Math.PI;

                    for (int i = 0; i < 8; i++) {
                        double dist = (i / 8.0) * radius;

                        double angle = dist * 1.5 + rotation + armOffset;

                        double x = dist * Math.cos(angle);
                        double z = dist * Math.sin(angle);
                        Location pLoc = center.clone().add(x, 0, z);


                        Particle.DustTransition transition = new Particle.DustTransition(Color.fromRGB(180, 50, 255), Color.WHITE, 1.5f);
                        player.getWorld().spawnParticle(Particle.DUST_COLOR_TRANSITION, pLoc, 1, 0, 0, 0, 0, transition);
                    }
                }


                player.getWorld().spawnParticle(Particle.PORTAL, center, 5, 0.5, 0.5, 0.5, 1);

                radius -= 0.5;
                rotation += 0.8;
                ticks++;

                if (ticks % 2 == 0) {
                    player.getWorld().playSound(center, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0.8f, 0.5f + (ticks * 0.1f));
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void playImpact(Player player, Location loc) {
        player.setInvisible(false);


        loc.getWorld().spawnParticle(Particle.FLASH, loc, 2);
        loc.getWorld().spawnParticle(Particle.EXPLOSION_EMITTER, loc, 1);
        loc.getWorld().spawnParticle(Particle.SONIC_BOOM, loc, 1);


        for (int i = 0; i < 360; i += 15) {
            double angle = Math.toRadians(i);
            Vector v = new Vector(Math.cos(angle), 0, Math.sin(angle)).multiply(0.8);
            loc.getWorld().spawnParticle(Particle.WITCH, loc.clone().add(0, 0.5, 0), 0, v.getX(), 0, v.getZ(), 0.5);
        }

        loc.getWorld().playSound(loc, Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 0.8f);
        loc.getWorld().playSound(loc, Sound.BLOCK_END_PORTAL_SPAWN, 0.7f, 1.2f);
    }


    public void playQuitAnimation(Location location) {
        final Location origin = location.clone().add(0, 1, 0);


        origin.getWorld().spawnParticle(Particle.FIREWORK, origin, 50, 0.3, 0.3, 0.3, 0.2);
        origin.getWorld().playSound(origin, Sound.ENTITY_FIREWORK_ROCKET_TWINKLE, 1.0f, 0.5f);

        new BukkitRunnable() {
            int time = 20;
            Vector wind = new Vector(0.1, 0.05, 0.05);

            @Override
            public void run() {
                if (time <= 0) {
                    this.cancel();
                    return;
                }


                origin.getWorld().spawnParticle(Particle.END_ROD, origin, 2, 0.5, 0.5, 0.5, 0.02);


                origin.add(wind);
                time--;
            }
        }.runTaskTimer(plugin, 1L, 1L);
    }
}