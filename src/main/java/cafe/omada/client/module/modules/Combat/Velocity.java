package cafe.omada.client.module.modules.Combat;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class Velocity extends Module {

    public Velocity() {
        super("Velocity", "stops knockback", GLFW.GLFW_KEY_UNKNOWN, Category.COMBAT);
    }
    
}
