import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;


public class ProductCatalogue {
    private static class Product {
        private final int id;
        private final String name;
        private BigDecimal price;
        private final int quantity;

        Product(int id, String name, BigDecimal price, int quantity) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        @Override
        public String toString() {
            return id + " | " + name + " | " + price + " | quantity: " + quantity;
        }
    }

    private final HashMap<Integer, Product> products = new HashMap<>();

    public boolean addProduct(Product product) {
        if (products.containsKey(product.id)) {
            System.out.println("Product ID " + product.id + " already exists.");
            return false;
        }
        products.put(product.id, product);
        return true;
    }

    public Product searchById(int id) { return products.get(id); }

    public boolean updatePrice(int id, BigDecimal newPrice) {
        Product product = products.get(id);
        if (product == null || newPrice == null || newPrice.signum() < 0) return false;
        product.price = newPrice;
        return true;
    }

    public boolean removeProduct(int id) { return products.remove(id) != null; }

    public void displayAll() {
        for (Map.Entry<Integer, Product> entry : new TreeMap<>(products).entrySet()) {
            System.out.println(entry.getValue());
        }
    }

    public static void main(String[] args) {
        ProductCatalogue catalogue = new ProductCatalogue();
        catalogue.addProduct(new Product(101, "Keyboard", new BigDecimal("800.00"), 12));
        catalogue.addProduct(new Product(102, "Mouse", new BigDecimal("700.00"), 20));
        catalogue.addProduct(new Product(101, "Duplicate keyboard", new BigDecimal("900.00"), 2));
        System.out.println("Search ID 102: " + catalogue.searchById(102));
        catalogue.updatePrice(102, new BigDecimal("650.00"));
        catalogue.removeProduct(101);
        System.out.println("Catalogue after update and removal:");
        catalogue.displayAll();
        System.out.println("A HashMap usually finds an ID in average O(1) time; "
                + "an ArrayList search takes O(n) comparisons.");
    }
}