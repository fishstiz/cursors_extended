package io.github.fishstiz.cursors_extended.mixin.cursorprovider.menus;

import com.mojang.blaze3d.platform.cursor.CursorType;
import io.github.fishstiz.cursors_extended.CursorsExtended;
import io.github.fishstiz.cursors_extended.cursor.CursorTypesExt;
import io.github.fishstiz.cursors_extended.mixin.cursorprovider.AbstractButtonMixin;
import io.github.fishstiz.cursors_extended.util.CursorTypeUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(targets = {
        "net.minecraft.client.gui.screens.recipebook.RecipeButton",
        "net.minecraft.client.gui.screens.recipebook.OverlayRecipeComponent$OverlayRecipeButton",
        "net.minecraft.client.gui.screens.inventory.MerchantScreen$TradeOfferButton"
})
public abstract class ShiftableMenuButtonMixin extends AbstractButtonMixin {
    protected ShiftableMenuButtonMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Override
    public CursorType cursors_extended$cursorType(double mouseX, double mouseY) {
        if (isActive() && isHovered() && CursorTypeUtil.canShift()) {
            return CursorTypesExt.SHIFT;
        }

        return super.cursors_extended$cursorType(mouseX, mouseY);
    }

    @Override
    protected void cursors_extended$onHandleCursor(GuiGraphicsExtractor graphics) {
        if (isActive() && isHovered() && CursorsExtended.CONFIG.isLegacyMode()) {
            if (CursorTypeUtil.canShift()) {
                graphics.requestCursor(CursorTypesExt.SHIFT);
            }
        }
    }
}
