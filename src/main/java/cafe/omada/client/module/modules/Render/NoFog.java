package cafe.omada.client.module.modules.Render;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class NoFog extends Module {

    public NoFog() {
        super("NoFog", "Removes fog", GLFW.GLFW_KEY_UNKNOWN, Category.RENDER);
    }
    
}
