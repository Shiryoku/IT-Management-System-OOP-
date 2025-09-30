import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StockManagement extends JFrame {
    private JButton productList, categoryList, closeButton;

    public StockManagement() {
        // Set common properties for the frame
        setTitle("Stock Management");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel setup
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255, 239, 213));

        // Grid panel for the buttons
        JPanel gridPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        gridPanel.setBackground(new Color(255, 239, 213));

        // Create and style buttons
        productList = new JButton("PRODUCT LIST");
        productList.addActionListener(new ProductListActionListener());
        productList.setBackground(new Color(224, 187, 228));

        categoryList = new JButton("CATEGORY LIST");
        categoryList.addActionListener(new CategoryListActionListener());
        categoryList.setBackground(new Color(224, 187, 228));

        closeButton = new JButton("CLOSE");
        closeButton.addActionListener(new CloseButtonActionListener());
        closeButton.setBackground(new Color(255, 105, 97));

        // Add buttons to the grid panel
        gridPanel.add(categoryList);
        gridPanel.add(productList);

        // Flow panel for the close button
        JPanel flowPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        flowPanel.add(closeButton);
        flowPanel.setBackground(new Color(255, 255, 255));

        // Add panels to the main panel
        mainPanel.add(gridPanel, BorderLayout.CENTER);
        mainPanel.add(flowPanel, BorderLayout.SOUTH);

        // Add the main panel to the frame
        add(mainPanel);

        // Set frame visibility
        setVisible(true);
    }

    // Action listener for ProductList button
    class ProductListActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            setVisible(false);
            new ProductList();
        }
    }

    // Action listener for CategoryList button
    class CategoryListActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            setVisible(false);
            new CategoryList();
        }
    }

    // Action listener for Close button
    class CloseButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent actionEvent) {
            setVisible(false);
            new HomePage();
        }
    }
}
