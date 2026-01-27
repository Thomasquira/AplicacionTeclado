package model.macro;

import java.io.Serializable;
import java.util.List;

public class Macro implements Serializable {

    private final String name;
    private final List<String> actions;

    public Macro(String name, List<String> actions) {
        this.name = name;
        this.actions = actions;
    }

    public String getName() {
        return name;
    }

    public List<String> getActions() {
        return actions;
    }
}
