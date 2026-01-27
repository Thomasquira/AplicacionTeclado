package model.device;

import model.profile.Profile;

public class MockDeviceService implements DeviceService {

    private boolean connected;

    @Override
    public boolean connect() {
        connected = true;
        System.out.println("[SIM] Dispositivo conectado");
        return true;
    }

    @Override
    public void disconnect() {
        connected = false;
        System.out.println("[SIM] Dispositivo desconectado");
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    @Override
    public void sendProfile(Profile profile) {
        if (!connected) {
            System.out.println("[SIM] ERROR: no conectado");
            return;
        }

        System.out.println("[SIM] Perfil enviado: " + profile.getName());
        profile.getKeys().forEach(k -> {
            if (k.getMacro() != null) {
                System.out.println(
                        "Tecla " + k.getId() +
                        " -> " + k.getMacro().getName()
                );
            }
        });
    }
}
