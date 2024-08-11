package cafe.omada.client.module.modules.Render;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class AntiHurtcam extends Module {

    public AntiHurtcam() {
        super("Anti Hurtcam", "Removes the hurtcam", GLFW.GLFW_KEY_UNKNOWN, Category.RENDER);
    }
    
}
