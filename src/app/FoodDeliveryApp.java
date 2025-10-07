package app;

import java.util.*;

public class FoodDeliveryApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final Map<Integer, Restaurant> restaurants = new HashMap<>();
    private static final Map<Integer, Customer> customers = new HashMap<>();
    private static final Map<Integer, Order> orders = new HashMap<>();

    public static void main(String[] args) {
        System.out.println("Welcome to the Food Delivery Platform");

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Restaurant");
            System.out.println("2. Add Menu Item");
            System.out.println("3. Create Cart");
            System.out.println("4. Place Order");
            System.out.println("5. Update Delivery Status");
            System.out.println("6. Display Restaurants & Menus");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addRestaurant();
                case 2 -> addMenuItem();
                case 3 -> createCart();
                case 4 -> placeOrder();
                case 5 -> updateDeliveryStatus();
                case 6 -> displayRestaurants();
                case 7 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addRestaurant() {
        System.out.print("Enter restaurant ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        if (restaurants.containsKey(id)) {
            System.out.println("Restaurant ID already exists!");
            return;
        }

        System.out.print("Enter restaurant name: ");
        String name = sc.nextLine();

        Restaurant r = new Restaurant(id, name);
        restaurants.put(r.getId(), r);
        System.out.println("Added: " + r);
    }

    private static void addMenuItem() {
        System.out.print("Enter restaurant ID: ");
        int rid = sc.nextInt();
        sc.nextLine();
        Restaurant r = restaurants.get(rid);
        if (r == null) {
            System.out.println("Restaurant not found.");
            return;
        }

        System.out.print("Enter item name: ");
        String name = sc.nextLine();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        System.out.print("Enter inventory: ");
        int inventory = sc.nextInt();
        sc.nextLine();

        MenuItem mi = r.addMenuItem(name, price, inventory);
        System.out.println("Added item: " + mi);
    }

    private static void createCart() {
        System.out.print("Enter customer ID: ");
        int cid = sc.nextInt();
        sc.nextLine();

        if (customers.containsKey(cid)) {
            System.out.println("Customer ID already exists!");
            return;
        }

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();
        Customer c = new Customer(cid, name);
        customers.put(c.getId(), c);

        System.out.print("Enter restaurant ID to order from: ");
        int rid = sc.nextInt();
        sc.nextLine();
        Restaurant r = restaurants.get(rid);
        if (r == null) {
            System.out.println("Restaurant not found.");
            return;
        }

        while (true) {
            System.out.println("Menu:");
            for (MenuItem mi : r.getMenu()) {
                System.out.println(mi);
            }

            System.out.print("Enter item ID to add to cart (0 to finish): ");
            int itemId = sc.nextInt();
            if (itemId == 0) break;

            MenuItem item = r.findItemById(itemId);
            if (item == null || !item.isAvailable()) {
                System.out.println("Invalid or unavailable item.");
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();
            if (qty <= 0) {
                System.out.println("Invalid quantity.");
                continue;
            }

            c.getCart().addItem(item, qty);
            System.out.println("Item added to cart.");
        }

        System.out.println("Cart created:");
        System.out.println(c.getCart());
    }

    private static void placeOrder() {
        System.out.print("Enter customer ID: ");
        int cid = sc.nextInt();
        sc.nextLine();
        Customer c = customers.get(cid);
        if (c == null) {
            System.out.println("Customer not found.");
            return;
        }

        if (c.getCart().isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.print("Enter order ID: ");
        int oid = sc.nextInt();
        sc.nextLine();

        if (orders.containsKey(oid)) {
            System.out.println("Order ID already exists!");
            return;
        }

        Order o = new Order(oid, c, c.getCart().getItems(), oid);  // Using order ID as delivery ID
        o.setPaymentStatus(Order.PaymentStatus.SUCCESS); // Simulated payment

        if (!o.confirmOrderAndUpdateInventory()) {
            System.out.println("Order failed: payment or inventory issue.");
            return;
        }

        orders.put(o.getId(), o);
        c.clearCart();
        System.out.println(o.receipt());
        System.out.println("Order placed successfully! Your Order ID is: " + oid);
    }

    private static void updateDeliveryStatus() {
        System.out.print("Enter order ID: ");
        int oid = sc.nextInt();
        sc.nextLine();
        Order o = orders.get(oid);
        if (o == null) {
            System.out.println("Order not found.");
            return;
        }

        boolean advanced = o.getDelivery().advanceStatus();
        if (!advanced) {
            System.out.println("Delivery already completed or cancelled.");
        } else {
            System.out.println("Updated: " + o.getDelivery());
        }
    }

    private static void displayRestaurants() {
        if (restaurants.isEmpty()) {
            System.out.println("No restaurants available.");
            return;
        }
        for (Restaurant r : restaurants.values()) {
            System.out.println(r);
            for (MenuItem mi : r.getMenu()) {
                System.out.println("  " + mi);
            }
        }
    }
}
