package model;

import java.io.Serializable;

public class KnobConfig implements Serializable {

    private int knobId;
    private String function;

    public KnobConfig(int knobId, String function) {
        this.knobId = knobId;
        this.function = function;
    }

    public int getKnobId() { return knobId; }
    public String getFunction() { return function; }

    public void setFunction(String function) { this.function = function; }
}
