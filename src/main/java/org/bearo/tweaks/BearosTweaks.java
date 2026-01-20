package org.bearo.tweaks;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BearosTweaks implements ModInitializer {
	public static final String MOD_ID = "bearos-tweaks";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		Configs.init();
		LOGGER.info("Hello Fabric world!");
	}
}