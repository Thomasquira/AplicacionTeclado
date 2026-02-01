package view.panels;

import javax.swing.*;
import java.awt.*;

public class SlideToggleBar extends JPanel {

    private int targetX;
    private Timer timer;
    private boolean appSelected = true;

    public SlideToggleBar() {
        setOpaque(false);
        setBounds(0, 0, 185, 35); // mismo alto que el toggleBar
    }

    public void setSelected(boolean appSelected) {
        this.appSelected = appSelected;
        int w = getParent().getWidth() / 2;
        setLocation(appSelected ? 0 : w, 0);
        repaint();
    }

    public void slide(boolean appSelected) {
        this.appSelected = appSelected;
        int w = getParent().getWidth() / 2;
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

        int arc = 20;

        // sombra
        g2.setColor(new Color(0, 0, 0, 60));
        g2.fillRoundRect(0, 2, getWidth(), getHeight(), arc, arc);

        // cuerpo
        GradientPaint gradient = new GradientPaint(
                0, 0, new Color(25, 210, 80).brighter(),
                0, getHeight(), new Color(25, 210, 80).darker()
        );
        g2.setPaint(gradient);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
        
        Font base = g2.getFont(); 
        Font boldBig = base.deriveFont(Font.BOLD, base.getSize() + 2); 
        g2.setFont(boldBig);

        // texto
        g2.setColor(Color.WHITE);
        String text = appSelected ? "APP" : "URL";
        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textAscent = fm.getAscent();
        g2.drawString(
                text,
                (getWidth() - textWidth) / 2,
                (getHeight() + textAscent) / 2 - 1
        );

        g2.dispose();
    }
}
