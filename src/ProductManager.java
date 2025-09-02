import java.util.ArrayList;

public class ProductManager {
    public static class Product {
        public String id;
        public String name;
        public String description;
        public double price;

        public Product(String id, String name, String description, double price) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.price = price;
        }

        @Override
        public String toString() {
            return id + " - " + name + " - ₱" + price;
        }
    }

    public static ArrayList<Product> products = new ArrayList<>();

    static {
        products.add(new Product("P1", "Foundation", "Lightweight, full coverage foundation", 649));
        products.add(new Product("P2", "Lipstick", "Matte finish long-lasting lipstick", 299));
        products.add(new Product("P3", "Mascara", "Waterproof mascara for fuller lashes", 399));
    }

    public static void addProduct(Product product) {
        products.add(product);
    }

    public static void removeProduct(Product product) {
        products.remove(product);
    }

}
