/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

package cafe.omada.client.gui;

import cafe.omada.client.Main;
import cafe.omada.client.gui.tabs.LogsTab;
import cafe.omada.client.module.Module;
import cafe.omada.client.setting.Setting;
import cafe.omada.client.setting.settings.*;
import cafe.omada.client.util.ClientLogger;
import imgui.ImGui;
import imgui.ImGuiStyle;
import imgui.flag.*;
import imgui.gl3.ImGuiImplGl3;
import imgui.glfw.ImGuiImplGlfw;
import imgui.type.ImBoolean;
import imgui.type.ImInt;
import imgui.type.ImString;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;

/**
 * Haiku's other click gui.
 * One window, no tabs.
 */
public class CSGui extends Screen {
    public static boolean isOpen = false;
    private static final HashMap<Setting, Object> settingsMap = new HashMap<>();
    private static boolean binding;
    private final HashMap<Module, ImBoolean> enabledMap = new HashMap<>();
    private final ImGuiImplGlfw implGlfw = new ImGuiImplGlfw();
    private final ImGuiImplGl3 implGl3 = new ImGuiImplGl3();
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private Module activeModule = null;
    private Module.Category selectedCategory;

    public CSGui() {
        super(Text.literal(Main.MOD_NAME));
        long windowHandle = mc.getWindow().getHandle();
        ImGui.createContext();
        implGlfw.init(windowHandle, true);
        implGl3.init();

        selectedCategory = Module.Category.COMBAT;
    }

    /**
     * Should the game be paused when the gui is open?
     */
    @Override
    public boolean shouldPause() {
        return false;
    }


    /**
     * Renders the GUI.
     *
     * @param context The context to render in
     * @param mouseX  The mouse x position
     * @param mouseY  The mouse y position
     * @param delta   The delta time
     */
    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Setup
        implGlfw.newFrame();
        ImGui.newFrame();

        // Settings
        ImGui.getIO().addConfigFlags(ImGuiConfigFlags.NavEnableKeyboard);
        ImGui.getIO().setConfigWindowsMoveFromTitleBarOnly(true);
//        ImGui.getStyle().setColor(ImGuiCol.TitleBgActive, 0, 0, 0, 255);

        // Custom Style
        ImGuiStyle style = ImGui.getStyle();

        style.setAlpha(1.0f);
        style.setDisabledAlpha(1.0f);
        style.setWindowPadding(12.0f, 12.0f);
        style.setWindowRounding(0.0f);
        style.setWindowBorderSize(0.0f);
        style.setWindowMinSize(20.0f, 20.0f);
        style.setChildRounding(0.0f);
        style.setChildBorderSize(1.0f);
        style.setPopupRounding(0.0f);
        style.setPopupBorderSize(1.0f);
        style.setFramePadding(6.0f, 6.0f);
        style.setFrameRounding(0.0f);
        style.setFrameBorderSize(0.0f);
        style.setItemSpacing(12.0f, 6.0f);
        style.setItemInnerSpacing(6.0f, 3.0f);
        style.setIndentSpacing(20.0f);
        style.setScrollbarSize(12.0f);
        style.setScrollbarRounding(0.0f);
        style.setGrabMinSize(12.0f);
        style.setGrabRounding(0.0f);
        style.setTabRounding(0.0f);
        style.setTabBorderSize(0.0f);

