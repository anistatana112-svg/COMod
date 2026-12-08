package com.comod;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Shortens held-use repeats only when aiming at a crystal base. */
@Mixin(MinecraftClient.class)
public abstract class CrystalMixin {
    @Unique
    private static final boolean comod$fastRepeat = Boolean.getBoolean("comod.fastRepeat");

    @Shadow private int itemUseCooldown;
    @Shadow public ClientPlayerEntity player;

    @Inject(method = "doItemUse", at = @At("RETURN"))
    private void comod$paceRepeat(CallbackInfo ci) {
        if (!comod$fastRepeat) return;
        MinecraftClient client = (MinecraftClient) (Object) this;
        if (!comod$holdingCrystal() || client.world == null
                || !(client.crosshairTarget instanceof BlockHitResult hit)
                || hit.getType() != HitResult.Type.BLOCK) {
            return;
        }
        var pos = hit.getBlockPos();
        var base = client.world.getBlockState(pos);
        if ((base.isOf(Blocks.OBSIDIAN) || base.isOf(Blocks.BEDROCK))
                && client.world.isAir(pos.up())) {
            itemUseCooldown = Math.min(itemUseCooldown, 2);
        }
    }

    @Unique
    private boolean comod$holdingCrystal() {
        return player != null && (
            player.getMainHandStack().isOf(Items.END_CRYSTAL)
            || player.getOffHandStack().isOf(Items.END_CRYSTAL)
        );
    }
}
