package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class KnobButtonView extends JButton {

    private boolean hover = false;
    private boolean selected = false;

    private float glowLevel = 0f;
    private Timer glowTimer;

    private static final int GLOW_MARGIN = 8;

    // Cuerpo
    private static final Color BODY_TOP = new Color(80, 88, 150);
    private static final Color BODY_BOTTOM = new Color(48, 54, 100);

    // Glow
    private static final Color GLOW_HOVER = new Color(50, 150, 255);
    private static final Color GLOW_SELECTED = new Color(25, 210, 80);

    public KnobButtonView() {
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);

        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension(96, 96));

        initHoverAnimation();
    }

    // =========================
    // HOVER + ANIMACIÓN
    // =========================
    private void initHoverAnimation() {
        glowTimer = new Timer(16, e -> animateGlow());

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hover = true;
                glowTimer.start();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hover = false;
                glowTimer.start();
            }
        });
    }

    private void animateGlow() {
        float target = (hover || selected) ? 1f : 0f;
        float speed = 0.07f;

        if (glowLevel < target) {
            glowLevel = Math.min(glowLevel + speed, target);
        } else if (glowLevel > target) {
            glowLevel = Math.max(glowLevel - speed, target);
        }

        repaint();

        if (glowLevel == target) {
            glowTimer.stop();
        }
    }

    // =========================
    // SELECCIÓN
    // =========================
    @Override
    public void setSelected(boolean sel) {
        selected = sel;
        glowTimer.start();
    }

    public boolean isSelected() {
        return selected;
    }

    // =========================
    // PINTADO
    // =========================
    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        int size = Math.min(w, h) - GLOW_MARGIN * 2;
        int x = (w - size) / 2;
        int y = (h - size) / 2;

        Shape knobShape = new Ellipse2D.Float(x, y, size, size);

        // 🔥 Glow
        if (glowLevel > 0f) {
            paintGlow(g2, x, y, size);
        }

        // 🎨 Cuerpo
        GradientPaint body = new GradientPaint(
                0, y, BODY_TOP,
                0, y + size, BODY_BOTTOM
        );
        g2.setPaint(body);
        g2.fill(knobShape);

        // 🟢 Borde
        g2.setColor(new Color(20, 25, 45));
        g2.setStroke(new BasicStroke(2));
        g2.draw(knobShape);

        // ➖ Indicador
        g2.setStroke(new BasicStroke(3));
        g2.setColor(Color.WHITE);

        int cx = w / 2;
        int cy = h / 2;
        int len = size / 2 - 10;
        g2.drawLine(cx, cy, cx, cy - len);

        g2.dispose();
    }

    // =========================
    // GLOW CIRCULAR REDUCIDO
    // =========================
    private void paintGlow(Graphics2D g2, int x, int y, int size) {

        int steps = 12;       // menos pasos para glow más compacto
        int radius = 8;       // un poco más pequeño
        Color glowColor = selected ? GLOW_SELECTED : GLOW_HOVER;

        for (int i = steps; i >= 1; i--) {

            float progress = i / (float) steps;
            float alpha = progress * progress * glowLevel;

            g2.setComposite(AlphaComposite.getInstance(
                    AlphaComposite.SRC_OVER,
                    alpha * 0.2f // ligeramente menos intenso
            ));

            float grow = radius * progress;

            Shape glow = new Ellipse2D.Float(
                    x - grow,
                    y - grow,
                    size + grow * 2,
                    size + grow * 2
            );

            g2.setColor(glowColor);
            g2.fill(glow);
        }

        g2.setComposite(AlphaComposite.SrcOver);
    }
}
