public class Product {
    private final String name;
    private final String type;
    private final String vendor;
    private final double price;
    private final int quantity;

    public Product(String name, String type, String vendor, double price, int quantity) {
        this.name = name;
        this.type = type;
        this.vendor = vendor;
        this.price = price;
        this.quantity = quantity;
    }


    // Getter/Setter
    public String getName() { return name; }
    public String getType() { return type; }
    public String getVendor() { return vendor; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return String.format("%-10s | %-8s | %-8s | %6.2f | %3d", name, type, vendor, price, quantity);
    }
}
