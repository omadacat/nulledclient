package cafe.omada.client.module.modules.Player;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AntiAFK extends Module {

    public AntiAFK() {
        super("Anti AFK", "afks for you", GLFW.GLFW_KEY_UNKNOWN, Module.Category.PLAYER);
    }

}
