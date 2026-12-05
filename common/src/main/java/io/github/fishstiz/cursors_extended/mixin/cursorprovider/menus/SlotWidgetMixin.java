package io.github.fishstiz.cursors_extended.mixin.cursorprovider.menus;

import com.mojang.blaze3d.platform.cursor.CursorType;
import com.mojang.blaze3d.platform.cursor.CursorTypes;
import io.github.fishstiz.cursors_extended.cursor.CursorProvider;
import io.github.fishstiz.cursors_extended.cursor.CursorTypesExt;
import io.github.fishstiz.cursors_extended.util.CursorTypeUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import static io.github.fishstiz.cursors_extended.CursorsExtended.CONFIG;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin extends AbstractWidget implements CursorProvider {
    @Shadow
    @Final
    private Slot slot;

    @Shadow
    @Final
    protected Minecraft minecraft;

    @Shadow
    public abstract boolean isActive();

    protected SlotWidgetMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Unique
    protected boolean cursors_extended$canPressItemStack() {
        return this.minecraft.player != null
               && this.minecraft.player.containerMenu.getCarried().isEmpty()
               && slot.hasItem()
               && slot.isHighlightable();
    }

    @Override
    public CursorType cursors_extended$cursorType(double mouseX, double mouseY) {
        if (cursors_extended$canPressItemStack()) {
            if (CursorTypeUtil.canShift()) {
                return CursorTypesExt.SHIFT;
            }
            if (CONFIG.isItemSlotEnabled()) {
                return CursorTypes.POINTING_HAND;
            }
        }

        return CursorType.DEFAULT;
    }
}
