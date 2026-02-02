package view.buttons;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class ControlPanelButton extends JButton {

    private boolean hover = false;
    private boolean selected = false;

    private float glowLevel = 0f;
    private Timer glowTimer;

    private static final int GLOW_MARGIN = 6;

    // Cuerpo
    private static final Color BODY_TOP = new Color(80, 88, 150);
    private static final Color BODY_BOTTOM = new Color(48, 54, 100);

    // Glow / borde
    private static final Color GLOW_HOVER = new Color(50, 150, 255); // azul
    private static final Color GLOW_SELECTED = new Color(25, 210, 80); // verde

    private int buttonWidth = 140; // ancho por defecto

    public ControlPanelButton(String text) {
        super(text);

        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);

        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        initHoverAnimation();
    }

    // =========================
    // CAMBIO DE ANCHO
    // =========================
    public void setButtonWidth(int width) {
        this.buttonWidth = width;
        revalidate();
        repaint();
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(buttonWidth, 48);
    }

    @Override
    public Dimension getMinimumSize() {
        return getPreferredSize();
    }

    @Override
    public Dimension getMaximumSize() {
        return getPreferredSize();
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
        float speed = 0.08f;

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
    // SELECCIÓN EXTERNA
    // =========================
    public void setSelected(boolean selected) {
        this.selected = selected;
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
        int arc = 18;

        Shape shape = new RoundRectangle2D.Float(
                GLOW_MARGIN,
                GLOW_MARGIN,
                w - GLOW_MARGIN * 2,
                h - GLOW_MARGIN * 2,
                arc, arc
        );

        // 🔥 Glow externo
        if (glowLevel > 0f) {
            paintGlow(g2, w, h);
        }

        // 🎨 Cuerpo
        GradientPaint body = new GradientPaint(
                0, GLOW_MARGIN, BODY_TOP,
                0, h - GLOW_MARGIN, BODY_BOTTOM
        );
        g2.setPaint(body);
        g2.fill(shape);

        // ✏ Texto
        FontMetrics fm = g2.getFontMetrics();
        int textW = fm.stringWidth(getText());
        int textH = fm.getAscent();

        g2.setColor(Color.WHITE);
        g2.drawString(
                getText(),
                (w - textW) / 2,
                (h + textH) / 2 - 4
        );

        g2.dispose();
    }

    // =========================
    // GLOW REAL (AZUL / VERDE)
    // =========================
    private void paintGlow(Graphics2D g2, int w, int h) {

        int radius = 5;
        int steps = 12;

        Color glowColor = selected ? GLOW_SELECTED : GLOW_HOVER;

        for (int i = steps; i >= 1; i--) {

            float progress = i / (float) steps;
            float alpha = progress * progress * glowLevel;

            g2.setComposite(AlphaComposite.getInstance(
                    AlphaComposite.SRC_OVER,
                    alpha * 0.3f
            ));

            float grow = radius * progress;

            Shape glowShape = new RoundRectangle2D.Float(
                    GLOW_MARGIN - grow,
                    GLOW_MARGIN - grow,
                    w - GLOW_MARGIN * 2 + grow * 2,
                    h - GLOW_MARGIN * 2 + grow * 2,
                    18 + grow,
                    18 + grow
            );

            g2.setColor(glowColor);
            g2.fill(glowShape);
        }

        g2.setComposite(AlphaComposite.SrcOver);
    }
}
