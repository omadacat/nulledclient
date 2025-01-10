package cafe.omada.client.module.modules.Combat;

import cafe.omada.client.event.events.PacketEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.ModeSetting;
import io.netty.buffer.Unpooled;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.lwjgl.glfw.GLFW;

public class Criticals extends Module {
    public static boolean cancelCrit;
    private static Criticals instance;
    private final ModeSetting mode = new ModeSetting("Mode", "The mode to perform critical hits.", "UpdatedNCP", "Ncp", "Strict", "OldNCP", "UpdatedNCP");

    public Criticals() {
        super("Criticals", "Performs critical hits.", GLFW.GLFW_KEY_UNKNOWN, Module.Category.COMBAT);
        instance = this;
        addSettings(mode);
    }

    public static Criticals getInstance() {
        return instance;
    }

    public static Entity getEntity(PlayerInteractEntityC2SPacket packet) {
        PacketByteBuf packetBuf = new PacketByteBuf(Unpooled.buffer());
    //  packet.write(packetBuf);
        
        assert mc.world != null;
        return mc.world.getEntityById(packetBuf.readVarInt());
    }

    public static InteractType getInteractType(PlayerInteractEntityC2SPacket packet) {
        PacketByteBuf packetBuf = new PacketByteBuf(Unpooled.buffer());
    //  packet.write(packetBuf);

        packetBuf.readVarInt();
        return packetBuf.readEnumConstant(InteractType.class);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @ClientSubscribe
    public void onPacketSend(PacketEvent event) {
        if (event.getPacket() instanceof PlayerInteractEntityC2SPacket && getInteractType((PlayerInteractEntityC2SPacket) event.getPacket()) == InteractType.ATTACK && !(getEntity((PlayerInteractEntityC2SPacket) event.getPacket()) instanceof EndCrystalEntity)) {
            if (cancelCrit || getEntity((PlayerInteractEntityC2SPacket) event.getPacket()) instanceof EndCrystalEntity)
                return;
            doCrit();
        }
    }

    public void doCrit() {
        if (!this.isEnabled() || mc.player == null || mc.world == null)
            return;
        if ((mc.player.isOnGround() || mc.player.getAbilities().flying) && !mc.player.isInLava() && !mc.player.isSubmergedInWater()) {
            switch (mode.getMode()) {
                case "OldNCP" -> {
                    critPacket(0.00001058293536);
                    critPacket(0.00000916580235);
                    critPacket(0.00000010371854);
                }
                case "Ncp" -> {
                    critPacket(0.0625D);
                    critPacket(0.);
                }
                case "UpdatedNCP" -> {
                    critPacket(0.000000271875);
                    critPacket(0.);
                }
                case "Strict" -> {
                    critPacket(0.062600301692775);
                    critPacket(0.07260029960661);
                    critPacket(0.);
                    critPacket(0.);
                }
            }
        }
    }

    private void critPacket(double yDelta) {
        assert mc.player != null;
        mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), false));
    }

    public enum InteractType {
        INTERACT, ATTACK, INTERACT_AT
    }
}