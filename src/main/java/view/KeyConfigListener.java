/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.Knob;

/**
 *
 * @author thomas
 */
public interface KeyConfigListener {
     void onMacroSelected(int keyId);

    void onAssignAppToKey(int keyId, String appName);

    void onAssignUrlToKey(int keyId, String url);

    void onKnobFunctionChanged(int knobId, Knob.Function function);
}
