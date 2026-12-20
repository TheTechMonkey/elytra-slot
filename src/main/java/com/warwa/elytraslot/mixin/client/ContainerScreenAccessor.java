package com.warwa.elytraslot.mixin.client;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** 26.4 port: reads the GUI position that hasClickedOutside no longer passes in. */
@Mixin(AbstractContainerScreen.class)
public interface ContainerScreenAccessor {
    @Accessor("leftPos")
    int elytraslot$getLeftPos();

    @Accessor("topPos")
    int elytraslot$getTopPos();
}
