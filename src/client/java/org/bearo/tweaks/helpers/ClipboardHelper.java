package org.bearo.tweaks.helpers;

import io.github.imurx.arboard.Clipboard;
import io.github.imurx.arboard.ImageData;
import net.minecraft.client.texture.NativeImage;
import org.bearo.tweaks.BearosTweaks;
import org.bearo.tweaks.mixin.client.NativeImageInvoker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;

public class ClipboardHelper {
    private static final Logger LOGGER = LoggerFactory.getLogger(BearosTweaks.MOD_ID);
    private static Clipboard clipboard;

    public static void init() {
        if (clipboard != null) {
            LOGGER.warn("Clipboard already initialized");
            return;
        }

        clipboard = new Clipboard();
    }

    public static void copyScreenshot(NativeImage image) {
        NativeImageInvoker invoker = (NativeImageInvoker) (Object) image;
        int width = image.getWidth();
        int height = image.getHeight();
        byte[] rgbaBytes = new byte[width * height * 4];

        LOGGER.info("Converting image {}x{}", width, height);

        int index = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int abgr = invoker.invokeGetColor(x, y);

                rgbaBytes[index++] = (byte) (abgr & 0xFF);
                rgbaBytes[index++] = (byte) ((abgr >> 8) & 0xFF);
                rgbaBytes[index++] = (byte) ((abgr >> 16) & 0xFF);
                rgbaBytes[index++] = (byte) ((abgr >> 24) & 0xFF);
            }
        }

        LOGGER.info("Converted {} bytes", rgbaBytes.length);
        copyScreenshot(width, height, rgbaBytes);
    }

    public static void copyScreenshot(int width, int height, byte[] array) {
        try (ImageData data = new ImageData(width, height, array)) {
            clipboard.setImage(data);
        }
    }
}
