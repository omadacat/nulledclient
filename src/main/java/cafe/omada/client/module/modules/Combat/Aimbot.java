package cafe.omada.client.module.modules.Combat;

import cafe.omada.client.module.Module;
import cafe.omada.client.setting.settings.BooleanSetting;
import cafe.omada.client.setting.settings.ModeSetting;
import cafe.omada.client.setting.settings.NumberSetting;
import cafe.omada.client.event.events.PacketEvent;
import cafe.omada.client.event.events.TickEvent;
import cafe.omada.client.eventbus.ClientSubscribe;

import org.lwjgl.glfw.GLFW;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.Vec3d;

public class Aimbot extends Module {

    private final NumberSetting range = new NumberSetting("Range", "Distance from Entity", 10.0, 1.0, 50.0, 0);
    private final ModeSetting mode = new ModeSetting("Mode", "Smooth", "Snap", "Smooth");
    public final BooleanSetting smartDelay = new BooleanSetting("smart-delay", "Adds delay to rotations.", true);

    private Entity target;
    private float nextYaw;
    private float nextPitch;

    public Aimbot() {
        super("Aimbot", "Locks onto Entities.", GLFW.GLFW_KEY_UNKNOWN, Module.Category.COMBAT);
        this.addSettings(range, mode);
    }

    @Override
    public void onEnable() {
        super.onEnable();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public void onTick(TickEvent event) {
        if (mc.currentScreen instanceof HandledScreen) return;
        
        target = findTarget();
        if (target == null) return;

        Vec3d targetPos = target.getPos().add(0, target.getEyeHeight(target.getPose()), 0);
        Vec3d playerPos = mc.player.getEyePos();
        
        double diffX = targetPos.x - playerPos.x;
        double diffY = targetPos.y - playerPos.y;
        double diffZ = targetPos.z - playerPos.z;
        
        double distance = Math.sqrt(diffX * diffX + diffZ * diffZ);
        
        float yaw = (float) Math.toDegrees(Math.atan2(diffZ, diffX)) - 90F;
        float pitch = (float) -Math.toDegrees(Math.atan2(diffY, distance));
        
        if (mode.getMode().equals("Smooth")) {
            nextYaw = mc.player.getYaw() + (yaw - mc.player.getYaw()) / 5;
            nextPitch = mc.player.getPitch() + (pitch - mc.player.getPitch()) / 5;
        } else {
            nextYaw = yaw;
            nextPitch = pitch;
        }
        
        mc.player.setYaw(nextYaw);
        mc.player.setPitch(nextPitch);
    }

    private Entity findTarget() {
        Entity closest = null;
        double closestDistance = range.getValue();
        for (Entity entity : mc.world.getEntities()) {
            if (entity != mc.player && entity.isAlive()) {
                double distance = mc.player.distanceTo(entity);
                if (distance <= closestDistance) {
                    closest = entity;
                    closestDistance = distance;
                }
            }
        }
        return closest;
    }

    @ClientSubscribe
    public void onPacket(PacketEvent event) {
        if (event.getType() == PacketEvent.Type.SEND && event.getPacket() instanceof PlayerMoveC2SPacket) {
            // Modify outgoing rotation packets here
            PlayerMoveC2SPacket packet = (PlayerMoveC2SPacket) event.getPacket();
            // Implement logic to adjust the packet's yaw and pitch
            if (nextYaw != 0 && nextPitch != 0) {
                event.setCancelled(true);
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.Full(
                    packet.getX(mc.player.getX()),
                    packet.getY(mc.player.getY()),
                    packet.getZ(mc.player.getZ()),
                    nextYaw,
                    nextPitch,
                    packet.isOnGround()
                ));
            }
        }
    }

    @ClientSubscribe
    public void onTick(TickEvent.Pre event) {
        if (!this.isEnabled() || mc.player == null || mc.world == null) return;
    
    target = findTarget();
        if (target == null) return;

    // Calculate rotations
    Vec3d targetPos = target.getPos().add(0, target.getEyeHeight(target.getPose()), 0);
    Vec3d playerPos = mc.player.getEyePos();
    
    double diffX = targetPos.x - playerPos.x;
    double diffY = targetPos.y - playerPos.y;
    double diffZ = targetPos.z - playerPos.z;
    
    double distance = Math.sqrt(diffX * diffX + diffZ * diffZ);
    
    float yaw = (float) Math.toDegrees(Math.atan2(diffZ, diffX)) - 90F;
    float pitch = (float) -Math.toDegrees(Math.atan2(diffY, distance));

    // Apply rotations with smart delay
    if (smartDelay.isEnabled()) {
        if (mc.player.getAttackCooldownProgress(0.5f) >= 1) {
            applyRotation(yaw, pitch);
        }
    } else {
        applyRotation(yaw, pitch);
    }
}

private void applyRotation(float yaw, float pitch) {
    if (mode.getMode().equals("Smooth")) {
        nextYaw = mc.player.getYaw() + (yaw - mc.player.getYaw()) / 5;
        nextPitch = mc.player.getPitch() + (pitch - mc.player.getPitch()) / 5;
    } else {
        nextYaw = yaw;
        nextPitch = pitch;
    }
    
    mc.player.setYaw(nextYaw);
    mc.player.setPitch(nextPitch);
}
}
