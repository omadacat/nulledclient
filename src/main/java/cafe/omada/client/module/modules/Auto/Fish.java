package cafe.omada.client.module.modules.Player;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AutoFish extends Module {

    public AutoFish() {
        super("Auto Fish", "it fish", GLFW.GLFW_KEY_UNKNOWN, Module.Category.PLAYER);
    }

}

