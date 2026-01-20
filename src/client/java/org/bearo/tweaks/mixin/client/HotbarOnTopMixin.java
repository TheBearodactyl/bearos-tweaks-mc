package org.bearo.tweaks.mixin.client;

import net.minecraft.client.gui.DrawContext;
import org.bearo.tweaks.Configs;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(InGameHud.class)
public class HotbarOnTopMixin {
    @ModifyVariable(method = "renderHotbar", at = @At("STORE"), ordinal = 0)
    private int modifyHotbarY(int y) {
        if (Configs.tweaksConfig.hotbarOnTop) {
            return 10;
        }

        return y;
    }

    @ModifyVariable(method = "renderHotbarItem", at = @At(value = "LOAD", ordinal = 0), ordinal = 1, argsOnly = true)
    private int modifyHotbarItemY(int y, DrawContext context, int x, int originalY, RenderTickCounter tickCounter, PlayerEntity player) {
        if (Configs.tweaksConfig.hotbarOnTop) {
            int screenHeight = context.getScaledWindowHeight();
            int bottomPosition = screenHeight - 22;
            int offset = originalY - bottomPosition;
            return 10 + offset;
        }

        return y;
    }
}
