import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ProductList extends JFrame {
    private JTextField idField, nameField, priceField, quantityField;
    private JComboBox<String> categoryCodeComboBox;
    private JButton addButton, updateButton, deleteButton, backButton;
    private JTable productList;
    private DefaultTableModel tableModel;
    private ProductIO productIO;
    private CategoryIO categoryIO;

    public ProductList() {
        // Declaration of ProductIO and CategoryIO
        productIO = new ProductIO();
        categoryIO = new CategoryIO();

        // Common declaration of GUI
        setTitle("Product List");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // Declare labels and create text fields required
        JLabel idLabel = new JLabel("Product ID:");
        idField = createTextField("Enter Product ID");
        JLabel nameLabel = new JLabel(" Product Name:");
        nameField = createTextField("Enter Product Name");
        JLabel priceLabel = new JLabel("Price (RM):");
        priceField = createTextField("Enter Product Price (RM)");
        JLabel quantityLabel = new JLabel("Quantity:");
        quantityField = createTextField("Enter Product Quantity");
        JLabel categoryCodeLabel = new JLabel("Category Code:");
        categoryCodeComboBox = new JComboBox<>();
        populateCategoryComboBox();

        // Create buttons and add ActionListeners to each button
        addButton = createButton("ADD");
        addButton.addActionListener(new SaveButtonListener());
        updateButton = createButton("UPDATE");
        updateButton.addActionListener(new ModifyButtonListener());
        deleteButton = createButton("DELETE");
        deleteButton.addActionListener(new DeleteButtonListener());
        backButton = createButton("BACK");
        backButton.addActionListener(new CloseButtonListener());

        // Create table model and set column names
        String[] columnNames = {"Product ID", "Product Name", "Price (RM)", "Quantity", "Category Code"};
        tableModel = new DefaultTableModel(columnNames, 0);
        productList = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(productList);
        scrollPane.setPreferredSize(new Dimension(900, 200));
        productList.setBackground(new Color(255, 239, 213));

        // Sorting data in Table
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        productList.setRowSorter(sorter);

        // Add mouse listener to the table
        productList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = productList.getSelectedRow();
                if (selectedRow >= 0) {
                    idField.setText((String) tableModel.getValueAt(selectedRow, 0));
                    nameField.setText((String) tableModel.getValueAt(selectedRow, 1));
                    priceField.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    quantityField.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    categoryCodeComboBox.setSelectedItem((String) tableModel.getValueAt(selectedRow, 4));
                }
            }
        });

        // Add all inputs into input panel
        JPanel inputPanel = new JPanel(new GridLayout(12, 3, -250, 10));
        inputPanel.setBackground(new Color(255, 239, 213));
        inputPanel.add(idLabel);
        inputPanel.add(idField);
        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(priceLabel);
        inputPanel.add(priceField);
        inputPanel.add(quantityLabel);
        inputPanel.add(quantityField);
        inputPanel.add(categoryCodeLabel);
        inputPanel.add(categoryCodeComboBox);

        // Add all buttons into button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.white);
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);

        // Add product table, input panel, and button panel into the main panel and arrange UI
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(inputPanel, BorderLayout.EAST);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add main panel into UI
        add(mainPanel);
        loadProductList();

        setVisible(true);
    }

    private void populateCategoryComboBox() {
        List<Category> categories = categoryIO.getCategory();
        for (Category category : categories) {
            categoryCodeComboBox.addItem(category.getCode());
        }
    }

    private class SaveButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent actionEvent) {
            String id = idField.getText();
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int quantity = Integer.parseInt(quantityField.getText());
            String categoryCode = (String) categoryCodeComboBox.getSelectedItem();

            if (!id.isEmpty() && !name.isEmpty() && price > 0 && quantity > 0 && categoryCode != null) {
                Product product = new Product(id, name, price, quantity, categoryCode);
                productIO.saveProduct(product);
                loadProductList();
            } else {
                JOptionPane.showMessageDialog(null, "Please fill in all the fields.");
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent actionEvent) {
            int selectedRow = productList.getSelectedRow();
            if (selectedRow >= 0) {
                String id = (String) tableModel.getValueAt(selectedRow, 0);
                productIO.deleteProduct(id);
                loadProductList();
            } else {
                JOptionPane.showMessageDialog(null, "Please select a product to delete.");
            }
        }
    }

    private class ModifyButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent actionEvent) {
            int selectedRow = productList.getSelectedRow();
            if (selectedRow >= 0) {
                String oldId = (String) tableModel.getValueAt(selectedRow, 0);
                String newId = idField.getText();
                String newName = nameField.getText();
                double newPrice = Double.parseDouble(priceField.getText());
                int newQuantity = Integer.parseInt(quantityField.getText());
                String newCategoryCode = (String) categoryCodeComboBox.getSelectedItem();

                if (!newId.isEmpty() && !newName.isEmpty() && newPrice > 0 && newQuantity > 0 && newCategoryCode != null) {
                    productIO.updateProduct(oldId, newId, newName, newPrice, newQuantity, newCategoryCode);
                    loadProductList();
                } else {
                    JOptionPane.showMessageDialog(null, "Please fill in all the fields.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Please select a product to modify.");
            }
        }
    }

    private class CloseButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent actionEvent) {
            setVisible(false);
            new StockManagement();
        }
    }

    private void loadProductList() {
        tableModel.setRowCount(0); // Clear existing data
        List<Product> products = productIO.getProducts();
        for (Product product : products) {
            Object[] rowData = {product.getId(), product.getName(), product.getPrice(), product.getQuantity(), product.getCategoryCode()};
            tableModel.addRow(rowData);
        }
    }

    private JTextField createTextField(String tooltip) {
        JTextField textField = new JTextField();
        textField.setBackground(Color.pink);
        textField.setPreferredSize(new Dimension(300, 25)); // Adjusted width and height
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
}