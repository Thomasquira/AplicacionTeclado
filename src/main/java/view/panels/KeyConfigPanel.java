package view.panels;

import view.buttons.MacroButtonView;
import view.buttons.KnobButtonView;
import javax.swing.*;
import java.awt.*;

public class KeyConfigPanel extends JPanel {

    private MacroButtonView[] macroButtons = new MacroButtonView[6];
    private KnobButtonView knobTop, knobBottom;
    private JPanel configPanel;
    private JComponent selectedElement;

    private JRadioButton[] keyOptions;
    private JRadioButton[] knobOptions;
    private ButtonGroup optionsGroup;

    // Elementos para Aplicación/URL
    private JComboBox<String> appList;
    private JComboBox<String> urlList;
    private JTextField urlField;
    private JButton addUrlButton;

    public KeyConfigPanel() {
        setLayout(null);
        setBackground(new Color(22, 25, 45));

        // Panel inferior
        configPanel = new JPanel();
        configPanel.setBackground(new Color(32, 36, 65));
        configPanel.setBorder(BorderFactory.createLineBorder(new Color(15, 18, 35), 2));
        configPanel.setLayout(null);
        add(configPanel);

        // Macro botones
        for (int i = 0; i < 6; i++) {
            macroButtons[i] = new MacroButtonView("Botón " + (i + 1));
            add(macroButtons[i]);
            final MacroButtonView btn = macroButtons[i];
            btn.addActionListener(e -> selectElement(btn));
        }

        // Knobs
        knobTop = new KnobButtonView();
        knobBottom = new KnobButtonView();
        knobTop.setSelected(true);
        selectedElement = knobTop;

        knobTop.addActionListener(e -> selectElement(knobTop));
        knobBottom.addActionListener(e -> selectElement(knobBottom));

        add(knobTop);
        add(knobBottom);

        setupOptions();
        showOptionsForElement(selectedElement);
    }

    private void setupOptions() {
        // Opciones de teclas
        keyOptions = new JRadioButton[2];
        keyOptions[0] = new JRadioButton("Abrir aplicación");
        keyOptions[1] = new JRadioButton("Abrir URL");
        for (JRadioButton rb : keyOptions) {
            rb.setForeground(Color.WHITE);
            rb.setBackground(new Color(32, 36, 65));
        }

        // Opciones de knobs
        knobOptions = new JRadioButton[2];
        knobOptions[0] = new JRadioButton("Volumen");
        knobOptions[1] = new JRadioButton("Brillo de pantalla");
        for (JRadioButton rb : knobOptions) {
            rb.setForeground(Color.WHITE);
            rb.setBackground(new Color(32, 36, 65));
        }

        optionsGroup = new ButtonGroup();

        // Combobox de aplicaciones
        appList = new JComboBox<>(new String[]{"Instagram", "Discord", "Cámara", "Spotify", "Calculadora"});
        appList.setBackground(new Color(32, 36, 65));
        appList.setForeground(Color.WHITE);

        // Combobox de URLs + añadir
        urlList = new JComboBox<>();
        urlList.setBackground(new Color(32, 36, 65));
        urlList.setForeground(Color.WHITE);

        urlField = new JTextField();
        addUrlButton = new JButton("Agregar URL");
        addUrlButton.addActionListener(e -> {
            String url = urlField.getText().trim();
            if (!url.isEmpty()) {
                urlList.addItem(url);
                urlField.setText("");
            }
        });
    }

    private void selectElement(JComponent element) {
        if (selectedElement != null && selectedElement != element) {
            if (selectedElement instanceof MacroButtonView mb) mb.setSelected(false);
            else if (selectedElement instanceof KnobButtonView kb) kb.setSelected(false);
        }

        if (element instanceof MacroButtonView mb) mb.setSelected(true);
        else if (element instanceof KnobButtonView kb) kb.setSelected(true);

        selectedElement = element;
        showOptionsForElement(element);
    }

    private void showOptionsForElement(JComponent element) {
        configPanel.removeAll();
        optionsGroup = new ButtonGroup();
        int y = 20;

        if (element instanceof MacroButtonView) {
            // Radio buttons Abrir App / Abrir URL
            for (JRadioButton rb : keyOptions) {
                rb.setBounds(20, y, 200, 30);
                optionsGroup.add(rb);
                configPanel.add(rb);
                y += 40;
            }

            // Mostrar combobox según selección
            appList.setBounds(20, y, 330, 30);
            urlField.setBounds(20, y, 200, 30);
            addUrlButton.setBounds(230, y, 120, 30);
            urlList.setBounds(20, y + 40, 330, 30);

            configPanel.add(appList); // se muestra por defecto
            configPanel.add(urlField);
            configPanel.add(addUrlButton);
            configPanel.add(urlList);

            // Mostrar/ocultar según radio button
            keyOptions[0].addActionListener(e -> {
                appList.setVisible(true);
                urlField.setVisible(false);
                addUrlButton.setVisible(false);
                urlList.setVisible(false);
            });
            keyOptions[1].addActionListener(e -> {
                appList.setVisible(false);
                urlField.setVisible(true);
                addUrlButton.setVisible(true);
                urlList.setVisible(true);
            });

            keyOptions[0].setSelected(true);
            appList.setVisible(true);
            urlField.setVisible(false);
            addUrlButton.setVisible(false);
            urlList.setVisible(false);

        } else if (element instanceof KnobButtonView) {
            for (JRadioButton rb : knobOptions) {
                rb.setBounds(20, y, 200, 30);
                optionsGroup.add(rb);
                configPanel.add(rb);
                y += 40;
            }
        }

        configPanel.repaint();
        configPanel.revalidate();
    }

    @Override
    public void doLayout() {
        super.doLayout();

        int panelWidth = getWidth();
        int panelHeight = getHeight();

        int buttonWidth = (int)(140 * 0.97);
        int buttonHeight = (int)(140 * 0.97);
        int spacing = 1;
        int totalButtonWidth = buttonWidth * 3 + spacing * 2;

        int startX = (panelWidth - totalButtonWidth) / 2 - 60;
        int startY = 30;

        for (int i = 0; i < 6; i++) {
            int col = i % 3;
            int row = i / 3;
            macroButtons[i].setBounds(startX + col * (buttonWidth + spacing),
                    startY + row * (buttonHeight + spacing), buttonWidth, buttonHeight);
        }

        int knobSize = 100;
        int knobSpacing = 40;
        int knobX = startX + totalButtonWidth + 40;
        int knobYOffset = 15;
        int knobY = startY + knobYOffset;

        knobTop.setBounds(knobX, knobY, knobSize, knobSize);
        knobBottom.setBounds(knobX, knobY + knobSize + knobSpacing, knobSize, knobSize);

        int panelY = panelHeight / 2;
        int panelHeightConfig = panelHeight - panelY - 20;
        configPanel.setBounds(20, panelY, panelWidth - 40, panelHeightConfig);
    }

    public JPanel getConfigPanel() {
        return configPanel;
    }
}
