package view.panels;

import javax.swing.*;
import java.awt.*;

public class SlideToggleBar extends JPanel {
    private int targetX;
    private Timer timer;
    private boolean appSelected = true;

    public SlideToggleBar() {
        setOpaque(false); // Para dibujar bordes y sombra personalizados
        setBounds(0, 0, 185, 35);
    }

    public void slide(boolean appSelected) {
        this.appSelected = appSelected;
        int w = getParent().getWidth() / 2; // Ancho de cada sección
        targetX = appSelected ? 0 : w;

        if (timer != null && timer.isRunning()) timer.stop();

        timer = new Timer(5, e -> {
            int dx = (targetX - getX()) / 3;
            if (dx == 0) dx = targetX > getX() ? 1 : -1;
            setLocation(getX() + dx, 0);
            repaint();
            if (Math.abs(getX() - targetX) < 2) {
                setLocation(targetX, 0);
                ((Timer) e.getSource()).stop();
            }
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int arc = 20;

        // Fondo con sombra (profundidad)
        g2.setColor(new Color(0, 0, 0, 50)); // sombra semitransparente
        g2.fillRoundRect(2, 2, width - 4, height - 4, arc, arc);

        // Gradiente para darle volumen
        GradientPaint gradient = new GradientPaint(
                0, 0, new Color(25, 210, 80).brighter(),
                0, height, new Color(25, 210, 80).darker()
        );
        g2.setPaint(gradient);
        g2.fillRoundRect(0, 0, width - 4, height - 4, arc, arc);

        // Contorno blanco sutil
        g2.setColor(new Color(255, 255, 255, 100));
        g2.drawRoundRect(0, 0, width - 5, height - 5, arc, arc);

        // Texto centrado
        g2.setColor(Color.WHITE);
        String text = appSelected ? "Aplicación" : "URL";
        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textHeight = fm.getAscent();
        g2.drawString(text, (width - textWidth) / 2, (height + textHeight / 2) / 2);

        g2.dispose();
    }
}
