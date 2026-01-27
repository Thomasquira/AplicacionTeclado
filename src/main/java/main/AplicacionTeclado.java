package main;

import controller.DeviceController;
import controller.KeyConfigController;
import controller.NavigationController;
import view.panels.KeyConfigPanel;
import java.awt.RenderingHints.Key;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;
import model.DeviceService;
import model.Knob;
import model.MockDeviceService;
import model.Profile;
import view.*;

public class AplicacionTeclado {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            List<Key> keys = new ArrayList<>();
            for (int i = 0; i < 6; i++) keys.add(new Key(i) {
                @Override
                public boolean isCompatibleValue(Object val) {
                    throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                }
            });

            List<Knob> knobs = List.of(
                    new Knob(0, Knob.Function.VOLUME),
                    new Knob(1, Knob.Function.BRIGHTNESS)
            );


            DeviceService deviceService = new MockDeviceService();

            DeviceController deviceController =
                    new DeviceController(deviceService);

            KeyConfigController keyConfigController = new KeyConfigController(keys, knobs);

            // ===== VISTA =====
            MainView view = new MainView();
            KeyConfigPanel keyPanel = new KeyConfigPanel();
            keyPanel.setListener(keyConfigController);

            view.addPanel(keyPanel, MainView.KEY_CONFIG);
            view.addPanel(new ProfileManagerView(), MainView.PROFILE_MANAGER);
            view.addPanel(new DeviceStatusView(), MainView.DEVICE_STATUS);

            new NavigationController(view);

            deviceController.connect();
            view.setVisible(true);
        });
    }
}
