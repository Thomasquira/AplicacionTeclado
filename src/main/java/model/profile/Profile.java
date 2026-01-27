package model.profile;

import model.hardware.Key;
import model.hardware.Knob;

import java.io.Serializable;
import java.util.List;

public class Profile implements Serializable {

    private final String name;
    private final List<Key> keys;
    private final List<Knob> knobs;

    public Profile(String name, List<Key> keys, List<Knob> knobs) {
        this.name = name;
        this.keys = keys;
        this.knobs = knobs;
    }

    public String getName() {
        return name;
    }

    public List<Key> getKeys() {
        return keys;
    }

    public List<Knob> getKnobs() {
        return knobs;
    }
}
