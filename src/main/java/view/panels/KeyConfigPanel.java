package view.panels;

import model.hardware.Knob;
import view.buttons.MacroButtonView;
import view.buttons.KnobButtonView;

import javax.swing.*;
import java.awt.*;

public class KeyConfigPanel extends JPanel {

    private final MacroButtonView[] macroButtons = new MacroButtonView[6];
    private KnobButtonView knobTop, knobBottom;
    private OptionsPanel optionsPanel;
    private JComponent selectedElement;

    private JRadioButton[] knobOptions;
    private ButtonGroup optionsGroup;

    private JComboBox<String> appList;
    private JComboBox<String> urlList;
    private JTextField urlField;
    private JButton addUrlButton;

    private JPanel toggleBar;
    private SlideToggleBar toggleIndicator;
    private JLabel appLabel;
    private JLabel urlLabel;

    private JPanel appPanel;
    private JPanel urlPanel;

    private boolean appSelected = true;

    // ===== MVC =====
    private KeyConfigListener listener;
    private int selectedMacroIndex = -1;

    // ===== Estado por tecla =====
    private final boolean[] useApp = new boolean[6];
    private final String[] appsPerKey = new String[6];
    private final String[] urlsPerKey = new String[6];

    // ===== Estado por knob =====
    private final Knob.Function[] knobFunctions = new Knob.Function[2];
    private int selectedKnobIndex = 0;

    public KeyConfigPanel() {
        setLayout(null);
        setBackground(new Color(22, 25, 45));

        for (int i = 0; i < 6; i++) useApp[i] = true;
        knobFunctions[0] = Knob.Function.VOLUME;
        knobFunctions[1] = Knob.Function.BRIGHTNESS;

        initOptionsPanel();
        initMacroButtons();
        initKnobs();
        setupOptions();

        selectElement(knobTop);
    }

    public void setListener(KeyConfigListener listener) {
        this.listener = listener;
    }

    private void initOptionsPanel() {
        optionsPanel = new OptionsPanel();
        add(optionsPanel);
    }

    private void initMacroButtons() {
        for (int i = 0; i < 6; i++) {
            final int index = i;
            MacroButtonView btn = new MacroButtonView("Botón " + (i + 1));
            macroButtons[i] = btn;

            btn.addActionListener(e -> {
                selectedMacroIndex = index;
                if (listener != null) listener.onMacroSelected(index);
                selectElement(btn);
            });

            add(btn);
        }
    }

    private void initKnobs() {
        knobTop = new KnobButtonView();
        knobBottom = new KnobButtonView();

        knobTop.addActionListener(e -> {
            selectedKnobIndex = 0;
            selectElement(knobTop);
        });
        knobBottom.addActionListener(e -> {
            selectedKnobIndex = 1;
            selectElement(knobBottom);
        });

        add(knobTop);
        add(knobBottom);
    }

    private void setupOptions() {

        knobOptions = new JRadioButton[]{
                new JRadioButton("Volumen"),
                new JRadioButton("Brillo de pantalla")
        };

        for (JRadioButton rb : knobOptions) {
            rb.setForeground(Color.WHITE);
            rb.setBackground(new Color(32, 36, 65));
        }

        optionsGroup = new ButtonGroup();
        for (JRadioButton rb : knobOptions) {
            optionsGroup.add(rb);
        }

        // Listener de knobs: usa siempre selectedKnobIndex
        for (JRadioButton rb : knobOptions) {
            rb.addActionListener(e -> {
                Knob.Function function =
                        rb.getText().contains("Volumen")
                                ? Knob.Function.VOLUME
                                : Knob.Function.BRIGHTNESS;

                knobFunctions[selectedKnobIndex] = function;

                if (listener != null) {
                    listener.onKnobFunctionChanged(selectedKnobIndex, function);
                }
            });
        }

        appList = new JComboBox<>(new String[]{
                "Instagram", "Discord", "Cámara", "Spotify", "Calculadora"
        });
        appList.setBackground(new Color(32, 36, 65));
        appList.setForeground(Color.WHITE);

        appList.addActionListener(e -> {
            if (listener != null && selectedMacroIndex != -1 && appSelected) {
                String app = (String) appList.getSelectedItem();
                appsPerKey[selectedMacroIndex] = app;
                useApp[selectedMacroIndex] = true;
                listener.onAssignAppToKey(selectedMacroIndex, app);
            }
        });

        urlList = new JComboBox<>();
        urlList.setBackground(new Color(32, 36, 65));
        urlList.setForeground(Color.WHITE);

        urlField = new JTextField();

        addUrlButton = new JButton("Agregar URL");
        addUrlButton.addActionListener(e -> {
            String url = urlField.getText().trim();
            if (!url.isEmpty() && selectedMacroIndex != -1) {

                if (((DefaultComboBoxModel<String>) urlList.getModel()).getIndexOf(url) == -1) {
                    urlList.addItem(url);
                }
                urlField.setText("");

                urlsPerKey[selectedMacroIndex] = url;
                useApp[selectedMacroIndex] = false;
                appSelected = false;
                toggleIndicator.slide(false);
                showKeyContent();

                if (listener != null) listener.onAssignUrlToKey(selectedMacroIndex, url);
            }
        });

        initToggleBar();
        initKeyPanels();
    }

    private void initToggleBar() {

        toggleBar = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(60, 65, 90));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        toggleBar.setOpaque(false);

