package cafe.omada.client.mixin;

import cafe.omada.client.module.ModuleManager;
import cafe.omada.client.module.modules.Misc.ClientSpoofer;
import net.minecraft.client.ClientBrandRetriever;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ClientBrandRetriever.class})
public class MixinClientBrandRetriever {
    @Inject(method = "getClientModName", at = {@At("HEAD")}, cancellable = true, remap = false)
    private static void getClientModNameHook(CallbackInfoReturnable<String> cir) {
        if (ModuleManager.getModule("ClientSpoofer").isEnabled())
            cir.setReturnValue(((ClientSpoofer) ModuleManager.getModule("ClientSpoofer")).getClientName());
    }
}