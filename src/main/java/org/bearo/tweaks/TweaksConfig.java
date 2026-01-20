package org.bearo.tweaks;

import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.config.ConfigSection;
import net.minecraft.util.Identifier;

public class TweaksConfig extends Config {
    public TweaksConfig() {
        super(Identifier.of(BearosTweaks.MOD_ID, "tweaks_config"));
    }

    public boolean healOnSleep = false;
    public boolean disableDurability = false;
    public boolean hotbarOnTop = false;

    public ScreenshotSection copyOnScreenshot = new ScreenshotSection();

    public static class ScreenshotSection extends ConfigSection {
        public boolean copyOnScreenshot = true;
        public boolean saveScreenshot = true;
        public boolean msgOnCopy = true;
    }
}
