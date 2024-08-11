package cafe.omada.client.module.modules.Movement;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class Step extends Module {
    public Step() {
        super("Step", "Allows you to step up blocks", GLFW.GLFW_KEY_UNKNOWN, Category.MOVEMENT);
    }
    
}
