package com.wztwzt.ae2_qof.mixin.ae;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.wztwzt.ae2_qof.merged.ContainerMergedTerminal;
import com.wztwzt.ae2_qof.merged.GuiMergedTerminal;

import appeng.client.gui.implementations.GuiInterfaceTerminal;
import appeng.container.implementations.ContainerInterfaceTerminal;

@Mixin(value = GuiInterfaceTerminal.class, remap = false)
public abstract class MixinGuiMergedTerminalLayout {

    // AE2 1104 casts to the native container for the toolbox and upgrade panel.
    // AE2 1095 has no such casts. Leave the actual container in place for slots and packets.
    @Definition(id = "NativeTerminal", type = ContainerInterfaceTerminal.class)
    @Expression("(NativeTerminal) ?")
    @WrapOperation(
        method = { "updateLayout", "repositionSlots", "drawFG", "drawBG", "enableSpaceClicking",
            "func_146984_a", "func_146983_a", "handleMouseClick", "checkHotbarKeys" },
        at = @At("MIXINEXTRAS:EXPRESSION"),
        require = 0)
    private ContainerInterfaceTerminal ae2qol$layoutContainer(Object container,
        Operation<ContainerInterfaceTerminal> original) {
        if (container instanceof ContainerMergedTerminal && (Object) this instanceof GuiMergedTerminal gui) {
            return original.call(gui.getInterfaceLayoutContainer());
        }
        return original.call(container);
    }
}
