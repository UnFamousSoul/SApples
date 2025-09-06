package com.unfamoussoul.sApples;

import com.unfamoussoul.sApples.commands.CommandHandler;
import com.unfamoussoul.sApples.config.Config;
import com.unfamoussoul.sApples.config.ConfigHandler;
import com.unfamoussoul.sApples.listeners.EventListener;
import io.papermc.paper.plugin.lifecycle.event.LifecycleEventManager;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public final class SApples extends JavaPlugin {
    private final ConfigHandler cfgH = new ConfigHandler(this, "config.yml");
    private Config cfg;

    @Override
    public void onEnable() {
        loadConfig();
        registerListeners();
        registerCommands();
    }

    public void loadConfig() {
        cfgH.setup();
        cfg = new Config(cfgH);
    }

    private void registerListeners() {
        PluginManager manager = getServer().getPluginManager();
        manager.registerEvents(new EventListener(this), this);
    }

    private void registerCommands() {
        LifecycleEventManager<@NotNull Plugin> manager = getLifecycleManager();
        CommandHandler ch = new CommandHandler(this);
        manager.registerEventHandler(LifecycleEvents.COMMANDS, ch::run);
    }

    public Config getCfg() {
        return cfg;
    }
}
