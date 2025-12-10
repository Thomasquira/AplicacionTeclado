package view;

import java.awt.BorderLayout;
import javax.swing.*;

/**
 *
 * @author thomas
 */
public class KeyConfigPanel extends JPanel {

     public KeyConfigPanel() {
        setLayout(new BorderLayout());
        add(new JLabel("Configuración de teclas", SwingConstants.CENTER));
    }
}
