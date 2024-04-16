package cafe.omada.client.event.events;

import net.minecraft.client.gui.screen.Screen;

public class OpenScreenEvent {
    private final Screen screen;

    public OpenScreenEvent(Screen screen) {
        this.screen = screen;
    }

    public Screen getScreen() {
        return screen;
    }
}