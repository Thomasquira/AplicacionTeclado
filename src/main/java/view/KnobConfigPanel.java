package view;

import java.awt.*;
import javax.swing.*;

public class KnobConfigPanel extends JPanel {

    private JPanel configPanel;
    private KnobButton knob1Button;
    private KnobButton knob2Button;

    public KnobConfigPanel() {
        setLayout(null);
        setBackground(new Color(22, 25, 45));

        configPanel = new JPanel();
        configPanel.setBackground(new Color(32, 36, 65));
        configPanel.setBorder(
                BorderFactory.createLineBorder(new Color(15, 18, 35), 2));
        configPanel.setLayout(null);
        add(configPanel);

        knob1Button = new KnobButton();
        knob2Button = new KnobButton();

        add(knob1Button);
        add(knob2Button);

        knob1Button.addActionListener(e -> selectKnob(knob1Button));
        knob2Button.addActionListener(e -> selectKnob(knob2Button));
    }

    private void selectKnob(KnobButton knob) {
        knob1Button.setSelected(false);
        knob2Button.setSelected(false);
        knob.setSelected(true);
    }

    @Override
    public void doLayout() {
        super.doLayout();

        int panelWidth = getWidth();
        int panelHeight = getHeight();

        int knobSize = 100;
        int spacing = 100;
        int totalWidth = knobSize * 2 + spacing;

        int startX = (panelWidth - totalWidth) / 2;
        int startY = panelHeight / 5;

        knob1Button.setBounds(startX, startY, knobSize, knobSize);
        knob2Button.setBounds(startX + knobSize + spacing, startY, knobSize, knobSize);

        int panelY = panelHeight / 2;
        int panelHeightConfig = panelHeight - panelY - 20;
        configPanel.setBounds(20, panelY, panelWidth - 40, panelHeightConfig);
    }

    public JPanel getConfigPanel() {
        return configPanel;
    }

    private static class KnobButton extends JButton {

        private boolean selected = false;

        public KnobButton() {
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        public void setSelected(boolean sel) {
            selected = sel;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int margin = 4;
            int size = Math.min(getWidth(), getHeight()) - 2 * margin;

            g2.setColor(selected
                    ? new Color(255, 180, 60)
                    : new Color(60, 65, 120));

            g2.fillOval(margin, margin, size, size);

            g2.setColor(Color.LIGHT_GRAY);
            g2.setStroke(new BasicStroke(4));
            g2.drawOval(margin, margin, size, size);

            int cx = getWidth() / 2;
            int cy = getHeight() / 2;
            int len = size / 2 - 10;
            g2.drawLine(cx, cy, cx, cy - len);

            g2.dispose();
        }
    }
}
