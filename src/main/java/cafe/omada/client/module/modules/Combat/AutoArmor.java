package cafe.omada.client.module.modules.Combat;

import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.ModeSetting;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public class AutoArmor extends Module {

    private final ModeSetting elytra;

    public AutoArmor() {
        super("AutoArmor", "Automatically equips the best armor pieces", GLFW.GLFW_KEY_UNKNOWN, Module.Category.COMBAT);
        this.elytra = new ModeSetting("Elytra", "Toggle elytra equipping", "Off", "On", "Off");
        this.addSettings(elytra);
    }

    @ClientSubscribe
    public void onTick() {
        if (mc.player == null) return;

        for (int i = 0; i < 4; i++) {
            equipBestArmor(i);
        }
    }

    private void equipBestArmor(int armorType) {
        ItemStack bestArmor = findBestArmor(armorType);
        if (bestArmor == null) return;

        int slot = findInventorySlot(bestArmor);
        if (slot == -1) return;

        ItemStack currentArmor = mc.player.getInventory().getArmorStack(armorType);
        if (currentArmor.isEmpty() || isBetter(bestArmor, currentArmor)) {
            mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, slot, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 8 - armorType, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, slot, 0, SlotActionType.PICKUP, mc.player);
        }
    }

    private ItemStack findBestArmor(int armorType) {
        ItemStack bestArmor = null;
        int bestProtection = -1;

        for (int i = 0; i < mc.player.getInventory().size(); i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (stack.getItem() instanceof ArmorItem) {
                ArmorItem armorItem = (ArmorItem) stack.getItem();
                if (armorItem.getSlotType().getEntitySlotId() == armorType) {
                    int protection = armorItem.getProtection();
                    if (protection > bestProtection) {
                        bestArmor = stack;
                        bestProtection = protection;
                    }
                }
            } else if (stack.getItem() instanceof ElytraItem && armorType == 2 && elytra.equals("On")) {
                return stack;
            }
        }

        return bestArmor;
    }

    private int findInventorySlot(ItemStack stack) {
        for (int i = 0; i < mc.player.getInventory().size(); i++) {
            if (mc.player.getInventory().getStack(i) == stack) {
                return i < 9 ? i + 36 : i;
            }
        }
        return -1;
    }

    private boolean isBetter(ItemStack newArmor, ItemStack currentArmor) {
        if (newArmor.getItem() instanceof ElytraItem && elytra.equals("On")) return true;
        if (currentArmor.getItem() instanceof ElytraItem && elytra.equals("On")) return false;

        if (newArmor.getItem() instanceof ArmorItem && currentArmor.getItem() instanceof ArmorItem) {
            return ((ArmorItem) newArmor.getItem()).getProtection() > ((ArmorItem) currentArmor.getItem()).getProtection();
        }
        return false;
    }
}
