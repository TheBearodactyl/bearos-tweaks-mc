package org.bearo.tweaks.mixin;

import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.bearo.tweaks.Configs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerEntity.class)
public abstract class HealOnSleepMixin {
    @Inject(method = "wakeUp", at = @At("TAIL"))
    private void healOnSleep$onWakeUpAfterFullSleep(boolean skipSleepTimer, boolean updateSleepingPlayers, CallbackInfo ci) {
        boolean configHealOnSleep = Configs.tweaksConfig.healOnSleep;

        if (!skipSleepTimer && configHealOnSleep) {
            ServerPlayerEntity player = (ServerPlayerEntity)(Object)this;
            ServerWorld world = player.getServerWorld();
            long timeOfDay = world.getTimeOfDay() % 24000;

            if (timeOfDay < 12500) {
                player.setHealth(player.getMaxHealth());
            }
        }
    }
}
