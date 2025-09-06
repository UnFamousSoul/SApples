package com.unfamoussoul.sApples.items;

import com.unfamoussoul.sApples.config.Config;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public final class Apple {
    private final ItemStack item = new ItemStack(Material.APPLE);
    private final Config cfg;

    public Apple(byte amount, Config cfg) {
        this.cfg = cfg;
        item.setAmount(amount);
        setColoring();
    }

    private void setColoring() {
        ItemMeta meta = item.getItemMeta();

        meta.customName(cfg.getName());
        meta.lore(cfg.getDescription());

        item.setItemMeta(meta);
    }

    public ItemStack getItem() {
        return item;
    }
}
