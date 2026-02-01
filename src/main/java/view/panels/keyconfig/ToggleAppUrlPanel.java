package view.panels.keyconfig;

import view.panels.SlideToggleBar;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class ToggleAppUrlPanel extends JPanel {

    private final SlideToggleBar slider;
    private final JLabel appLabel;
    private final JLabel urlLabel;

    private Consumer<Boolean> listener;

    public ToggleAppUrlPanel() {
        setLayout(null);
        setOpaque(false);

        slider = new SlideToggleBar();
        slider.setBounds(0, 0, 185, 35);
        add(slider);

        appLabel = new JLabel("APP", SwingConstants.CENTER);
        urlLabel = new JLabel("URL", SwingConstants.CENTER);

        appLabel.setForeground(Color.WHITE);
        urlLabel.setForeground(Color.WHITE);

        appLabel.setBounds(0, 0, 185, 35);
        urlLabel.setBounds(185, 0, 185, 35);
        
        Font base = appLabel.getFont(); 
        Font boldBig = base.deriveFont(Font.BOLD, base.getSize() + 2); 
        appLabel.setFont(boldBig); urlLabel.setFont(boldBig); 
        appLabel.setForeground(Color.WHITE); 
        urlLabel.setForeground(Color.WHITE);

        add(appLabel);
        add(urlLabel);

        appLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                slider.slide(true);
                if (listener != null) listener.accept(true);
            }
        });

        urlLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                slider.slide(false);
                if (listener != null) listener.accept(false);
            }
        });
    }

    public void setListener(Consumer<Boolean> listener) {
        this.listener = listener;
    }

    public void setSelected(boolean isApp) {
        slider.setSelected(isApp);
    }
}
