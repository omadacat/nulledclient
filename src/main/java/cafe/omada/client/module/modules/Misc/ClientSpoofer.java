package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.ModeSetting;
import cafe.omada.client.setting.settings.StringSetting;
import org.lwjgl.glfw.GLFW;

public class ClientSpoofer extends Module {
    public final ModeSetting mode = new ModeSetting("Mode", "The mode to spoof the client name.", "Vanilla", "Vanilla", "Lunar1_20_4", "Lunar1_20_1", "Custom", "Null");
    public final StringSetting custom = new StringSetting("Client", "The custom client name to spoof.");

    public ClientSpoofer() {
        super("ClientSpoofer", "Spoofs the client name.", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MISC);
        addSettings(mode, custom);
    }
    public String suffix = mode.getMode();

    public String getClientName() {
        return switch (mode.getMode()) {
            case "Vanilla" -> {
                suffix = mode.getMode();
                yield "vanilla";
            }
            case "Lunar1_20_4" -> {
                suffix = mode.getMode();
                yield "lunarclient:1.20.4";
            }
            case "Lunar1_20_1" -> {
                suffix = mode.getMode();
                yield "lunarclient:1.20.1";
            }
            case "Custom" -> {
                suffix = custom.getString();
                yield custom.getString();
            }
            default -> null;
        };
    }
}