        appLabel = new JLabel("Aplicación", SwingConstants.CENTER);
        urlLabel = new JLabel("URL", SwingConstants.CENTER);

        appLabel.setForeground(Color.WHITE);
        urlLabel.setForeground(Color.WHITE);

        appLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                selectApp();
            }
        });

        urlLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                selectUrl();
            }
        });

        toggleIndicator = new SlideToggleBar();

        toggleBar.add(toggleIndicator);
        toggleBar.add(appLabel);
        toggleBar.add(urlLabel);
    }

    private void initKeyPanels() {
        appPanel = new JPanel(null);
        appPanel.setBackground(new Color(32, 36, 65));
        appList.setBounds(20, 10, 330, 30);
        appPanel.add(appList);

        urlPanel = new JPanel(null);
        urlPanel.setBackground(new Color(32, 36, 65));
        urlField.setBounds(20, 10, 200, 30);
        addUrlButton.setBounds(230, 10, 120, 30);
        urlList.setBounds(20, 50, 330, 30);

        urlPanel.add(urlField);
        urlPanel.add(addUrlButton);
        urlPanel.add(urlList);
    }

    private void selectApp() {
        if (!appSelected && selectedMacroIndex != -1) {
            appSelected = true;
            useApp[selectedMacroIndex] = true;
            toggleIndicator.slide(true);
            showKeyContent();
        }
    }

    private void selectUrl() {
        if (appSelected && selectedMacroIndex != -1) {
            appSelected = false;
            useApp[selectedMacroIndex] = false;
            toggleIndicator.slide(false);
            showKeyContent();
        }
    }

    private void showKeyContent() {
        optionsPanel.remove(appPanel);
        optionsPanel.remove(urlPanel);

        JPanel panel = appSelected ? appPanel : urlPanel;
        panel.setBounds(20, 70, 370, appSelected ? 50 : 90);
        optionsPanel.add(panel);

        optionsPanel.revalidate();
        optionsPanel.repaint();
    }

    private void selectElement(JComponent element) {

        if (selectedElement != null && selectedElement != element) {
            if (selectedElement instanceof MacroButtonView mb) mb.setSelected(false);
            if (selectedElement instanceof KnobButtonView kb) kb.setSelected(false);
        }

        if (element instanceof MacroButtonView mb) {
            mb.setSelected(true);

            if (selectedMacroIndex >= 0) {
                appSelected = useApp[selectedMacroIndex];
                toggleIndicator.setSelected(appSelected);

                if (appSelected) {
                    String app = appsPerKey[selectedMacroIndex];
                    appList.setSelectedItem(app != null ? app : appList.getItemAt(0));
                } else {
                    String url = urlsPerKey[selectedMacroIndex];
                    if (url != null) {
                        if (((DefaultComboBoxModel<String>) urlList.getModel()).getIndexOf(url) == -1)
                            urlList.addItem(url);
                        urlList.setSelectedItem(url);
                    }
                }
            }
        }

        if (element instanceof KnobButtonView kb) {
            kb.setSelected(true);

            selectedKnobIndex = (element == knobTop) ? 0 : 1;
            Knob.Function f = knobFunctions[selectedKnobIndex];

            for (JRadioButton rb : knobOptions) {
                boolean isVol = rb.getText().contains("Volumen");
                rb.setSelected(isVol && f == Knob.Function.VOLUME ||
                               !isVol && f == Knob.Function.BRIGHTNESS);
            }
        }

        selectedElement = element;
        showOptionsForElement(element);
    }

    private void showOptionsForElement(JComponent element) {

        optionsPanel.removeAll();

        if (element instanceof MacroButtonView) {

            toggleBar.setBounds(20, 20, 370, 35);

            appLabel.setBounds(0, 0, 185, 35);
            urlLabel.setBounds(185, 0, 185, 35);

            toggleIndicator.setSelected(appSelected);

            optionsPanel.add(toggleBar);
            showKeyContent();

        } else if (element instanceof KnobButtonView) {

            int y = 20;
            for (JRadioButton rb : knobOptions) {
                rb.setBounds(20, y, 250, 30);
                optionsPanel.add(rb);
                y += 40;
            }
        }

        optionsPanel.revalidate();
        optionsPanel.repaint();
    }

    @Override
    public void doLayout() {

        int spacing = 10;
        int startX = 20;
        int startY = 20;

        int knobSize = 100;
        int keyWidth = 140;
        int keyHeight = 140;

        int col1X = startX;
        int col2X = startX + keyWidth + spacing;
        int knobOffsetX = (keyWidth - knobSize) / 2;

        knobTop.setBounds(col1X + knobOffsetX, startY, knobSize, knobSize);
        knobBottom.setBounds(col2X + knobOffsetX, startY, knobSize, knobSize);

        int keysStartY = startY + knobSize + spacing;

        for (int i = 0; i < 6; i++) {
            int col = i % 2;
            int row = i / 2;

            macroButtons[i].setBounds(
                    col == 0 ? col1X : col2X,
                    keysStartY + row * (keyHeight + spacing),
                    keyWidth,
                    keyHeight
            );
        }

        int optionsX = startX + 2 * keyWidth + spacing * 2;

        optionsPanel.setBounds(
                optionsX,
                startY,
                getWidth() - optionsX - 20,
                getHeight() - startY - 20
        );
    }

    public OptionsPanel getOptionsPanel() {
        return optionsPanel;
    }
}
