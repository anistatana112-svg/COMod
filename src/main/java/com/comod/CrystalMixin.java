package com.comod;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Original experimental mixin from COMod 0.1.0.
 *
 * WARNING: Uses intermediary names and reflection. This code has not been
 * validated against a real Minecraft 1.21.11/Fabric development environment.
 */
@Mixin(targets = "net.minecraft.class_310", remap = false)
public abstract class CrystalMixin {
    @Shadow(remap = false) private int field_1752;

    @Inject(method = "method_1583()V", at = @At("RETURN"), remap = false, require = 0)
    private void comod$fastUse(CallbackInfo ci) {
        try {
            Object player = getClass().getField("field_1724").get(this);
            if (player == null) return;
            for (String hand : new String[]{"method_6047", "method_6079"}) {
                Object stack = player.getClass().getMethod(hand).invoke(player);
                Object item = stack.getClass().getMethod("method_7909").invoke(stack);
                if (String.valueOf(item).contains("end_crystal")) {
                    field_1752 = 0;
                    return;
                }
            }
        } catch (ReflectiveOperationException ignored) {
            // Experimental implementation: no change when reflective lookup fails.
        }
    }
}
