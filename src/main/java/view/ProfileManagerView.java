package view;

import java.awt.Color;
import java.util.List;
import javax.swing.*;
import view.buttons.ProfileButtonView;

public class ProfileManagerView extends JPanel {

    private final JPanel grid;

    public ProfileManagerView() {
        setLayout(null);
        setBackground(new Color(22, 25, 45));

        grid = new JPanel(null);
        grid.setOpaque(false);

        add(grid);

        loadProfiles(List.of()); 
    }

    private void loadProfiles(List<String> profiles) {

        grid.removeAll();

        int cols = 3;
        int spacing = 20;
        int w = 160;
        int h = 90;

        int index = 0;

        for (String name : profiles) {
            ProfileButtonView btn =
                    new ProfileButtonView(name, ProfileButtonView.Type.PROFILE);

            position(btn, index++, cols, w, h, spacing);
            grid.add(btn);
        }

        ProfileButtonView add =
                new ProfileButtonView("", ProfileButtonView.Type.ADD);

        add.addActionListener(e -> {
            System.out.println("Crear nuevo perfil");
        });

        position(add, index, cols, w, h, spacing);
        grid.add(add);

        grid.revalidate();
        grid.repaint();
    }

    private void position(JComponent c, int i, int cols,
                          int w, int h, int spacing) {

        int col = i % cols;
        int row = i / cols;

        c.setBounds(
                col * (w + spacing),
                row * (h + spacing),
                w, h
        );
    }

    @Override
    public void doLayout() {
        grid.setBounds(30, 30, getWidth() - 60, getHeight() - 60);
    }
}
