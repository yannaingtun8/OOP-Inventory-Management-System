package model;

public class ElectronicsItem extends Item {
    public ElectronicsItem(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    public ElectronicsItem(int id, String name, double price, int quantity) {
        super(id, name, price, quantity);
    }

    @Override
    public String getItemCategory() {
        return "Electronics";
    }

    @Override
    public double calculateStockValue() {
        return getPrice() * getQuantity();
    }
}
