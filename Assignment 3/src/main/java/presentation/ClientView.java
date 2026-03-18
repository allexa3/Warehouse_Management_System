package presentation;

import bll.ClientBLL;
import model.Client;
import bll.ReflectionUtility;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

/**
 * Client management window for CRUD operations
 */
public class ClientView extends JFrame {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private final ClientBLL clientBLL;

    // UI Components
    private JTable clientTable;
    private DefaultTableModel tableModel;
    private JTextField idField;
    private JTextField nameField;
    private JTextField addressField;
    private JTextField emailField;
    private JTextField ageField;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;

    /**
     * Constructor for the client view
     */
    public ClientView() {
        clientBLL = new ClientBLL();

        setTitle("Client Management");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel controlPanel = createControlPanel();
        JPanel tablePanel = createTablePanel();

        add(controlPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);

        refreshTable();
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Input fields and labels
        idField = new JTextField(10);
        idField.setEditable(false);
        nameField = new JTextField(20);
        addressField = new JTextField(30);
        emailField = new JTextField(20);
        ageField = new JTextField(5);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1;
        panel.add(idField, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 3; gbc.gridwidth = 2;
        panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 4;
        panel.add(addressField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        panel.add(emailField, gbc);
        gbc.gridx = 3; gbc.gridwidth = 1;
        panel.add(new JLabel("Age:"), gbc);
        gbc.gridx = 4;
        panel.add(ageField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Add Client");
        updateButton = new JButton("Update Client");
        deleteButton = new JButton("Delete Client");
        clearButton = new JButton("Clear Fields");
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 5;
        panel.add(buttonPanel, gbc);

        addButton.addActionListener(this::addClient);
        updateButton.addActionListener(this::updateClient);
        deleteButton.addActionListener(this::deleteClient);
        clearButton.addActionListener(e -> clearFields());

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        tableModel = new DefaultTableModel();
        clientTable = new JTable(tableModel);
        clientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        clientTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && clientTable.getSelectedRow() != -1) {
                loadSelectedClient();
            }
        });

        JScrollPane scrollPane = new JScrollPane(clientTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void refreshTable() {
        List<Client> clients = clientBLL.findAllClients();
        populateTable(clients);
    }

    private void populateTable(List<Client> clients) {
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);

        if (clients.isEmpty()) return;

        List<String> columnNames = ReflectionUtility.getFieldNames(Client.class);
        for (String name : columnNames) {
            tableModel.addColumn(capitalize(name));
        }

        for (Client client : clients) {
            List<Object> rowData = ReflectionUtility.getFieldValues(client);
            tableModel.addRow(rowData.toArray());
        }
    }

    private void loadSelectedClient() {
        int row = clientTable.getSelectedRow();
        if (row != -1) {
            idField.setText(clientTable.getValueAt(row, 0).toString());
            nameField.setText(clientTable.getValueAt(row, 1).toString());
            addressField.setText(clientTable.getValueAt(row, 2).toString());
            emailField.setText(clientTable.getValueAt(row, 3).toString());
            ageField.setText(clientTable.getValueAt(row, 4).toString());
        }
    }

    private void addClient(ActionEvent e) {
        try {
            String name = nameField.getText().trim();
            String address = addressField.getText().trim();
            String email = emailField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());

            if (name.isEmpty() || address.isEmpty() || email.isEmpty()) {
                showError("All fields must be filled.");
                return;
            }

            Client client = new Client(name, address, email, age);
            if (clientBLL.addClient(client)) {
                showMessage("Client added successfully.");
                clearFields();
                refreshTable();
            } else {
                showError("Failed to add client.");
            }
        } catch (NumberFormatException ex) {
            showError("Invalid age format.");
        } catch (Exception ex) {
            showError("An error occurred: " + ex.getMessage());
        }
    }

    private void updateClient(ActionEvent e) {
        try {
            if (idField.getText().isEmpty()) {
                showError("Please select a client to update.");
                return;
            }

            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            String address = addressField.getText().trim();
            String email = emailField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());

            if (name.isEmpty() || address.isEmpty() || email.isEmpty()) {
                showError("All fields must be filled.");
                return;
            }

            Client client = new Client(id, name, address, email, age);
            if (clientBLL.updateClient(client)) {
                showMessage("Client updated successfully.");
                clearFields();
                refreshTable();
            } else {
                showError("Failed to update client.");
            }
        } catch (Exception ex) {
            showError("An error occurred: " + ex.getMessage());
        }
    }

    private void deleteClient(ActionEvent e) {
        try {
            if (idField.getText().isEmpty()) {
                showError("Please select a client to delete.");
                return;
            }

            int id = Integer.parseInt(idField.getText().trim());

            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this client?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            if (clientBLL.deleteClient(id)) {
                showMessage("Client deleted successfully.");
                clearFields();
                refreshTable();
            } else {
                showError("Failed to delete client. It may be linked to orders.");
            }
        } catch (Exception ex) {
            showError("An error occurred: " + ex.getMessage());
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        addressField.setText("");
        emailField.setText("");
        ageField.setText("");
        clientTable.clearSelection();
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
