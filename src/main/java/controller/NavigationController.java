package controller;

import view.panels.KeyConfigPanel;
import view.*;
import model.*;

public class NavigationController {
   public NavigationController(MainView view) {

        view.getControlPanel().getBtnKeys()
                .addActionListener(e ->
                        view.showPanel(MainView.KEY_CONFIG));

        view.getControlPanel().getBtnProfiles()
                .addActionListener(e ->
                        view.showPanel(MainView.PROFILE_MANAGER));
    }
}
