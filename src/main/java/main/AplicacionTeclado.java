/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main;

import controller.*;
import javax.swing.SwingUtilities;
import view.*;

/**
 *
 * @author thomas
 */
public class AplicacionTeclado {

   public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainView view = new MainView();
            
            NavigationController nav = new NavigationController(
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
