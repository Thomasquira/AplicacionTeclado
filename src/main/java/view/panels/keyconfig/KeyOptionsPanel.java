package view.panels.keyconfig;

import view.panels.KeyConfigListener;

import javax.swing.*;
import java.awt.*;

public class KeyOptionsPanel extends JPanel {

    private KeyConfigListener listener;

    // Estado por tecla
    private final boolean[] useApp = new boolean[6];
    private final String[] apps = new String[6];
    private final String[] urls = new String[6];

    private int currentKey = -1;

    private final JLabel titleLabel;
    private final ToggleAppUrlPanel toggle;
    private final JComboBox<String> appList;
    private final JComboBox<String> urlList;
    private final JTextField urlField;
    private final JButton addUrlButton;

    public KeyOptionsPanel() {
        setLayout(null);
        setOpaque(false);

        for (int i = 0; i < 6; i++) useApp[i] = true;

        int topMargin = 15;

        // ============================
        // TÍTULO
        // ============================
        titleLabel = new JLabel("Configurado como:");
        titleLabel.setForeground(Color.WHITE);

        Font base = titleLabel.getFont();
        titleLabel.setFont(base.deriveFont(Font.BOLD, base.getSize() + 2));

        titleLabel.setBounds(20, topMargin, 300, 25);
        add(titleLabel);

        // ============================
        // TOGGLE
        // ============================
        toggle = new ToggleAppUrlPanel();
        toggle.setBounds(20, topMargin + 35, 370, 35);
        toggle.setListener(this::onToggleChanged);
        add(toggle);

        // ============================
        // APP LIST
        // ============================
        appList = new JComboBox<>(new String[]{
                "Instagram", "Discord", "Cámara", "Spotify", "Calculadora"
        });
        appList.setBounds(20, topMargin + 90, 330, 30);
        add(appList);

        // ============================
        // URL FIELD + BUTTON
        // ============================
        urlField = new JTextField();
        urlField.setBounds(20, topMargin + 90, 200, 30);
        add(urlField);

        addUrlButton = new JButton("Agregar URL");
        addUrlButton.setBounds(230, topMargin + 90, 120, 30);
        add(addUrlButton);

        // ============================
        // URL LIST
        // ============================
        urlList = new JComboBox<>();
        urlList.setBounds(20, topMargin + 130, 330, 30);
        add(urlList);

        // ============================
        // LISTENERS
        // ============================
        appList.addActionListener(e -> {
            if (listener != null && currentKey != -1 && useApp[currentKey]) {
                String app = (String) appList.getSelectedItem();
                apps[currentKey] = app;
                listener.onAssignAppToKey(currentKey, app);
            }
        });

        addUrlButton.addActionListener(e -> {
            if (currentKey == -1) return;

            String url = urlField.getText().trim();
            if (url.isEmpty()) return;

            if (((DefaultComboBoxModel<String>) urlList.getModel()).getIndexOf(url) == -1)
                urlList.addItem(url);

            urls[currentKey] = url;
            if (listener != null) {
                listener.onAssignUrlToKey(currentKey, url);
            }
            urlField.setText("");
        });
        
        urlList.addActionListener(e -> {
            if (listener != null && currentKey != -1 && !useApp[currentKey]) {
                String url = (String) urlList.getSelectedItem();
                if (url != null && !url.isEmpty()) {
                    urls[currentKey] = url;
                    listener.onAssignUrlToKey(currentKey, url);
                }
            }
        });

    }

    public void setListener(KeyConfigListener listener) {
        this.listener = listener;
    }

    /**
     * Cambio APP / URL desde el toggle
     */
    private void onToggleChanged(boolean isApp) {
        if (currentKey == -1) return;

        useApp[currentKey] = isApp;

        appList.setVisible(isApp);
        urlField.setVisible(!isApp);
        addUrlButton.setVisible(!isApp);
        urlList.setVisible(!isApp);

        if (listener == null) return;

        if (isApp) {
            // Pasamos a APP → asignamos la app actual (o la primera)
            String app = apps[currentKey];
            if (app == null) {
                app = (String) appList.getItemAt(0);
                apps[currentKey] = app;
            }
            appList.setSelectedItem(app);
            listener.onAssignAppToKey(currentKey, app);
        } else {
            // Pasamos a URL → si ya había una URL, la re-asignamos
            String url = urls[currentKey];
            if (url != null) {
                if (((DefaultComboBoxModel<String>) urlList.getModel()).getIndexOf(url) == -1)
                    urlList.addItem(url);
                urlList.setSelectedItem(url);
                listener.onAssignUrlToKey(currentKey, url);
            } else {
                // No había URL → limpiamos selección visual
                urlList.setSelectedIndex(-1);
            }
        }
    }

    /**
     * Cargar el estado visual de una tecla concreta
     */
    public void loadStateForKey(int index) {
        currentKey = index;

        boolean isApp = useApp[index];
        toggle.setSelected(isApp);

        appList.setVisible(isApp);
        urlField.setVisible(!isApp);
        addUrlButton.setVisible(!isApp);
        urlList.setVisible(!isApp);

        if (isApp) {
            String app = apps[index];
            appList.setSelectedItem(app != null ? app : appList.getItemAt(0));
        } else {
            String url = urls[index];
            if (url != null) {
                if (((DefaultComboBoxModel<String>) urlList.getModel()).getIndexOf(url) == -1)
                    urlList.addItem(url);
                urlList.setSelectedItem(url);
            } else {
                // Muy importante: que no se vea la última URL usada en otra tecla
                urlList.setSelectedIndex(-1);
            }
        }
    }
}
