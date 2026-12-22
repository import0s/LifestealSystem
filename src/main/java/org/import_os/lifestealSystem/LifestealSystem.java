package org.import_os.lifestealSystem;

import org.bukkit.plugin.java.JavaPlugin;
import java.util.Objects;

public final class LifestealSystem extends JavaPlugin {
    @Override
    public void onEnable() {
        // Plugin starts logic
        getLogger().info("ListealSystem Enabled!");
        saveDefaultConfig();

        Objects.requireNonNull(getCommand("lifesteal")).setExecutor(new LifestealCommand());
        Objects.requireNonNull(getCommand("lifesteal")).setTabCompleter(new CommandTab());
        getServer().getPluginManager().registerEvents(new  DeathsHandler(), this);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        getLogger().info("LifestealSystem Disabled");
    }
}
