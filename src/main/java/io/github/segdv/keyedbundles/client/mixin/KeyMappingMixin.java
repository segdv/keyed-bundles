package io.github.segdv.keyedbundles.client.mixin;

import net.minecraft.client.KeyMapping;

import org.spongepowered.asm.mixin.Mixin;
//? if <1.21.9 {
import java.util.Map;

import com.mojang.blaze3d.platform.InputConstants;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//?}

@Mixin(KeyMapping.class)
public class KeyMappingMixin {
    //? if <1.21.9 {
    @Shadow
    @Final
    private static Map<String, KeyMapping> ALL;

    @Inject(method = "click", at = @At("HEAD"), cancellable = true)
    private static void keyedbundles$clickAll(InputConstants.Key key, CallbackInfo ci) {
        for (KeyMapping mapping : ALL.values()) {
            if (((KeyMappingAccessor) mapping).keyedbundles$getKey().equals(key)) {
                ((KeyMappingAccessor) mapping).keyedbundles$setClickCount(
                        ((KeyMappingAccessor) mapping).keyedbundles$getClickCount() + 1);
            }
        }
        ci.cancel();
    }

    @Inject(method = "set", at = @At("HEAD"), cancellable = true)
    private static void keyedbundles$setAll(InputConstants.Key key, boolean down, CallbackInfo ci) {
        for (KeyMapping mapping : ALL.values()) {
            if (((KeyMappingAccessor) mapping).keyedbundles$getKey().equals(key)) {
                mapping.setDown(down);
            }
        }
        ci.cancel();
    }
    //?}
}
