package model;

public class PerishableItem extends Item {
    private String expiryDate;

    public PerishableItem(String name, double price, int quantity,
                          String expiryDate) {
        super(name, price, quantity);
        this.expiryDate = expiryDate;
    }

    public PerishableItem(int id, String name, double price, int quantity,
                          String expiryDate) {
        super(id, name, price, quantity);
        this.expiryDate = expiryDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public String getItemCategory() {
        return "Perishable";
    }

    @Override
    public double calculateStockValue() {
        return getPrice() * getQuantity() * 0.95;
    }
}
