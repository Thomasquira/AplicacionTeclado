package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class MacroButtonView extends JButton {

    private boolean selected = false;
    private boolean hover = false;

    private float glowLevel = 0f;
    private Timer glowTimer;

    private static final int GLOW_MARGIN = 8;

    private static final Color BODY_TOP = new Color(80, 88, 150);
    private static final Color BODY_BOTTOM = new Color(48, 54, 100);
    private static final Color BORDER_DEFAULT = new Color(50, 150, 255);
    private static final Color BORDER_SELECTED = new Color(25, 210, 80);

    private static final Color NEON_DEFAULT = BORDER_DEFAULT;
    private static final Color NEON_SELECTED = BORDER_SELECTED;

    public MacroButtonView(String text) {
        super(text);

        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);

        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI Semibold", Font.PLAIN, 17));
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        initHoverAnimation();
    }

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

        if (glowLevel < target) glowLevel = Math.min(glowLevel + speed, target);
        else if (glowLevel > target) glowLevel = Math.max(glowLevel - speed, target);

        repaint();

        if (glowLevel == target) glowTimer.stop();
    }

    @Override
    public void setSelected(boolean sel) {
        selected = sel;
        glowTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        int arc = 22;

        Shape keyShape = new RoundRectangle2D.Float(
                GLOW_MARGIN,
                GLOW_MARGIN,
                w - GLOW_MARGIN * 2,
                h - GLOW_MARGIN * 2,
                arc, arc
        );

        if (glowLevel > 0f) paintOuterGlow(g2, keyShape, w, h);

        GradientPaint body = new GradientPaint(0, GLOW_MARGIN, BODY_TOP, 0, h - GLOW_MARGIN, BODY_BOTTOM);
        g2.setPaint(body);
        g2.fill(keyShape);

        if (hover || selected) {
            g2.setStroke(new BasicStroke(2));
            g2.draw(keyShape);
        }

        FontMetrics fm = g2.getFontMetrics();
        int textW = fm.stringWidth(getText());
        int textH = fm.getAscent();
        g2.setColor(Color.WHITE);
        g2.drawString(getText(), (w - textW) / 2, (h + textH) / 2 - 6);

        g2.dispose();
    }

    private void paintOuterGlow(Graphics2D g2, Shape keyShape, int w, int h) {
        int glowRadius = 8;
        int steps = 15;
        Color glowColor = selected ? NEON_SELECTED : NEON_DEFAULT;

        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

        for (int i = steps; i >= 1; i--) {
            float progress = i / (float) steps;
            float alpha = progress * progress * glowLevel;
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha * 0.25f));

            float grow = glowRadius * progress;
            Shape glowShape = new RoundRectangle2D.Float(
                    GLOW_MARGIN - grow,
                    GLOW_MARGIN - grow,
                    w - GLOW_MARGIN * 2 + grow * 2,
                    h - GLOW_MARGIN * 2 + grow * 2,
                    22 + grow,
                    22 + grow
            );

            g2.setColor(glowColor);
            g2.fill(glowShape);
        }

        g2.setComposite(AlphaComposite.SrcOver);
    }
}
