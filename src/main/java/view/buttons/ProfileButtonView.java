/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.buttons;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

/**
 *
 * @author thomas
 */
public class ProfileButtonView extends JButton {
    public enum Type { PROFILE, ADD }

    private final Type type;
    private boolean hover;
    private boolean selected;
    private float glowLevel;

    private final Timer glowTimer;

    public ProfileButtonView(String text, Type type) {
        super(text);
        this.type = type;

        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);

        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        glowTimer = new Timer(16, e -> animateGlow());

        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) {
                hover = true;
                glowTimer.start();
            }
            @Override public void mouseExited(java.awt.event.MouseEvent e) {
                hover = false;
                glowTimer.start();
            }
        });
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(160, 90);
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
        glowTimer.start();
    }

    private void animateGlow() {
        float target = (hover || selected) ? 1f : 0f;
        glowLevel += (target - glowLevel) * 0.15f;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        Shape shape = new RoundRectangle2D.Float(
                8, 8, w - 16, h - 16, 22, 22
        );

        if (glowLevel > 0f) {
            g2.setComposite(AlphaComposite.getInstance(
                    AlphaComposite.SRC_OVER, glowLevel * 0.25f
            ));
            g2.setColor(selected
                    ? new Color(25, 210, 80)
                    : new Color(50, 150, 255));
            g2.fill(shape);
        }

        g2.setComposite(AlphaComposite.SrcOver);
        g2.setPaint(new GradientPaint(
                0, 0, new Color(80, 88, 150),
                0, h, new Color(48, 54, 100)
        ));
        g2.fill(shape);

        g2.setColor(Color.WHITE);

        if (type == Type.ADD) {
            g2.setFont(getFont().deriveFont(Font.BOLD, 36f));
            g2.drawString("+", w / 2 - 10, h / 2 + 12);
        } else {
            FontMetrics fm = g2.getFontMetrics();
            int tw = fm.stringWidth(getText());
            int th = fm.getAscent();
            g2.drawString(getText(),
                    (w - tw) / 2,
                    (h + th) / 2 - 4);
        }

        g2.dispose();
    }
    
}
