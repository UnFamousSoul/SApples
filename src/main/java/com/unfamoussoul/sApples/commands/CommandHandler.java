package com.unfamoussoul.sApples.commands;

import com.unfamoussoul.sApples.SApples;
import com.unfamoussoul.sApples.commands.containers.*;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.registrar.ReloadableRegistrarEvent;
import org.jetbrains.annotations.NotNull;

public class CommandHandler {
    private final SApples plugin;

    public CommandHandler(SApples plugin) {
        this.plugin = plugin;
    }

    public void run(@NotNull ReloadableRegistrarEvent<@NotNull Commands> event) {
        Commands commands = event.registrar();

        new sapples(plugin, commands);
    }
}