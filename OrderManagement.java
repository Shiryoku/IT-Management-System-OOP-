import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.*;

public class OrderManagement extends JFrame {
    private JTable customerTable, productTable, cartTable;
    private DefaultTableModel customerTableModel, productTableModel, cartTableModel;
    private JTextField customerNameField, customerPhoneField;
    private JTextField productNameField, productPriceField, productQuantityField;
    private JLabel totalAmountLabel;
    private JButton addToCartButton, printInvoiceButton, clearCartButton, deleteButton, backButton;
    private static final String CUSTOMER_FILE = "customers.txt"; // File path for customer data
    private static final String PRODUCT_FILE = "products.txt"; // File path for product data

    private String selectedCustomerId; // To store the selected customer ID

    // Constructor
    public OrderManagement() {
        initialize();
    }

    private void initialize() {
        setTitle("Order Management");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        customerNameField = createTextField("Customer Name");
        customerPhoneField = createTextField("Customer Phone");
        productNameField = createTextField("Product Name");
        productPriceField = createTextField("Product Price (RM)");
        productQuantityField = createTextField("Product Quantity");

        addToCartButton = createButton("ADD TO CART");
        printInvoiceButton = createButton("PRINT");
        clearCartButton = createButton("CLEAR CART");
        deleteButton = createButton("DELETE");
        backButton = createButton("BACK");

        totalAmountLabel = new JLabel("0");
        totalAmountLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));

        // Create tables
        customerTableModel = createTableModel(new String[]{"ID", "Name", "Phone Number"});
        customerTable = createTable(customerTableModel);
        loadCustomerData(); // Load customer data from file

        productTableModel = createTableModel(new String[]{"Product ID", "Product Name", "Price (RM)", "Quantity", "Category"});
        productTable = createTable(productTableModel);
        loadProductData(); // Load product data from file

        cartTableModel = createTableModel(new String[]{"Product ID", "Product Name", "Quantity", "Price (RM)", "Subtotal (RM)"});
        cartTable = createTable(cartTableModel);

        // Create Panels
        JPanel tablePanel = new JPanel(new GridLayout(1, 3));

        JPanel customerPanel = createPanel("Customer List", customerTable, createCustomerDetailsPanel());
        tablePanel.add(customerPanel);

        JPanel productPanel = createPanel("Product List", productTable, createProductDetailsPanel());
        tablePanel.add(productPanel);

        JPanel cartPanel = createPanel("Cart List", cartTable, createCartDetailsPanel());
        tablePanel.add(cartPanel);

        add(tablePanel, BorderLayout.CENTER);

        // Event handling for selecting items in tables
        customerTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowIndex = customerTable.getSelectedRow();
                if (rowIndex != -1) {
                    selectedCustomerId = customerTableModel.getValueAt(rowIndex, 0).toString(); // Capture customer ID
                    customerNameField.setText(customerTableModel.getValueAt(rowIndex, 1).toString());
                    customerPhoneField.setText(customerTableModel.getValueAt(rowIndex, 2).toString());
                }
            }
        });

        productTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowIndex = productTable.getSelectedRow();
                if (rowIndex != -1) {
                    productNameField.setText(productTableModel.getValueAt(rowIndex, 1).toString());
                    productPriceField.setText(productTableModel.getValueAt(rowIndex, 2).toString());
                }
            }
        });

        // Event handling for buttons
        addToCartButton.addActionListener(e -> {
            String productName = productNameField.getText();
            String productPrice = productPriceField.getText();
            String productQuantity = productQuantityField.getText();
            if (!productName.isEmpty() && !productPrice.isEmpty() && !productQuantity.isEmpty()) {
                int quantityToAdd = Integer.parseInt(productQuantity);
                int selectedRowIndex = productTable.getSelectedRow();
                if (selectedRowIndex != -1) {
                    String productId = productTableModel.getValueAt(selectedRowIndex, 0).toString();
                    String currentQuantityStr = productTableModel.getValueAt(selectedRowIndex, 3).toString();
                    int currentQuantity = Integer.parseInt(currentQuantityStr);

                    // Check if the quantity add to cart list exceeds available quantity
                    if (currentQuantity >= quantityToAdd) {
                        // Check if the quantity is less than 10 and show a warning message
                        if (currentQuantity < 11) {
                            JOptionPane.showMessageDialog(OrderManagement.this,
                                    "Warning: Only " + currentQuantity + " units of " + productName + " left in stock.",
                                    "Low Stock Warning",
                                    JOptionPane.WARNING_MESSAGE);
                        }

                        // Reduce the quantity in the product table
                        int newQuantity = currentQuantity - quantityToAdd;
                        productTableModel.setValueAt(newQuantity, selectedRowIndex, 3);

                        // Add to cart table
                        double price = Double.parseDouble(productPrice);
                        double subtotal = price * quantityToAdd;
                        cartTableModel.addRow(new Object[]{
                                productId, productName, quantityToAdd, price, subtotal
                        });

                        updateTotalAmount();
                    } else {
                        JOptionPane.showMessageDialog(OrderManagement.this,
                                "Insufficient quantity in stock for " + productName,
                                "Insufficient Stock",
                                JOptionPane.WARNING_MESSAGE);
                    }
                }
            }
        });

        clearCartButton.addActionListener(e -> {
            cartTableModel.setRowCount(0);
            updateTotalAmount();
        });

        deleteButton.addActionListener(e -> {
            int rowIndex = cartTable.getSelectedRow();
            if (rowIndex != -1) {
                // Get the product ID and quantity from the cart table
                String productId = cartTableModel.getValueAt(rowIndex, 0).toString();
                int quantityToRemove = (int) cartTableModel.getValueAt(rowIndex, 2);

                // Remove the row from the cart table
                cartTableModel.removeRow(rowIndex);
                updateTotalAmount();

                // Update the product table to restore the quantity
                for (int i = 0; i < productTableModel.getRowCount(); i++) {
                    if (productTableModel.getValueAt(i, 0).toString().equals(productId)) {
                        int currentQuantity = Integer.parseInt(productTableModel.getValueAt(i, 3).toString());
                        productTableModel.setValueAt(currentQuantity + quantityToRemove, i, 3);
                        break;
                    }
                }
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new HomePage();
        });

        printInvoiceButton.addActionListener(e -> {
            String customerName = customerNameField.getText();
            String customerPhone = customerPhoneField.getText();
            String totalAmount = totalAmountLabel.getText();
            Invoice.displayInvoice(cartTableModel, totalAmount, customerName, selectedCustomerId, customerPhone); // Pass customer details

            // Save the updated product quantities to the file after printing the invoice
            saveUpdatedProductData();
        });

        setVisible(true);
        this.setLocationRelativeTo(null);
    }

    private JPanel createPanel(String title, JTable table, JPanel detailsPanel) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel(title);
        panel.add(label, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(detailsPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createCustomerDetailsPanel() {
        JPanel customerDetailsPanel = new JPanel(new GridLayout(4, 2));
        customerDetailsPanel.add(new JLabel("Selected Customer:"));
        customerDetailsPanel.add(new JLabel(" "));
        customerDetailsPanel.add(new JLabel("Name:"));
        customerDetailsPanel.add(customerNameField);
        customerDetailsPanel.add(new JLabel("Phone Number:"));
        customerDetailsPanel.add(customerPhoneField);
        return customerDetailsPanel;
    }

    private JPanel createProductDetailsPanel() {
        JPanel productDetailsPanel = new JPanel(new GridLayout(6, 2));
        productDetailsPanel.add(new JLabel("Selected Product:"));
        productDetailsPanel.add(new JLabel(" "));
        productDetailsPanel.add(new JLabel("Product Name:"));
        productDetailsPanel.add(productNameField);
        productDetailsPanel.add(new JLabel("Product Price (RM):"));
        productDetailsPanel.add(productPriceField);
        productDetailsPanel.add(new JLabel("Product Quantity:"));
        productDetailsPanel.add(productQuantityField);
        productDetailsPanel.add(new JLabel(" "));
        productDetailsPanel.add(addToCartButton);
        return productDetailsPanel;
    }

    private JPanel createCartDetailsPanel() {
        JPanel cartDetailsPanel = new JPanel(new GridLayout(5, 2));
        cartDetailsPanel.add(new JLabel("Order Total (RM):"));
        cartDetailsPanel.add(totalAmountLabel);
        cartDetailsPanel.add(printInvoiceButton);
        cartDetailsPanel.add(clearCartButton);
        cartDetailsPanel.add(deleteButton);
        cartDetailsPanel.add(backButton);
        return cartDetailsPanel;

    }

    private DefaultTableModel createTableModel(String[] columns) {
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(columns);
        return model;
    }

    private JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setPreferredScrollableViewportSize(new Dimension(300, 200));
        table.setBackground(new Color(255, 239, 213));
        table.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.black),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));
        return table;
    }

    private JTextField createTextField(String tooltip) {
        JTextField textField = new JTextField();
        textField.setBackground(Color.pink);
        textField.setPreferredSize(new Dimension(300, 25));
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.black),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        textField.setToolTipText(tooltip);
        return textField;
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(224, 187, 228));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEtchedBorder(Color.black, Color.white),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return button;
    }

    private void loadCustomerData() {
        try (BufferedReader br = new BufferedReader(new FileReader(CUSTOMER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    customerTableModel.addRow(new Object[]{parts[0], parts[1], parts[2]});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadProductData() {
        try (BufferedReader br = new BufferedReader(new FileReader(PRODUCT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    productTableModel.addRow(new Object[]{parts[0], parts[1], parts[2], parts[3], parts[4]});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void updateTotalAmount() {
        double total = 0;
        for (int i = 0; i < cartTableModel.getRowCount(); i++) {
            double subtotal = (double) cartTableModel.getValueAt(i, 3) * (int) cartTableModel.getValueAt(i, 2);
            cartTableModel.setValueAt(subtotal, i, 4);
            total += subtotal;
        }
        totalAmountLabel.setText(String.valueOf(total));
    }

    private void saveUpdatedProductData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PRODUCT_FILE))) {
            for (int i = 0; i < productTableModel.getRowCount(); i++) {
                StringBuilder line = new StringBuilder();
                for (int j = 0; j < productTableModel.getColumnCount(); j++) {
                    line.append(productTableModel.getValueAt(i, j).toString());
                    if (j < productTableModel.getColumnCount() - 1) {
                        line.append(",");
                    }
                }
                bw.write(line.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
