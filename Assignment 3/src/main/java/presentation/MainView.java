package presentation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Main application window that provides navigation to other views
 */
public class MainView extends JFrame {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private ClientView clientView;
    private ProductView productView;
    private OrderView orderView;

    /**
     * Constructor for the main application view
     */
    public MainView() {
        // Set up the frame
        setTitle("Orders Management System");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Initialize child views
        clientView = new ClientView();
        productView = new ProductView();
        orderView = new OrderView();

        // Set up the main panel with navigation buttons
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(3, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create styled buttons for navigation
        JButton clientButton = createNavigationButton("Manage Clients", "client");
        JButton productButton = createNavigationButton("Manage Products", "product");
        JButton orderButton = createNavigationButton("Create Orders", "order");

        // Add buttons to the panel
        mainPanel.add(clientButton);
        mainPanel.add(productButton);
        mainPanel.add(orderButton);

        // Add header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JLabel titleLabel = new JLabel("Warehouse Orders");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        headerPanel.add(titleLabel, BorderLayout.NORTH);


        // Add panels to the frame
        add(headerPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }

    /**
     * Creates a styled navigation button with an action listener
     * @param text button text
     * @param action action identifier
     * @return the configured button
     */
    private JButton createNavigationButton(String text, String action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);

        // Add action listener
        button.addActionListener((ActionEvent e) -> {
            switch (action) {
                case "client":
                    clientView.setVisible(true);
                    break;
                case "product":
                    productView.setVisible(true);
                    break;
                case "order":
                    orderView.setVisible(true);
                    break;
            }
        });

        return button;
    }

    /**
     * Main method to launch the application
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Use the system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }

        // Create and display the main view
        SwingUtilities.invokeLater(() -> {
            MainView mainView = new MainView();
            mainView.setVisible(true);
        });
    }
}