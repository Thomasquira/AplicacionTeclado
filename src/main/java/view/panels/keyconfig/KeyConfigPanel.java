package view.panels.keyconfig;

import view.panels.KeyConfigListener;
import view.panels.OptionsPanel;
import view.buttons.MacroButtonView;
import view.buttons.KnobButtonView;

import javax.swing.*;
import java.awt.*;

public class KeyConfigPanel extends JPanel {

    private final KnobGridPanel knobGrid;
    private final KeyGridPanel keyGrid;
    private final KeyOptionsPanel keyOptions;
    private final KnobOptionsPanel knobOptions;

    private final CardLayout optionsLayout;
    private final OptionsPanel optionsContainer;

    public KeyConfigPanel() {
        setLayout(null);
        setBackground(new Color(22, 25, 45));

        knobGrid = new KnobGridPanel();
        keyGrid = new KeyGridPanel();
        keyOptions = new KeyOptionsPanel();
        knobOptions = new KnobOptionsPanel();

        optionsLayout = new CardLayout();
        optionsContainer = new OptionsPanel();
        optionsContainer.setLayout(optionsLayout);

        optionsContainer.add(keyOptions, "KEY");
        optionsContainer.add(knobOptions, "KNOB");

        add(knobGrid);
        add(keyGrid);
        add(optionsContainer);

        knobGrid.setSelectionListener(this::onKnobSelected);
        keyGrid.setSelectionListener(this::onKeySelected);

        knobGrid.selectInitial();
    }

    public void setListener(KeyConfigListener listener) {
        keyOptions.setListener(listener);
        knobOptions.setListener(listener);
    }

    private void onKeySelected(int index, MacroButtonView btn) {
        optionsLayout.show(optionsContainer, "KEY");
        keyOptions.loadStateForKey(index);
        keyGrid.highlight(index);
        knobGrid.clearSelection();
    }

    private void onKnobSelected(int index, KnobButtonView btn) {
        optionsLayout.show(optionsContainer, "KNOB");
        knobOptions.loadStateForKnob(index);
        knobGrid.highlight(index);
        keyGrid.clearSelection();
    }

    @Override
    public void doLayout() {

        int spacing = 10;
        int startX = 20;
        int startY = 20;

        int knobSize = 100;
        int keyWidth = 140;
        int keyHeight = 140;

        knobGrid.setBounds(
                startX,
                startY,
                keyWidth * 2 + spacing,
                knobSize
        );

        keyGrid.setBounds(
                startX,
                startY + knobSize + spacing,
                keyWidth * 2 + spacing,
                keyHeight * 3 + spacing * 2
        );

        int optionsX = startX + 2 * keyWidth + spacing * 2;

        optionsContainer.setBounds(
                optionsX,
                startY,
                getWidth() - optionsX - 20,
                getHeight() - startY - 20
        );
    }
}
