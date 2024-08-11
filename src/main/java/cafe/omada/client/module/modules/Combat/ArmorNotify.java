package cafe.omada.client.module.modules.Combat;

import cafe.omada.client.event.events.TickEvent;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.NumberSetting;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import cafe.omada.client.eventbus.ClientSubscribe;

import java.util.UUID;

import org.lwjgl.glfw.GLFW;

public class ArmorNotify extends Module {

    private final NumberSetting armorThreshold = new NumberSetting("Threshold", "Minimum armor percentage to notify", 20.0, 0.0, 100.0, 1);

    public ArmorNotify() {
        super("ArmorNotify", "Notifies you in chat when your armor is low.", GLFW.GLFW_KEY_UNKNOWN, Module.Category.COMBAT);
        this.addSettings(armorThreshold);
    }

    @ClientSubscribe
    public void onTick(TickEvent.Pre event) {
        if (mc.player == null) return;
    
        for (ItemStack stack : mc.player.getArmorItems()) {
            if (!stack.isEmpty() && stack.getMaxDamage() != 0) {
                int damagePercent = (int) ((double) (stack.getMaxDamage() - stack.getDamage()) / stack.getMaxDamage() * 100);
                if (damagePercent <= armorThreshold.getValue()) {
                    mc.player.sendMessage(Text.literal("Your " + stack.getName().getString() + " is low on durability!"), false);
                }
            }
        }
    }
}
