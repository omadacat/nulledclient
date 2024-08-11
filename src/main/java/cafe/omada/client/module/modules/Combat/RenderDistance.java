package cafe.omada.client.module.modules.Combat;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class RenderDistance extends Module {
    public RenderDistance() {
        super("RenderDistance", "Changes the render distance", GLFW.GLFW_KEY_UNKNOWN, Module.Category.COMBAT);
    }
    
}
