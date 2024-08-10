package cafe.omada.client.module.modules.Player;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AnimalFeeder extends Module {

    public AnimalFeeder() {
        super("Animal Feeder", "feeds animals around you", GLFW.GLFW_KEY_UNKNOWN, Module.Category.PLAYER);
    }

}
