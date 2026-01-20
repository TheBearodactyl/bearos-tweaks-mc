package org.bearo.tweaks;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;

public class Configs {
    public static TweaksConfig tweaksConfig = ConfigApiJava.registerAndLoadConfig(TweaksConfig::new);

    public static void init() {}
}
