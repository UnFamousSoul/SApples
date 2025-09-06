package com.unfamoussoul.sApples.commands.containers;

import com.unfamoussoul.sApples.SApples;
import com.unfamoussoul.sApples.commands.Command;
import io.papermc.paper.command.brigadier.Commands;
import org.jetbrains.annotations.NotNull;

public class sapples extends Command {

    public sapples(SApples plugin, Commands commands) {
        super(plugin, commands);
    }

    @Override
    protected void register(@NotNull Commands n) {
        n.register(Commands.literal("sapples")
                .executes(c -> send(c, plugin.getCfg().usage))
                .then(Commands.literal("reload")
                        .requires(stack -> stack.getSender().hasPermission("sapples.reload"))
                        .executes(c -> {
                            plugin.loadConfig();
                            return send(c, plugin.getCfg().reloaded);
                        })
                )
                .build()
        );
    }
}
