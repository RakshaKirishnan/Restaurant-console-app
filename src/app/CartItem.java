package app;

public class CartItem {
    private final MenuItem menuItem;
    private int quantity;

    public CartItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public MenuItem getMenuItem() { return menuItem; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int q) { this.quantity = q; }
    public double getSubtotal() { return menuItem.getPrice() * quantity; }

    @Override
    public String toString() {
        return String.format("%s x%d -> ₹%.2f", menuItem.getName(), quantity, getSubtotal());
    }
}
