/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author thomas
 */
public class Knob implements Serializable{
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
