/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.BooleanSetting;
import org.lwjgl.glfw.GLFW;

public class Integration extends Module {
    public final BooleanSetting lb = new BooleanSetting("Liquidbounce Nextgen", "Disable breaking feature in lb nextgen", true);
    public final BooleanSetting meteor = new BooleanSetting("Meteor Client", "meteor client fixes", false);
    public final BooleanSetting coffee = new BooleanSetting("Coffee", "coffee client", false);
    public final BooleanSetting vanilla = new BooleanSetting("Vanilla", "fixes most vanilla bugs", true);
    public String currentMode = null;

    public Integration() {
        super("Integration", "manage intergration with other supported fabric mod", GLFW.GLFW_KEY_UNKNOWN, Category.MISC);
        this.addSettings(lb, meteor, coffee, vanilla);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        if (lb.isEnabled()) {
            currentMode = "Liquidbounce Nextgen";
        } else if (meteor.isEnabled()) {
            currentMode = "Meteor Client";
        } else if (coffee.isEnabled()) {
            currentMode = "Coffee";
        } else if (vanilla.isEnabled()) {
            currentMode = "Vanilla";
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }
}
