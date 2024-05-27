package cafe.omada.client.module.modules.Movement;

import cafe.omada.client.Main;
import cafe.omada.client.event.events.KeyEvent;
import cafe.omada.client.event.events.TickEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.BooleanSetting;
import cafe.omada.client.util.ClientLogger;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class AirJump extends Module {
    public final BooleanSetting maintainLevel = new BooleanSetting("maintainLevel", "Maintains your current Y level when holding the jump key.", true);
    public final BooleanSetting printLevel = new BooleanSetting("PrintLevel", "tells you your current y-level.", true);


    private int level;

    public AirJump() {
        super("AirJump", "Lets you jump in the air.", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MOVEMENT);
        addSettings(maintainLevel, printLevel);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        assert mc.player != null;
        level = mc.player.getBlockPos().getY();
        if (printLevel.isEnabled()) {
            ClientLogger.info("Current Y-level: " + level);
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @ClientSubscribe
    public void onKeyPress(KeyEvent event) {
        if (InputUtil.isKeyPressed(Main.mc.getWindow().getHandle(), GLFW.GLFW_KEY_SPACE)) {
            assert mc.player != null;
            mc.player.jump();
            level = mc.player.getBlockPos().getY();
            if (printLevel.isEnabled()) {
                ClientLogger.info("Current Y-level: " + level);
            }
        } else if (InputUtil.isKeyPressed(Main.mc.getWindow().getHandle(), GLFW.GLFW_KEY_LEFT_SHIFT)) {
            level--;
            if (printLevel.isEnabled()) {
                ClientLogger.info("Current Y-level: " + level);
            }
        }
    }

    @ClientSubscribe
    public void onTick(TickEvent event) {
        if (!this.isEnabled()) {
            return;
        }
        if (mc.world == null || mc.player == null) return;

        if (maintainLevel.isEnabled() && mc.player.getBlockPos().getY() <= level) {
            mc.player.jump();
        }
    }
}