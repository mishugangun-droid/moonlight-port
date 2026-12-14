package dev.moonlight.client;

import dev.moonlight.client.module.ClientModule;
import dev.moonlight.client.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class ClientConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("moonlight.properties");
    private ClientConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties props = new Properties();
        try (Reader reader = Files.newBufferedReader(FILE)) {
            props.load(reader);
            for (ClientModule module : ModuleManager.all()) {
                module.setEnabled(Boolean.parseBoolean(props.getProperty("module." + module.name(), Boolean.toString(module.enabled()))));
            }
        } catch (IOException e) {
            System.err.println("[Moonlight] Config load failed: " + e.getMessage());
        }
    }

    public static void save() {
        Properties props = new Properties();
        for (ClientModule module : ModuleManager.all()) props.setProperty("module." + module.name(), Boolean.toString(module.enabled()));
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) { props.store(writer, "Moonlight Client settings"); }
        } catch (IOException e) {
            System.err.println("[Moonlight] Config save failed: " + e.getMessage());
        }
    }
}
