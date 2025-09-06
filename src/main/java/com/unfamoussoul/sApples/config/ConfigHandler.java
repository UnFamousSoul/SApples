package com.unfamoussoul.sApples.config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class ConfigHandler {
    private final JavaPlugin plugin;
    private final Logger logger;
    private final String filename;

    private FileConfiguration config;
    private File configFile;

    public ConfigHandler(JavaPlugin plugin, String filename) {
        this.plugin = plugin;
        logger = plugin.getLogger();
        this.filename = filename;
    }

    private void printStackTrace(Exception e) {
        logger.severe(Arrays.stream(e.getStackTrace()).map(p -> p + "\n").collect(Collectors.joining()));
    }

    private void create_folder(File file) {
        if (file.exists()) return;
        if (file.mkdir()) return;
        logger.warning("Не удалось создать папку плагина!");
    }

    private void create_config() {
        if (configFile.exists()) return;

        try (InputStream in = plugin.getResource(filename)) {

            if (in == null) {
                if (configFile.createNewFile()) return;
                logger.severe("Не удалось создать конфигурационный файл " + filename + "!");
                return;
            }
            Files.copy(in, configFile.toPath());
            logger.info("Конфигурационный файл " + filename + " создан!");

        } catch (IOException e) {
            logger.severe("Не удалось создать конфигурационный файл " + filename + "!");
            printStackTrace(e);
        }
    }

    public void setup() {
        File file = plugin.getDataFolder();
        create_folder(file);

        configFile = new File(file, filename);
        create_config();

        reload();
    }

    public FileConfiguration get() {
        if (config == null) reload();
        return config;
    }

    public void reload() {
        config = YamlConfiguration.loadConfiguration(configFile);

        InputStream defConfigStream = plugin.getResource(filename);
        if (defConfigStream != null) {
            YamlConfiguration defConfig = YamlConfiguration.loadConfiguration(new InputStreamReader(defConfigStream));
            config.setDefaults(defConfig);
        }
    }

    public void save() {
        try {
            get().save(configFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Не удалось сохранить конфигурационный файл " + filename + "!");
            printStackTrace(e);
        }
    }
}
