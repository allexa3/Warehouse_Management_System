package presentation;

import bll.ProductBLL;
import model.Product;
import bll.ReflectionUtility;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

/**
 * Product management window for CRUD operations using reflection for table display
 */
public class ProductView extends JFrame {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private final ProductBLL productBLL;

    // UI Components
    private JTable productTable;
    private DefaultTableModel tableModel;
    private JTextField idField;
    private JTextField nameField;
    private JTextField descriptionField;
    private JTextField priceField;
    private JTextField stockField;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JButton refreshButton;

    /**
     * Constructor for the product view
     */
    public ProductView() {
        productBLL = new ProductBLL();

        // Set up the frame
        setTitle("Product Management");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Create panels
        JPanel controlPanel = createControlPanel();
        JPanel tablePanel = createTablePanel();

        // Add panels to frame
        add(controlPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);

        // Load initial data
        refreshTable();
    }

    /**
     * Creates the control panel with input fields and buttons
     * @return the configured panel
     */
    private JPanel createControlPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Create input fields with labels
        JLabel idLabel = new JLabel("ID:");
        idField = new JTextField(10);
        idField.setEditable(false);

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField(20);

        JLabel descriptionLabel = new JLabel("Description:");
        descriptionField = new JTextField(30);

        JLabel priceLabel = new JLabel("Price:");
        priceField = new JTextField(10);

        JLabel stockLabel = new JLabel("Stock:");
        stockField = new JTextField(10);

        // Create buttons
        addButton = new JButton("Add Product");
        updateButton = new JButton("Update Product");
        deleteButton = new JButton("Delete Product");
        clearButton = new JButton("Clear Fields");
        refreshButton = new JButton("Refresh");

        // Add components to panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(idLabel, gbc);

        gbc.gridx = 1;
        panel.add(idField, gbc);

        gbc.gridx = 2;
        panel.add(nameLabel, gbc);

        gbc.gridx = 3;
        gbc.gridwidth = 2;
        panel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(descriptionLabel, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 4;
        panel.add(descriptionField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        panel.add(priceLabel, gbc);

        gbc.gridx = 1;
        panel.add(priceField, gbc);

        gbc.gridx = 2;
        panel.add(stockLabel, gbc);

        gbc.gridx = 3;
        panel.add(stockField, gbc);

        // Add buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 5;
        panel.add(buttonPanel, gbc);

        // Add action listeners
        addButton.addActionListener(this::addProduct);
        updateButton.addActionListener(this::updateProduct);
        deleteButton.addActionListener(this::deleteProduct);
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> refreshTable());

        return panel;
    }

    /**
     * Creates the table panel to display products using reflection for columns
     * @return the configured panel
     */
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        // Get column names dynamically from Product class via reflection
        var columnNames = ReflectionUtility.getFieldNames(Product.class);

        // Initialize table model with column names
        tableModel = new DefaultTableModel(columnNames.toArray(), 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // make table non-editable
            }
        };

        productTable = new JTable(tableModel);

        // Make the table selectable
        productTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        productTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && productTable.getSelectedRow() != -1) {
                loadSelectedProduct();
            }
        });

        JScrollPane scrollPane = new JScrollPane(productTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Refreshes the table with current product data using reflection
     */
    private void refreshTable() {
        List<Product> products = productBLL.findAllProducts();

        // Clear table rows
        tableModel.setRowCount(0);

        // Add rows by reflecting field values of each product
        for (Product p : products) {
            var fieldValues = ReflectionUtility.getFieldValues(p);
            tableModel.addRow(fieldValues.toArray());
        }
    }

    /**
     * Loads the selected product data into input fields (non-reflective for simplicity)
     */
    private void loadSelectedProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow != -1) {
            idField.setText(productTable.getValueAt(selectedRow, 0).toString());
            nameField.setText(productTable.getValueAt(selectedRow, 1).toString());
            descriptionField.setText(productTable.getValueAt(selectedRow, 2).toString());
            priceField.setText(productTable.getValueAt(selectedRow, 3).toString());
            stockField.setText(productTable.getValueAt(selectedRow, 4).toString());
        }
    }

    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }


    /**
     * Adds a new product
     * @param e the action event
     */
    private void addProduct(ActionEvent e) {
        try {
            String name = nameField.getText().trim();
            String description = descriptionField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());

            // Validate input
            if (name.isEmpty()) {
                showMessage("Product name must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (price <= 0) {
                showMessage("Price must be greater than zero.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (stock < 0) {
                showMessage("Stock cannot be negative.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Product product = new Product(name, description, price, stock);
            boolean success = productBLL.addProduct(product);

            if (success) {
                showMessage("Product added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                refreshTable();
            } else {
                showMessage("Failed to add product.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            showMessage("Please enter valid numeric values for price and stock.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            showMessage("An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    /**
     * Updates an existing product
     * @param e the action event
     */
    private void updateProduct(ActionEvent e) {
        try {
            if (idField.getText().isEmpty()) {
                showMessage("Please select a product to update.", "Selection Required", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            String description = descriptionField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());

            // Validate input
            if (name.isEmpty()) {
                showMessage("Product name must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (price <= 0) {
                showMessage("Price must be greater than zero.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (stock < 0) {
                showMessage("Stock cannot be negative.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Product product = new Product(id, name, description, price, stock);
            boolean success = productBLL.updateProduct(product);

            if (success) {
                showMessage("Product updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                refreshTable();
            } else {
                showMessage("Failed to update product.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            showMessage("Please enter valid numeric values for price and stock.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            showMessage("An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    /**
     * Deletes the selected product
     * @param e the action event
     */
    private void deleteProduct(ActionEvent e) {
        try {
            if (idField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select a product to delete.", "Selection Required", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int id = Integer.parseInt(idField.getText().trim());

            // Confirm deletion
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this product?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            boolean success = productBLL.deleteProduct(id);

            if (success) {
                JOptionPane.showMessageDialog(this, "Product deleted successfully.");
                clearFields();
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete product. The product may have associated orders.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Clears all input fields
     */
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        descriptionField.setText("");
        priceField.setText("");
        stockField.setText("");
        productTable.clearSelection();
    }
}
