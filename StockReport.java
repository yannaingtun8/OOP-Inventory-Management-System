package service;

import dao.InventoryDAO;
import model.Item;

import java.util.List;

public class StockReport {
    private final InventoryDAO inventoryDAO = new InventoryDAO();

    public double calculateTotalInventoryValue() {
        return inventoryDAO.getAllItems().stream()
                .mapToDouble(Item::calculateStockValue)
                .sum();
    }

    public int getTotalItemCount() {
        return inventoryDAO.getAllItems().stream()
                .mapToInt(Item::getQuantity)
                .sum();
    }

    public String generateSummaryReport() {
        List<Item> items = inventoryDAO.getAllItems();
        int totalItems = items.stream().mapToInt(Item::getQuantity).sum();
        double totalValue = items.stream()
                .mapToDouble(Item::calculateStockValue)
                .sum();

        return String.format(
                "Inventory Summary:%n------------------%n"
                        + "Total item quantity: %d%n"
                        + "Total inventory value: RM %.2f%n",
                totalItems, totalValue);
    }
}
