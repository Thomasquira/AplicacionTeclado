package view;

import javax.swing.*;
import java.awt.*;

public class AnimatedPanel extends JPanel {

    private float alpha = 0f;

    public AnimatedPanel(JPanel content) {
        setLayout(new BorderLayout());
        add(content);
        startFade();
    }

    private void startFade() {
        Timer timer = new Timer(15, e -> {
            alpha += 0.05f;
            if (alpha >= 1f) {
                alpha = 1f;
                ((Timer) e.getSource()).stop();
            }
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setComposite(AlphaComposite.getInstance(
                AlphaComposite.SRC_OVER, alpha));
        super.paintChildren(g2);
        g2.dispose();
    }
}
