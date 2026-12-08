package com.comod;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class CrystalMixin {
    @Shadow private int itemUseCooldown;
    @Unique private EndCrystalEntity comod$attacked;
    @Unique private int comod$ticksLeft;

    @Inject(method = "doAttack", at = @At("HEAD"))
    private void comod$rememberAttack(CallbackInfoReturnable<Boolean> ci) {
        MinecraftClient client = (MinecraftClient) (Object) this;
        if (client.crosshairTarget instanceof EntityHitResult hit
                && hit.getEntity() instanceof EndCrystalEntity crystal) {
            comod$attacked = crystal;
            comod$ticksLeft = 10;
        }
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void comod$allowReplacement(CallbackInfo ci) {
        if (comod$attacked == null) return;
        MinecraftClient client = (MinecraftClient) (Object) this;
        if (client.world != comod$attacked.getEntityWorld() || client.player == null
                || client.currentScreen != null || comod$ticksLeft-- <= 0) {
            comod$attacked = null;
            return;
        }
        if (!comod$attacked.isRemoved()) return;
        var base = comod$attacked.getBlockPos().down();
        if (!client.options.useKey.isPressed()) {
            comod$attacked = null;
            return;
        }
        if (!(client.crosshairTarget instanceof BlockHitResult hit)
                || hit.getType() != HitResult.Type.BLOCK || !base.equals(hit.getBlockPos())) return;
        comod$attacked = null;
        var state = client.world.getBlockState(base);
        if ((state.isOf(Blocks.OBSIDIAN) || state.isOf(Blocks.BEDROCK))
                && client.world.isAir(base.up())
                && (client.player.getMainHandStack().isOf(Items.END_CRYSTAL)
                    || client.player.getOffHandStack().isOf(Items.END_CRYSTAL))) {
            itemUseCooldown = 0;
        }
    }
}
