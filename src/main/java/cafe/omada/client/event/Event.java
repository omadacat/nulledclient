package cafe.omada.client.event;

import cafe.omada.client.eventbus.ClientEvent;
import net.minecraft.client.MinecraftClient;

public class Event extends ClientEvent {
    public MinecraftClient mc = MinecraftClient.getInstance();

    public Event() {
    	
    }
}
