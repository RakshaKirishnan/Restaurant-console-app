package app;

import java.util.*;

public class Order {
    public enum PaymentStatus { PENDING, SUCCESS, FAILED }

    private final int id;
    private final Customer customer;
    private final List<CartItem> items;
    private double subtotal;
    private double tax;
    private double fee;
    private double total;
    private PaymentStatus paymentStatus;
    private final Delivery delivery;

    private static final double TAX_RATE = 0.05;
    private static final double DELIVERY_FEE = 30.0;

    public Order(int id, Customer customer, List<CartItem> items, int deliveryId) {
        this.id = id;
        this.customer = customer;
        this.items = new ArrayList<>();
        for (CartItem ci : items) this.items.add(new CartItem(ci.getMenuItem(), ci.getQuantity()));
        this.paymentStatus = PaymentStatus.PENDING;
        this.delivery = new Delivery(deliveryId);
        calculateTotals();
    }

    public int getId() { return id; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus ps) { this.paymentStatus = ps; }
    public Delivery getDelivery() { return delivery; }

    public void calculateTotals() {
        subtotal = 0;
        for (CartItem ci : items) subtotal += ci.getSubtotal();
        tax = subtotal * TAX_RATE;
        fee = DELIVERY_FEE;
        total = subtotal + tax + fee;
    }

    public boolean confirmOrderAndUpdateInventory() {
        if (paymentStatus != PaymentStatus.SUCCESS) return false;
        for (CartItem ci : items) {
            if (!ci.getMenuItem().reduceInventory(ci.getQuantity())) return false;
        }
        return true;
    }

    public String receipt() {
        StringBuilder sb = new StringBuilder();
        sb.append("----- ORDER RECEIPT -----\n");
        sb.append(String.format("Order Id: %d\nCustomer: %s\n", id, customer.getName()));
        for (CartItem ci : items) {
            sb.append(String.format("%s x%d -> ₹%.2f\n", ci.getMenuItem().getName(),
                    ci.getQuantity(), ci.getSubtotal()));
        }
        sb.append(String.format("Subtotal: ₹%.2f\nTax(5%%): ₹%.2f\nDelivery Fee: ₹%.2f\nTOTAL: ₹%.2f\n",
                subtotal, tax, fee, total));
        sb.append("Payment: " + paymentStatus + "\n");
        sb.append("Delivery Status: " + delivery.getStatus() + "\n");
        sb.append("-------------------------\n");
        return sb.toString();
    }
}
