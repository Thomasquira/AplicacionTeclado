package view.panels;

import javax.swing.*;
import java.awt.*;

public class OptionsPanel extends JPanel {

    private int arc = 30;

    public OptionsPanel() {
        setOpaque(false); // permitimos dibujar bordes y sombra personalizados
        setLayout(null);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fondo redondeado
        g2.setColor(new Color(32, 36, 65));
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);

        // Contorno sutil
        g2.setColor(new Color(15, 18, 35));
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);

        g2.dispose();
        super.paintComponent(g);
    }
}
