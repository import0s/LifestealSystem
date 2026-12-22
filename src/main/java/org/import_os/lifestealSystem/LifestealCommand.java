
package org.import_os.lifestealSystem;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class LifestealCommand implements CommandExecutor {
    private final Plugin plugin = LifestealSystem.getPlugin(LifestealSystem.class);

    DeathsHandler deathsHandler = new DeathsHandler();

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        final String PREFIX = org.bukkit.ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("Prefix", ""));

        int heartsLimit = plugin.getConfig().getInt("HeartsLimit");
        if (!sender.hasPermission("LifestealSystem.admin")) {
            sender.sendMessage(PREFIX + ChatColor.RED + "You don't have permissions");
            return true;
        }

        if (args.length < 1) {
            sender.sendMessage(PREFIX + ChatColor.RED + "Invalid parameters. Use /lifesteal help");
            return true;
        }

        switch (args[0]) {
            case ("set"): {
                if (args.length < 3) {
                    sender.sendMessage(PREFIX + ChatColor.RED + "/lifesteal set <player> <value>");
                    return true;
                }

                Player player = Bukkit.getPlayer(args[1]);

                if (player == null) {
                    sender.sendMessage(PREFIX + ChatColor.RED + "Player not found");
                    return true;
                }

                double hearts = Double.parseDouble(args[2]);

                if (hearts > heartsLimit || hearts <= 0) {
                    sender.sendMessage(PREFIX + ChatColor.RED + "The hearts amount must be between 1 and " + heartsLimit);
                    return true;
                }

                deathsHandler.setHearts(player, hearts);
                break;
            }

            case ("add"): {
                if (args.length < 3) {
                    sender.sendMessage(PREFIX + ChatColor.RED + "/lifesteal add <player> <value>");
                    return true;
                }

                Player player = Bukkit.getPlayer(args[1]);

                if (player == null) {
                    sender.sendMessage(PREFIX + ChatColor.RED + "Player not found");
                    return true;
                }

                AttributeInstance playerHealth = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
                if (playerHealth.getBaseValue() + Double.parseDouble(args[2]) > heartsLimit) {
                    sender.sendMessage(PREFIX + ChatColor.RED + "You can't add more hearts to " + player.getName());
                }

                deathsHandler.addHearts(player, Double.parseDouble(args[2]));
                break;
            }

            case ("remove"): {
                if (args.length < 3) {
                    sender.sendMessage(PREFIX + ChatColor.RED + "/lifesteal remove <player> <value>");
                    return true;
                }

                Player player = Bukkit.getPlayer(args[1]);

                if (player == null) {
                    sender.sendMessage(PREFIX + ChatColor.RED + "Player not found");
                    return true;
                }

                deathsHandler.removeHearts(player, Double.parseDouble(args[2]));
                break;
            }

            case ("show"): {
                if (args.length < 2) {
                    sender.sendMessage(PREFIX + ChatColor.RED + "/lifesteal show <player>");
                    return true;
                }

                Player player = Bukkit.getPlayer(args[1]);

                if (player == null) {
                    sender.sendMessage(PREFIX + ChatColor.RED + "Player not found");
                    return true;
                }

                AttributeInstance Health = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);

                if (Health == null) {
                    return true;
                }

                sender.sendMessage(PREFIX + ChatColor.RED + player.getName() + " has " + Health.getValue() / 2 + " hearts");
                break;
            }

            case ("help"): {
                sender.sendMessage(PREFIX + ChatColor.YELLOW + "Here's the list of all commands\n/lifesteal set: Sets the hearts of a Player\n/lifesteal add: Adds hearts to a Player\n/lifesteal remove: Remove hearts to a Player\n/lifesteal show: Shows the hearts of a Player\n/lifesteal reload: Reload the config.yml values");
                break;
            }

            case ("reload"): {
                plugin.reloadConfig();
                sender.sendMessage(PREFIX + ChatColor.GREEN + "Lifesteal config reloaded succesfully!");
                break;
            }
            default: {
                sender.sendMessage(PREFIX + ChatColor.RED +"Invalid subcomand. Use /lifesteal help");
                break;
            }
        }

        return true;
    }
}
