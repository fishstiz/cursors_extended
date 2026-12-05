package io.github.fishstiz.cursors_extended.mixin.cursorprovider.menus;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.platform.cursor.CursorType;
import io.github.fishstiz.cursors_extended.cursor.CursorProvider;
import io.github.fishstiz.cursors_extended.cursor.CursorTypesExt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;

import static io.github.fishstiz.cursors_extended.CursorsExtended.CONFIG;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin<T extends AbstractContainerMenu> extends Screen implements CursorProvider {
    @Shadow
    @Final
    protected T menu;

    @Shadow
    protected abstract @Nullable SlotWidget getHoveredSlot();

    protected AbstractContainerScreenMixin(Component title) {
        super(title);
    }

    @Override
    public CursorType cursors_extended$cursorType(double mouseX, double mouseY) {
        if (CONFIG.isItemGrabbingEnabled() && !menu.getCarried().isEmpty()) {
            return CursorTypesExt.GRABBING;
        }
        return CursorType.DEFAULT;
    }

    @ModifyExpressionValue(method = "extractCarriedItem", at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z",
            ordinal = 0
    ))
    private boolean requestGrabbingCursor(boolean carriedEmpty, GuiGraphicsExtractor graphics) {
        if (!carriedEmpty && CONFIG.isLegacyMode() && CONFIG.isItemGrabbingEnabled()) {
            graphics.requestCursor(CursorTypesExt.GRABBING);
        }
        return carriedEmpty;
    }
}
