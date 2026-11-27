package gui;

import dao.InventoryDAO;
import model.Item;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class StockSearchFilterForm extends JPanel {
    private static final long serialVersionUID = 1L;
    private final JTextField searchField = new JTextField(15);
    private final JComboBox<String> categoryBox = new JComboBox<>(new String[]{
            "All", "Electronics", "Perishable", "Non-Perishable"});
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Item Name", "Quantity", "Price (RM)", "Type"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable resultTable = new JTable(tableModel);
    private final InventoryDAO inventoryDAO = new InventoryDAO();

    public StockSearchFilterForm() {
        setLayout(new BorderLayout(10, 10));

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        controls.setBorder(BorderFactory.createTitledBorder("Search and Filter"));
        controls.add(new JLabel("Search name:"));
        controls.add(searchField);
        controls.add(new JLabel("Type:"));
        controls.add(categoryBox);

        JButton filterButton = new JButton("Apply Filter");
        JButton resetButton = new JButton("Reset");
        controls.add(filterButton);
        controls.add(resetButton);
        add(controls, BorderLayout.NORTH);

        resultTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        resultTable.getTableHeader().setReorderingAllowed(false);
        add(new JScrollPane(resultTable), BorderLayout.CENTER);

        filterButton.addActionListener(e -> applyFilter());
        searchField.addActionListener(e -> applyFilter());
        resetButton.addActionListener(e -> refreshData());
        refreshData();
    }

    private void applyFilter() {
        String keyword = searchField.getText().trim().toLowerCase(Locale.ROOT);
        String selectedCategory = (String) categoryBox.getSelectedItem();
        List<Item> filtered = inventoryDAO.getAllItems().stream()
                .filter(item -> item.getName().toLowerCase(Locale.ROOT)
                        .contains(keyword))
                .filter(item -> "All".equals(selectedCategory)
                        || item.getItemType().equalsIgnoreCase(selectedCategory))
                .collect(Collectors.toList());
        loadTableData(filtered);
    }

    public void refreshData() {
        searchField.setText("");
        categoryBox.setSelectedIndex(0);
        loadTableData(inventoryDAO.getAllItems());
    }

    private void loadTableData(List<Item> items) {
        tableModel.setRowCount(0);
        for (Item item : items) {
            tableModel.addRow(new Object[]{
                    item.getId(), item.getName(), item.getQuantity(),
                    String.format(Locale.ROOT, "%.2f", item.getPrice()),
                    item.getItemType()
            });
        }
    }
}
