package view;

import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {

    private JButton btnKeys, btnKnobs, btnProfiles;

    public ControlPanel() {

        setLayout(new GridLayout(10, 1, 5, 5));
        setPreferredSize(new Dimension(170, 600));
        setBackground(new Color(30, 30, 60)); // mismo azul oscuro de los otros paneles

        btnKeys = createStyledButton("Configurar teclas");
        btnKnobs = createStyledButton("Configurar potenciómetros");
        btnProfiles = createStyledButton("Perfiles");

        add(btnKeys);
        add(btnKnobs);
        add(btnProfiles);
    }

    // Método para crear botones con estilo uniforme
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(new Color(70, 70, 100)); 
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createLineBorder(new Color(30, 30, 70), 2)); 
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        return btn;
    }

    public JButton getBtnKeys() {
        return btnKeys;
    }

    public JButton getBtnKnobs() {
        return btnKnobs;
    }

    public JButton getBtnProfiles() {
        return btnProfiles;
    }
}
