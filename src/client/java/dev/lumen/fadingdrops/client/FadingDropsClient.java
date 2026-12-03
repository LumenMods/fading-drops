package dev.lumen.fadingdrops.client;

import dev.lumen.fadingdrops.FadingDrops;
import net.fabricmc.api.ClientModInitializer;

public class FadingDropsClient implements ClientModInitializer {
	public static FadingDropsConfig CONFIG;
	@Override
	public void onInitializeClient() {
		CONFIG = FadingDropsConfig.load();
		FadingDrops.LOGGER.info("FadingDrops успешно загружен.");
	}
}