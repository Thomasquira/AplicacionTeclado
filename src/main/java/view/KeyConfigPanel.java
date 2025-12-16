package view;

import java.awt.*;
import javax.swing.*;

public class KeyConfigPanel extends JPanel {

    private MacroButtonView[] macroButtons = new MacroButtonView[6];
    private JPanel configPanel;
    private MacroButtonView selectedButton;

    public KeyConfigPanel() {
        setLayout(null);
        setBackground(new Color(22, 25, 45));

        configPanel = new JPanel();
        configPanel.setBackground(new Color(32, 36, 65));
        configPanel.setBorder(
                BorderFactory.createLineBorder(new Color(15, 18, 35), 2));
        configPanel.setLayout(null);
        add(configPanel);

        for (int i = 0; i < 6; i++) {
            macroButtons[i] = new MacroButtonView("Botón " + (i + 1));
            add(macroButtons[i]);

            final MacroButtonView btn = macroButtons[i];
            btn.addActionListener(e -> selectButton(btn));
        }
    }

    private void selectButton(MacroButtonView btn) {
        if (selectedButton != null) {
            selectedButton.setSelected(false);
        }
        btn.setSelected(true);
        selectedButton = btn;
    }

    @Override
    public void doLayout() {
        super.doLayout();

        int panelWidth = getWidth();
        int panelHeight = getHeight();

        // 👇 MÁS GRANDES PARA QUE EL GLOW ENTRE
        int buttonWidth = 140;
        int buttonHeight = 140;
        int spacing = 1;

        int totalButtonWidth = buttonWidth * 3 + spacing * 2;
        int startX = (panelWidth - totalButtonWidth) / 2;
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

        int panelY = panelHeight / 2;
        int panelHeightConfig = panelHeight - panelY - 20;
        configPanel.setBounds(20, panelY, panelWidth - 40, panelHeightConfig);
    }

    public JPanel getConfigPanel() {
        return configPanel;
    }
}
