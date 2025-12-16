public class Shop {
    private String id;
    private double price;
    private boolean available;

    public Shop(String id) {
        this.id = id;
        this.price = 3_000_000;
        this.available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    public void book() {
        available = false;
    }

    @Override
    public String toString() {
        return id + " | Price: " + price + " | " +
                (available ? "VACANT" : "BOOKED");
    }
}
