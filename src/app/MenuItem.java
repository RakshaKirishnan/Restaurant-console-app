package app;

public class MenuItem {
    private final int id;
    private final String name;
    private double price;
    private boolean available;
    private int inventory;

    public MenuItem(int id, String name, double price, int inventory) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.inventory = inventory;
        this.available = inventory != 0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
    public int getInventory() { return inventory; }

    public void setPrice(double price) { this.price = price; }
    public void setAvailable(boolean available) { this.available = available; }

    public boolean reduceInventory(int qty) {
        if (inventory >= qty) {
            inventory -= qty;
            if (inventory == 0) available = false;
            return true;
        }
        return false;
    }

    public void increaseInventory(int qty) {
        inventory += qty;
        if (inventory > 0) available = true;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s - ₹%.2f | Available: %s | Inv: %d",
                id, name, price, available, inventory);
    }
}
