package view.panels;

import view.buttons.MacroButtonView;
import view.buttons.KnobButtonView;

import javax.swing.*;
import java.awt.*;
import model.Knob;
import view.KeyConfigListener;

public class KeyConfigPanel extends JPanel {

    private KeyConfigListener listener;
    private int selectedKey = -1;

    private final MacroButtonView[] macroButtons = new MacroButtonView[6];
    private final KnobButtonView knobTop;
    private final KnobButtonView knobBottom;

    public KeyConfigPanel() {

        setLayout(null);
        setBackground(new Color(22, 25, 45));

        for (int i = 0; i < 6; i++) {
            final int id = i;
            macroButtons[i] = new MacroButtonView("Botón " + (i + 1));
            macroButtons[i].addActionListener(e -> {
                selectedKey = id;
                if (listener != null) listener.onMacroSelected(id);
            });
            add(macroButtons[i]);
        }

        knobTop = new KnobButtonView();
        knobBottom = new KnobButtonView();

        knobTop.addActionListener(e -> {
            if (listener != null)
                listener.onKnobFunctionChanged(0, Knob.Function.VOLUME);
        });

        knobBottom.addActionListener(e -> {
            if (listener != null)
                listener.onKnobFunctionChanged(1, Knob.Function.BRIGHTNESS);
        });

        add(knobTop);
        add(knobBottom);
    }

    public void setListener(KeyConfigListener listener) {
        this.listener = listener;
    }

    @Override
    public void doLayout() {

        int spacing = 10;
        int startX = 20;
        int startY = 20;

        int knobSize = 100;
        int keySize = 140;

        knobTop.setBounds(startX, startY, knobSize, knobSize);
        knobBottom.setBounds(startX + keySize + spacing, startY, knobSize, knobSize);

        int y = startY + knobSize + spacing;

        for (int i = 0; i < macroButtons.length; i++) {
            macroButtons[i].setBounds(
                    startX + (i % 2) * (keySize + spacing),
                    y + (i / 2) * (keySize + spacing),
                    keySize,
                    keySize
            );
        }
    }
}
