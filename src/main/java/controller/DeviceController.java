package controller;

import model.device.DeviceService;
import model.profile.Profile;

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
