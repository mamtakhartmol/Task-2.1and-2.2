import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class InventoryManagementSystem extends JFrame {
    // Inventory storage
    private HashMap<String, Item> inventory = new HashMap<>();

    // GUI components
    private JTextField idField, nameField, quantityField;
    private JTable table;
    private DefaultTableModel tableModel;

    public InventoryManagementSystem() {
        setTitle("Inventory Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Item ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Item Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        inputPanel.add(quantityField);

        // Buttons
        JButton addButton = new JButton("Add Item");
        JButton updateButton = new JButton("Update Item");
        JButton deleteButton = new JButton("Delete Item");

        inputPanel.add(addButton);
        inputPanel.add(updateButton);
        inputPanel.add(deleteButton);

        add(inputPanel, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(new Object[] { "Item ID", "Name", "Quantity" }, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Button actions
        addButton.addActionListener(e -> addItem());
        updateButton.addActionListener(e -> updateItem());
        deleteButton.addActionListener(e -> deleteItem());

        // Populate fields when a table row is clicked
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    idField.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    quantityField.setText(tableModel.getValueAt(selectedRow, 2).toString());
                }
            }
        });

        setVisible(true);
    }

    // Add item
    private void addItem() {
        String id = idField.getText();
        String name = nameField.getText();
        String quantityStr = quantityField.getText();

        if (id.isEmpty() || name.isEmpty() || quantityStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        if (inventory.containsKey(id)) {
            JOptionPane.showMessageDialog(this, "Item ID already exists");
            return;
        }

        try {
            int quantity = Integer.parseInt(quantityStr);
            inventory.put(id, new Item(name, quantity));
            refreshTable();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity must be a number");
        }
    }

    // Update item
    private void updateItem() {
        String id = idField.getText();
        if (!inventory.containsKey(id)) {
            JOptionPane.showMessageDialog(this, "Item ID not found");
            return;
        }

        String name = nameField.getText();
        String quantityStr = quantityField.getText();

        if (name.isEmpty() || quantityStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        try {
            int quantity = Integer.parseInt(quantityStr);
            inventory.put(id, new Item(name, quantity));
            refreshTable();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity must be a number");
        }
    }

    // Delete item
    private void deleteItem() {
        String id = idField.getText();
        if (inventory.containsKey(id)) {
            inventory.remove(id);
            refreshTable();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Item ID not found");
        }
    }

    // Refresh table
    private void refreshTable() {
        tableModel.setRowCount(0); // Clear table
        for (String id : inventory.keySet()) {
            Item item = inventory.get(id);
            tableModel.addRow(new Object[] { id, item.getName(), item.getQuantity() });
        }
    }

    // Clear input fields
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        quantityField.setText("");
    }

    // Item class
    private class Item {
        private String name;
        private int quantity;

        public Item(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
        }

        public String getName() {
            return name;
        }

        public int getQuantity() {
            return quantity;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InventoryManagementSystem());
    }
}
