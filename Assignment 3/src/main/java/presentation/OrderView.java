package presentation;

import bll.ClientBLL;
import bll.OrderBLL;
import bll.ProductBLL;
import model.Client;
import model.Order;
import model.Product;
import bll.ReflectionUtility;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

/**
 * Order management window for creating and viewing orders.
 */
public class OrderView extends JFrame {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private final OrderBLL orderBLL;
    private final ClientBLL clientBLL;
    private final ProductBLL productBLL;

    private JTable orderTable;
    private DefaultTableModel tableModel;
    private JTextField orderIdField;
    private JComboBox<ComboItem> clientComboBox;
    private JComboBox<ComboItem> productComboBox;
    private JTextField quantityField;
    private JLabel stockLabel;
    private JLabel priceLabel;
    private JLabel totalPriceLabel;
    private JButton createOrderButton;
    private JButton clearButton;
    private JButton refreshButton;

    public OrderView() {
        this.orderBLL = new OrderBLL();
        this.clientBLL = new ClientBLL();
        this.productBLL = new ProductBLL();

        setTitle("Order Management");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel controlPanel = createControlPanel();
        JPanel tablePanel = createTablePanel();

        add(controlPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);

        loadClients();
        loadProducts();
        refreshTable();
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel orderIdLabel = new JLabel("Order ID:");
        orderIdField = new JTextField(10);
        orderIdField.setEditable(false);

        JLabel clientLabel = new JLabel("Client:");
        clientComboBox = new JComboBox<>();

        JLabel productLabel = new JLabel("Product:");
        productComboBox = new JComboBox<>();

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityField = new JTextField(5);

        JLabel availableStockLabel = new JLabel("Available Stock:");
        stockLabel = new JLabel("0");

        JLabel unitPriceLabel = new JLabel("Unit Price:");
        priceLabel = new JLabel("$0.00");

        JLabel totalLabel = new JLabel("Total Price:");
        totalPriceLabel = new JLabel("$0.00");

        createOrderButton = new JButton("Create Order");
        clearButton = new JButton("Clear Fields");
        refreshButton = new JButton("Refresh Data");

        productComboBox.addActionListener(e -> updateProductInfo());
        quantityField.addActionListener(e -> updateTotalPrice());

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; panel.add(orderIdLabel, gbc);
        gbc.gridx = 1; panel.add(orderIdField, gbc);
        gbc.gridx = 2; panel.add(clientLabel, gbc);
        gbc.gridx = 3; gbc.gridwidth = 2; panel.add(clientComboBox, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1; panel.add(productLabel, gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; panel.add(productComboBox, gbc);
        gbc.gridx = 3; gbc.gridwidth = 1; panel.add(quantityLabel, gbc);
        gbc.gridx = 4; panel.add(quantityField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(availableStockLabel, gbc);
        gbc.gridx = 1; panel.add(stockLabel, gbc);
        gbc.gridx = 2; panel.add(unitPriceLabel, gbc);
        gbc.gridx = 3; panel.add(priceLabel, gbc);
        gbc.gridx = 4; panel.add(totalLabel, gbc);
        gbc.gridx = 5; panel.add(totalPriceLabel, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.add(createOrderButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 6;
        panel.add(buttonPanel, gbc);

        createOrderButton.addActionListener(this::createOrder);
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> {
            loadClients();
            loadProducts();
            refreshTable();
        });

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        tableModel = new DefaultTableModel();
        orderTable = new JTable(tableModel);
        orderTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(orderTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        JLabel titleLabel = new JLabel("Recent Orders", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(titleLabel, BorderLayout.NORTH);

        return panel;
    }

    private void loadClients() {
        clientComboBox.removeAllItems();
        List<Client> clients = clientBLL.findAllClients();
        for (Client client : clients) {
            clientComboBox.addItem(new ComboItem(client.getId(), client.getName()));
        }
    }

    private void loadProducts() {
        productComboBox.removeAllItems();
        List<Product> products = productBLL.findAllProducts();
        for (Product product : products) {
            productComboBox.addItem(new ComboItem(product.getId(), product.getName()));
        }
        if (productComboBox.getItemCount() > 0) {
            updateProductInfo();
        }
    }

    private void updateProductInfo() {
        ComboItem selectedItem = (ComboItem) productComboBox.getSelectedItem();
        if (selectedItem != null) {
            try {
                Product product = productBLL.findProductById(selectedItem.getId());
                if (product != null) {
                    stockLabel.setText(String.valueOf(product.getStock()));
                    priceLabel.setText(String.format("$%.2f", product.getPrice()));
                    updateTotalPrice();
                }
            } catch (Exception e) {
                showError("Error loading product information: " + e.getMessage());
            }
        }
    }

    private void updateTotalPrice() {
        try {
            ComboItem selectedItem = (ComboItem) productComboBox.getSelectedItem();
            if (selectedItem != null && !quantityField.getText().trim().isEmpty()) {
                Product product = productBLL.findProductById(selectedItem.getId());
                int quantity = Integer.parseInt(quantityField.getText().trim());
                if (product != null && quantity > 0) {
                    double total = product.getPrice() * quantity;
                    totalPriceLabel.setText(String.format("$%.2f", total));
                    return;
                }
            }
            totalPriceLabel.setText("$0.00");
        } catch (NumberFormatException e) {
            totalPriceLabel.setText("$0.00");
        } catch (Exception e) {
            showError("Error calculating total: " + e.getMessage());
        }
    }

    private void createOrder(ActionEvent e) {
        try {
            ComboItem clientItem = (ComboItem) clientComboBox.getSelectedItem();
            ComboItem productItem = (ComboItem) productComboBox.getSelectedItem();

            if (clientItem == null || productItem == null) {
                showError("Please select both client and product.");
                return;
            }

            String quantityText = quantityField.getText().trim();
            if (quantityText.isEmpty()) {
                showError("Please enter a quantity.");
                return;
            }

            int quantity = Integer.parseInt(quantityText);
            if (quantity <= 0) {
                showError("Quantity must be greater than zero.");
                return;
            }

            Product product = productBLL.findProductById(productItem.getId());
            if (product.getStock() < quantity) {
                showError("Insufficient stock. Available: " + product.getStock());
                return;
            }

            Order order = new Order(clientItem.getId(), productItem.getId(), quantity);
            boolean success = orderBLL.createOrder(order);

            if (success) {
                JOptionPane.showMessageDialog(this, "Order created successfully.");
                clearFields();
                refreshTable();
                loadProducts(); // update stock
            } else {
                showError("Failed to create order.");
            }

        } catch (NumberFormatException ex) {
            showError("Invalid quantity.");
        } catch (Exception ex) {
            showError("An error occurred: " + ex.getMessage());
        }
    }

    private void refreshTable() {
        List<Order> orders = orderBLL.findAllOrders();

        // Set column names using reflection
        List<String> columnNames = ReflectionUtility.getFieldNames(Order.class);
        tableModel.setDataVector(new Object[0][0], columnNames.toArray());

        // Populate rows using reflection
        for (Order order : orders) {
            List<Object> fieldValues = ReflectionUtility.getFieldValues(order);
            tableModel.addRow(fieldValues.toArray());
        }
    }


    private void clearFields() {
        orderIdField.setText("");
        quantityField.setText("");
        if (clientComboBox.getItemCount() > 0) clientComboBox.setSelectedIndex(0);
        if (productComboBox.getItemCount() > 0) productComboBox.setSelectedIndex(0);
        updateProductInfo();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private static class ComboItem {
        private final int id;
        private final String name;

        public ComboItem(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        @Override
        public String toString() {
            return name;
        }
    }
}
