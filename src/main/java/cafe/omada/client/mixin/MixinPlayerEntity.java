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

@Mixin(value = PlayerEntity.class, priority = 800)
public class MixinPlayerEntity {
    @Inject(method = "getDisplayName", at = @At("HEAD"), cancellable = true)
    public void getDisplayNameHook(CallbackInfoReturnable<Text> cir) {
        ModuleManager moduleManager = Main.getInstance().getModuleManager();
        Media media = (Media) ModuleManager.getModule("Media");
        if (ModuleManager.getModule("Media").isEnabled() && media.nickProtect.isEnabled()) {
            cir.setReturnValue(Text.of("Protected"));
        }
    }
}