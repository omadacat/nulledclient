package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.BooleanSetting;
import org.lwjgl.glfw.GLFW;

public class AntiPacketKick extends Module {
    public final BooleanSetting logExceptions = new BooleanSetting("Log Exceptions", "Logs caught exceptions.", false);
    private final BooleanSetting catchExceptions = new BooleanSetting("Catch Exceptions", "Drops corrupted packets.", false);

    public AntiPacketKick() {
        super("AntiPacketKick", "Attempts to prevent you from being disconnected by large packets.", GLFW.GLFW_KEY_UNKNOWN, Category.MISC);
        this.addSettings(catchExceptions, logExceptions);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public boolean catchExceptions() {
        return this.isEnabled() && catchExceptions.isEnabled();
    }
}