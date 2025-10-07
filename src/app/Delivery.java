package app;

public class Delivery {
    public enum DeliveryStatus { PENDING, PREPARING, DISPATCHED, ON_ROUTE, DELIVERED, CANCELLED }

    private final int id;
    private DeliveryStatus status;

    public Delivery(int id) {
        this.id = id;
        this.status = DeliveryStatus.PENDING;
    }

    public int getId() { return id; }
    public DeliveryStatus getStatus() { return status; }

    public boolean advanceStatus() {
        switch (status) {
            case PENDING: status = DeliveryStatus.PREPARING; return true;
            case PREPARING: status = DeliveryStatus.DISPATCHED; return true;
            case DISPATCHED: status = DeliveryStatus.ON_ROUTE; return true;
            case ON_ROUTE: status = DeliveryStatus.DELIVERED; return true;
            default: return false;
        }
    }

    public void setCancelled() { status = DeliveryStatus.CANCELLED; }

    @Override
    public String toString() {
        return String.format("Delivery[%d] Status: %s", id, status);
    }
}
