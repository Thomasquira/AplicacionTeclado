package view.buttons;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class MacroButtonView extends JButton {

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
    private static final int ARC_RADIUS = 22;

    private static final Color BODY_TOP = new Color(80, 88, 150);
    private static final Color BODY_BOTTOM = new Color(48, 54, 100);

    private static final Color GLOW_HOVER = new Color(50, 150, 255);
    private static final Color GLOW_SELECTED = new Color(25, 210, 80);

    private static final int GLOW_STEPS = 15;
    private static final int GLOW_RADIUS = 8;
    private static final float GLOW_INTENSITY = 0.25f;
    private static final float GLOW_SPEED = 0.07f;

    public MacroButtonView(String text) {
        super(text);

        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);

        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI Semibold", Font.PLAIN, 17));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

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

        Shape keyShape = new RoundRectangle2D.Float(
                GLOW_MARGIN,
                GLOW_MARGIN,
                w - GLOW_MARGIN * 2,
                h - GLOW_MARGIN * 2,
                ARC_RADIUS,
                ARC_RADIUS
        );

        if (glowLevel > 0f) {
            paintGlow(g2, w, h);
        }

        paintBody(g2, keyShape, h);
        paintText(g2, w, h);

        g2.dispose();
    }

    // =========================
    // SUB-PINTADOS
    // =========================
    private void paintBody(Graphics2D g2, Shape keyShape, int h) {

        g2.setPaint(new GradientPaint(
                0, GLOW_MARGIN, BODY_TOP,
                0, h - GLOW_MARGIN, BODY_BOTTOM
        ));
        g2.fill(keyShape);
    }

    private void paintText(Graphics2D g2, int w, int h) {
        FontMetrics fm = g2.getFontMetrics();
        int textW = fm.stringWidth(getText());
        int textH = fm.getAscent();

        g2.setColor(Color.WHITE);
        g2.drawString(
                getText(),
                (w - textW) / 2,
                (h + textH) / 2 - 6
        );
    }

    // =========================
    // GLOW EXTERNO (ÚNICO CONTORNO)
    // =========================
    private void paintGlow(Graphics2D g2, int w, int h) {

        Color glowColor = selected ? GLOW_SELECTED : GLOW_HOVER;

        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL,
                RenderingHints.VALUE_STROKE_PURE);

        for (int i = GLOW_STEPS; i >= 1; i--) {

            float progress = i / (float) GLOW_STEPS;
            float alpha = progress * progress * glowLevel;

            g2.setComposite(AlphaComposite.getInstance(
                    AlphaComposite.SRC_OVER,
                    alpha * GLOW_INTENSITY
            ));

            float grow = GLOW_RADIUS * progress;

            g2.setColor(glowColor);
            g2.fill(new RoundRectangle2D.Float(
                    GLOW_MARGIN - grow,
                    GLOW_MARGIN - grow,
                    w - GLOW_MARGIN * 2 + grow * 2,
                    h - GLOW_MARGIN * 2 + grow * 2,
                    ARC_RADIUS + grow,
                    ARC_RADIUS + grow
            ));
        }

        g2.setComposite(AlphaComposite.SrcOver);
    }
}
