package cafe.omada.client.setting.settings;

import cafe.omada.client.setting.Setting;
import imgui.ImGui;
import imgui.type.ImString;

/* TODO make it work */
public class StringSetting extends Setting {
    public ImString imString;

    public StringSetting(String name, String description) {
        super(name, description);
        this.imString = new ImString();
    }

    /**
     * Gets the value of the setting.
     */
    public String getString() {
        return imString.get();
    }

    /**
     * Sets the value of the setting.
     *
     * @param value value to set
     */
    public void setString(String value) {
        imString.set(value);
    }

    /**
     * Display the setting using ImGui.
     */
    public void display() {
        ImGui.inputText(name, imString);
    }
}
