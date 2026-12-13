package org.import_os.lifestealSystem;

import org.bukkit.BanList;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.Plugin;

import java.util.Date;
import java.util.Objects;

public class DeathsHandler implements Listener {
    private final Plugin plugin = LifestealSystem.getPlugin(LifestealSystem.class);

    public void setHearts(Player player, double hearts) {
        AttributeInstance playerHealth = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (playerHealth != null && hearts >= 0) {
            playerHealth.setBaseValue(hearts * 2);
        }
    }

    public void addHearts(Player player, double hearts) {
        int heartsLimit = plugin.getConfig().getInt("HeartsLimit");
        AttributeInstance playerHealth = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);

        if (playerHealth == null || hearts <= 0) {
            return;
        }

        double currentHealth = playerHealth.getBaseValue();

        if (currentHealth >= heartsLimit * 2) {
            return;
        }

        double addedHealth = hearts * 2;

        if (currentHealth + addedHealth > heartsLimit * 2) {
            addedHealth = (heartsLimit * 2) - currentHealth;
        }

        playerHealth.setBaseValue(currentHealth + addedHealth);
    }

    public void removeHearts(Player player, double hearts) {
        final String PREFIX = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("Prefix", ""));
        AttributeInstance playerHealth = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);

        if (playerHealth == null || hearts <= 0) {
            return;
        }

        double currentHealth = playerHealth.getBaseValue();
        double removedHealth = hearts * 2;

        if (currentHealth - removedHealth <= 0) {
            String hours = plugin.getConfig().getString("BanDuration");
            Date expiration;

            if (Objects.equals(hours, "Forever")) {
                expiration = null;
            } else {
                expiration = new Date(System.currentTimeMillis() + Integer.parseInt(hours) * 3600000L);
            }

            String banMessage = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("BanMessage", ""));

            Bukkit.getBanList(BanList.Type.PROFILE).addBan(player.getName(), banMessage, expiration, "CONSOLE");

            playerHealth.setBaseValue(1);
            player.kickPlayer(banMessage);
            return;
        }

        playerHealth.setBaseValue(currentHealth - removedHealth);
    }

    @EventHandler
    public void onPlayerKilled(PlayerDeathEvent event) {
        final String PREFIX = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("Prefix", ""));

        Player victim = event.getEntity();
        Player killer = victim.getKiller();

        if (killer != null) {
            addHearts(killer, 1);
            removeHearts(victim, 1);

            String killermsg = plugin.getConfig().getString("KillerMessage", "");
            String victimmsg = plugin.getConfig().getString("DeathByPlayerMessage", "");

            killer.sendMessage(PREFIX + ChatColor.translateAlternateColorCodes('&', killermsg.replace("%player%", victim.getName())));
            victim.sendMessage(PREFIX + ChatColor.translateAlternateColorCodes('&', victimmsg.replace("%player%", killer.getName())));

        } else {
            removeHearts(victim, 1);

            String msg = plugin.getConfig().getString("DeathMessage", "");

            victim.sendMessage(PREFIX + ChatColor.translateAlternateColorCodes('&', msg));
        }
    }
}