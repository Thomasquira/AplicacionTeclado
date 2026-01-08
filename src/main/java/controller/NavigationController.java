package controller;

import view.*;
import model.*;

public class NavigationController {
    private MainView view;

    public NavigationController(
            MainView view,
            KeyConfigPanel keyPanel,
            ProfileManagerView profilePanel,
            DeviceStatusView devicePanel,
            AboutView aboutPanel) {

        this.view = view;

        // Añadir los paneles al MainView
        view.addPanel(keyPanel, MainView.KEY_CONFIG);
        view.addPanel(profilePanel, MainView.PROFILE_MANAGER);
        view.addPanel(devicePanel, MainView.DEVICE_STATUS);
        view.addPanel(aboutPanel, MainView.ABOUT);

        initListeners();
    }

    private void initListeners() {
        // Solo botones que existen en ControlPanel
        view.getControlPanel().getBtnKeys().addActionListener(e ->
                view.showPanel(MainView.KEY_CONFIG)
        );

        view.getControlPanel().getBtnProfiles().addActionListener(e ->
                view.showPanel(MainView.PROFILE_MANAGER)
        );

        // Si quieres luego agregar Device o About, puedes descomentar estas líneas:
        // view.getControlPanel().getBtnDevice().addActionListener(e -> view.showPanel(MainView.DEVICE_STATUS));
        // view.getControlPanel().getBtnAbout().addActionListener(e -> view.showPanel(MainView.ABOUT));
    }
}
