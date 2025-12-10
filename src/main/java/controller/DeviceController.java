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
public class DeviceController {
    private DeviceManager manager;

    public DeviceController() {
        manager = new DeviceManager();
    }

    public DeviceConnection connect() {
        return manager.connect();
    }

    public void send(Profile p) {
        manager.sendProfile(p);
    }
}
