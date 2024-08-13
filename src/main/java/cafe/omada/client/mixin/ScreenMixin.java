/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

package cafe.omada.client.mixin;

import cafe.omada.client.Main;
import cafe.omada.client.gui.ClientGui;
import cafe.omada.client.gui.CSGui;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class ScreenMixin {

    @Inject(method = "renderInGameBackground", at = @At("HEAD"), cancellable = true)
    private void renderInGameBackground(DrawContext context, CallbackInfo ci) {
        /*
         * Cancel the dark gradient from rendering in the gui.
         */
        if (Main.mc.currentScreen instanceof ClientGui || Main.mc.currentScreen instanceof CSGui) {
            ci.cancel();
        }
    }

    @Inject(method = "applyBlur", at = @At("HEAD"), cancellable = true)
    private void applyBlur(float delta, CallbackInfo ci) {
        /**
         * Cancel blur effect when in gui.
         */
        if (Haiku.mc.currentScreen instanceof HaikuGui || Haiku.mc.currentScreen instanceof HaikuOneGui) {
            ci.cancel();
        }
    }
}
