import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.table.TableRowSorter;

public class UserGUI extends JFrame {
    private UserManagement manager;
    private JTextField userFullNameField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField contactNumberField;
    private JTable userTable;
    private DefaultTableModel tableModel;

    public UserGUI() {
        manager = new UserManagement();

        setTitle("User Management");

        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // Create UI elements with enhanced styles
        userFullNameField = createTextField("Enter Full Name");
        usernameField = createTextField("Enter Username");
        passwordField = createPasswordField("Enter Password");
        contactNumberField = createTextField("Enter Contact Number");

        // Create table model and set column names
        String[] columnNames = {"Full Name", "Username", "Password", "Contact Number"};
        tableModel = new DefaultTableModel(columnNames, 0);
        userTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.setSize(new Dimension(700, 200));
        userTable.setBackground(new Color(255, 239, 213));

        // Sorting data in Table
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        userTable.setRowSorter(sorter);

        // Add mouse listener to the table
        userTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = userTable.getSelectedRow();
                if (selectedRow >= 0) {
                    userFullNameField.setText((String) tableModel.getValueAt(selectedRow, 0));
                    usernameField.setText((String) tableModel.getValueAt(selectedRow, 1));
                    passwordField.setText((String) tableModel.getValueAt(selectedRow, 2));
                    contactNumberField.setText((String) tableModel.getValueAt(selectedRow, 3));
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
                addUser();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modifyUser();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteUser();
            }
        });

        // Back to home page
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new HomePage();
            }
        });

        // Create panels and arrange UI elements
        JPanel inputPanel = new JPanel(new GridLayout(11, 3, -250, 11));
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.setBackground(new Color(255, 239, 213));
        inputPanel.add(new JLabel("Full Name :"));
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(userFullNameField);
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel("Username :"));
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(usernameField);
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel("Password :"));
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(passwordField);
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel("Contact Number :"));
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(contactNumberField);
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

        setVisible(true);

        add(mainPanel);
        loadUserList();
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

    private JPasswordField createPasswordField(String tooltip) {
        JPasswordField passwordField = new JPasswordField();
        passwordField.setBackground(Color.pink);
        passwordField.setPreferredSize(new Dimension(300, 25)); // Adjusted width and height
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.black),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        passwordField.setToolTipText(tooltip);
        return passwordField;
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

    private void addUser() {
        String fullName = userFullNameField.getText();
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String contactNumber = contactNumberField.getText();

        if (!fullName.isEmpty() && !username.isEmpty() && !password.isEmpty() && !contactNumber.isEmpty()) {
            User user = new User(fullName, username, password, contactNumber);
            manager.addUser(user);
            loadUserList();
            resetFields();
        } else {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
        }
    }

    private void modifyUser() {
        int selectedRow = userTable.getSelectedRow();
        if (selectedRow >= 0) {
            String fullName = userFullNameField.getText();
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String contactNumber = contactNumberField.getText();

            if (!fullName.isEmpty() && !username.isEmpty() && !password.isEmpty() && !contactNumber.isEmpty()) {
                User updatedUser = new User(fullName, username, password, contactNumber);
                manager.updateUser(fullName, updatedUser);
                loadUserList();
                resetFields();
            } else {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a user to modify.");
        }
    }

    private void deleteUser() {
        int selectedRow = userTable.getSelectedRow();
        if (selectedRow >= 0) {
            String fullName = (String) tableModel.getValueAt(selectedRow, 0);
            manager.deleteUser(fullName);
            loadUserList();
            resetFields();
        } else {
            JOptionPane.showMessageDialog(this, "Please select a user to delete.");
        }
    }

    private void resetFields() {
        userFullNameField.setText("");
        usernameField.setText("");
        passwordField.setText("");
        contactNumberField.setText("");
    }

    private void loadUserList() {
        tableModel.setRowCount(0); // Clear existing data
        List<User> users = manager.getUsers();
        for (User user : users) {
            Object[] rowData = {user.getFullName(), user.getUsername(), user.getPassword(), user.getContactNumber()};
            tableModel.addRow(rowData);
        }
    }
}
