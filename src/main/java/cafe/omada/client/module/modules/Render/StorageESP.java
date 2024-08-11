package cafe.omada.client.module.modules.Render;

import org.lwjgl.glfw.GLFW;

import cafe.omada.client.module.Module;

public class StorageESP extends Module {

    public StorageESP() {
        super("StorageESP", "Displays chests, furnaces, and chests", GLFW.GLFW_KEY_UNKNOWN, Category.RENDER);
    }
}
