package cafe.omada.client.module.modules.Movement;

import cafe.omada.client.event.events.MoveEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.lwjgl.glfw.GLFW;
 
 public class NoFall extends Module {
 
     public NoFall() {
         super("NoFall", "Prevents fall damage.", GLFW.GLFW_KEY_UNKNOWN, Category.MOVEMENT);
     }
 
     @ClientSubscribe
     public void onMove(MoveEvent event) {
         if (mc.player == null) return;
 
         // Prevent falldamage
         if (mc.player.fallDistance > 2.5f) {
             if (mc.player.isFallFlying()) return;
             mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.OnGroundOnly(true));
         }
     }
 }