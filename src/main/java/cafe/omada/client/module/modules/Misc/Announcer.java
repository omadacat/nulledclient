package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class Announcer extends Module {

    public Announcer() {
        super("PacketLogger", "Logs the Packets", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MISC);
    }

}
