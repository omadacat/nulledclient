package cafe.omada.client.mixin;

import cafe.omada.client.util.ClientLogger;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class ExampleMixin {

    /* Injected into the start of MinecraftClient.run()V */
    @Inject(method = "run", at = @At("HEAD"))
    private void example(CallbackInfo ci) {
        ClientLogger.logger.debug("Example mixin run.");
    }
}
