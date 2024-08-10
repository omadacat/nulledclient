package cafe.omada.client.module.modules.Movement;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class EntityOverride extends Module {

    public EntityOverride() {
        super("EntityOverride", "allows you to control entites", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MOVEMENT);
    }

}