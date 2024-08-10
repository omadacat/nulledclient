package cafe.omada.client.module.modules.Combat;

import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class ArmorNotify extends Module {

    private final NumberSetting armorThreshold = new NumberSetting("Threshold", "Minimum armor percentage to notify", 20.0, 0.0, 100.0, 1);

    public ArmorNotify() {
        super("ArmorNotify", "Notifies you in chat when your armor is low.", GLFW.GLFW_KEY_UNKNOWN, Module.Category.COMBAT);
        this.addSettings(armorThreshold);
    }

}
