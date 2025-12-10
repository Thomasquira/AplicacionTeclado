package model;

import java.io.Serializable;
import java.util.List;

public class Profile implements Serializable {

    private String name;
    private List<KeyConfig> keys;
    private List<KnobConfig> knobs;

    public Profile(String name, List<KeyConfig> keys, List<KnobConfig> knobs) {
        this.name = name;
        this.keys = keys;
        this.knobs = knobs;
    }

    public String getName() { return name; }
    public List<KeyConfig> getKeys() { return keys; }
    public List<KnobConfig> getKnobs() { return knobs; }
}
