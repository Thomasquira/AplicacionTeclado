package view.panels.keyconfig;

import model.hardware.Knob;
import view.panels.KeyConfigListener;

import javax.swing.*;
import java.awt.*;

public class KnobOptionsPanel extends JPanel {

    private KeyConfigListener listener;

    private final Knob.Function[] functions = new Knob.Function[2];
    private int currentKnob = 0;

    private final JRadioButton rbVolume;
    private final JRadioButton rbBrightness;
    private final ButtonGroup group;

    public KnobOptionsPanel() {
        setLayout(null);
        setOpaque(false);

        functions[0] = Knob.Function.VOLUME;
        functions[1] = Knob.Function.BRIGHTNESS;

        rbVolume = new JRadioButton("Volumen");
        rbBrightness = new JRadioButton("Brillo de pantalla");

        rbVolume.setForeground(Color.WHITE);
        rbBrightness.setForeground(Color.WHITE);

        rbVolume.setBackground(new Color(32, 36, 65));
        rbBrightness.setBackground(new Color(32, 36, 65));

        group = new ButtonGroup();
        group.add(rbVolume);
        group.add(rbBrightness);

        rbVolume.setBounds(20, 20, 200, 30);
        rbBrightness.setBounds(20, 60, 200, 30);

        add(rbVolume);
        add(rbBrightness);

        rbVolume.addActionListener(e -> updateFunction(Knob.Function.VOLUME));
        rbBrightness.addActionListener(e -> updateFunction(Knob.Function.BRIGHTNESS));
    }

    private void updateFunction(Knob.Function f) {
        functions[currentKnob] = f;

        if (listener != null) {
            listener.onKnobFunctionChanged(currentKnob, f);
        }
    }

    public void setListener(KeyConfigListener listener) {
        this.listener = listener;
    }

    public void loadStateForKnob(int index) {
        currentKnob = index;

        Knob.Function f = functions[index];

        if (f == Knob.Function.VOLUME) {
            rbVolume.setSelected(true);
        } else {
            rbBrightness.setSelected(true);
        }
    }
}
