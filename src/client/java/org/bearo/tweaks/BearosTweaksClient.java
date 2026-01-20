package org.bearo.tweaks;

import net.fabricmc.api.ClientModInitializer;
import org.bearo.tweaks.helpers.ClipboardHelper;

public class BearosTweaksClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClipboardHelper.init();
	}
}