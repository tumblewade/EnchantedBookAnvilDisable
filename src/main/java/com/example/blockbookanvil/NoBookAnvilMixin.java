package com.example.blockbookanvil;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilScreenHandler.class)
public abstract class NoBookAnvilMixin {
    @Shadow private Property levelCost;

    @Inject(method = "updateResult", at = @At("TAIL"))
    private void blockBooks(CallbackInfo ci) {
        AnvilScreenHandler handler = (AnvilScreenHandler)(Object)this;

        ItemStack left = handler.getSlot(0).getStack();
        ItemStack right = handler.getSlot(1).getStack();

        if (isBook(left) || isBook(right)) {
            handler.getSlot(2).setStack(ItemStack.EMPTY);
            levelCost.set(0);
        }
    }

    private boolean isBook(ItemStack stack) {
        return stack.getItem() == Items.ENCHANTED_BOOK;
    }
}