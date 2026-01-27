package model.hardware;

import java.io.Serializable;

public class Knob implements Serializable {

    public enum Function {
        VOLUME,
        BRIGHTNESS,
        SCROLL,
        ZOOM
    }

    private final int id;
    private Function function;

    public Knob(int id, Function function) {
        this.id = id;
        this.function = function;
    }

    public int getId() {
        return id;
    }

    public Function getFunction() {
        return function;
    }

    public void setFunction(Function function) {
        this.function = function;
    }
}
