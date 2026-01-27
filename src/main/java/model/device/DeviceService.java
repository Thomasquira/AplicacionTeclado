package model.device;

import model.profile.Profile;

public interface DeviceService {

    boolean connect();
    void disconnect();

    boolean isConnected();

    void sendProfile(Profile profile);
}
