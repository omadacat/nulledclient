/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

package cafe.omada.client.event;

import cafe.omada.client.eventbus.ClientEvent;
import net.minecraft.client.MinecraftClient;

public class Event extends ClientEvent {
    public MinecraftClient mc = MinecraftClient.getInstance();

    public Event() {
    	
    }
}
