package com.unfamoussoul.sApples.listeners;

import com.unfamoussoul.sApples.SApples;
import com.unfamoussoul.sApples.config.Config;
import com.unfamoussoul.sApples.items.Apple;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.ItemStack;

public final class EventListener implements Listener {
    private final SApples plugin;

    public EventListener(SApples plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    private void itemDrop(PlayerDropItemEvent event) {
        Player player = event.getPlayer();
        ItemStack item = event.getItemDrop().getItemStack();
        Config cfg = plugin.getCfg();

        if (item.getType() != Material.APPLE) return;
        if (!player.getName().equalsIgnoreCase(cfg.getPlayer())) return;

        ItemStack i = new Apple((byte) item.getAmount(), cfg).getItem();

        event.getItemDrop().setItemStack(i);
    }
}
