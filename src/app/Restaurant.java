package app;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Restaurant {
    private final int id;
    private final String name;
    private final List<MenuItem> menu = new ArrayList<>();
    private final AtomicInteger menuItemIdCounter = new AtomicInteger(1);

    public Restaurant(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public MenuItem addMenuItem(String name, double price, int inventory) {
        int mid = menuItemIdCounter.getAndIncrement();
        MenuItem m = new MenuItem(mid, name, price, inventory);
        menu.add(m);
        return m;
    }

    public List<MenuItem> getMenu() { return Collections.unmodifiableList(menu); }

    public MenuItem findItemById(int itemId) {
        for (MenuItem m : menu) if (m.getId() == itemId) return m;
        return null;
    }

    @Override
    public String toString() {
        return String.format("Restaurant[%d] %s", id, name);
    }
    
}
