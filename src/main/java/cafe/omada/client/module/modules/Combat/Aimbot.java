package cafe.omada.client.module.modules.Combat;

import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.ModeSetting;
import cafe.omada.client.setting.settings.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class Aimbot extends Module {

private final NumberSetting targetDistance = new NumberSetting("Distance", description, 10.0, 1.0, 50.0, 0);
private final ModeSetting aimbotMode = new ModeSetting("Mode", "Smooth", "Snap", "Smooth");

    public Aimbot() {
        super("Aimbot", "(WIP) Locks onto Entities.", GLFW.GLFW_KEY_UNKNOWN, Module.Category.COMBAT);
        this.addSettings(targetDistance, aimbotMode);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

}