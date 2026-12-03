package dev.lumen.fadingdrops.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.lumen.fadingdrops.FadingDrops;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public class FadingDropsConfig {
    public int lifespanTicks = 6000;
    public boolean enabled = true;
    public int blinkSeconds = 20;

    public static FadingDropsConfig load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("fadingdrops.json");
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try {
            if (Files.exists(path)) {
                String text = Files.readString(path);
                FadingDropsConfig config = gson.fromJson(text, FadingDropsConfig.class);
                if (config != null) {
                    return config;
                }
            }
            FadingDropsConfig config = new FadingDropsConfig();
            Files.writeString(path, gson.toJson(config));
            return config;
        } catch (Exception e) {
            FadingDrops.LOGGER.warn("Fading Drops: не удалось прочитать настройки, беру стандартные", e);
        }
        return new FadingDropsConfig();
    }
}
