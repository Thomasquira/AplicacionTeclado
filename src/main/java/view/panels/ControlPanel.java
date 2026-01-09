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

        configureButton(btnKeys);
        configureButton(btnProfiles);

        add(Box.createVerticalStrut(20));
        add(btnKeys);
        add(Box.createVerticalStrut(8));
        add(btnProfiles);

        add(Box.createVerticalGlue());
    }

    // =========================
    // CONFIGURACIÓN DE ANCHO
    // =========================
    private void configureButton(ControlPanelButton btn) {
        int height = 52;

        btn.setAlignmentX(Component.CENTER_ALIGNMENT);

        btn.setMinimumSize(new Dimension(0, height));
        btn.setPreferredSize(new Dimension(190, height));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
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
