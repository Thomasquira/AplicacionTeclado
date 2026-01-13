package model;

public class DeviceManager {

    public DeviceConnection connect() {
        // Aquí va la detección del puerto real
        return new DeviceConnection("COM3", true);
    }

    public void sendProfile(Profile profile) {
        // Aquí se enviaría via serial al ESP32
        System.out.println("Perfil enviado al dispositivo.");
    }
}
