package cafe.omada.client.module.modules.Packets;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class PacketLogger extends Module {

    public PacketLogger() {
        super("PacketLogger", "Logs the Packets", GLFW.GLFW_KEY_UNKNOWN, Module.Category.EXPLOIT);
    }

}
