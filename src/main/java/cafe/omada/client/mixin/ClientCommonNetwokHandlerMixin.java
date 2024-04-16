package cafe.omada.client.mixin;

import cafe.omada.client.Main;
import cafe.omada.client.module.modules.Misc.SilentDisconnect;
import cafe.omada.client.util.ClientLogger;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonNetworkHandler.class)
public class ClientCommonNetwokHandlerMixin {
    @Inject(method = "onDisconnected", at = @At("HEAD"), cancellable = true)
    private void onDisconnected(Text reason, CallbackInfo info) {
        SilentDisconnect sd = (SilentDisconnect) Main.getInstance().getModuleManager().getModule("SilentDisconnect");
        if (sd.isEnabled() && Main.mc.world != null && Main.mc.player != null) {
            ClientLogger.info("Disconnected: " + reason.getString());
            info.cancel();
        }
    }
}