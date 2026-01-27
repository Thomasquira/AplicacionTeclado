package model.hardware;

import model.macro.Macro;
import java.io.Serializable;

public class Key implements Serializable {

    private final int id;
    private Macro macro;

    public Key(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public Macro getMacro() {
        return macro;
    }

    public void setMacro(Macro macro) {
        this.macro = macro;
    }
}
