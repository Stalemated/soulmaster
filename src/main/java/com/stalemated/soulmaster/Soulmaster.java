package com.stalemated.soulmaster;

import com.stalemated.soulmaster.config.SoulmasterConfigRegistry;
import com.stalemated.soulmaster.effects.Effects;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Soulmaster implements ModInitializer {
	public static final String MOD_ID = "soulmaster";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		SoulmasterConfigRegistry.register();
		Effects.register();
		LOGGER.info("Soulmaster initialized!");
	}
}