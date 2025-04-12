package cafe.omada.client.module.modules.Misc;

import cafe.omada.client.event.events.PacketEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.BooleanSetting;
import cafe.omada.client.setting.settings.NumberSetting;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;

public class Disabler extends Module {
    public final BooleanSetting sentinel = new BooleanSetting("Sentinel", "sentinel trollery", true);
    public final BooleanSetting autosentinel = new BooleanSetting("Ping Delay", "sentinel trollery", false);
    public final BooleanSetting keepalive = new BooleanSetting("Keepalive", "keepalive trollery", true);
    public final BooleanSetting balance = new BooleanSetting("balance", "balance trollery", true);
    public final BooleanSetting c08 = new BooleanSetting("c08", "c08 trollery", true);
    public final BooleanSetting c09 = new BooleanSetting("c09", "c09 trollery", false);
    private final NumberSetting keepalivedelay = new NumberSetting("Keepalive Delay", "Duration of the keepalive delay.", 150, 0, 1000, 1);
    ArrayList<Packet<?>> delayedPackets = new ArrayList<>();
    boolean sending;
    public String currentMode = null;

    public Disabler() {
        super("Disabler", "trollery", GLFW.GLFW_KEY_UNKNOWN, Category.EXPLOIT);
        this.addSettings(sentinel, autosentinel, keepalive, keepalivedelay, balance, c08, c09);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    @ClientSubscribe
    public void onPacket(PacketEvent e) {

        if (!this.isEnabled()) {
            return;
        }

        if (sentinel.isEnabled()) {
            if (mc.player == null) return;
            if ((mc.isConnectedToLocalServer() || !mc.getCurrentServerEntry().address.contains("cubecraft.net")))
                return;
            currentMode = "Sentinel";
            if (autosentinel.isEnabled()) {
                currentMode = "Sentinel Auto " + (300 - mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()).getLatency());
                if (mc.player.age > 0) {
                    if (e.getPacket() instanceof KeepAliveC2SPacket && !sending) {
                        delayedPackets.add(e.getPacket());
                        e.setCancelled(true);

                    } else if (e.getPacket() instanceof CommonPongC2SPacket) {
                        if (mc.player.age % (300 - mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()).getLatency()) == 0) {
                            sending = true;
                            delayedPackets.forEach(mc.getNetworkHandler()::sendPacket);
                            delayedPackets.clear();
                            sending = false;
                            mc.player.sendMessage(Text.of("Disabled Sentinel <3"), true);
                        }
                        e.setCancelled(true);
                    }
                } else {
                    delayedPackets.clear();
                    mc.inGameHud.setTitle(Text.of("Disabled Sentinel"));
                    mc.inGameHud.setSubtitle(Text.of("<3"));
                    mc.inGameHud.setTitleTicks(0, 20, 10);
                }
            } else if (!autosentinel.isEnabled()) {
                currentMode = "Sentinel Manual " + keepalivedelay.getValue();
                if (mc.player.age > 0) {
                    if (e.getPacket() instanceof KeepAliveC2SPacket && !sending) {
                        delayedPackets.add(e.getPacket());
                        e.setCancelled(true);

                    } else if (e.getPacket() instanceof CommonPongC2SPacket) {
                        if (mc.player.age % keepalivedelay.getValue() == 0) {
                            sending = true;
                            delayedPackets.forEach(mc.getNetworkHandler()::sendPacket);
                            delayedPackets.clear();
                            sending = false;
                            mc.player.sendMessage(Text.of("Disabled Sentinel <3"), true);
                        }
                        e.setCancelled(true);
                    }
                } else {
                    delayedPackets.clear();
                    mc.inGameHud.setTitle(Text.of("Disabled Sentinel"));
                    mc.inGameHud.setSubtitle(Text.of("<3"));
                    mc.inGameHud.setTitleTicks(0, 20, 10);
                }
            }
        } else if (keepalive.isEnabled()) {
            currentMode = "Keepalive";
        } else if (balance.isEnabled()) {
            currentMode = "Balance";
        }
    }
}
