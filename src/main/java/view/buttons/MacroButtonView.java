package view.buttons;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class MacroButtonView extends JButton {

    // =========================
    // ESTADO
    // =========================
    private boolean hover;
    private boolean selected;

    private float glowLevel;
    private float lift; // efecto flotación

    private final Timer animTimer;

    // =========================
    // CONFIGURACIÓN VISUAL
    // =========================
    private static final int GLOW_MARGIN = 10;
    private static final int ARC_RADIUS = 26;

    private static final Color BODY_TOP = new Color(80, 88, 150);
    private static final Color BODY_BOTTOM = new Color(48, 54, 100);

    private static final Color GLOW_HOVER = new Color(50, 150, 255);
    private static final Color GLOW_SELECTED = new Color(25, 210, 80);

    private static final int GLOW_STEPS = 14;
    private static final int GLOW_RADIUS = 10;
    private static final float GLOW_INTENSITY = 0.28f;

    private static final float ANIM_SPEED = 0.12f;
    private boolean showDescription = true;

    public MacroButtonView(String text) {
        super(text);

        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);

        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI Semibold", Font.PLAIN, 17));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        animTimer = new Timer(16, e -> updateAnimation());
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
                animTimer.start();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hover = false;
                animTimer.start();
            }
        });
    }

    @Override
    public void setSelected(boolean selected) {
        this.selected = selected;
        animTimer.start();
    }

    // =========================
    // ANIMACIÓN GENERAL
    // =========================
    private void updateAnimation() {

        float glowTarget = (hover || selected) ? 1f : 0f;
        glowLevel += (glowTarget - glowLevel) * ANIM_SPEED;

        float liftTarget = hover ? 1f : 0f;
        lift += (liftTarget - lift) * ANIM_SPEED;

        repaint();

        if (Math.abs(glowLevel - glowTarget) < 0.01f
                && Math.abs(lift - liftTarget) < 0.01f) {
            animTimer.stop();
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

        int liftPx = (int) (-6 * lift);

        Shape cardShape = new RoundRectangle2D.Float(
                GLOW_MARGIN,
                GLOW_MARGIN + liftPx,
                w - GLOW_MARGIN * 2,
                h - GLOW_MARGIN * 2,
                ARC_RADIUS,
                ARC_RADIUS
        );

        if (glowLevel > 0f) {
            paintGlow(g2, w, h);
        }

        paintBody(g2, cardShape, h + liftPx);
        paintContent(g2, w, h, liftPx);

        g2.dispose();
    }

    // =========================
    // SUB-PINTADOS
    // =========================
    private void paintBody(Graphics2D g2, Shape shape, int h) {
        g2.setPaint(new GradientPaint(
                0, GLOW_MARGIN, BODY_TOP,
                0, h - GLOW_MARGIN, BODY_BOTTOM
        ));
        g2.fill(shape);
    }

    private void paintContent(Graphics2D g2, int w, int h, int liftPx) {

        int paddingX = GLOW_MARGIN + 14;
        int y = GLOW_MARGIN + 30 + liftPx;

        // Título
        g2.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 17));
        g2.setColor(Color.WHITE);
        g2.drawString(getText(), paddingX, y);

        if (!showDescription) {
            return;
        }

        // Preview acción
        g2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        g2.setColor(new Color(200, 205, 230));
        g2.drawString("Ctrl + Shift + S", paddingX, y + 22);
    }

    // =========================
    // GLOW EXTERNO
    // =========================
    private void paintGlow(Graphics2D g2, int w, int h) {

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

    public void setShowDescription(boolean show) {
        this.showDescription = show;
    }
}
