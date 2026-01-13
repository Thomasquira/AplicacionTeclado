package view.panels;

import view.buttons.MacroButtonView;
import view.buttons.KnobButtonView;

import javax.swing.*;
import java.awt.*;

public class KeyConfigPanel extends JPanel {

    private MacroButtonView[] macroButtons = new MacroButtonView[6];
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

    public KeyConfigPanel() {
        setLayout(null);
        setBackground(new Color(22, 25, 45));

        initOptionsPanel();
        initMacroButtons();
        initKnobs();
        setupOptions();

        showOptionsForElement(selectedElement);
    }

    private void initOptionsPanel() {
        optionsPanel = new OptionsPanel();
        add(optionsPanel);
    }

    private void initMacroButtons() {
        for (int i = 0; i < 6; i++) {
            macroButtons[i] = new MacroButtonView("Botón " + (i + 1));
            final MacroButtonView btn = macroButtons[i];
            btn.addActionListener(e -> selectElement(btn));
            add(btn);
        }
    }

    private void initKnobs() {
        knobTop = new KnobButtonView();
        knobBottom = new KnobButtonView();

        knobTop.setSelected(true);
        selectedElement = knobTop;

        knobTop.addActionListener(e -> selectElement(knobTop));
        knobBottom.addActionListener(e -> selectElement(knobBottom));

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

        appList = new JComboBox<>(new String[]{
                "Instagram", "Discord", "Cámara", "Spotify", "Calculadora"
        });
        appList.setBackground(new Color(32, 36, 65));
        appList.setForeground(Color.WHITE);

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

        initToggleBar();
        initKeyPanels();
    }

    /* ================= TOGGLE BAR ================= */

    private void initToggleBar() {
        toggleBar = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int arc = 20;
                g2.setColor(new Color(60, 65, 90)); // track
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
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

    /* ================= KEY PANELS ================= */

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

    /* ================= TOGGLE ACTIONS ================= */

    private void selectApp() {
        if (!appSelected) {
            appSelected = true;
            toggleIndicator.slide(true);
            showKeyContent();
        }
    }

    private void selectUrl() {
        if (appSelected) {
            appSelected = false;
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

        optionsPanel.repaint();
        optionsPanel.revalidate();
    }

    /* ================= SELECTION LOGIC ================= */

    private void selectElement(JComponent element) {
        if (selectedElement != null && selectedElement != element) {
            if (selectedElement instanceof MacroButtonView mb) mb.setSelected(false);
            if (selectedElement instanceof KnobButtonView kb) kb.setSelected(false);
        }

        if (element instanceof MacroButtonView mb) {
            mb.setSelected(true);
            appSelected = true;
            toggleIndicator.setSelected(true);
        }

        if (element instanceof KnobButtonView kb) {
            kb.setSelected(true);
        }

        selectedElement = element;
        showOptionsForElement(element);
    }

    private void showOptionsForElement(JComponent element) {
        optionsPanel.removeAll();
        optionsGroup = new ButtonGroup();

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
                optionsGroup.add(rb);
                optionsPanel.add(rb);
                y += 40;
            }
        }

        optionsPanel.repaint();
        optionsPanel.revalidate();
    }

    /* ================= LAYOUT ================= */

    @Override
    public void doLayout() {
        super.doLayout();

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

        int leftAreaWidth = startX + 2 * keyWidth + spacing;
        int optionsX = leftAreaWidth + spacing;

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
