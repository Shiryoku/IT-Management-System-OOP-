import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomePage extends JFrame{

    public HomePage() {

        setTitle("Home Page");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(255,239,213));

        JPanel gridPanel = new JPanel(new GridLayout(2,2,10,10));
        gridPanel.setBackground(new Color(255,239,213));


        JButton userButton = new JButton("USER MANAGEMENT ");
        JButton customerButton = new JButton("CUSTOMER MANAGEMENT ");
        JButton stockButton = new JButton("STOCK MANAGEMENT ");
        JButton orderButton = new JButton("ORDER MANAGEMENT");
        JButton logOutButton = new JButton("LOG OUT");

        userButton.addActionListener(new userButton());
        userButton.setBackground(new Color(224, 187, 228));
        customerButton.addActionListener(new customerButton());
        customerButton.setBackground(new Color(224, 187, 228));
        stockButton.addActionListener(new stockButton());
        stockButton.setBackground(new Color(224, 187, 228));
        orderButton.addActionListener(new orderButton());
        orderButton.setBackground(new Color(224, 187, 228));
        logOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new UserLogin();
            }
        });
        logOutButton.setBackground(new Color(255, 105, 97));

        gridPanel.add(userButton);
        gridPanel.add(customerButton);
        gridPanel.add(stockButton);
        gridPanel.add(orderButton);

        JPanel flowpanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        flowpanel.add(logOutButton);
        flowpanel.setBackground(Color.white);

        mainPanel.add(gridPanel,BorderLayout.CENTER);
        mainPanel.add(flowpanel,BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);

    }

    private class userButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            setVisible(false);
            new UserGUI();

        }
    }
    private class customerButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            setVisible(false);
            new CustomerGUI();
        }
    }
    private class stockButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            setVisible(false);
            new StockManagement();
        }
    }
    private class orderButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            setVisible(false);
            new OrderManagement();
        }
    }
}