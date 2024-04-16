package cafe.omada.client.module.modules.Render;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class Targethud extends Module {

    public Targethud() {
        super("Targethud", "show targetted entity.", GLFW.GLFW_KEY_UNKNOWN, Category.RENDER);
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
