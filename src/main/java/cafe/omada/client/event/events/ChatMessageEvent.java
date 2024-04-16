package cafe.omada.client.event.events;

import cafe.omada.client.event.Event;
import net.minecraft.text.Text;

public class ChatMessageEvent extends Event {
    private Text message;

    public ChatMessageEvent(Text message) {
        this.message = message;
    }

    public Text getMessage() {
        return message;
    }

    public void setMessage(Text message) {
        this.message = message;
    }
}