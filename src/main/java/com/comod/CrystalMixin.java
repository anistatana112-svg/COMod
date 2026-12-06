package com.comod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Removes the vanilla right-click repeat delay for end crystals only. */
@Mixin(MinecraftClient.class)
public abstract class CrystalMixin {
    @Shadow private int itemUseCooldown;
    @Shadow public ClientPlayerEntity player;

    @Inject(method = "tick", at = @At("HEAD"))
    private void comod$resetBeforeInput(CallbackInfo ci) {
        if (comod$holdingCrystal()) {
            itemUseCooldown = 0;
        }
    }

    @Inject(method = "doItemUse", at = @At("RETURN"))
    private void comod$resetAfterUse(CallbackInfo ci) {
        if (comod$holdingCrystal()) {
            itemUseCooldown = 0;
        }
    }

    @Unique
    private boolean comod$holdingCrystal() {
        return player != null && (
            player.getMainHandStack().isOf(Items.END_CRYSTAL)
            || (player.getMainHandStack().isEmpty()
                && player.getOffHandStack().isOf(Items.END_CRYSTAL))
        );
    }
}
