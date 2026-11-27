package model;

public abstract class Item {
    private int id;
    private String name;
    private double price;
    private int quantity;

    protected Item(String name, double price, int quantity) {
        this(0, name, price, quantity);
    }

    protected Item(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public abstract String getItemCategory();

    public String getItemType() {
        return getItemCategory();
    }

    public abstract double calculateStockValue();
}
