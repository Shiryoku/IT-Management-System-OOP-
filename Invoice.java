import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.print.PrinterException;

public class Invoice {
    private static int invoiceCounter = 1; // Initialize counter

    public static void displayInvoice(DefaultTableModel cartTableModel, String totalAmount, String customerName, String customerId, String customerPhone) {
        JFrame frame = new JFrame("Invoice");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        JTextArea invoiceArea = new JTextArea();
        invoiceArea.setEditable(false);
        invoiceArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));

        // Generate invoice number
        String invoiceNumber = String.format("INV-KMA%04d", invoiceCounter);
        invoiceCounter++; // Increment the counter for next invoice

        // Build the invoice text
        StringBuilder invoiceText = new StringBuilder();
        invoiceText.append("*********************************************************\n");
        invoiceText.append("\t\tKMA Inventory Management System\n");
        invoiceText.append("*********************************************************\n");
        invoiceText.append("Invoice Number: ").append(invoiceNumber).append("\n");
        invoiceText.append("Customer ID: ").append(customerId).append("\n");
        invoiceText.append("Customer Name: ").append(customerName).append("\n");
        invoiceText.append("Customer Phone: ").append(customerPhone).append("\n");
        invoiceText.append("---------------------------------------------------------\n");
        invoiceText.append(String.format("%-20s %-10s %-10s %-10s\n", "Product", "Quantity", "Price (RM)", "Subtotal (RM)"));
        invoiceText.append("---------------------------------------------------------\n");

        // Loop through the cart table model and append each item's details to the invoice text
        for (int i = 0; i < cartTableModel.getRowCount(); i++) {
            String productName = cartTableModel.getValueAt(i, 1).toString();
            int quantity = (int) cartTableModel.getValueAt(i, 2);
            double price = (double) cartTableModel.getValueAt(i, 3);
            double subtotal = (double) cartTableModel.getValueAt(i, 4);
            invoiceText.append(String.format("%-20s %-10d %-10.2f %-10.2f\n", productName, quantity, price, subtotal));
        }

        invoiceText.append("---------------------------------------------------------\n");
        invoiceText.append(String.format("%-40s %-10s\n", "Total Amount (RM):", totalAmount));
        invoiceText.append("*********************************************************\n");
        invoiceText.append("\t\tThank you for your purchase!\n");
        invoiceText.append("*********************************************************\n");

        // Set the invoice text to the JTextArea
        invoiceArea.setText(invoiceText.toString());
        panel.add(new JScrollPane(invoiceArea), BorderLayout.CENTER);

        // Create a print button and add an action listener to print the invoice
        JButton printButton = new JButton("PRINT");
        printButton.addActionListener(e -> {
            try {
                invoiceArea.print();
            } catch (PrinterException ex) {
                ex.printStackTrace();
            }
        });

        panel.add(printButton, BorderLayout.SOUTH);
        frame.add(panel);
        frame.setVisible(true);
    }
}
