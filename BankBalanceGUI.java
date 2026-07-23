package bankapplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankBalanceGUI extends JFrame implements ActionListener {

    JLabel balanceLabel;

    JTextField amountField;

    JButton depositButton;
    JButton withdrawButton;
    JButton exitButton;

    double balance = 0.0;

    public BankBalanceGUI() {
    	
    	setTitle("Bank Balance");

    	setSize(350,250);

    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    	setLocationRelativeTo(null);
    	
    	JPanel panel = new JPanel();

    	panel.setLayout(new GridLayout(5,2));
    	
    	panel.add(new JLabel("Amount:"));

    	amountField = new JTextField();

    	panel.add(amountField);

    	balanceLabel = new JLabel("Current Balance: $0.00");

    	panel.add(balanceLabel);
    	
    	depositButton = new JButton("Deposit");

    	withdrawButton = new JButton("Withdraw");

    	exitButton = new JButton("Exit");
    	
    	depositButton.addActionListener(this);

    	withdrawButton.addActionListener(this);

    	exitButton.addActionListener(this);
    	
    	panel.add(depositButton);

    	panel.add(withdrawButton);

    	panel.add(exitButton);
    	
    	add(panel);

    	setVisible(true);

    }

    public void actionPerformed(ActionEvent e) {
    	
    	double amount = Double.parseDouble(amountField.getText());
    	
    	if(e.getSource()==depositButton){

    	    balance += amount;

    	    balanceLabel.setText("Current Balance: $" + balance);
    	    
    	}
    	
    	if(e.getSource()==withdrawButton){

    	    balance -= amount;

    	    balanceLabel.setText("Current Balance: $" + balance);

    	}
    	
    	if(e.getSource()==exitButton){

    	    JOptionPane.showMessageDialog(this,
    	            "Remaining Balance: $" + balance);

    	    System.exit(0);

    	}

    }

    public static void main(String[] args) {
        new BankBalanceGUI();
    }

}