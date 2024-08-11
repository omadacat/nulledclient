package cafe.omada.client.module.modules.Render;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class Tracers extends Module {

    public Tracers() {
         super("Tracers", "Render tracers", GLFW.GLFW_KEY_UNKNOWN, Category.RENDER);
     }
    
}
