package model;

import java.util.List;

public class MacroManager {

    public Macro createMacro(String name, List<String> actions) {
        return new Macro(name, actions);
    }

    public void updateMacro(Macro macro, String newName, List<String> newActions) {
        macro.setName(newName);
        macro.setActions(newActions);
    }
}
