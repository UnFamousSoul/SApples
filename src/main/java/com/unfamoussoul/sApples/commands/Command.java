package com.unfamoussoul.sApples.commands;

import com.mojang.brigadier.context.CommandContext;
import com.unfamoussoul.sApples.SApples;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.jetbrains.annotations.NotNull;

public abstract class Command {
    protected final SApples plugin;

    public Command(SApples plugin, Commands commands) {
        this.plugin = plugin;
        register(commands);
    }

    protected abstract void register(@NotNull Commands n);

    protected int send(CommandContext<CommandSourceStack> c, String s) {
        c.getSource().getSender().sendRichMessage(s);
        return 1;
    }
}
