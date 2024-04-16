package cafe.omada.client.module.modules.Movement;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class NoJumpDelay extends Module {

    public NoJumpDelay() {
        super("NoJumpDelay", "Remove jump delay.", GLFW.GLFW_KEY_UNKNOWN, Category.MOVEMENT);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }
}
