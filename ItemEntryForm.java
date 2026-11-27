package gui;

import dao.InventoryDAO;
import model.ElectronicsItem;
import model.Item;
import model.NonPerishableItem;
import model.PerishableItem;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class ItemEntryForm extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("uuuu-MM-dd")
                    .withResolverStyle(ResolverStyle.STRICT);

    private final JComboBox<String> typeBox = new JComboBox<>(new String[]{
            "Electronics", "Perishable", "Non-Perishable"});
    private final JTextField idField = new JTextField(18);
    private final JTextField nameField = new JTextField(18);
    private final JTextField priceField = new JTextField(18);
    private final JTextField quantityField = new JTextField(18);
    private final JLabel extraLabel = new JLabel();
    private final JTextField extraField = new JTextField(18);
    private final InventoryDAO inventoryDAO = new InventoryDAO();

    public ItemEntryForm() {
        setLayout(new BorderLayout(10, 10));
        buildForm();
        typeBox.addActionListener(e -> updateExtraLabel());
        updateExtraLabel();
    }

    private void buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addRow(form, gbc, 0, "Item Type:", typeBox);
        addRow(form, gbc, 1, "ID (for update):", idField);
        addRow(form, gbc, 2, "Name:", nameField);
        addRow(form, gbc, 3, "Price (RM):", priceField);
        addRow(form, gbc, 4, "Quantity:", quantityField);
        addRow(form, gbc, 5, extraLabel, extraField);

        JButton addButton = new JButton("Add Item");
        JButton updateButton = new JButton("Update Item");
        JButton clearButton = new JButton("Clear");
        addButton.addActionListener(e -> addItem());
        updateButton.addActionListener(e -> updateItem());
        clearButton.addActionListener(e -> clearFields());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(clearButton);

        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row,
                        String label, javax.swing.JComponent field) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.weightx = 0.35;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.65;
        panel.add(field, gbc);
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row,
                        JLabel label, javax.swing.JComponent field) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.weightx = 0.35;
        panel.add(label, gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.65;
        panel.add(field, gbc);
    }

    private void updateExtraLabel() {
        String type = selectedType();
        if ("Perishable".equals(type)) {
            extraLabel.setText("Expiry Date (YYYY-MM-DD):");
        } else if ("Non-Perishable".equals(type)) {
            extraLabel.setText("Sub-category:");
        } else {
            extraLabel.setText("Extra Details:");
        }

        extraField.setEnabled(true);
    }

    private boolean validateFields(boolean update) {
        if (nameField.getText().trim().isEmpty()) {
            return error("Name is required.", nameField);
        }

        try {
            double price = Double.parseDouble(priceField.getText().trim());
            if (!Double.isFinite(price) || price <= 0) {
                return error("Price must be greater than 0.", priceField);
            }
        } catch (NumberFormatException ex) {
            return error("Price must be a valid number.", priceField);
        }

        try {
            int quantity = Integer.parseInt(quantityField.getText().trim());
            if (quantity < 0) {
                return error("Quantity cannot be negative.", quantityField);
            }
        } catch (NumberFormatException ex) {
            return error("Quantity must be a whole number.", quantityField);
        }

        if (update) {
            try {
                if (Integer.parseInt(idField.getText().trim()) <= 0) {
                    return error("ID must be greater than 0.", idField);
                }
            } catch (NumberFormatException ex) {
                return error("ID must be a valid number.", idField);
            }
        }

        if ("Perishable".equals(selectedType())) {
            try {
                LocalDate.parse(extraField.getText().trim(), DATE_FORMATTER);
            } catch (DateTimeParseException ex) {
                return error("Expiry date must be a real YYYY-MM-DD date.", extraField);
            }
        }

        if ("Non-Perishable".equals(selectedType())
                && extraField.getText().trim().isEmpty()) {
            return error("Sub-category is required.", extraField);
        }
        return true;
    }

    private boolean error(String message, JTextField field) {
        JOptionPane.showMessageDialog(this, message, "Validation Error",
                JOptionPane.ERROR_MESSAGE);
        field.requestFocusInWindow();
        return false;
    }

    private Item itemFromFields(boolean withId) {
        String name = nameField.getText().trim();
        double price = Double.parseDouble(priceField.getText().trim());
        int quantity = Integer.parseInt(quantityField.getText().trim());
        String type = selectedType();
        int id = withId ? Integer.parseInt(idField.getText().trim()) : 0;

        if ("Perishable".equals(type)) {
            return withId
                    ? new PerishableItem(id, name, price, quantity,
                    extraField.getText().trim())
                    : new PerishableItem(name, price, quantity,
                    extraField.getText().trim());
        }
        if ("Non-Perishable".equals(type)) {
            return withId
                    ? new NonPerishableItem(id, name, price, quantity,
                    extraField.getText().trim())
                    : new NonPerishableItem(name, price, quantity,
                    extraField.getText().trim());
        }
        return withId
                ? new ElectronicsItem(id, name, price, quantity)
                : new ElectronicsItem(name, price, quantity);
    }

    private void addItem() {
        if (!validateFields(false)) {
            return;
        }
        boolean success = inventoryDAO.addItem(itemFromFields(false));
        showResult(success, "Item added successfully.",
                "Could not add item. Check the database connection.");
        if (success) {
            clearFields();
        }
    }

    private void updateItem() {
        if (!validateFields(true)) {
            return;
        }
        boolean success = inventoryDAO.updateItem(itemFromFields(true));
        showResult(success, "Item updated successfully.",
                "Could not update item. Check that the ID exists.");
        if (success) {
            clearFields();
        }
    }

    private void showResult(boolean success, String successMessage,
                            String errorMessage) {
        JOptionPane.showMessageDialog(this,
                success ? successMessage : errorMessage,
                success ? "Success" : "Error",
                success ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        priceField.setText("");
        quantityField.setText("");
        extraField.setText("");
        typeBox.setSelectedIndex(0);
        updateExtraLabel();
    }

    private String selectedType() {
        return (String) typeBox.getSelectedItem();
    }
}
