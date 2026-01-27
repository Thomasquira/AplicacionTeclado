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
   private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    public boolean connect() {
        return deviceService.connect();
    }

    public void sendProfile(Profile profile) {
        deviceService.sendProfile(profile);
    }

    public boolean isConnected() {
        return deviceService.isConnected();
    }
}
