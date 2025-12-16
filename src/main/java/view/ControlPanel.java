package view;

import java.awt.*;
import javax.swing.*;

public class ControlPanel extends JPanel {

    private JButton btnKeys, btnKnobs, btnProfiles;

    public ControlPanel() {

        setLayout(new GridLayout(10, 1, 10, 10));
        setPreferredSize(new Dimension(190, 700));
        setBackground(new Color(22, 25, 45));

        btnKeys = createStyledButton("Teclas");
        btnKnobs = createStyledButton("Potenciómetros");
        btnProfiles = createStyledButton("Perfiles");

        add(btnKeys);
        add(btnKnobs);
        add(btnProfiles);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(new Color(55, 60, 110));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createLineBorder(new Color(15, 18, 35), 2));
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public JButton getBtnKeys() { return btnKeys; }
    public JButton getBtnKnobs() { return btnKnobs; }
    public JButton getBtnProfiles() { return btnProfiles; }
}
