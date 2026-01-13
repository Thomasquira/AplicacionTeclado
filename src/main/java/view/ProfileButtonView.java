/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.awt.*;
import javax.swing.*;
import model.*;
/**
 *
 * @author thomas
 */
public class ProfileButtonView extends JButton{
    
     private boolean selected;

    public ProfileButtonView(String text) {
        super(text);
        setFocusPainted(false);
        setBackground(Color.GRAY);
        setForeground(Color.WHITE);
    }

    public void setSelected(boolean sel) {
        selected = sel;
        setBorder(sel
            ? BorderFactory.createLineBorder(Color.YELLOW, 3)
            : BorderFactory.createLineBorder(Color.DARK_GRAY, 2)
        );
    }
}
