package cafe.omada.client.module.modules.Player;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class NoClip extends Module {

    public NoClip() {
        super("No Clip", "clips through blocks", GLFW.GLFW_KEY_UNKNOWN, Module.Category.PLAYER);
    }
}
