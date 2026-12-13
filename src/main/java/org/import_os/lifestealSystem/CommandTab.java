
package org.import_os.lifestealSystem;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CommandTab implements TabCompleter {

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {

        if (args.length == 1) {
            return Arrays.asList("set", "add", "remove", "show", "help", "reload");
        }

        if (args.length == 2) {
            List<String> TabPlayers = new ArrayList<>();
            for (Player player: Bukkit.getOnlinePlayers()) {
                TabPlayers.add(player.getName());
            }
            return TabPlayers;
        }

        return new ArrayList<>();
    }
}
