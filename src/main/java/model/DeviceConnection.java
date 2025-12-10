package model;

public class DeviceConnection {

    private boolean connected;
    private String port;

    public DeviceConnection(String port, boolean connected) {
        this.connected = connected;
        this.port = port;
    }

    public boolean isConnected() { return connected; }
    public String getPort() { return port; }
}
