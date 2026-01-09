package view.buttons;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class KnobButtonView extends JButton {

    // =========================
    // ESTADO
    // =========================
    private boolean hover;
    private boolean selected;

    private float glowLevel;
    private final Timer glowTimer;

    // =========================
    // CONFIGURACIÓN VISUAL
    // =========================
    private static final int GLOW_MARGIN = 8;

    private static final Color BODY_TOP = new Color(80, 88, 150);
    private static final Color BODY_BOTTOM = new Color(48, 54, 100);

    private static final Color GLOW_HOVER = new Color(50, 150, 255);
    private static final Color GLOW_SELECTED = new Color(25, 210, 80);

    private static final int GLOW_STEPS = 12;
    private static final int GLOW_RADIUS = 8;
    private static final float GLOW_INTENSITY = 0.2f;
    private static final float GLOW_SPEED = 0.07f;

    public KnobButtonView() {

        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);

        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension(96, 96));

        glowTimer = new Timer(16, e -> updateGlow());
        initMouseBehavior();
    }

    // =========================
    // INTERACCIÓN
    // =========================
    private void initMouseBehavior() {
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

    @Override
    public void setSelected(boolean selected) {
        this.selected = selected;
        glowTimer.start();
    }

    public boolean isSelected() {
        return selected;
    }

    // =========================
    // ANIMACIÓN GLOW
    // =========================
    private void updateGlow() {

        float target = (hover || selected) ? 1f : 0f;

        if (glowLevel < target) {
            glowLevel = Math.min(glowLevel + GLOW_SPEED, target);
        } else if (glowLevel > target) {
            glowLevel = Math.max(glowLevel - GLOW_SPEED, target);
        }

        repaint();

        if (glowLevel == target) {
            glowTimer.stop();
        }
    }

    // =========================
    // PINTADO
    // =========================
    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        int size = Math.min(w, h) - GLOW_MARGIN * 2;
        int x = (w - size) / 2;
        int y = (h - size) / 2;

        Ellipse2D knob = new Ellipse2D.Float(x, y, size, size);

        if (glowLevel > 0f) {
            paintGlow(g2, x, y, size);
        }

        paintBody(g2, knob, y, size);
        paintBorder(g2, knob);
        paintIndicator(g2, w, h, size);

        g2.dispose();
    }

    // =========================
    // SUB-PINTADOS
    // =========================
    private void paintBody(Graphics2D g2, Shape knob, int y, int size) {
        g2.setPaint(new GradientPaint(
                0, y, BODY_TOP,
                0, y + size, BODY_BOTTOM
        ));
        g2.fill(knob);
    }

    private void paintBorder(Graphics2D g2, Shape knob) {
        g2.setColor(new Color(20, 25, 45));
        g2.setStroke(new BasicStroke(2));
        g2.draw(knob);
    }

    private void paintIndicator(Graphics2D g2, int w, int h, int size) {
        g2.setStroke(new BasicStroke(3));
        g2.setColor(Color.WHITE);

        int cx = w / 2;
        int cy = h / 2;
        int len = size / 2 - 10;

        g2.drawLine(cx, cy, cx, cy - len);
    }

    // =========================
    // GLOW CIRCULAR
    // =========================
    private void paintGlow(Graphics2D g2, int x, int y, int size) {

        Color glowColor = selected ? GLOW_SELECTED : GLOW_HOVER;

        for (int i = GLOW_STEPS; i >= 1; i--) {

            float progress = i / (float) GLOW_STEPS;
            float alpha = progress * progress * glowLevel;

            g2.setComposite(AlphaComposite.getInstance(
                    AlphaComposite.SRC_OVER,
                    alpha * GLOW_INTENSITY
            ));

            float grow = GLOW_RADIUS * progress;

            g2.setColor(glowColor);
            g2.fill(new Ellipse2D.Float(
                    x - grow,
                    y - grow,
                    size + grow * 2,
                    size + grow * 2
            ));
        }

        g2.setComposite(AlphaComposite.SrcOver);
    }
}
