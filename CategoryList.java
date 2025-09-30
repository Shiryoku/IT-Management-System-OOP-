import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class CategoryList extends JFrame {
    private JTextField nameField, codeField;
    private JButton addButton, updateButton, deleteButton, backButton;
    private JTable categoryList;
    private DefaultTableModel tableModel;
    private CategoryIO categoryIO;

    public CategoryList() {
        // Declaration of CategoryIO
        categoryIO = new CategoryIO();

        // Common declaration of GUI
        setTitle("Category List");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // Declare labels and create text fields required
        JLabel nameLabel = new JLabel("Category Name:");
        nameField = createTextField("Enter Category Name");
        JLabel codeLabel = new JLabel("Category Code:");
        codeField = createTextField("Enter Category Code");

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
        String[] columnNames = {"Category Name", "Category Code"};
        tableModel = new DefaultTableModel(columnNames, 0);
        categoryList = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(categoryList);
        scrollPane.setPreferredSize(new Dimension(700, 200));
        categoryList.setBackground(new Color(255, 239, 213));

        // Sorting data in Table
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        categoryList.setRowSorter(sorter);

        // Add mouse listener to the table
        categoryList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = categoryList.getSelectedRow();
                if (selectedRow >= 0) {
                    nameField.setText((String) tableModel.getValueAt(selectedRow, 0));
                    codeField.setText((String) tableModel.getValueAt(selectedRow, 1));
                }
            }
        });

        // Add all inputs into input panel
        JPanel inputPanel = new JPanel(new GridLayout(11, 3, -250, 11));
        inputPanel.setBackground(new Color(255, 239, 213));
        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(codeLabel);
        inputPanel.add(codeField);

        // Add all buttons into button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.white);
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);

        // Add category table, input panel, and button panel into the main panel and arrange UI
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(inputPanel, BorderLayout.EAST);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add main panel into UI
        add(mainPanel);
        loadCategoryList();

        setVisible(true);
    }

    private class SaveButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent actionEvent) {
            String code = codeField.getText();
            String name = nameField.getText();

            if (!code.isEmpty() && !name.isEmpty()) {
                Category category = new Category(code, name);
                categoryIO.saveCategory(category);
                loadCategoryList();
            } else {
                JOptionPane.showMessageDialog(null, "Please fill in all the fields.");
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent actionEvent) {
            int selectedRow = categoryList.getSelectedRow();
            if (selectedRow >= 0) {
                String code = (String) tableModel.getValueAt(selectedRow, 1);
                categoryIO.deleteCategory(code);
                loadCategoryList();
            } else {
                JOptionPane.showMessageDialog(null, "Please select a category to delete.");
            }
        }
    }

    private class ModifyButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent actionEvent) {
            int selectedRow = categoryList.getSelectedRow();
            if (selectedRow >= 0) {
                String oldCode = (String) tableModel.getValueAt(selectedRow, 1);
                String newName = nameField.getText();
                String newCode = codeField.getText();

                if (!newCode.isEmpty() && !newName.isEmpty()) {
                    categoryIO.updateCategory(oldCode, newName, newCode);
                    loadCategoryList();
                } else {
                    JOptionPane.showMessageDialog(null, "Please fill in all the fields.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Please select a category to modify.");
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

    private void loadCategoryList() {
        tableModel.setRowCount(0); // Clear existing data
        List<Category> categories = categoryIO.getCategory();
        for (Category category : categories) {
            Object[] rowData = {category.getName(), category.getCode()};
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
