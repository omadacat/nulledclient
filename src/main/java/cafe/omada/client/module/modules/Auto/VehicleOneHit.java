package cafe.omada.client.module.modules.Auto;

import cafe.omada.client.Main;
import cafe.omada.client.event.events.PacketEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.NumberSetting;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.hit.EntityHitResult;
import org.lwjgl.glfw.GLFW;

public class VehicleOneHit extends Module {
    private final NumberSetting amount = new NumberSetting("Amount", "The number of packets to send.", 16, 1, 100, 1);
    public String suffix = String.valueOf(amount.getValue());

    public VehicleOneHit() {
        super("VehicleOneHit", "Destroy vehicles with one hit.", GLFW.GLFW_KEY_UNKNOWN, Category.EXPLOIT);
        this.addSettings(amount);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        suffix = String.valueOf(amount.getValue());
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @ClientSubscribe
    public void onPacket(PacketEvent event) {
        if (!(event.getPacket() instanceof PlayerInteractEntityC2SPacket)
                || !(Main.mc.crosshairTarget instanceof EntityHitResult ehr)
                || (!(ehr.getEntity() instanceof AbstractMinecartEntity) && !(ehr.getEntity() instanceof BoatEntity))
        ) return;

        for (int i = 0; i < amount.getValue() - 1; i++) {
            assert Main.mc.player != null;
            suffix = String.valueOf(amount.getValue());
            Main.mc.player.networkHandler.getConnection().send(event.getPacket(), null);
        }
    }
}