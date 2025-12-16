package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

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
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        controlPanel = new ControlPanel();

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(new java.awt.Color(22, 25, 45));

        add(controlPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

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
