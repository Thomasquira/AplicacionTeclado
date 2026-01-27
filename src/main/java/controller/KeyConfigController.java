package controller;

import model.hardware.Key;
import model.hardware.Knob;
import model.macro.Macro;
import view.panels.KeyConfigListener;

import java.util.List;

public class KeyConfigController implements KeyConfigListener {

    private final List<Key> keys;
    private final List<Knob> knobs;

    public KeyConfigController(List<Key> keys, List<Knob> knobs) {
        this.keys = keys;
        this.knobs = knobs;
    }

    @Override
    public void onMacroSelected(int keyId) {
        // reservado para futuras mejoras
    }

    @Override
    public void onAssignAppToKey(int keyId, String appName) {
        keys.get(keyId).setMacro(
                new Macro(appName, List.of("OPEN_APP:" + appName))
        );
    }

    @Override
    public void onAssignUrlToKey(int keyId, String url) {
        keys.get(keyId).setMacro(
                new Macro("URL", List.of("OPEN_URL:" + url))
        );
    }

    @Override
    public void onKnobFunctionChanged(int knobId, Knob.Function function) {
        knobs.get(knobId).setFunction(function);
    }
}
