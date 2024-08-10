package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AntiHeldItemChange extends Module {

    public AntiHeldItemChange() {
        super("AntiHeldItemChange", "Stops the Server from modifying held item", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MISC);
    }

}
