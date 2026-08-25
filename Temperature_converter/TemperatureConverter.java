import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.DecimalFormat;

public class TemperatureConverter extends JFrame {

    // =========================================================
    // COMPONENTS
    // =========================================================

    private JTextField inputField;
    private JComboBox<String> fromUnit;
    private JComboBox<String> toUnit;
    private JLabel resultLabel;
    private JTextArea historyArea;

    // =========================================================
    // COLORS
    // =========================================================

    private static final Color DARK_BLUE =
            new Color(30, 45, 65);

    private static final Color BLUE =
            new Color(40, 110, 200);

    private static final Color GREEN =
            new Color(30, 150, 85);

    private static final Color RED =
            new Color(200, 55, 55);

    private static final Color BACKGROUND =
            new Color(245, 248, 252);

    private static final Color WHITE =
            Color.WHITE;

    private static final Color TEXT =
            new Color(30, 35, 45);

    private final DecimalFormat decimalFormat =
            new DecimalFormat("0.00");

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public TemperatureConverter() {

        setTitle("Temperature Converter");

        setSize(900, 650);

        setMinimumSize(
                new Dimension(800, 600)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLayout(
                new BorderLayout()
        );

        createHeader();
        createMainPanel();
        createHistoryPanel();

        setVisible(true);
    }

    // =========================================================
    // HEADER
    // =========================================================

    private void createHeader() {

        JPanel header =
                new JPanel(
                        new GridLayout(2, 1)
                );

        header.setBackground(
                DARK_BLUE
        );

        header.setPreferredSize(
                new Dimension(900, 105)
        );

        JLabel title =
                new JLabel(
                        "Temperature Converter"
                );

        title.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        title.setForeground(
                WHITE
        );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        JLabel subtitle =
                new JLabel(
                        "Celsius  •  Fahrenheit  •  Kelvin"
                );

        subtitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        subtitle.setForeground(
                new Color(210, 220, 235)
        );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        header.add(title);
        header.add(subtitle);

        add(
                header,
                BorderLayout.NORTH
        );
    }

    // =========================================================
    // MAIN PANEL
    // =========================================================

    private void createMainPanel() {

        JPanel mainPanel =
                new JPanel();

        mainPanel.setBackground(
                BACKGROUND
        );

        mainPanel.setBorder(
                new EmptyBorder(
                        30,
                        45,
                        30,
                        45
                )
        );

        mainPanel.setLayout(
                new GridBagLayout()
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        8,
                        8,
                        8,
                        8
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        // =====================================================
        // INPUT LABEL
        // =====================================================

        JLabel inputLabel =
                new JLabel(
                        "Enter Temperature"
                );

        inputLabel.setForeground(
                TEXT
        );

        inputLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        mainPanel.add(
                inputLabel,
                gbc
        );

        // =====================================================
        // INPUT FIELD
        // =====================================================

        inputField =
                new JTextField();

        inputField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        22
                )
        );

        inputField.setForeground(
                TEXT
        );

        inputField.setBackground(
                WHITE
        );

        inputField.setPreferredSize(
                new Dimension(
                        400,
                        52
                )
        );

        inputField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(160, 170, 185),
                                1
                        ),
                        BorderFactory.createEmptyBorder(
                                5,
                                10,
                                5,
                                10
                        )
                )
        );

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;

        mainPanel.add(
                inputField,
                gbc
        );

        // =====================================================
        // FROM LABEL
        // =====================================================

        JLabel fromLabel =
                new JLabel("From");

        fromLabel.setForeground(
                TEXT
        );

        fromLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;

        mainPanel.add(
                fromLabel,
                gbc
        );

        // =====================================================
        // TO LABEL
        // =====================================================

        JLabel toLabel =
                new JLabel("To");

        toLabel.setForeground(
                TEXT
        );

        toLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        gbc.gridx = 1;
        gbc.gridy = 2;

        mainPanel.add(
                toLabel,
                gbc
        );

        // =====================================================
        // UNITS
        // =====================================================

        String[] units = {
                "Celsius (°C)",
                "Fahrenheit (°F)",
                "Kelvin (K)"
        };

        // =====================================================
        // FROM COMBO BOX
        // =====================================================

        fromUnit =
                new JComboBox<>(units);

        fromUnit.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        fromUnit.setPreferredSize(
                new Dimension(
                        190,
                        42
                )
        );

        fromUnit.setBackground(
                WHITE
        );

        fromUnit.setForeground(
                TEXT
        );

        gbc.gridx = 0;
        gbc.gridy = 3;

        mainPanel.add(
                fromUnit,
                gbc
        );

        // =====================================================
        // TO COMBO BOX
        // =====================================================

        toUnit =
                new JComboBox<>(units);

        toUnit.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        toUnit.setPreferredSize(
                new Dimension(
                        190,
                        42
                )
        );

        toUnit.setBackground(
                WHITE
        );

        toUnit.setForeground(
                TEXT
        );

        // Default Celsius -> Fahrenheit
        toUnit.setSelectedIndex(1);

        gbc.gridx = 1;
        gbc.gridy = 3;

        mainPanel.add(
                toUnit,
                gbc
        );

        // =====================================================
        // SWAP BUTTON
        // =====================================================

        JButton swapButton =
                createButton(
                        "⇄  Swap",
                        BLUE
                );

        swapButton.addActionListener(
                e -> swapUnits()
        );

        gbc.gridx = 0;
        gbc.gridy = 4;

        mainPanel.add(
                swapButton,
                gbc
        );

        // =====================================================
        // CLEAR BUTTON
        // =====================================================

        JButton clearButton =
                createButton(
                        "Clear",
                        RED
                );

        clearButton.addActionListener(
                e -> clear()
        );

        gbc.gridx = 1;
        gbc.gridy = 4;

        mainPanel.add(
                clearButton,
                gbc
        );

        // =====================================================
        // CONVERT BUTTON
        // =====================================================

        JButton convertButton =
                createButton(
                        "Convert",
                        GREEN
                );

        convertButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        convertButton.setPreferredSize(
                new Dimension(
                        400,
                        52
                )
        );

        convertButton.addActionListener(
                this::convert
        );

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;

        mainPanel.add(
                convertButton,
                gbc
        );

        // =====================================================
        // RESULT TITLE
        // =====================================================

        JLabel resultTitle =
                new JLabel(
                        "Result"
                );

        resultTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        resultTitle.setForeground(
                TEXT
        );

        resultTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;

        mainPanel.add(
                resultTitle,
                gbc
        );

        // =====================================================
        // RESULT
        // =====================================================

        resultLabel =
                new JLabel(
                        "0.00"
                );

        resultLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        resultLabel.setForeground(
                BLUE
        );

        resultLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        34
                )
        );

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;

        mainPanel.add(
                resultLabel,
                gbc
        );

        add(
                mainPanel,
                BorderLayout.CENTER
        );
    }

    // =========================================================
    // HISTORY PANEL
    // =========================================================

    private void createHistoryPanel() {

        JPanel historyPanel =
                new JPanel(
                        new BorderLayout(
                                5,
                                10
                        )
                );

        historyPanel.setBackground(
                WHITE
        );

        historyPanel.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        historyPanel.setPreferredSize(
                new Dimension(
                        290,
                        0
                )
        );

        // =====================================================
        // TITLE
        // =====================================================

        JLabel historyTitle =
                new JLabel(
                        "Conversion History"
                );

        historyTitle.setForeground(
                TEXT
        );

        historyTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        // =====================================================
        // TEXT AREA
        // =====================================================

        historyArea =
                new JTextArea();

        historyArea.setEditable(
                false
        );

        historyArea.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        13
                )
        );

        historyArea.setForeground(
                TEXT
        );

        historyArea.setBackground(
                new Color(
                        250,
                        250,
                        250
                )
        );

        historyArea.setLineWrap(
                true
        );

        historyArea.setWrapStyleWord(
                true
        );

        historyArea.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        5,
                        5,
                        5
                )
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        historyArea
                );

        // =====================================================
        // CLEAR HISTORY
        // =====================================================

        JButton clearHistory =
                createButton(
                        "Clear History",
                        RED
                );

        clearHistory.setPreferredSize(
                new Dimension(
                        200,
                        42
                )
        );

        clearHistory.addActionListener(
                e -> historyArea.setText("")
        );

        historyPanel.add(
                historyTitle,
                BorderLayout.NORTH
        );

        historyPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        historyPanel.add(
                clearHistory,
                BorderLayout.SOUTH
        );

        add(
                historyPanel,
                BorderLayout.EAST
        );
    }

    // =========================================================
    // CREATE BUTTON
    // =========================================================

    private JButton createButton(
            String text,
            Color color
    ) {

        JButton button =
                new JButton(text);

        /*
         * IMPORTANT:
         * BasicButtonUI prevents Windows from
         * overriding our button colors/text.
         */
        button.setUI(
                new BasicButtonUI()
        );

        // Background
        button.setBackground(
                color
        );

        // WHITE TEXT
        button.setForeground(
                Color.WHITE
        );

        // Font
        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        // Force background rendering
        button.setOpaque(
                true
        );

        button.setContentAreaFilled(
                true
        );

        // Remove default border
        button.setBorderPainted(
                false
        );

        button.setFocusPainted(
                false
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        button.setPreferredSize(
                new Dimension(
                        190,
                        45
                )
        );

        return button;
    }

    // =========================================================
    // CONVERSION
    // =========================================================

    private void convert(
            ActionEvent event
    ) {

        String input =
                inputField
                        .getText()
                        .trim();

        // Empty input
        if (input.isEmpty()) {

            showError(
                    "Please enter a temperature."
            );

            return;
        }

        try {

            double temperature =
                    Double.parseDouble(
                            input
                    );

            int from =
                    fromUnit.getSelectedIndex();

            int to =
                    toUnit.getSelectedIndex();

            // =================================================
            // KELVIN VALIDATION
            // =================================================

            if (from == 2
                    && temperature < 0) {

                showError(
                        "Kelvin temperature cannot be below 0 K."
                );

                return;
            }

            // =================================================
            // CONVERT
            // =================================================

            double result =
                    convertTemperature(
                            temperature,
                            from,
                            to
                    );

            // =================================================
            // CHECK RESULT
            // =================================================

            if (Double.isNaN(result)
                    || Double.isInfinite(result)) {

                showError(
                        "Invalid temperature result."
                );

                return;
            }

            // =================================================
            // FORMAT
            // =================================================

            String formatted =
                    decimalFormat.format(
                            result
                    );

            // =================================================
            // DISPLAY RESULT
            // =================================================

            resultLabel.setText(
                    formatted
                            + " "
                            + getSymbol(to)
            );

            // =================================================
            // ADD TO HISTORY
            // =================================================

            String history =
                    decimalFormat.format(
                            temperature
                    )
                    + " "
                    + getSymbol(from)
                    + "   →   "
                    + formatted
                    + " "
                    + getSymbol(to);

            historyArea.append(
                    history
                            + "\n"
            );

            // Automatically scroll to bottom
            historyArea.setCaretPosition(
                    historyArea
                            .getDocument()
                            .getLength()
            );

        } catch (
                NumberFormatException e
        ) {

            showError(
                    "Please enter a valid number."
            );

        } catch (
                Exception e
        ) {

            showError(
                    "Unable to perform conversion."
            );
        }
    }

    // =========================================================
    // CONVERSION LOGIC
    // =========================================================

    private double convertTemperature(
            double temperature,
            int from,
            int to
    ) {

        // Same unit
        if (from == to) {

            return temperature;
        }

        // =====================================================
        // FIRST CONVERT TO CELSIUS
        // =====================================================

        double celsius;

        switch (from) {

            case 0:

                // Celsius
                celsius =
                        temperature;

                break;

            case 1:

                // Fahrenheit -> Celsius
                celsius =
                        (temperature - 32.0)
                                * 5.0
                                / 9.0;

                break;

            case 2:

                // Kelvin -> Celsius
                celsius =
                        temperature
                                - 273.15;

                break;

            default:

                throw new IllegalArgumentException(
                        "Invalid source unit."
                );
        }

        // =====================================================
        // CELSIUS TO TARGET
        // =====================================================

        switch (to) {

            case 0:

                // Celsius
                return celsius;

            case 1:

                // Celsius -> Fahrenheit
                return
                        (celsius * 9.0 / 5.0)
                                + 32.0;

            case 2:

                // Celsius -> Kelvin
                return
                        celsius + 273.15;

            default:

                throw new IllegalArgumentException(
                        "Invalid target unit."
                );
        }
    }

    // =========================================================
    // SWAP UNITS
    // =========================================================

    private void swapUnits() {

        int from =
                fromUnit.getSelectedIndex();

        int to =
                toUnit.getSelectedIndex();

        // Swap dropdowns
        fromUnit.setSelectedIndex(
                to
        );

        toUnit.setSelectedIndex(
                from
        );

        // Put previous result into input
        String result =
                resultLabel.getText();

        if (!result.equals("0.00")) {

            String number =
                    result.replaceAll(
                            "[^0-9.\\-]",
                            ""
                    );

            if (!number.isEmpty()) {

                inputField.setText(
                        number
                );
            }
        }
    }

    // =========================================================
    // CLEAR
    // =========================================================

    private void clear() {

        inputField.setText("");

        resultLabel.setText(
                "0.00"
        );

        inputField.requestFocus();
    }

    // =========================================================
    // GET UNIT SYMBOL
    // =========================================================

    private String getSymbol(
            int index
    ) {

        switch (index) {

            case 0:
                return "°C";

            case 1:
                return "°F";

            case 2:
                return "K";

            default:
                return "";
        }
    }

    // =========================================================
    // ERROR DIALOG
    // =========================================================

    private void showError(
            String message
    ) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Temperature Converter",
                JOptionPane.ERROR_MESSAGE
        );
    }

    // =========================================================
    // MAIN
    // =========================================================

    public static void main(
            String[] args
    ) {

        /*
         * DO NOT use Windows/System Look & Feel here.
         *
         * BasicButtonUI is being used above so that
         * our button text and colors are always visible.
         */

        SwingUtilities.invokeLater(
                () -> new TemperatureConverter()
        );
    }
}
