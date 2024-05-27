package cafe.omada.client.module.modules.Render;

import cafe.omada.client.Main;
import cafe.omada.client.event.events.RenderInGameHudEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.module.ModuleManager;
import cafe.omada.client.module.modules.Exploits.Disabler;
import cafe.omada.client.module.modules.Exploits.VehicleOneHit;
import cafe.omada.client.module.modules.Misc.ClientSpoofer;
import cafe.omada.client.module.modules.Misc.Integration;
import cafe.omada.client.setting.settings.BooleanSetting;
import cafe.omada.client.setting.settings.StringSetting;
import cafe.omada.client.util.TPSUtil;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Hud extends Module {
    public final BooleanSetting watermark = new BooleanSetting("Watermark", "Renders the Haiku watermark.", true);
    public final StringSetting watermarkText = new StringSetting("Watermark Text", "The text of the watermark.");
    public final BooleanSetting arraylist = new BooleanSetting("Arraylist", "Renders the Haiku arraylist.", true);
    public final BooleanSetting ticks = new BooleanSetting("TPS", "Renders the ticks per second.", true);
    public final BooleanSetting fps = new BooleanSetting("FPS", "Renders the frames per second.", true);

    public Hud() {
        super("Hud", "Renders the Haiku hud.", GLFW.GLFW_KEY_UNKNOWN, Category.RENDER);
        this.addSettings(watermark, watermarkText, arraylist, ticks, fps);
    }

    @ClientSubscribe
    public void onRender(RenderInGameHudEvent event) {
        if (mc.world == null || mc.player == null) return;
        if (mc.getDebugHud().shouldShowDebugHud()) return;

        if (watermark.isEnabled()) {
            event.getContext().drawTextWithShadow(mc.textRenderer, watermarkText.getString() == null ? Main.MOD_NAME : watermarkText.getString() + " v" + Main.MOD_VERSION,
                    2, 2, 0xFFFFFF);
        }

        if (fps.isEnabled()) {
            String fps = mc.fpsDebugString.split(" ")[0];
            int x = 2;

            if (watermark.isEnabled()) x = (watermarkText.getString().length() * 15);

            event.getContext().drawTextWithShadow(mc.textRenderer, "(" + fps + " fps)", x, 2, 0xFFFFFF);
        }

        int screenWidth = mc.getWindow().getScaledWidth();
        if (ticks.isEnabled()) {
           String tpsInfo = "Ticks per sec: " + TPSUtil.INSTANCE.getTPS();
           int tpsInfoWidth = mc.textRenderer.getWidth(tpsInfo);
           event.getContext().drawTextWithShadow(mc.textRenderer, tpsInfo, screenWidth - tpsInfoWidth - 2, 2, 0xFFFFFF);
        }
        int y = 5;
        
        if (arraylist.isEnabled()) {
            for (Module module : Main.getInstance().getModuleManager().getEnabledModules()) {
                event.getContext().drawTextWithShadow(mc.textRenderer, ">" + module.name, 2, y += 10, 0xFFFFFF);
            }
            
        Targethud th = (Targethud) ModuleManager.getModule("Targethud");
        if (th.isEnabled() && Main.mc.world != null && Main.mc.player != null) {
            if (mc.targetedEntity != null) {
                String entityName;
                if (mc.targetedEntity instanceof PlayerEntity) {
                    entityName = mc.targetedEntity.getDisplayName().getString();
                } else {
                    entityName = mc.targetedEntity.getName().getString();
                }

                String entityHealth = "";
                if (mc.targetedEntity instanceof LivingEntity) {
                    entityHealth = " " + String.format("%.2f", ((LivingEntity) mc.targetedEntity).getHealth()) + " ❤";
                }

                String displayText = entityName + entityHealth;
                int displayTextWidth = mc.textRenderer.getWidth(displayText);
                int targethudX = (screenWidth - displayTextWidth) / 2;
                int targethudY = mc.getWindow().getScaledHeight() / 2 - 30;

                // Draw a semi-transparent black box
                int boxColor = (int) (0.5 * 255) << 24; // 50% transparency
                event.getContext().fill(targethudX - 3, targethudY - 3, targethudX + displayTextWidth + 3, targethudY + mc.textRenderer.fontHeight + 3, boxColor);

                event.getContext().drawTextWithShadow(mc.textRenderer, displayText, targethudX, targethudY, 0xB2FFA8);
            }
            
        int y = 5;
            }
        }
    }
}

