package cafe.omada.client.module.modules.Render;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class Fullbright extends Module {
    public Fullbright() {
        super("Fullbright", "Makes the game brighter", GLFW.GLFW_KEY_UNKNOWN, Category.RENDER);
    }
    
}
