/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

package cafe.omada.client.module.modules.Combat;

import cafe.omada.client.event.events.TickEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.BooleanSetting;
import cafe.omada.client.setting.settings.NumberSetting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.world.GameMode;
import org.lwjgl.glfw.GLFW;

import java.util.Objects;

public class Triggerbot extends Module {
    public final BooleanSetting babies = new BooleanSetting("babies", "Whether or not to attack baby variants of the entity.", true);
    public final BooleanSetting smartDelay = new BooleanSetting("smart-delay", "Uses the vanilla cooldown to attack entities.", true);
    public final NumberSetting hitDelay = new NumberSetting("hit-delay", "How fast you hit the entity in ticks.", 0, 0, 60, 1);
    public final BooleanSetting randomDelayEnabled = new BooleanSetting("random-delay-enabled", "Adds a random delay between hits to attempt to bypass anti-cheats.", false);
    public final NumberSetting randomDelayMax = new NumberSetting("random-delay-max", "The maximum value for random delay.", 4, 0, 20, 1);
    private int hitDelayTimer;

    public Triggerbot() {
        super("Triggerbot", "Attacks specified entities around you.", GLFW.GLFW_KEY_UNKNOWN, Category.COMBAT);
        this.addSettings(babies, smartDelay, hitDelay, randomDelayEnabled, randomDelayMax);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        hitDelayTimer = 0;
    }

    private boolean entityCheck(Entity entity) {
        if (entity.equals(mc.player) || entity.equals(mc.cameraEntity)) return false;
        if ((entity instanceof LivingEntity && ((LivingEntity) entity).isDead()) || !entity.isAlive()) return false;
        if (entity instanceof Tameable tameable
                && tameable.getOwnerUuid() != null
                && tameable.getOwnerUuid().equals(mc.player.getUuid())) return false;
        if (entity instanceof PlayerEntity) {
            if (((PlayerEntity) entity).isCreative()) return false;
        }
        return !(entity instanceof AnimalEntity) || babies.isEnabled() || !((AnimalEntity) entity).isBaby();
    }

    private boolean delayCheck() {
        if (smartDelay.isEnabled()) return mc.player.getAttackCooldownProgress(0.5f) >= 1;

        if (hitDelayTimer > 0) {
            hitDelayTimer--;
            return false;
        } else {
            hitDelayTimer = (int) hitDelay.getValue();
            if (randomDelayEnabled.isEnabled()) hitDelayTimer += Math.round(Math.random() * randomDelayMax.getValue());
            return true;
        }
    }

    @ClientSubscribe
    public void onTick(TickEvent event) {

        if (!this.isEnabled()) {
            return;
        }

        if (!mc.player.isAlive() || Objects.requireNonNull(mc.interactionManager).getCurrentGameMode() == GameMode.SPECTATOR)
            return;
        if (mc.targetedEntity == null) return;
        if ((mc.player.isUsingItem() || mc.interactionManager.isBreakingBlock())) return;

        if (delayCheck()) hitEntity(mc.targetedEntity);
    }

    private void hitEntity(Entity target) {
        assert mc.interactionManager != null;
        mc.interactionManager.attackEntity(mc.player, target);
        assert mc.player != null;
        mc.player.swingHand(Hand.MAIN_HAND);
    }
}