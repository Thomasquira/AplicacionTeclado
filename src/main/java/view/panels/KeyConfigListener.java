package view.panels;

import model.hardware.Knob;

public interface KeyConfigListener {

    void onMacroSelected(int keyIndex);

    void onAssignAppToKey(int keyIndex, String app);

    void onAssignUrlToKey(int keyIndex, String url);

    void onKnobFunctionChanged(int knobIndex, Knob.Function function);
}
