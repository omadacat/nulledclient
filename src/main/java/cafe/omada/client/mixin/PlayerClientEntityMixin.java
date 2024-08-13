package cafe.omada.client.mixin;

import cafe.omada.client.Main;
import cafe.omada.client.event.events.MoveEvent;
import cafe.omada.client.event.events.TickEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class PlayerClientEntityMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void tick(CallbackInfo ci) {
        if (Main.mc.player != null && Main.mc.world != null) {
            TickEvent event = new TickEvent();
            Main.getInstance().getEventBus().post(event);
        }
    }

    @Inject(method = "tickMovement", at = @At("HEAD"))
    private void tickMovement(CallbackInfo ci) {
        if (Main.mc.player != null && Main.mc.world != null) {
            MoveEvent event = new MoveEvent();
            Main.getInstance().getEventBus().post(event);

            if (event.isCancelled()) {
                ci.cancel();
            }
        }
    }
}