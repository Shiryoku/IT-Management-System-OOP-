import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.table.TableRowSorter;

public class CustomerGUI extends JFrame {
    private CustomerManagement manager;
    private JTextField customerIdField;
    private JTextField customerNameField;
    private JTextField phoneNumberField;
    private JTable customerTable;
    private DefaultTableModel tableModel;

    public CustomerGUI() {
        manager = new CustomerManagement();
        setTitle("Customer Management");

        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create UI elements with enhanced styles
        customerIdField = createTextField("Enter Customer ID");
        customerNameField = createTextField("Enter Customer Name");
        phoneNumberField = createTextField("Enter Phone Number");

        // Create table model and set column names
        String[] columnNames = {"Customer ID", "Customer Name", "Phone Number"};
        tableModel = new DefaultTableModel(columnNames, 0);
        customerTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(customerTable);
        scrollPane.setSize(new Dimension(700, 500));
        customerTable.setBackground(new Color(255,239,213));

        // Sorting data in Table
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        customerTable.setRowSorter(sorter);

        // Add mouse listener to the table
        customerTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = customerTable.getSelectedRow();
                if (selectedRow >= 0) {
                    customerIdField.setText((String) tableModel.getValueAt(selectedRow, 0));
                    customerNameField.setText((String) tableModel.getValueAt(selectedRow, 1));
                    phoneNumberField.setText((String) tableModel.getValueAt(selectedRow, 2));
                }
            }
        });

        // Create buttons
        JButton addButton = createButton("ADD");
        JButton updateButton = createButton("UPDATE");
        JButton deleteButton = createButton("DELETE");
        JButton backButton = createButton("BACK");

        // Add action listeners to buttons
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCustomer();
            }
        });
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modifyCustomer();
            }
        });
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteCustomer();
            }
        });

        // BACK TO HOMEPAGE
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                setVisible(false);
                new HomePage();
            }
        });

        // Create panels and arrange UI elements
        JPanel inputPanel = new JPanel(new GridLayout(10, 3, -250, 11));
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.setBackground(new Color(255,239,213));
        inputPanel.add(new JLabel("Customer ID :"));
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(customerIdField);
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel("Customer Name :"));
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(customerNameField);
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel("Phone Number :"));
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(phoneNumberField);
        inputPanel.add(new JLabel());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);
        buttonPanel.setBackground(Color.white);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(inputPanel, BorderLayout.EAST);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.black),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));
        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.black),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.black),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));
        inputPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.black),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));

        add(mainPanel);
        loadCustomerList();

        setVisible(true);

        this.setLocationRelativeTo(null);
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
                BorderFactory.createEtchedBorder(Color.black , Color.white),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return button;
    }

    private void addCustomer() {
        String id = customerIdField.getText();
        String name = customerNameField.getText();
        String phoneNumber = phoneNumberField.getText();

        if (!id.isEmpty() && !name.isEmpty() && !phoneNumber.isEmpty()) {
            Customer customer = new Customer(id, name, phoneNumber);
            manager.addCustomer(customer);
            loadCustomerList();
            resetFields();
        } else {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
        }
    }

    private void modifyCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow >= 0) {
            String id = customerIdField.getText();
            String name = customerNameField.getText();
            String phoneNumber = phoneNumberField.getText();

            if (!id.isEmpty() && !name.isEmpty() && !phoneNumber.isEmpty()) {
                Customer updatedCustomer = new Customer(id, name, phoneNumber);
                manager.updateCustomer(id, updatedCustomer);
                loadCustomerList();
                resetFields();
            } else {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a customer to modify.");
        }
    }

    private void deleteCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow >= 0) {
            String id = (String) tableModel.getValueAt(selectedRow, 0);
            manager.deleteCustomer(id);
            loadCustomerList();
            resetFields();
        } else {
            JOptionPane.showMessageDialog(this, "Please select a customer to delete.");
        }
    }

    private void resetFields() {
        customerIdField.setText("");
        customerNameField.setText("");
        phoneNumberField.setText("");
    }

    private void loadCustomerList() {
        tableModel.setRowCount(0); // Clear existing data
        List<Customer> customers = manager.getCustomers();
        for (Customer customer : customers) {
            Object[] rowData = {customer.getCustomerId(), customer.getcustomerName(), customer.getcustomerPhone()};
            tableModel.addRow(rowData);
        }
    }

}
