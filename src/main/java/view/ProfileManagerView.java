package view;

import java.awt.Color;
import java.util.List;
import javax.swing.*;
import model.Profile;

public class ProfileManagerView extends JPanel {

    private JPanel listPanel;
    private JPanel configPanel;

    public ProfileManagerView() {
        setLayout(null);
        setBackground(new Color(30, 30, 60));

        listPanel = new JPanel(null);
        listPanel.setBounds(20, 20, 200, 600);
        add(listPanel);

        configPanel = new JPanel(null);
        configPanel.setBounds(250, 20, 700, 600);
        add(configPanel);
    }

    public void addProfileButton(ProfileButtonView btn, int y) {
        btn.setBounds(10, y, 180, 50);
        listPanel.add(btn);
    }

    public void clearConfig() {
        configPanel.removeAll();
        configPanel.repaint();
        configPanel.revalidate();
    }

    public void showProfileName(String name) {
        JLabel lbl = new JLabel("Perfil: " + name);
        lbl.setForeground(Color.WHITE);
        lbl.setBounds(20, 20, 300, 30);
        configPanel.add(lbl);
    }
}
