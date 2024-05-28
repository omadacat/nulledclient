package cafe.omada.client.module.modules.Crash;

import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.BooleanSetting;
import cafe.omada.client.setting.settings.ModeSetting;
import cafe.omada.client.setting.settings.NumberSetting;
import cafe.omada.client.util.ClientLogger;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;
import cafe.omada.client.event.events.TickEvent;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PacketSpammer extends Module {
	public final NumberSetting amount = new NumberSetting("amount", "How many packets to send to the server per tick", 1, 100, 1000, 1);
	public final BooleanSetting autodisable = new BooleanSetting("auto disable", "Disables module on kick.", true);
	
	public PacketSpammer() {
		super("PacketSpamer", "NONFUNC: How many packets to send to the server per tick.", GLFW.GLFW_KEY_UNKNOWN, Category.CRASH);
		this.addSettings(amount, autodisable);
	}
	/*
	 * this piece of code is utterly broken, come back at a better time, crashers are hard
	 * 
		@Override
		private void onTick(TickEvent.Post event) {
        for (int i = 0; i < amount.getValue(); i++) {
            mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.OnGroundOnly(Math.random() >= 0.5));
            mc.getNetworkHandler().sendPacket(new HandSwingC2SPacket(Hand.MAIN_HAND));
        	} 
    	}  */
	}
