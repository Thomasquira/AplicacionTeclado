/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import view.panels.KeyConfigPanel;
import model.*;
import view.*;
/**
 *
 * @author thomas
 */
public class KeyConfigController {
    private KeyConfigPanel view;
    private MacroManager macroManager;

    public KeyConfigController(KeyConfigPanel view) {
        this.view = view;
        this.macroManager = new MacroManager();
    }
}
