package view;

import java.awt.*;
import javax.swing.*;

public class KnobConfigPanel extends JPanel {

    private JPanel configPanel;
    private KnobButton knob1Button;
    private KnobButton knob2Button;

    public KnobConfigPanel() {
        setLayout(null);
        setBackground(new Color(30, 30, 60));

        // Panel de configuración (mitad inferior)
        configPanel = new JPanel();
        configPanel.setBackground(new Color(50, 50, 90));
        configPanel.setBorder(BorderFactory.createLineBorder(new Color(30, 30, 70)));
        configPanel.setLayout(null);
        add(configPanel);

        // Crear botones circulares
        knob1Button = new KnobButton();
        knob2Button = new KnobButton();

        add(knob1Button);
        add(knob2Button);

        // Acción al seleccionar un knob
        knob1Button.addActionListener(e -> selectKnob(knob1Button));
        knob2Button.addActionListener(e -> selectKnob(knob2Button));
    }

    private void selectKnob(KnobButton knob) {
        knob1Button.setSelected(false);
        knob2Button.setSelected(false);
        knob.setSelected(true);

        // Aquí se podría actualizar el panel de configuración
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

        // Panel de configuración: mitad inferior
        int panelY = panelHeight / 2;
        int panelHeightConfig = panelHeight - panelY - 20;
        configPanel.setBounds(20, panelY, panelWidth - 40, panelHeightConfig);
    }

    public JPanel getConfigPanel() {
        return configPanel;
    }

    // Botón circular con margen interno
    private static class KnobButton extends JButton {
        private boolean selected = false;

        public KnobButton() {
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
        }

        public void setSelected(boolean sel) {
            this.selected = sel;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int margin = 4; // margen interno para que no se corte el borde
            int size = Math.min(getWidth(), getHeight()) - 2*margin;

            // Color según selección
            g2.setColor(selected ? Color.ORANGE : Color.DARK_GRAY);

            // Dibujar círculo
            g2.fillOval(margin, margin, size, size);

            // Borde
            g2.setColor(Color.LIGHT_GRAY);
            g2.setStroke(new BasicStroke(4));
            g2.drawOval(margin, margin, size, size);

            // Indicador proporcional
            int centerX = getWidth()/2;
            int centerY = getHeight()/2;
            int indicatorLength = size/2 - 10;
            g2.drawLine(centerX, centerY, centerX, centerY - indicatorLength);

            g2.dispose();
        }
    }
}
