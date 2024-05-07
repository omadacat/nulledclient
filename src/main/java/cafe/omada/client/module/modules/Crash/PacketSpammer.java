package cafe.omada.client.module.modules.Crash;

import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.ModeSetting;
import cafe.omada.client.setting.settings.NumberSetting;
import cafe.omada.client.util.ClientLogger;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import org.lwjgl.glfw.GLFW;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PacketSpammer extends Module {
	
	public PacketSpammer() {
		super("PacketSpamer", "How many packets to send to the server per tick.", GLFW.GLFW_KEY_UNKNOWN, Category.Crash);
	
	
	/**
/home/fluffery/client/src/main/java/cafe/omada/client/module/modules/Crash/PacketSpammer.java:15: error: illegal start of type
        super("PacketSpam", "How many packets to send to the server per tick.", GLFW.GLFW_KEY_UNKNOWN, Category.Crash);
        ^
/home/fluffery/client/src/main/java/cafe/omada/client/module/modules/Crash/PacketSpammer.java:15: error: <identifier> expected
        super("PacketSpam", "How many packets to send to the server per tick.", GLFW.GLFW_KEY_UNKNOWN, Category.Crash);
                                                                                                     ^
/home/fluffery/client/src/main/java/cafe/omada/client/module/modules/Crash/PacketSpammer.java:15: error: ';' expected
        super("PacketSpam", "How many packets to send to the server per tick.", GLFW.GLFW_KEY_UNKNOWN, Category.Crash);
                                                                                                               ^
/home/fluffery/client/src/main/java/cafe/omada/client/module/modules/Crash/PacketSpammer.java:15: error: <identifier> expected
        super("PacketSpam", "How many packets to send to the server per tick.", GLFW.GLFW_KEY_UNKNOWN, Category.Crash);
                                                                                                                     ^

	 * 
	 */
	
	@Override
    private void onTick(TickEvent.Post event) {
        for (int i = 0; i < amount.get(); i++) {
            mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.OnGroundOnly(Math.random() >= 0.5));
            mc.getNetworkHandler().sendPacket(new HandSwingC2SPacket(Hand.MAIN_HAND));
        	}
    	}
	}
}