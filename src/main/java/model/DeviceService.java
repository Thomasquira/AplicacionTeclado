/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author thomas
 */
public interface DeviceService {

    boolean connect();

    void disconnect();

    boolean isConnected();

    void sendProfile(Profile profile);
}
