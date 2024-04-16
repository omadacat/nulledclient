/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

package cafe.omada.client.command.commands;

import cafe.omada.client.Main;
import cafe.omada.client.command.Command;
import cafe.omada.client.module.Module;
import cafe.omada.client.util.ClientLogger;

public class ToggleCmd extends Command {

    public ToggleCmd() {
        super("Toggle", "Toggle a module.", "toggle <mod>", "t");
    }


    @Override
    public void onCommand(String[] args, String command) {
        if (args.length == 0) {
            ClientLogger.error("Please specify a module.");
            return;
        }

        String moduleName = args[0];
        Module module = Main.getInstance().getModuleManager().getModule(String.valueOf(moduleName));

        if (module == null) {
            ClientLogger.error("Module not found.");
            return;
        }

        module.toggle();
    }
}