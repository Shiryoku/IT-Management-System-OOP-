public class Product {
    private String id;
    private String name;
    private double price;
    private int quantity;
    private String categoryCode;

    public Product(String id, String name, double price, int quantity, String categoryCode) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.categoryCode = categoryCode;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String toString() {
        return id + "," + name + "," + price + "," + quantity + "," + categoryCode;
    }

    public static Product fromString(String productString) {
        String[] parts = productString.split(",");
        return new Product(parts[0], parts[1], Double.parseDouble(parts[2]), Integer.parseInt(parts[3]), parts[4]);
    }
}
