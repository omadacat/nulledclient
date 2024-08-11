package cafe.omada.client.module.modules.Render;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class Projectiles extends Module {

    public Projectiles() {
        super("Projectiles", "Displays projectiles", GLFW.GLFW_KEY_UNKNOWN, Category.RENDER);
    }
    
}