        style.setColor(ImGuiCol.Text, 1.0f, 1.0f, 1.0f, 1.0f);
        style.setColor(ImGuiCol.TextDisabled, 0.2745098173618317f, 0.3176470696926117f, 0.4509803950786591f, 1.0f);
        style.setColor(ImGuiCol.WindowBg, 0.0784313753247261f, 0.08627451211214066f, 0.1019607856869698f, 1.0f);
        style.setColor(ImGuiCol.ChildBg, 0.0784313753247261f, 0.08627451211214066f, 0.1019607856869698f, 1.0f);
        style.setColor(ImGuiCol.PopupBg, 0.0784313753247261f, 0.08627451211214066f, 0.1019607856869698f, 1.0f);
        style.setColor(ImGuiCol.Border, 0.1568627506494522f, 0.168627455830574f, 0.1921568661928177f, 1.0f);
        style.setColor(ImGuiCol.BorderShadow, 0.0784313753247261f, 0.08627451211214066f, 0.1019607856869698f, 1.0f);
        style.setColor(ImGuiCol.FrameBg, 0.1176470592617989f, 0.1333333402872086f, 0.1490196138620377f, 1.0f);
        style.setColor(ImGuiCol.FrameBgHovered, 0.1568627506494522f, 0.168627455830574f, 0.1921568661928177f, 1.0f);
        style.setColor(ImGuiCol.FrameBgActive, 0.2352941185235977f, 0.2156862765550613f, 0.5960784554481506f, 1.0f);
        style.setColor(ImGuiCol.TitleBg, 0.0470588244497776f, 0.05490196123719215f, 0.07058823853731155f, 1.0f);
        style.setColor(ImGuiCol.TitleBgActive, 0.0470588244497776f, 0.05490196123719215f, 0.07058823853731155f, 1.0f);
        style.setColor(ImGuiCol.TitleBgCollapsed, 0.0784313753247261f, 0.08627451211214066f, 0.1019607856869698f, 1.0f);
        style.setColor(ImGuiCol.MenuBarBg, 0.09803921729326248f, 0.105882354080677f, 0.1215686276555061f, 1.0f);
        style.setColor(ImGuiCol.ScrollbarBg, 0.0470588244497776f, 0.05490196123719215f, 0.07058823853731155f, 1.0f);
        style.setColor(ImGuiCol.ScrollbarGrab, 0.1176470592617989f, 0.1333333402872086f, 0.1490196138620377f, 1.0f);
        style.setColor(ImGuiCol.ScrollbarGrabHovered, 0.1568627506494522f, 0.168627455830574f, 0.1921568661928177f, 1.0f);
        style.setColor(ImGuiCol.ScrollbarGrabActive, 0.1176470592617989f, 0.1333333402872086f, 0.1490196138620377f, 1.0f);
        style.setColor(ImGuiCol.CheckMark, 0.4980392158031464f, 0.5137255191802979f, 1.0f, 1.0f);
        style.setColor(ImGuiCol.SliderGrab, 0.4980392158031464f, 0.5137255191802979f, 1.0f, 1.0f);
        style.setColor(ImGuiCol.SliderGrabActive, 0.5372549295425415f, 0.5529412031173706f, 1.0f, 1.0f);
        style.setColor(ImGuiCol.Button, 0.1176470592617989f, 0.1333333402872086f, 0.1490196138620377f, 1.0f);
        style.setColor(ImGuiCol.ButtonHovered, 0.196078434586525f, 0.1764705926179886f, 0.5450980663299561f, 1.0f);
        style.setColor(ImGuiCol.ButtonActive, 0.2352941185235977f, 0.2156862765550613f, 0.5960784554481506f, 1.0f);
        style.setColor(ImGuiCol.Header, 0.1176470592617989f, 0.1333333402872086f, 0.1490196138620377f, 1.0f);
        style.setColor(ImGuiCol.HeaderHovered, 0.196078434586525f, 0.1764705926179886f, 0.5450980663299561f, 1.0f);
        style.setColor(ImGuiCol.HeaderActive, 0.2352941185235977f, 0.2156862765550613f, 0.5960784554481506f, 1.0f);
        style.setColor(ImGuiCol.Separator, 0.1568627506494522f, 0.1843137294054031f, 0.250980406999588f, 1.0f);
        style.setColor(ImGuiCol.SeparatorHovered, 0.1568627506494522f, 0.1843137294054031f, 0.250980406999588f, 1.0f);
        style.setColor(ImGuiCol.SeparatorActive, 0.1568627506494522f, 0.1843137294054031f, 0.250980406999588f, 1.0f);
        style.setColor(ImGuiCol.ResizeGrip, 0.1176470592617989f, 0.1333333402872086f, 0.1490196138620377f, 1.0f);
        style.setColor(ImGuiCol.ResizeGripHovered, 0.196078434586525f, 0.1764705926179886f, 0.5450980663299561f, 1.0f);
        style.setColor(ImGuiCol.ResizeGripActive, 0.2352941185235977f, 0.2156862765550613f, 0.5960784554481506f, 1.0f);
        style.setColor(ImGuiCol.Tab, 0.0470588244497776f, 0.05490196123719215f, 0.07058823853731155f, 1.0f);
        style.setColor(ImGuiCol.TabHovered, 0.1176470592617989f, 0.1333333402872086f, 0.1490196138620377f, 1.0f);
        style.setColor(ImGuiCol.TabActive, 0.09803921729326248f, 0.105882354080677f, 0.1215686276555061f, 1.0f);
        style.setColor(ImGuiCol.TabUnfocused, 0.0470588244497776f, 0.05490196123719215f, 0.07058823853731155f, 1.0f);
        style.setColor(ImGuiCol.TabUnfocusedActive, 0.0784313753247261f, 0.08627451211214066f, 0.1019607856869698f, 1.0f);
        style.setColor(ImGuiCol.PlotLines, 0.5215686559677124f, 0.6000000238418579f, 0.7019608020782471f, 1.0f);
        style.setColor(ImGuiCol.PlotLinesHovered, 0.03921568766236305f, 0.9803921580314636f, 0.9803921580314636f, 1.0f);
        style.setColor(ImGuiCol.PlotHistogram, 1.0f, 0.2901960909366608f, 0.5960784554481506f, 1.0f);
        style.setColor(ImGuiCol.PlotHistogramHovered, 0.9960784316062927f, 0.4745098054409027f, 0.6980392336845398f, 1.0f);
        style.setColor(ImGuiCol.TableHeaderBg, 0.0470588244497776f, 0.05490196123719215f, 0.07058823853731155f, 1.0f);
        style.setColor(ImGuiCol.TableBorderStrong, 0.0470588244497776f, 0.05490196123719215f, 0.07058823853731155f, 1.0f);
        style.setColor(ImGuiCol.TableBorderLight, 0.0f, 0.0f, 0.0f, 1.0f);
        style.setColor(ImGuiCol.TableRowBg, 0.1176470592617989f, 0.1333333402872086f, 0.1490196138620377f, 1.0f);
        style.setColor(ImGuiCol.TableRowBgAlt, 0.09803921729326248f, 0.105882354080677f, 0.1215686276555061f, 1.0f);
        style.setColor(ImGuiCol.TextSelectedBg, 0.2352941185235977f, 0.2156862765550613f, 0.5960784554481506f, 1.0f);
        style.setColor(ImGuiCol.DragDropTarget, 0.4980392158031464f, 0.5137255191802979f, 1.0f, 1.0f);
        style.setColor(ImGuiCol.NavHighlight, 0.4980392158031464f, 0.5137255191802979f, 1.0f, 1.0f);
        style.setColor(ImGuiCol.NavWindowingHighlight, 0.4980392158031464f, 0.5137255191802979f, 1.0f, 1.0f);
        style.setColor(ImGuiCol.NavWindowingDimBg, 0.196078434586525f, 0.1764705926179886f, 0.5450980663299561f, 0.501960813999176f);
        style.setColor(ImGuiCol.ModalWindowDimBg, 0.196078434586525f, 0.1764705926179886f, 0.5450980663299561f, 0.501960813999176f);


