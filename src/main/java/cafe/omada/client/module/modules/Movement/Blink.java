package cafe.omada.client.module.modules.Movement;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class Blink extends Module {

    public Blink() {
        super("Blink", "blink module", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MOVEMENT);
    }

}

