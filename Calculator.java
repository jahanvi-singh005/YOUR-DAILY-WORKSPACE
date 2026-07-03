import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Calculator extends JPanel implements ActionListener {

    private JTextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public Calculator() {

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(235, 240, 248));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ---------- TOP AREA ----------
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(new Color(235, 240, 248));

        JLabel title = new JLabel("CALCULATOR");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(25, 70, 160));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        display.setForeground(new Color(35, 40, 50));
        display.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(170, 185, 210), 2),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        display.setPreferredSize(new Dimension(0, 65));

        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(display, BorderLayout.SOUTH);

        // ---------- BUTTON AREA ----------
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBackground(new Color(235, 240, 248));

        String[] buttonNames = {
                "AC", "DEL", "%", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ".", "=", "C"
        };

        for (String text : buttonNames) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            button.addActionListener(this);

            if (text.equals("AC") || text.equals("C")) {
                button.setBackground(new Color(220, 75, 75));
                button.setForeground(Color.WHITE);

            } else if (text.equals("DEL")) {
                button.setBackground(new Color(255, 170, 55));
                button.setForeground(Color.WHITE);

            } else if (text.equals("=")) {
                button.setBackground(new Color(50, 160, 95));
                button.setForeground(Color.WHITE);

            } else if (text.equals("+") || text.equals("-")
                    || text.equals("*") || text.equals("/")
                    || text.equals("%")) {
                button.setBackground(new Color(45, 110, 210));
                button.setForeground(Color.WHITE);

            } else {
                button.setBackground(Color.WHITE);
                button.setForeground(new Color(35, 40, 50));
            }

            buttonPanel.add(button);
        }

        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String value = e.getActionCommand();

        if (value.equals("AC") || value.equals("C")) {
            clearCalculator();
            return;
        }

        if (value.equals("DEL")) {
            deleteLastCharacter();
            return;
        }

        if (value.equals("+") || value.equals("-") ||
                value.equals("*") || value.equals("/") || value.equals("%")) {

            try {
                firstNumber = Double.parseDouble(display.getText());
                operator = value;
                startNewNumber = true;
            } catch (Exception ex) {
                display.setText("0");
            }
            return;
        }

        if (value.equals("=")) {
            calculateResult();
            return;
        }

        addNumber(value);
    }

    private void addNumber(String value) {

        if (startNewNumber) {
            display.setText(value.equals(".") ? "0." : value);
            startNewNumber = false;
        } else {

            if (value.equals(".") && display.getText().contains(".")) {
                return;
            }

            display.setText(display.getText() + value);
        }
    }

    private void clearCalculator() {
        display.setText("0");
        firstNumber = 0;
        operator = "";
        startNewNumber = true;
    }

    private void deleteLastCharacter() {

        String text = display.getText();

        if (text.length() > 1) {
            display.setText(text.substring(0, text.length() - 1));
        } else {
            display.setText("0");
        }
    }

    private void calculateResult() {

        if (operator.equals("")) {
            return;
        }

        try {
            double secondNumber = Double.parseDouble(display.getText());
            double result = 0;

            if (operator.equals("+")) {
                result = firstNumber + secondNumber;
            } else if (operator.equals("-")) {
                result = firstNumber - secondNumber;
            } else if (operator.equals("*")) {
                result = firstNumber * secondNumber;
            } else if (operator.equals("/")) {

                if (secondNumber == 0) {
                    display.setText("Cannot divide by 0");
                    operator = "";
                    startNewNumber = true;
                    return;
                }

                result = firstNumber / secondNumber;

            } else if (operator.equals("%")) {
                result = firstNumber % secondNumber;
            }

            if (result == (long) result) {
                display.setText(String.valueOf((long) result));
            } else {
                display.setText(String.valueOf(result));
            }

            operator = "";
            startNewNumber = true;

        } catch (Exception ex) {
            display.setText("Error");
            operator = "";
            startNewNumber = true;
        }
    }

    // For testing Calculator separately
    public static void main(String[] args) {

        JFrame frame = new JFrame("Calculator");
        frame.setSize(430, 610);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        frame.add(new Calculator());

        frame.setVisible(true);
    }
}