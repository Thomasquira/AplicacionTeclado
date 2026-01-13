/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.*;

/**
 *
 * @author thomas
 */
public class ProfileController {
     private ProfileManager manager;

    public ProfileController() {
        manager = new ProfileManager();
    }

    public void save(Profile p) {
        manager.save(p);
    }

    public Profile load(String name) {
        return manager.load(name);
    }
}
