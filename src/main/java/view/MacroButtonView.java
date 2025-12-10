package view;

import java.awt.*;
import javax.swing.*;

/**
 * Botón de la vista para un macro.
 * Borde amarillo cuando está seleccionado.
 */
public class MacroButtonView extends JButton {

    private boolean selected = false;

    public MacroButtonView(String text) {
        super(text);
        setFocusPainted(false);
        setContentAreaFilled(true);
        setBackground(Color.GRAY);
        setForeground(Color.WHITE);
        setFont(new Font("Arial", Font.BOLD, 18));
        setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 3));
    }

    public void setSelected(boolean sel) {
        selected = sel;
        if (selected) {
            setBorder(BorderFactory.createLineBorder(Color.YELLOW, 4));
        } else {
            setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 3));
        }
        repaint();
    }

    public boolean isSelected() {
        return selected;
    }
}
