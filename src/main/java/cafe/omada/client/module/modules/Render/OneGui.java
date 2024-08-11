/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

package cafe.omada.client.module.modules.Render;

import cafe.omada.client.gui.ClientGui;
import cafe.omada.client.gui.CSGui;
import cafe.omada.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class OneGui extends Module {
    public OneGui() {
        super("OneGui", "CS-like gui, One window, no tabs.", GLFW.GLFW_KEY_INSERT, Category.RENDER);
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
