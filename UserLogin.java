import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserLogin extends JFrame implements ActionListener {

    private JLabel titleLabel, usernameLabel, passwordLabel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private UserManagement userManager;

    public UserLogin() {
        userManager = new UserManagement();

        setTitle("User Login");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Set the layout manager to BorderLayout
        setLayout(new BorderLayout());

        // Top Panel for welcome title and icon
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(255, 239, 213));

        // Welcome Title Label
        JLabel welcomeTitleLabel = new JLabel("Welcome To KMA Inventory Management System", JLabel.CENTER);
        welcomeTitleLabel.setFont(new Font("Arial", Font.BOLD, 24)); // Increase font size
        welcomeTitleLabel.setForeground(new Color(0, 0, 0)); // Set text color
        welcomeTitleLabel.setBackground(new Color(255, 255, 255)); // Set background color
        welcomeTitleLabel.setOpaque(true); // Make background color visible
        welcomeTitleLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 0, 0), 3), // Outline border
                BorderFactory.createEmptyBorder(20, 20, 20, 20))); // Padding around the text
        topPanel.add(welcomeTitleLabel, BorderLayout.NORTH);

        // Icon Panel
        ImageIcon icon = new ImageIcon("C:\\Users\\Beatrice\\Downloads\\LoginICON.png"); // Replace with your own icon file path
        Image iconImage = icon.getImage().getScaledInstance(220, 220, Image.SCALE_SMOOTH);
        icon = new ImageIcon(iconImage);
        JLabel iconLabel = new JLabel(icon);
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        iconPanel.setBackground(new Color(255, 239, 213));
        iconPanel.add(iconLabel);
        topPanel.add(iconPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(6, 1, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50)); // Padding around the panel
        formPanel.setBackground(new Color(255, 239, 213));

        // Title Label
        titleLabel = new JLabel("User Login", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        formPanel.add(titleLabel);

        // Username Label & Field
        JPanel usernamePanel = new JPanel(new BorderLayout());
        usernameLabel = new JLabel("Username*");
        usernameField = new JTextField(20);
        usernamePanel.add(usernameLabel, BorderLayout.WEST);
        usernamePanel.add(usernameField, BorderLayout.CENTER);
        usernamePanel.setBackground(new Color(255, 239, 213));
        formPanel.add(usernamePanel);

        // Password Label & Field
        JPanel passwordPanel = new JPanel(new BorderLayout());
        passwordLabel = new JLabel("Password*");
        passwordPanel.setBackground(new Color(255, 239, 213));
        passwordField = new JPasswordField(20);
        passwordPanel.add(passwordLabel, BorderLayout.WEST);
        passwordPanel.setBackground(new Color(255, 239, 213));
        passwordPanel.add(passwordField, BorderLayout.CENTER);
        formPanel.add(passwordPanel);

        // Empty panel for spacing
        JPanel emptyPanel = new JPanel();
        emptyPanel.setBackground(new Color(255, 239, 213));
        formPanel.add(emptyPanel);

        // Login Button
        loginButton = new JButton("LOG IN");
        loginButton.addActionListener(this);
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(255, 239, 213));
        buttonPanel.add(loginButton, BorderLayout.SOUTH);
        formPanel.add(buttonPanel);

        loginButton.setBackground(new Color(224, 187, 228));
        add(formPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            // Verify username and password
            boolean isAuthenticated = userManager.getUsers().stream()
                    .anyMatch(user -> user.getUsername().equals(username) && user.getPassword().equals(password));

            if (isAuthenticated) {
                // Successful login
                JOptionPane.showMessageDialog(null, "Login successful!");
                // Direct button to homepage
                new HomePage().setVisible(true);
                // Open UserGUI and close the login window
                this.dispose();
            } else {
                // Invalid credentials
                JOptionPane.showMessageDialog(null, "Invalid username or password.");
            }
        }
    }

    public static void main(String[] args) {
        new UserLogin();
    }
}
