package io.github.segdv.keyedbundles.client.mixin;

import java.util.List;

import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
//? if >=26.4 {
/*import org.spongepowered.asm.mixin.gen.Invoker;
import net.minecraft.client.gui.components.inventory.SlotWidget;
*///?}

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {
    //? if >=26.4 {
    /*@Invoker("getHoveredSlot")
    SlotWidget keyedbundles$getHoveredSlot();
    *///?} else {
    @Accessor("hoveredSlot")
    Slot keyedbundles$getHoveredSlot();

    @Accessor("itemSlotMouseActions")
    List<ItemSlotMouseAction> keyedbundles$getItemSlotMouseActions();
    //?}
}
