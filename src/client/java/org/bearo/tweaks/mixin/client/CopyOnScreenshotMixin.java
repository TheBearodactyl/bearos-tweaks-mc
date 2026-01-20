package org.bearo.tweaks.mixin.client;


import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.text.Text;
import org.bearo.tweaks.Configs;
import org.bearo.tweaks.helpers.ClipboardHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;
import java.util.function.Consumer;

@Mixin(ScreenshotRecorder.class)
public abstract class CopyOnScreenshotMixin {
    @Unique
    private static NativeImage fbToNi(Framebuffer framebuffer) {
        return ScreenshotRecorder.takeScreenshot(framebuffer);
    }

    @Inject(at = @At("HEAD"), method = "saveScreenshotInner", cancellable = true)
    private static void copyScreenshot(File gameDirectory, String fileName, Framebuffer framebuffer, Consumer<Text> messageReceiver, CallbackInfo ci) {
        var copyOnScreenshot = Configs.tweaksConfig.copyOnScreenshot.copyOnScreenshot;
        var saveScreenshot = Configs.tweaksConfig.copyOnScreenshot.saveScreenshot;
        var msgOnCopy = Configs.tweaksConfig.copyOnScreenshot.msgOnCopy;

        if (!copyOnScreenshot) return;

        try {
            var img = fbToNi(framebuffer);
            ClipboardHelper.copyScreenshot(img);

            if (!saveScreenshot || msgOnCopy) {
                messageReceiver.accept(Text.of("Successfully copied screenshot!"));
            }
        } catch (Exception ex) {
            messageReceiver.accept(Text.of("Failed to copy screenshot"));
        } finally {
            if (!saveScreenshot) {
                ci.cancel();
            }
        }
    }
}