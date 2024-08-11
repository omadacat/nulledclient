package cafe.omada.client.module.modules.Player;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class Yaw extends Module {

    public Yaw() {
        super("Yaw", "locks your yaw", GLFW.GLFW_KEY_UNKNOWN, Module.Category.PLAYER);
    }
}
