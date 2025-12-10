package view;

import java.awt.*;
import javax.swing.*;

public class KeyConfigPanel extends JPanel {

    private MacroButtonView[] macroButtons = new MacroButtonView[6];
    private JPanel configPanel;
    private MacroButtonView selectedButton;

    public KeyConfigPanel() {
        setLayout(null);
        setBackground(new Color(30, 30, 60));

        // Crear panel de configuración (ocupa la mitad inferior)
        configPanel = new JPanel();
        configPanel.setBackground(new Color(50, 50, 90));
        configPanel.setBorder(BorderFactory.createLineBorder(new Color(30,30,70)));
        configPanel.setLayout(null); 
        add(configPanel);

        // Crear botones
        for (int i = 0; i < 6; i++) {
            macroButtons[i] = new MacroButtonView("Botón " + (i + 1));
            add(macroButtons[i]);

            // Capturar el botón en una variable final para el lambda
            final MacroButtonView btn = macroButtons[i];
            macroButtons[i].addActionListener(e -> selectButton(btn));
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

        // Distribución de botones (3x2)
        int buttonWidth = 120;
        int buttonHeight = 120;
        int spacing = 30;
        int totalButtonWidth = buttonWidth * 3 + spacing * 2;
        int startX = (panelWidth - totalButtonWidth) / 2;
        int startY = 20;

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

        // Panel de configuración: mitad inferior del panel
        int panelY = panelHeight / 2;
        int panelHeightConfig = panelHeight - panelY - 20; // margen inferior
        configPanel.setBounds(20, panelY, panelWidth - 40, panelHeightConfig);
    }

    public JPanel getConfigPanel() {
        return configPanel;
    }
}
