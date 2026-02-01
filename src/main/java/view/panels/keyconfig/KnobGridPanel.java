package view.panels.keyconfig;

import view.buttons.KnobButtonView;

import javax.swing.*;
import java.util.function.BiConsumer;

public class KnobGridPanel extends JPanel {

    private final KnobButtonView[] knobs = new KnobButtonView[2];
    private BiConsumer<Integer, KnobButtonView> listener;

    public KnobGridPanel() {
        setLayout(null);
        setOpaque(false);

        knobs[0] = new KnobButtonView();
        knobs[1] = new KnobButtonView();

        knobs[0].addActionListener(e -> notify(0));
        knobs[1].addActionListener(e -> notify(1));

        add(knobs[0]);
        add(knobs[1]);
    }

    public void setSelectionListener(BiConsumer<Integer, KnobButtonView> listener) {
        this.listener = listener;
    }

    private void notify(int index) {
        if (listener != null) listener.accept(index, knobs[index]);
    }

    public void highlight(int index) {
        knobs[0].setSelected(false);
        knobs[1].setSelected(false);
        knobs[index].setSelected(true);
    }

    public void clearSelection() {
        knobs[0].setSelected(false);
        knobs[1].setSelected(false);
    }

    public void selectInitial() {
        highlight(0);
        if (listener != null) listener.accept(0, knobs[0]);
    }

    @Override
    public void doLayout() {

        // === MISMAS MEDIDAS QUE LAS COLUMNAS DE LOS KEYS ===
        int keyWidth = 140;
        int spacing = 10;
        int knobSize = 100;

        // Columna 1 = x = 0
        int col1X = 0;

        // Columna 2 = keyWidth + spacing
        int col2X = keyWidth + spacing;

        // Centrar knob dentro de su columna
        int offset = (keyWidth - knobSize) / 2;

        knobs[0].setBounds(col1X + offset, 0, knobSize, knobSize);
        knobs[1].setBounds(col2X + offset, 0, knobSize, knobSize);
    }
}
