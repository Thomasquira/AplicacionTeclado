package model;

public class DeviceManager {

    public DeviceConnection connect() {
        return new DeviceConnection("COM3", true);
    }

    public void sendProfile(Profile profile) {
        System.out.println("Perfil enviado al dispositivo.");
    }
}
