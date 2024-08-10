package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AntiSpam extends Module {

    public AntiSpam() {
        super("AntiSpam", "Stops spam", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MISC);
    }

}
