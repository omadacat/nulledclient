package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.event.events.PacketEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import org.lwjgl.glfw.GLFW;

public class AntiServerRP extends Module {

    public AntiServerRP() {
        super("AntiServerRP", "Automatically accepts server resource packs.", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MISC);
    }

    @ClientSubscribe
    public void onPacketReceive(PacketEvent event) {
        if (event.getPacket() instanceof ResourcePackSendS2CPacket) {
            assert mc.player != null;
            mc.getNetworkHandler().sendPacket(new ResourcePackStatusC2SPacket(mc.player.getUuid(), ResourcePackStatusC2SPacket.Status.ACCEPTED));
            event.cancel();
        }
    }
}