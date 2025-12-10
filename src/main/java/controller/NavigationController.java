/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import view.*;
import model.*;

/**
 *
 * @author thomas
 */
public class NavigationController {
    private MainView view;

    public NavigationController(
            MainView view,
            KeyConfigPanel keyPanel,
            KnobConfigPanel knobPanel,
            ProfileManagerView profilePanel,
            DeviceStatusView devicePanel,
            AboutView aboutPanel) {

        this.view = view;

        view.addPanel(keyPanel, MainView.KEY_CONFIG);
        view.addPanel(knobPanel, MainView.KNOB_CONFIG);
        view.addPanel(profilePanel, MainView.PROFILE_MANAGER);
        view.addPanel(devicePanel, MainView.DEVICE_STATUS);
        view.addPanel(aboutPanel, MainView.ABOUT);

        initListeners();
    }

    private void initListeners() {
        view.getControlPanel().getBtnKeys().addActionListener(e -> view.showPanel(MainView.KEY_CONFIG));
        view.getControlPanel().getBtnKnobs().addActionListener(e -> view.showPanel(MainView.KNOB_CONFIG));
        view.getControlPanel().getBtnProfiles().addActionListener(e -> view.showPanel(MainView.PROFILE_MANAGER));
//        view.getControlPanel().getBtnDevice().addActionListener(e -> view.showPanel(MainView.DEVICE_STATUS));
//        view.getControlPanel().getBtnAbout().addActionListener(e -> view.showPanel(MainView.ABOUT));
    }
}
