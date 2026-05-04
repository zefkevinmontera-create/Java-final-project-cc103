import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class DailyMoneyRecorder extends JFrame {
    private JTextField descField, amountField;
    private JTextArea display;
    private JLabel totalLabel;
    private double total = 0.0;

    public DailyMoneyRecorder() {
        setTitle("Daily Money Recorder");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        setSize(400, 300);

        add(new JLabel("Description:"));
        descField = new JTextField(15);
        add(descField);

        add(new JLabel("Amount:"));
        amountField = new JTextField(8);
        add(amountField);

        JButton addButton = new JButton("Add Expense");
        add(addButton);

        display = new JTextArea(8, 30);
        display.setEditable(false);
        add(new JScrollPane(display));

        totalLabel = new JLabel("Total: $0.00");
        add(totalLabel);

        addButton.addActionListener((ActionEvent e) -> addExpense());
    }

    private void addExpense() {
        String desc = descField.getText().trim();
        String amtText = amountField.getText().trim();

        if (desc.isEmpty() || amtText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill both fields.");
            return;
        }

        try {
            double amt = Double.parseDouble(amtText);
            if (amt <= 0) throw new NumberFormatException();

            display.append(desc + " - $" + String.format("%.2f", amt) + "\n");
            total += amt;
            totalLabel.setText(String.format("Total: $%.2f", total));

            descField.setText("");
            amountField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Amount must be a positive number.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DailyMoneyRecorder().setVisible(true));
    }
}