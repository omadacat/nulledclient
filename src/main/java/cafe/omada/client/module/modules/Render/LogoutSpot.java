package cafe.omada.client.module.modules.Render;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class LogoutSpot extends Module {

    public LogoutSpot() {
        super("LogoutSpot", "Displays your logout spot", GLFW.GLFW_KEY_UNKNOWN, Category.RENDER);
    }
    
}
