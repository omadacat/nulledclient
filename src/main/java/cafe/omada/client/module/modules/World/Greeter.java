package cafe.omada.client.module.modules.World;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class Greeter extends Module {

    public Greeter() {
        super("Greeter", "greets people to the current server", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MISC);
    }

}