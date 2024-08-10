package cafe.omada.client.module.modules.Combat;

import cafe.omada.client.event.events.PacketEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.ModeSetting;
import io.netty.buffer.Unpooled;
import net.minecraft.entity.Entity;
import org.lwjgl.glfw.GLFW;

public class AutoCrystal extends Module {

    public AutoCrystal() {
        super("AutoCrystal", "Automatically breaks crystals. No logic to place.", GLFW.GLFW_KEY_UNKNOWN, Module.Category.COMBAT);
    }

}
