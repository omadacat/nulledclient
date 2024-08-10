package cafe.omada.client.module.modules.Movement;

import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class GuiMove extends Module {

    public GuiMove() {
        super("GuiMove", "allows you to move in your inventory", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MOVEMENT);
    }

}