package io.github.fishstiz.cursors_extended.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.fishstiz.cursors_extended.CursorsExtended;
import io.github.fishstiz.cursors_extended.cursor.CursorDisplay;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Gui.class, priority = Integer.MAX_VALUE)
public abstract class GuiMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(method = "extractRenderState", at = @At("RETURN"))
    private void renderCursor(
            DeltaTracker deltaTracker,
            boolean shouldRenderLevel,
            boolean resourcesLoaded,
            CallbackInfo ci,
            @Local(name = "graphics") GuiGraphicsExtractor graphics
    ) {
        CursorDisplay display = CursorsExtended.getInstance().getDisplay();
        int mouseX = graphics.mouseX();
        int mouseY = graphics.mouseY();
        
        display.renderDebugger(graphics, minecraft, mouseX, mouseY);
        display.renderCursor(minecraft.getWindow(), graphics, mouseX, mouseY);
    }
}