        // Window
        if (ImGui.begin(Main.MOD_NAME, ImGuiWindowFlags.NoResize | ImGuiWindowFlags.MenuBar)) {
            ImGui.setWindowSize(800, 600);

            if (ImGui.beginMenuBar()) {
                if (ImGui.beginMenu("Menu")) {
                    if (ImGui.menuItem("Save")) {
                        Main.getInstance().getConfigManager().save();
                    }
                    if (ImGui.menuItem("Close")) {
                        this.close();
                    }
                    ImGui.endMenu();
                }
                ImGui.endMenuBar();
            }

            ImGui.text("Minecraft " + SharedConstants.getGameVersion().getName() + " (" + SharedConstants.getGameVersion().getId() + ")" + " | " + mc.getSession().getUsername());
            ImGui.text("FPS: " + mc.fpsDebugString.split(" ")[0]);

            // Sidebar with module categories
            ImGui.beginChild("Categories", 200, 0, true);

            for (Module.Category category : Module.Category.values()) {
                if (ImGui.selectable(category.name(), category == selectedCategory)) {
                    selectedCategory = category;
                }
            }


            ImGui.endChild();

            // Main portion displaying modules for the selected category
            ImGui.sameLine();
            ImGui.beginChild("Modules");

            renderCategoryModules(selectedCategory);

            ImGui.endChild();

            // Render log tab
            LogsTab.render();
        }

        // End window
        ImGui.end();

        // Render
        ImGui.render();
        implGl3.renderDrawData(ImGui.getDrawData());

        // Draw info on the bottom right of the screen
//        context.drawTextWithShadow(textRenderer, "Enable debug to see logs tab.",
//                width - textRenderer.getWidth("Enable debug to see logs tab.") - 2, height - textRenderer.fontHeight - 2, 0xFFFFFFFF);

