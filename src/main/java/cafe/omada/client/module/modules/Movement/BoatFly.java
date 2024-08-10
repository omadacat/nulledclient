package cafe.omada.client.module.modules.Movement;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class BoatFly extends Module {

    public BoatFly() {
        super("BoatFly", "fly's in a boat", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MOVEMENT);
    }

}
