import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CurrencyConverter implements ActionListener {

    JFrame f;
    JPanel panel;

    JLabel title, amountLabel, fromLabel, toLabel, resultLabel;

    JTextField amountField, resultField;

    JComboBox<String> fromCurrency, toCurrency;

    JButton convertBtn;

    String currencies[] = {
            "INR", "USD", "EUR", "GBP",
            "JPY", "AUD", "CAD", "SGD"
    };

    public CurrencyConverter() {

        f = new JFrame("Currency Converter");

        panel = new JPanel();
        panel.setLayout(null);

        title = new JLabel("Currency Converter");
        title.setBounds(170, 20, 200, 30);

        amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(50, 80, 100, 30);

        amountField = new JTextField();
        amountField.setBounds(170, 80, 180, 30);

        fromLabel = new JLabel("From:");
        fromLabel.setBounds(50, 140, 100, 30);

        fromCurrency = new JComboBox<>(currencies);
        fromCurrency.setBounds(170, 140, 180, 30);

        toLabel = new JLabel("To:");
        toLabel.setBounds(50, 200, 100, 30);

        toCurrency = new JComboBox<>(currencies);
        toCurrency.setBounds(170, 200, 180, 30);

        convertBtn = new JButton("Convert");
        convertBtn.setBounds(150, 270, 120, 40);
        convertBtn.addActionListener(this);

        resultLabel = new JLabel("Result:");
        resultLabel.setBounds(50, 340, 100, 30);

        resultField = new JTextField();
        resultField.setBounds(170, 340, 180, 30);
        resultField.setEditable(false);

        panel.add(title);
        panel.add(amountLabel);
        panel.add(amountField);
        panel.add(fromLabel);
        panel.add(fromCurrency);
        panel.add(toLabel);
        panel.add(toCurrency);
        panel.add(convertBtn);
        panel.add(resultLabel);
        panel.add(resultField);

        f.add(panel);

        f.setSize(450, 500);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            double amount =
                    Double.parseDouble(amountField.getText());

            String from =
                    fromCurrency.getSelectedItem().toString();

            String to =
                    toCurrency.getSelectedItem().toString();

            double convertedAmount =
                    convertCurrency(amount, from, to);

            resultField.setText(
                    String.format("%.2f %s",
                            convertedAmount, to));

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    f,
                    "Enter a valid amount!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public double convertCurrency(
            double amount,
            String from,
            String to) {

        double rateFrom = getRate(from);
        double rateTo = getRate(to);

        return (amount / rateFrom) * rateTo;
    }

    public double getRate(String currency) {

        switch (currency) {

            case "INR":
                return 1.0;

            case "USD":
                return 0.012;

            case "EUR":
                return 0.011;

            case "GBP":
                return 0.0095;

            case "JPY":
                return 1.73;

            case "AUD":
                return 0.019;

            case "CAD":
                return 0.017;

            case "SGD":
                return 0.016;

            default:
                return 1.0;
        }
    }

    public static void main(String[] args) {
        new CurrencyConverter();
    }
}