        super.render(context, mouseX, mouseY, delta);
    }

    /**
     * Renders the modules for a given category.
     *
     * @param category The category to render modules for
     */
    private void renderCategoryModules(Module.Category category) {
        for (Module module : Main.getInstance().getModuleManager().getModulesByCategory(category)) {
            enabledMap.put(module, new ImBoolean(module.isEnabled()));
            if (ImGui.collapsingHeader(module.getName(), ImGuiTreeNodeFlags.CollapsingHeader)) {
                ImGui.indent();
                renderModule(module);
                ImGui.unindent();
            }
            if (ImGui.isItemHovered()) {
                ImGui.setTooltip(module.getDescription());
            }
        }
    }

    /**
     * Renders a module and its settings.
     *
     * @param module The module to render
     */
    private void renderModule(Module module) {
        ImGui.checkbox("Toggle " + module.getName(), enabledMap.get(module));
        if (enabledMap.get(module).get() != module.isEnabled()) {
            module.toggle();
        }
        for (Setting setting : module.settings) {
            switch (setting.getClass().getSimpleName()) {
                case "BooleanSetting" -> {
                    BooleanSetting booleanSetting = (BooleanSetting) setting;
                    ImBoolean booleanValue = (ImBoolean) settingsMap.getOrDefault(setting, new ImBoolean(booleanSetting.isEnabled()));
                    settingsMap.put(setting, booleanValue);
                    ImGui.checkbox(setting.getName(), booleanValue);
                    if (booleanSetting.isEnabled() != booleanValue.get()) {
                        booleanSetting.setEnabled(booleanValue.get());
                    }
                }
                case "NumberSetting" -> {
                    NumberSetting numberSetting = (NumberSetting) setting;
                    float[] floatValue = (float[]) settingsMap.getOrDefault(setting, new float[]{(float) numberSetting.getValue()});
                    settingsMap.put(setting, floatValue);
                    ImGui.sliderFloat(setting.getName(), floatValue, (float) numberSetting.getMinimum(),
                            (float) numberSetting.getMaximum());
                    if (floatValue[0] != (float) numberSetting.getValue()) {
                        numberSetting.setValue(floatValue[0]);
                    }
                }
                case "ModeSetting" -> {
                    ModeSetting modeSetting = (ModeSetting) setting;
                    ImInt modeIndex = (ImInt) settingsMap.getOrDefault(setting, new ImInt(modeSetting.modes.indexOf(modeSetting.getMode())));
                    settingsMap.put(setting, modeIndex);
                    String[] modeNames = modeSetting.modes.toArray(new String[0]);
                    ImGui.combo(setting.getName(), modeIndex, modeNames);
                    if (modeIndex.get() != modeSetting.modes.indexOf(modeSetting.getMode())) {
                        modeSetting.setMode(modeSetting.modes.get(modeIndex.get()));
                    }
                }
                case "KeybindSetting" -> {
                    KeybindSetting keybindSetting = (KeybindSetting) setting;
                    if (binding && activeModule == module) { // Check if the module is active for keybinding changes
                        ImGui.text("Press a key to bind");
                        for (int i = 0; i < 512; i++) {
                            if (ImGui.isKeyPressed(i)) {
                                if (i == GLFW.GLFW_KEY_ESCAPE || i == GLFW.GLFW_KEY_BACKSPACE || i == GLFW.GLFW_KEY_DELETE) {
                                    keybindSetting.setKeyCode(-1);
                                } else {
                                    keybindSetting.setKeyCode(i);
                                }
                                binding = false;
                            }
                        }
                    } else {
                        String name = keybindSetting.getKeyCode() < 0 ? "NONE"
                                : InputUtil.fromKeyCode(keybindSetting.getKeyCode(), -1).getLocalizedText().getString();
                        if (ImGui.button("Bind: " + name)) {
                            activeModule = module; // Set the active module for keybind changes
                            binding = true;
                        }
                    }
                }

                case "StringSetting" -> {
                    final HashMap<Setting, ImString> stringSettingsMap = new HashMap<>();
                    StringSetting stringSetting = (StringSetting) setting;
                    ImString stringValue = stringSettingsMap.computeIfAbsent(setting, k -> new ImString(stringSetting.getString()));

                    if (ImGui.inputText(setting.getName(), stringValue, ImGuiInputTextFlags.CallbackResize)) {
                        stringSetting.setString(stringValue.get());
                    }
                }
                default -> ClientLogger.logger.warn("Unknown setting type: " + setting.getClass().getSimpleName());
            }
            if (ImGui.isItemHovered()) {
                ImGui.setTooltip(setting.getDescription());
            }
        }
    }

    /**
     * Should the gui close when the escape key is pressed?
     */
    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    /**
     * Called when the gui is closed.
     */
    @Override
    public void close() {
        CSGui.isOpen = false;
        mc.setScreen(null);
        implGl3.dispose();
        implGlfw.dispose();
        super.close();
    }
}
