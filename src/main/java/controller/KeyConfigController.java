package controller;

import model.hardware.Key;
import model.hardware.Knob;
import model.macro.Macro;
import model.macro.MacroFactory;
import model.profile.Profile;
import view.panels.KeyConfigListener;

public class KeyConfigController implements KeyConfigListener {

    private final Key[] keys;
    private final Knob[] knobs;
    private final Profile profile;

    public KeyConfigController(Profile profile) {
        this.profile = profile;
        this.keys = profile.getKeys().toArray(new Key[0]);
        this.knobs = profile.getKnobs().toArray(new Knob[0]);
    }

    @Override
    public void onMacroSelected(int keyIndex) {
        System.out.println("[CTRL] Tecla seleccionada: " + keyIndex);
    }

    @Override
    public void onAssignAppToKey(int keyIndex, String app) {
        if (keyIndex < 0 || keyIndex >= keys.length) return;

        Macro macro = MacroFactory.createAppMacro(app);
        keys[keyIndex].setMacro(macro);

        System.out.println("[CTRL] Asignada app '" + app + "' a tecla " + keyIndex);
    }

    @Override
    public void onAssignUrlToKey(int keyIndex, String url) {
        if (keyIndex < 0 || keyIndex >= keys.length) return;

        Macro macro = MacroFactory.createUrlMacro(url);
        keys[keyIndex].setMacro(macro);

        System.out.println("[CTRL] Asignada URL '" + url + "' a tecla " + keyIndex);
    }

    @Override
    public void onKnobFunctionChanged(int knobIndex, Knob.Function function) {
        if (knobIndex < 0 || knobIndex >= knobs.length) return;

        knobs[knobIndex].setFunction(function);
        System.out.println("[CTRL] Knob " + knobIndex + " → " + function);
    }

    public Profile getProfile() {
        return profile;
    }
}
