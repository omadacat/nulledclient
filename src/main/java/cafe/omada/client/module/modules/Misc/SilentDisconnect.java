package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class SilentDisconnect extends Module {

    public SilentDisconnect() {
        super("SilentDisconnect", "Won't show a disconnect screen when you disconnect.", GLFW.GLFW_KEY_UNKNOWN, Category.MISC);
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
