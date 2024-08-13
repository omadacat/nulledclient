/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

package cafe.omada.client.module;

import cafe.omada.client.Main;
import cafe.omada.client.event.events.KeyEvent;
import cafe.omada.client.eventbus.ClientSubscribe;
import cafe.omada.client.module.modules.Combat.*;
import cafe.omada.client.module.modules.Crash.*;
import cafe.omada.client.module.modules.Exploits.*;
import cafe.omada.client.module.modules.Misc.*;
import cafe.omada.client.module.modules.Player.*;
import cafe.omada.client.module.modules.Movement.*;
import cafe.omada.client.module.modules.Render.*;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static ArrayList<Module> modules = null;

    public ModuleManager() {
        modules = new ArrayList<>();

        /* Add modules here */
        modules.add(new Fly());
        modules.add(new Gui());
        modules.add(new Hud());
        modules.add(new OneGui());
        modules.add(new RenderTest());
        modules.add(new Sprint());
        modules.add(new TranslationSignExploit());
        modules.add(new CompletionExploit());
        modules.add(new AntiPacketKick());
        modules.add(new SilentDisconnect());
        modules.add(new VehicleOneHit());
        modules.add(new Triggerbot());
        modules.add(new Criticals());
        modules.add(new Targethud());
        modules.add(new AirJump());
        modules.add(new AntiServerRP());
        modules.add(new ClientSpoofer());
        modules.add(new Media());
        modules.add(new Disabler());
        modules.add(new Integration());
        modules.add(new Aimbot());
        modules.add(new ArmorNotify());
        modules.add(new AutoArmor());
        modules.add(new AutoCrystal());
        modules.add(new AutoLog());
        modules.add(new KillAura());
        modules.add(new Luck());
        modules.add(new RenderDistance());
        modules.add(new Velocity());
        modules.add(new PacketLogger());
        modules.add(new Announcer());
        modules.add(new AntiHeldItemChange());
        modules.add(new AntiSoundLag());
        modules.add(new AntiSpam());
        //modules.add(new DetectGhostBlock());
        //modules.add(new ExtraTab());
        modules.add(new Greeter());
        //modules.add(new NoHandshakeClose());
        //modules.add(new BHop());
        modules.add(new Blink());
        modules.add(new BoatFly());
        //modules.add(new ElytraFly());
        modules.add(new EntityOverride());
        modules.add(new GuiMove());
        //modules.add(new Jesus());
        //modules.add(new NoFall());
        modules.add(new NoSlowDown());
        modules.add(new Step());
        modules.add(new AnimalFeeder());
        modules.add(new AntiAFK());
        //modules.add(new AntiFire());
        modules.add(new AntiLevitation());
        modules.add(new AutoFish());
        //modules.add(new AutoSneak());
        //modules.add(new AutoTool());
        //modules.add(new AutoWalk());
        //modules.add(new Builder());
        //modules.add(new Digger());
        //modules.add(new ExtraInventory());
        //modules.add(new FarmPlanter());
        //modules.add(new Harvester());
        modules.add(new NoClip());
        //modules.add(new Portal());
        //modules.add(new SpeedyGonzales());
        modules.add(new Yaw());
        //modules.add(new AntiEffects());
        modules.add(new AntiHurtcam());
        //modules.add(new AntiOverlay());
        //modules.add(new Border());
        //modules.add(new ESP());
        //modules.add(new FreeCam());
        modules.add(new Fullbright());
        modules.add(new LogoutSpot());
        modules.add(new NoFog());
        modules.add(new Projectiles());
        modules.add(new StorageESP());
        modules.add(new Tracers());
        modules.add(new XRay());
    }

    /**
     * Gets the module by name.
     *
     * @param name name of the module
     */
    public static Module getModule(String name) {
        return modules.stream().filter(mm -> mm.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    /**
     * Gets the modules.
     */
    public ArrayList<Module> getModules() {
        return modules;
    }

    /**
     * Gets enabled modules.
     */
    public ArrayList<Module> getEnabledModules() {
        ArrayList<Module> enabledModules = new ArrayList<>();
        for (Module module : modules) {
            if (module.isEnabled())
                enabledModules.add(module);
        }
        return enabledModules;
    }

    /**
     * Gets the modules state
     *
     * @param name name of the module
     */
    public boolean isModuleEnabled(String name) {
        Module mod = modules.stream().filter(mm -> mm.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
        assert mod != null;
        return mod.isEnabled();
    }

    /**
     * Gets the modules by category.
     *
     * @param category category of the module
     */
    public List<Module> getModulesByCategory(Module.Category category) {
        List<Module> cats = new ArrayList<>();
        for (Module m : modules) {
            if (m.getCategory() == category) cats.add(m);
        }
        return cats;
    }

    @ClientSubscribe
    public void onKeyPress(KeyEvent event) {
        if (InputUtil.isKeyPressed(Main.mc.getWindow().getHandle(), GLFW.GLFW_KEY_F3)) return;
        modules.stream().filter(m -> m.getKey() == event.getKey()).forEach(Module::toggle);
    }
}
