package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AntiSoundLag extends Module {

    public AntiSoundLag() {
        super("AntiSoundLag", "Stops certain sounds from lagging your game", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MISC);
    }

}