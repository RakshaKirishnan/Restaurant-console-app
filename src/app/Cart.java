package app;

import java.util.*;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void addItem(MenuItem menuItem, int qty) {
        for (CartItem ci : items) {
            if (ci.getMenuItem().getId() == menuItem.getId()) {
                ci.setQuantity(ci.getQuantity() + qty);
                return;
            }
        }
        items.add(new CartItem(menuItem, qty));
    }

    public boolean removeItem(int menuItemId) {
        return items.removeIf(ci -> ci.getMenuItem().getId() == menuItemId);
    }

    public List<CartItem> getItems() { return items; }
    public boolean isEmpty() { return items.isEmpty(); }
    public void clear() { items.clear(); }

    public double getSubtotal() {
        double s = 0;
        for (CartItem ci : items) s += ci.getSubtotal();
        return s;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (CartItem ci : items) sb.append(ci).append("\n");
        sb.append(String.format("Subtotal: ₹%.2f", getSubtotal()));
        return sb.toString();
    }
}
