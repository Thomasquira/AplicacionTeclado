package model;

import java.io.Serializable;
import java.util.List;

public class Macro implements Serializable {

   private  String name;
    private List<String> actions;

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

    public void setName(String name) {
        this.name = name;
    }

    public void setActions(List<String> actions) {
        this.actions = actions;
    }
    
    
}
