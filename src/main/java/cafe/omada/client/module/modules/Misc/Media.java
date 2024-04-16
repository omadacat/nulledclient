package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.event.events.ChatMessageEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.BooleanSetting;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class Media extends Module {
    public final BooleanSetting nickProtect = new BooleanSetting("Nick Protect", "Protects your nickname.", true);

    public Media() {
        super("Media", "Protects your media.", GLFW.GLFW_KEY_UNKNOWN, Module.Category.MISC);
        addSettings(nickProtect);
    }

    @ClientSubscribe
    public void onChatMessage(ChatMessageEvent event) {
        if (nickProtect.isEnabled()) {
            for (PlayerListEntry ple : mc.player.networkHandler.getPlayerList()) {
                if (event.getMessage().getString().contains(ple.getProfile().getName())) {
                    event.setMessage(Text.of(event.getMessage().getString().replace(ple.getProfile().getName(), "Protected")));
                }
            }
        }
    }
}