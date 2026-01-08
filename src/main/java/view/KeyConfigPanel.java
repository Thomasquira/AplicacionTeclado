package view;

import javax.swing.*;
import java.awt.*;

public class KeyConfigPanel extends JPanel {

    private MacroButtonView[] macroButtons = new MacroButtonView[6];
    private KnobButtonView knobTop, knobBottom;
    private JPanel configPanel;
    private JComponent selectedElement; // puede ser botón o knob

    public KeyConfigPanel() {
        setLayout(null);
        setBackground(new Color(22, 25, 45));

        // Panel inferior
        configPanel = new JPanel();
        configPanel.setBackground(new Color(32, 36, 65));
        configPanel.setBorder(
                BorderFactory.createLineBorder(new Color(15, 18, 35), 2));
        configPanel.setLayout(null);
        add(configPanel);

        // Macro botones (teclas)
        for (int i = 0; i < 6; i++) {
            macroButtons[i] = new MacroButtonView("Botón " + (i + 1));
            add(macroButtons[i]);

            final MacroButtonView btn = macroButtons[i];
            btn.addActionListener(e -> selectElement(btn));
        }

        // Potenciómetros (Knobs)
        knobTop = new KnobButtonView();
        knobBottom = new KnobButtonView();
        knobTop.setSelected(true);
        selectedElement = knobTop; // inicial

        knobTop.addActionListener(e -> selectElement(knobTop));
        knobBottom.addActionListener(e -> selectElement(knobBottom));

        add(knobTop);
        add(knobBottom);
    }

    // Selección exclusiva: solo un elemento puede estar verde
    private void selectElement(JComponent element) {
        if (selectedElement != null && selectedElement != element) {
            if (selectedElement instanceof MacroButtonView mb) {
                mb.setSelected(false);
            } else if (selectedElement instanceof KnobButtonView kb) {
                kb.setSelected(false);
            }
        }

        if (element instanceof MacroButtonView mb) {
            mb.setSelected(true);
        } else if (element instanceof KnobButtonView kb) {
            kb.setSelected(true);
        }

        selectedElement = element;
    }

    @Override
    public void doLayout() {
        super.doLayout();

        int panelWidth = getWidth();
        int panelHeight = getHeight();

        // Tamaños de botones reducidos un 3%
        int buttonWidth = (int)(140 * 0.97);
        int buttonHeight = (int)(140 * 0.97);
        int spacing = 1;

        int totalButtonWidth = buttonWidth * 3 + spacing * 2;

        // Movemos las teclas un poco a la izquierda
        int startX = (panelWidth - totalButtonWidth) / 2 - 60;
        int startY = 30;

        for (int i = 0; i < 6; i++) {
            int col = i % 3;
            int row = i / 3;

            macroButtons[i].setBounds(
                    startX + col * (buttonWidth + spacing),
                    startY + row * (buttonHeight + spacing),
                    buttonWidth,
                    buttonHeight
            );
        }

        // Potenciómetros a la derecha, uno encima del otro, un poco más abajo
        int knobSize = (int)(100); // reducido 2% para glow
        int knobSpacing = 40;
        int knobX = startX + totalButtonWidth + 40;
        int knobYOffset = 15; // ajuste vertical pequeño
        int knobY = startY + knobYOffset;

        knobTop.setBounds(knobX, knobY, knobSize, knobSize);
        knobBottom.setBounds(knobX, knobY + knobSize + knobSpacing, knobSize, knobSize);

        // Panel inferior
        int panelY = panelHeight / 2;
        int panelHeightConfig = panelHeight - panelY - 20;
        configPanel.setBounds(20, panelY, panelWidth - 40, panelHeightConfig);
    }

    public JPanel getConfigPanel() {
        return configPanel;
    }
}
