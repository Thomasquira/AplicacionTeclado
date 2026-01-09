package view;

import view.panels.ControlPanel;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal de la aplicación.
 * Contiene:
 *  - Panel lateral de navegación (ControlPanel)
 *  - Área central con CardLayout para las vistas
 */
public class MainView extends JFrame {

    // =========================
    // IDs DE PANELES
    // =========================
    public static final String KEY_CONFIG = "keyConfig";
    public static final String KNOB_CONFIG = "knobConfig";
    public static final String PROFILE_MANAGER = "profileManager";
    public static final String DEVICE_STATUS = "deviceStatus";
    public static final String ABOUT = "about";

    // =========================
    // COMPONENTES PRINCIPALES
    // =========================
    private final ControlPanel controlPanel;
    private final JPanel contentPanel;
    private final CardLayout cardLayout;

    // =========================
    // CONSTRUCTOR
    // =========================
    public MainView() {
        super("Teclado de Macros");

        configureFrame();
        controlPanel = new ControlPanel();
        cardLayout = new CardLayout();
        contentPanel = createContentPanel();

        add(controlPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        setLocationRelativeTo(null);
    }

    // =========================
    // CONFIGURACIÓN
    // =========================
    private void configureFrame() {
        setSize(1000, 700);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    private JPanel createContentPanel() {
        JPanel panel = new JPanel(cardLayout);
        panel.setBackground(new Color(22, 25, 45));
        return panel;
    }

    // =========================
    // NAVEGACIÓN
    // =========================
    public void addPanel(JPanel panel, String id) {
        contentPanel.add(panel, id);
    }

    public void showPanel(String id) {
        cardLayout.show(contentPanel, id);
    }

    // =========================
    // GETTERS
    // =========================
    public ControlPanel getControlPanel() {
        return controlPanel;
    }
}
