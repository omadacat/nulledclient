package cafe.omada.client.mixin;

import cafe.omada.client.Main;
import cafe.omada.client.module.ModuleManager;
import cafe.omada.client.module.modules.Misc.Media;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public class MixinPlayerEntity {

    @Inject(method = "getDisplayName", at = @At("HEAD"), cancellable = true)
    public void getDisplayNameHook(CallbackInfoReturnable<Text> cir) {
        Main mainInstance = Main.getInstance();
        if (mainInstance == null) {
            return; 
        }

        ModuleManager moduleManager = mainInstance.getModuleManager();
        if (moduleManager == null) {
            return; 
        }


        Media media = (Media) ModuleManager.getModule("Media");
        if (media != null && media.isEnabled() && media.nickProtect.isEnabled()) {
            cir.setReturnValue(Text.of("Protected"));
        }
    }
}
