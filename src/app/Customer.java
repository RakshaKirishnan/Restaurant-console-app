package app;

public class Customer {
    private final int id;
    private final String name;
    private Cart cart;

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public Cart getCart() {
        if (cart == null) cart = new Cart();
        return cart;
    }

    public void clearCart() { if (cart != null) cart.clear(); }

    @Override
    public String toString() {
        return String.format("Customer[%d] %s", id, name);
    }
}
