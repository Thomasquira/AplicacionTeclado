package main;

import com.formdev.flatlaf.FlatDarkLaf;
import controller.*;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import view.*;

public class AplicacionTeclado {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            try {
                // 🔥 Activar Look & Feel moderno
                UIManager.setLookAndFeel(new FlatDarkLaf());
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            MainView view = new MainView();

            new NavigationController(
                    view,
                    new KeyConfigPanel(),
                    new KnobConfigPanel(),
                    new ProfileManagerView(),
                    new DeviceStatusView(),
                    new AboutView()
            );

            view.setVisible(true);
        });
    }
}
