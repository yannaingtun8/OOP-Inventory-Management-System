package model;

public class NonPerishableItem extends Item {
    private String subCategory;

    public NonPerishableItem(String name, double price, int quantity,
                             String subCategory) {
        super(name, price, quantity);
        this.subCategory = subCategory;
    }

    public NonPerishableItem(int id, String name, double price, int quantity,
                             String subCategory) {
        super(id, name, price, quantity);
        this.subCategory = subCategory;
    }

    public String getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(String subCategory) {
        this.subCategory = subCategory;
    }

    @Override
    public String getItemCategory() {
        return "Non-Perishable";
    }

    @Override
    public double calculateStockValue() {
        return getPrice() * getQuantity();
    }
}
