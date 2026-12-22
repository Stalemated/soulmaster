package com.stalemated.soulmaster;

import com.stalemated.soulmaster.config.Config;
import com.stalemated.soulmaster.effects.Effects;
import net.fabricmc.api.ModInitializer;
import net.tinyconfig.ConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Soulmaster implements ModInitializer {
	public static final String MOD_ID = "soulmaster";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static ConfigManager<Config> config = new ConfigManager<>
            ("soulmaster", new Config())
			.builder()
			.setDirectory(MOD_ID)
			.sanitize(true)
			.build();


	@Override
	public void onInitialize() {
		config.refresh();

		Effects.register();
		config.save();
		LOGGER.info("Soulmaster initialized!");
	}
}