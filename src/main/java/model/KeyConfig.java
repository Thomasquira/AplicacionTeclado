package model;

import java.io.Serializable;

public class KeyConfig implements Serializable {

    private int keyId;
    private Macro macro;

    public KeyConfig(int keyId, Macro macro) {
        this.keyId = keyId;
        this.macro = macro;
    }

    public int getKeyId() { return keyId; }
    public Macro getMacro() { return macro; }

    public void setMacro(Macro macro) { this.macro = macro; }
}
