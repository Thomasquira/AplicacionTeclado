package view.panels;

import view.buttons.ControlPanelButton;
import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {

    private ControlPanelButton btnKeys;
    private ControlPanelButton btnProfiles;

    public ControlPanel() {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(190, 700));
        setBackground(new Color(22, 25, 45));

        btnKeys = new ControlPanelButton("Teclas");
        btnProfiles = new ControlPanelButton("Perfiles");

        // Estado inicial
        btnKeys.setSelected(true);

        // Listeners
        btnKeys.addActionListener(e -> select(btnKeys));
        btnProfiles.addActionListener(e -> select(btnProfiles));

        // Configuración de ancho (solo aquí)
        btnKeys.setButtonWidth(180);
        btnProfiles.setButtonWidth(180);

        btnKeys.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnProfiles.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(Box.createVerticalStrut(20));
        add(btnKeys);
        add(Box.createVerticalStrut(8));
        add(btnProfiles);

        add(Box.createVerticalGlue());
    }

    // =========================
    // SELECCIÓN ÚNICA
    // =========================
    private void select(ControlPanelButton selectedBtn) {
        btnKeys.setSelected(false);
        btnProfiles.setSelected(false);

        selectedBtn.setSelected(true);
    }

    // =========================
    // GETTERS
    // =========================
    public JButton getBtnKeys() {
        return btnKeys;
    }

    public JButton getBtnProfiles() {
        return btnProfiles;
    }
}
