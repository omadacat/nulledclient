package cafe.omada.client.module.modules.Render;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class XRay extends Module {

    public XRay() {
        super("XRay", "Allows you to see ores through walls.", GLFW.GLFW_KEY_UNKNOWN, Category.RENDER);
    }
    
}
