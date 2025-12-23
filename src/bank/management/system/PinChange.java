package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;

public class PinChange extends JFrame implements ActionListener {

    JPasswordField newPinField, reEnterPinField;
    JButton changeButton, backButton;
    String currentPin;

    PinChange(String currentPin) {
        this.currentPin = currentPin;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel background = new JLabel(i3);
        background.setBounds(0, 0, 900, 900);
        add(background);

        JLabel titleLabel = new JLabel("CHANGE YOUR PIN");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("System", Font.BOLD, 16));
        titleLabel.setBounds(250, 280, 500, 35);
        background.add(titleLabel);

        JLabel newPinLabel = new JLabel("New PIN:");
        newPinLabel.setForeground(Color.WHITE);
        newPinLabel.setFont(new Font("System", Font.BOLD, 16));
        newPinLabel.setBounds(165, 320, 180, 25);
        background.add(newPinLabel);

        newPinField = new JPasswordField();
        newPinField.setFont(new Font("Raleway", Font.BOLD, 25));
        newPinField.setBounds(330, 320, 180, 25);
        background.add(newPinField);

        JLabel reEnterPinLabel = new JLabel("Re-Enter New PIN:");
        reEnterPinLabel.setForeground(Color.WHITE);
        reEnterPinLabel.setFont(new Font("System", Font.BOLD, 16));
        reEnterPinLabel.setBounds(165, 360, 180, 25);
        background.add(reEnterPinLabel);

        reEnterPinField = new JPasswordField();
        reEnterPinField.setFont(new Font("Raleway", Font.BOLD, 25));
        reEnterPinField.setBounds(330, 360, 180, 25);
        background.add(reEnterPinField);

        changeButton = new JButton("CHANGE");
        changeButton.setBounds(355, 485, 150, 30);
        changeButton.addActionListener(this);
        background.add(changeButton);

        backButton = new JButton("BACK");
        backButton.setBounds(355, 520, 150, 30);
        backButton.addActionListener(this);
        background.add(backButton);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == changeButton) {
            String newPin = new String(newPinField.getPassword());
            String rePin = new String(reEnterPinField.getPassword());

            if (!validatePin(newPin, rePin)) return;

            try {
                Conn conn = new Conn();

                String[] tables = {"bank", "login", "signupthree"};
                for (String table : tables) {
                    String query = "UPDATE " + table + " SET pin = ? WHERE pin = ?";
                    PreparedStatement ps = conn.c.prepareStatement(query);
                    ps.setString(1, newPin);
                    ps.setString(2, currentPin);
                    ps.executeUpdate();
                }

                JOptionPane.showMessageDialog(null, "PIN changed successfully");
                setVisible(false);
                new Transactions(newPin).setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } else if (ae.getSource() == backButton) {
            setVisible(false);
            new Transactions(currentPin).setVisible(true);
        }
    }

    private boolean validatePin(String newPin, String rePin) {
        if (newPin.isEmpty() || rePin.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill in both PIN fields.");
            return false;
        }

        if (!newPin.equals(rePin)) {
            JOptionPane.showMessageDialog(null, "Entered PINs do not match.");
            return false;
        }

        if (!newPin.matches("\\d{4}")) {
            JOptionPane.showMessageDialog(null, "PIN must be exactly 4 digits.");
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        new PinChange("").setVisible(true);
    }
}