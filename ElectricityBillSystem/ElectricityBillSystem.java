import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ElectricityBillSystem extends JFrame implements ActionListener {
    private JTextField customerIdField, customerNameField, unitsField, billAmountField;
    private JButton calculateButton, clearButton, saveButton;
    
    public ElectricityBillSystem() {
        setTitle("Electricity Bill Calculator");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2));
        
        add(new JLabel("Customer ID:"));
        customerIdField = new JTextField();
        add(customerIdField);
        
        add(new JLabel("Customer Name:"));
        customerNameField = new JTextField();
        add(customerNameField);
        
        add(new JLabel("Units Consumed:"));
        unitsField = new JTextField();
        add(unitsField);
        
        add(new JLabel("Bill Amount:"));
        billAmountField = new JTextField();
        billAmountField.setEditable(false);
        add(billAmountField);
        
        calculateButton = new JButton("Calculate");
        clearButton = new JButton("Clear");
        saveButton = new JButton("Save to Database");
        
        add(calculateButton);
        add(clearButton);
        add(saveButton);
        
        calculateButton.addActionListener(this);
        clearButton.addActionListener(this);
        saveButton.addActionListener(this);
        
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calculateButton) {
            try {
                double units = Double.parseDouble(unitsField.getText());
                double rate = 5.50; // Rate per unit
                double billAmount = units * rate;
                billAmountField.setText("$" + String.format("%.2f", billAmount));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid number of units.");
            }
        } else if (e.getSource() == clearButton) {
            customerIdField.setText("");
            customerNameField.setText("");
            unitsField.setText("");
            billAmountField.setText("");
        } else if (e.getSource() == saveButton) {
            saveBillToDatabase();
        }
    }
    
    private void saveBillToDatabase() {
        String customerId = customerIdField.getText();
        String customerName = customerNameField.getText();
        String units = unitsField.getText();
        String billAmount = billAmountField.getText().replace("$", "");
        
        if (customerId.isEmpty() || customerName.isEmpty() || units.isEmpty() || billAmount.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields before saving.");
            return;
        }
        
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/electricity_db", "root", "password");
            String query = "INSERT INTO bills (customer_id, customer_name, units_consumed, bill_amount) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, customerId);
            stmt.setString(2, customerName);
            stmt.setString(3, units);
            stmt.setString(4, billAmount);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Bill saved successfully!");
            conn.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }
    
    public static void main(String[] args) {
        new ElectricityBillSystem();
    }
}
