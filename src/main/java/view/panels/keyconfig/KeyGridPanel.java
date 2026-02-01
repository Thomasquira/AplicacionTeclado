package view.panels.keyconfig;

import view.buttons.MacroButtonView;

import javax.swing.*;
import java.util.function.BiConsumer;

public class KeyGridPanel extends JPanel {

    private final MacroButtonView[] buttons = new MacroButtonView[6];
    private BiConsumer<Integer, MacroButtonView> listener;

    public KeyGridPanel() {
        setLayout(null);
        setOpaque(false);

        for (int i = 0; i < 6; i++) {
            final int index = i;
            buttons[i] = new MacroButtonView("Botón " + (i + 1));
            buttons[i].addActionListener(e -> notify(index));
            add(buttons[i]);
        }
    }

    public void setSelectionListener(BiConsumer<Integer, MacroButtonView> listener) {
        this.listener = listener;
    }

    private void notify(int index) {
        if (listener != null) listener.accept(index, buttons[index]);
    }

    public void highlight(int index) {
        clearSelection();
        buttons[index].setSelected(true);
    }

    public void clearSelection() {
        for (MacroButtonView b : buttons) b.setSelected(false);
    }

    @Override
    public void doLayout() {
        int spacing = 10;
        int keyWidth = 140;
        int keyHeight = 140;

        for (int i = 0; i < 6; i++) {
            int col = i % 2;
            int row = i / 2;

            buttons[i].setBounds(
                    col * (keyWidth + spacing),
                    row * (keyHeight + spacing),
                    keyWidth,
                    keyHeight
            );
        }
    }
}
