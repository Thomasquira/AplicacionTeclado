package view;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author thomas
 */
public class ControlPanel extends JPanel {

    private JButton btnKeys, btnKnobs, btnProfiles, btnDevice, btnAbout;

    public ControlPanel() {

        setLayout(new GridLayout(10, 1));
        setPreferredSize(new Dimension(170, 600));

        btnKeys = new JButton("Configurar teclas");
        btnKnobs = new JButton("Configurar potenciómetros");
        btnProfiles = new JButton("Perfiles");
//        btnDevice = new JButton("Estado del dispositivo");
//        btnAbout = new JButton("Acerca de");

        add(btnKeys);
        add(btnKnobs);
        add(btnProfiles);
//        add(btnDevice);
//        add(btnAbout);
    }

    public JButton getBtnKeys() {
        return btnKeys;
    }

    public JButton getBtnKnobs() {
        return btnKnobs;
    }

    public JButton getBtnProfiles() {
        return btnProfiles;
    }

    public JButton getBtnDevice() {
        return btnDevice;
    }

    public JButton getBtnAbout() {
        return btnAbout;
    }
}
