package io.github.segdv.keyedbundles.client.mixin;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;

import org.spongepowered.asm.mixin.Mixin;
//? if <1.21.9 {
import org.spongepowered.asm.mixin.gen.Accessor;
//?}

@Mixin(KeyMapping.class)
public interface KeyMappingAccessor {
    //? if <1.21.9 {
    @Accessor("key")
    InputConstants.Key keyedbundles$getKey();

    @Accessor("clickCount")
    int keyedbundles$getClickCount();

    @Accessor("clickCount")
    void keyedbundles$setClickCount(int value);
    //?}
}
