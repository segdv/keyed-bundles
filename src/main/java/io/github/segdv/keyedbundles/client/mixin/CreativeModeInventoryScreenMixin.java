package io.github.segdv.keyedbundles.client.mixin;

import io.github.segdv.keyedbundles.client.Keybinds;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;

//? if >=1.21.9 {
/*import net.minecraft.client.input.KeyEvent;
*///?}

//? if >=26.4 {
/*import net.minecraft.client.gui.components.inventory.SlotWidget;
*///?} else {
import net.minecraft.world.inventory.Slot;
import net.minecraft.client.gui.ItemSlotMouseAction;
//?}

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeModeInventoryScreenMixin {
    @Shadow
    private boolean ignoreTextInput;

    //? if >=1.21.9 {
    /*@Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void keyedBundles$cycleBundleItem(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (Keybinds.nextItem != null && Keybinds.nextItem.matches(event)) {
            keyedBundles$scroll(-1.0, cir);
        } else if (Keybinds.previousItem != null && Keybinds.previousItem.matches(event)) {
            keyedBundles$scroll(1.0, cir);
        }
    }
    *///?} else {
    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void keyedBundles$cycleBundleItem(int keyCode, int scanCode, int modifiers,
            CallbackInfoReturnable<Boolean> cir) {
        if (Keybinds.nextItem != null && Keybinds.nextItem.matches(keyCode, scanCode)) {
            keyedBundles$scroll(-1.0, cir);
        } else if (Keybinds.previousItem != null && Keybinds.previousItem.matches(keyCode, scanCode)) {
            keyedBundles$scroll(1.0, cir);
        }
    }
    //?}

    private void keyedBundles$scroll(double scroll, CallbackInfoReturnable<Boolean> cir) {
        //? if >=26.4 {
        /*SlotWidget hovered = ((AbstractContainerScreenAccessor) this).keyedbundles$getHoveredSlot();
        if (hovered == null || !hovered.slot().hasItem()) {
            return;
        }
        if (hovered.mouseScrolled(0.0, 0.0, 0.0, scroll)) {
            this.ignoreTextInput = true;
            cir.setReturnValue(true);
        }
        *///?} else {
        AbstractContainerScreenAccessor acc = (AbstractContainerScreenAccessor) this;
        Slot hovered = acc.keyedbundles$getHoveredSlot();
        if (hovered == null || !hovered.hasItem()) {
            return;
        }
        for (ItemSlotMouseAction action : acc.keyedbundles$getItemSlotMouseActions()) {
            if (action.matches(hovered) && action.onMouseScrolled(0.0, scroll, hovered.index, hovered.getItem())) {
                this.ignoreTextInput = true;
                cir.setReturnValue(true);
                return;
            }
        }
        //?}
    }
}
