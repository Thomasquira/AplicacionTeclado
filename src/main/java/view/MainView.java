package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Main window for the macro keyboard configuration
 * 
 * @author thomas
 */
public class MainView extends JFrame {
    public static final String KEY_CONFIG = "keyConfig";
    public static final String KNOB_CONFIG = "knobConfig";
    public static final String PROFILE_MANAGER = "profileManager";
    public static final String DEVICE_STATUS = "deviceStatus";
    public static final String ABOUT = "about";

    private ControlPanel controlPanel;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    public MainView() {
        setTitle("Teclado de Macros");
        setSize(1000, 700);

        // Evita que el usuario cambie el tamaño
        setResizable(false);

        // Cierra la aplicación al cerrar la ventana
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Layout principal
        setLayout(new BorderLayout());

        // Panel de control (botones de navegación)
        controlPanel = new ControlPanel();

        // Panel principal con CardLayout
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        // Añadir paneles
        add(controlPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        // Centrar la ventana en la pantalla
        setLocationRelativeTo(null);
    }

    public void addPanel(JPanel panel, String id) {
        contentPanel.add(panel, id);
    }

    public void showPanel(String id) {
        cardLayout.show(contentPanel, id);
    }

    public ControlPanel getControlPanel() {
        return controlPanel;
    }
}
