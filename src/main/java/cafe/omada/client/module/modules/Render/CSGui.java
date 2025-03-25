package cafe.omada.client.module.modules.Render;

import cafe.omada.client.gui.ClientGui;
import cafe.omada.client.gui.CSGui;
import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class OneGui extends Module {
    public CSGui() {
        super("CSGui", "CS-like gui, One window, no tabs.", GLFW.GLFW_KEY_INSERT, Category.RENDER);
    }

    @Override
    public void toggle() {
        openGui();
    }

    public void openGui() {
        if (!CSGui.isOpen && !ClientGui.isOpen) {
            mc.setScreen(new CSGui());
            CSGui.isOpen = true;
        }
    }
}
