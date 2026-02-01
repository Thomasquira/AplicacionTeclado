package main;

import com.formdev.flatlaf.FlatDarkLaf;
import controller.DeviceController;
import controller.KeyConfigController;
import controller.NavigationController;
import model.device.DeviceService;
import model.device.MockDeviceService;
import model.hardware.Key;
import model.hardware.Knob;
import model.profile.Profile;
import view.DeviceStatusView;
import view.MainView;
import view.ProfileManagerView;
import view.panels.keyconfig.KeyConfigPanel;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class AplicacionTeclado {

    public static void main(String[] args) {

        FlatDarkLaf.setup();

        SwingUtilities.invokeLater(() -> {

            // ===== MODELO =====
            List<Key> keys = new ArrayList<>();
            for (int i = 0; i < 6; i++) {
                keys.add(new Key(i));
            }

            List<Knob> knobs = List.of(
                    new Knob(0, Knob.Function.VOLUME),
                    new Knob(1, Knob.Function.BRIGHTNESS)
            );

            Profile profile = new Profile("Default", keys, knobs);

            // ===== SERVICIOS =====
            DeviceService deviceService = new MockDeviceService();

            // ===== CONTROLADORES =====
            DeviceController deviceController = new DeviceController(deviceService);
            KeyConfigController keyConfigController = new KeyConfigController(profile);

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
