/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

package cafe.omada.client.mixin;

import cafe.omada.client.Main;
import cafe.omada.client.module.ModuleManager;
import cafe.omada.client.module.modules.Movement.NoJumpDelay;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Shadow
    protected boolean jumping;

    @Shadow
    private int jumpingCooldown;

    @Inject(method = "tickMovement", at = @At("HEAD"))
    private void hookTickMovement(CallbackInfo ci) {
        ModuleManager moduleManager = Main.getInstance().getModuleManager();
        NoJumpDelay noJumpDelay = (NoJumpDelay) moduleManager.getModule("NoJumpDelay");
        if (noJumpDelay == null) {
            return;
        }
        if (noJumpDelay.isEnabled()) {
            jumpingCooldown = 0;
        }
    }
}