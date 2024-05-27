package cafe.omada.client.mixin;

import cafe.omada.client.Main;
import cafe.omada.client.event.events.TickEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void tick(CallbackInfo ci) {
        if (Main.mc.player != null && Main.mc.world != null) {
            TickEvent event = new TickEvent();
            Main.getInstance().getEventBus().post(event);
        }
    }
}
