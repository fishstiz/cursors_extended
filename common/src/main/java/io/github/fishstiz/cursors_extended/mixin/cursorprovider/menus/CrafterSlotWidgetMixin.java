package io.github.fishstiz.cursors_extended.mixin.cursorprovider.menus;

import io.github.fishstiz.cursors_extended.CursorsExtended;
import io.github.fishstiz.cursors_extended.cursor.CursorTypesExt;
import io.github.fishstiz.cursors_extended.util.CursorTypeUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.CrafterSlotWidget;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CrafterSlotWidget.class)
public abstract class CrafterSlotWidgetMixin extends SlotWidgetMixin {
    protected CrafterSlotWidgetMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Inject(method = "extractWidgetRenderState", at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/inventory/CrafterSlotWidget;handleCursor(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V",
            shift = At.Shift.AFTER
    ))
    private void requestShiftCursor(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (isHovered()
            && isActive()
            && CursorsExtended.CONFIG.isLegacyMode()
            && cursors_extended$canPressItemStack()
            && CursorTypeUtil.canShift()) {
            graphics.requestCursor(CursorTypesExt.SHIFT);
        }
    }
}
