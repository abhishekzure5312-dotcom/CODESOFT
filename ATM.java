import javax.swing.*;
import java.awt.event.*;

class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    public double checkBalance() {
        return balance;
    }
}

public class ATM implements ActionListener {

    JFrame f = new JFrame("ATM Machine");

    JLabel title = new JLabel("ATM Machine");
    JLabel l1 = new JLabel("Enter Amount:");

    JTextField amountField = new JTextField();
    JTextField balanceField = new JTextField();

    JButton depositBtn = new JButton("Deposit");
    JButton withdrawBtn = new JButton("Withdraw");
    JButton balanceBtn = new JButton("Check Balance");

    BankAccount account = new BankAccount(5000);

    ATM() {

        f.setSize(500, 400);
        f.setLayout(null);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        title.setBounds(190, 20, 150, 30);
        f.add(title);

        l1.setBounds(80, 80, 100, 30);
        f.add(l1);

        amountField.setBounds(200, 80, 180, 30);
        f.add(amountField);

        depositBtn.setBounds(50, 150, 120, 40);
        withdrawBtn.setBounds(190, 150, 120, 40);
        balanceBtn.setBounds(330, 150, 130, 40);

        f.add(depositBtn);
        f.add(withdrawBtn);
        f.add(balanceBtn);

        depositBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);
        balanceBtn.addActionListener(this);

        JLabel balanceLabel = new JLabel("Balance:");
        balanceLabel.setBounds(120, 250, 80, 30);
        f.add(balanceLabel);

        balanceField.setBounds(200, 250, 150, 30);
        balanceField.setEditable(false);
        f.add(balanceField);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            if (e.getSource() == depositBtn) {

                double amount = Double.parseDouble(amountField.getText());

                if (account.deposit(amount)) {
                    JOptionPane.showMessageDialog(f,
                            "₹" + amount + " Deposited Successfully");
                } else {
                    JOptionPane.showMessageDialog(f,
                            "Invalid Amount");
                }

            } else if (e.getSource() == withdrawBtn) {

                double amount = Double.parseDouble(amountField.getText());

                if (account.withdraw(amount)) {
                    JOptionPane.showMessageDialog(f,
                            "₹" + amount + " Withdrawn Successfully");
                } else {
                    JOptionPane.showMessageDialog(f,
                            "Insufficient Balance!",
                            "Transaction Failed",
                            JOptionPane.ERROR_MESSAGE);
                }

            } else if (e.getSource() == balanceBtn) {

                balanceField.setText(
                        String.valueOf(account.checkBalance()));
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(f,
                    "Please Enter Valid Amount",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new ATM();
    }
}