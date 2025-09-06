package com.unfamoussoul.sApples.config;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.ArrayList;
import java.util.List;

public final class Config {

    private final Component name;
    private final List<Component> description = new ArrayList<>();
    private final String player;

    public final String usage = """
            SApples 1.0 by UnFamousSoul
            
            /sapples reload - перезагрузка плагина.
            """;
    public final String reloaded = "<green>Успешно перезагружено!";

    public Config(ConfigHandler config) {
        FileConfiguration cfg = config.get();

        String str_name = cfg.getString("name", "");

        MiniMessage mm = MiniMessage.builder().build();
        name = mm.deserialize("<white><!i>" + str_name);
        for (String line : cfg.getStringList("description")) {
            description.add(mm.deserialize("<white><!i>" + line));
        }
        player = cfg.getString("player", "");
    }

    public Component getName() {
        return name;
    }

    public List<Component> getDescription() {
        return description;
    }

    public String getPlayer() {
        return player;
    }
}
