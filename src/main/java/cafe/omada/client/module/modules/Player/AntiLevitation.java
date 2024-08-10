package cafe.omada.client.module.modules.Player;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AntiLevitation extends Module {

    public AntiLevitation() {
        super("Anti Levitation", "feeds animals around you", GLFW.GLFW_KEY_UNKNOWN, Module.Category.PLAYER);
    }

}
