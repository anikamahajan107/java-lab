import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
public class ECommerceShoppingCart {
    private static class Product {
        private final int id;
        private final String name;
        private final BigDecimal price;

        Product(int id, String name, BigDecimal price) {
            if (price == null || price.signum() < 0) {
                throw new IllegalArgumentException("Price cannot be negative.");
            }
            this.id = id;
            this.name = name;
            this.price = price;
        }
    }

    private static class CartItem {
        private final Product product;
        private int quantity;

        CartItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        private BigDecimal amount() {
            return product.price.multiply(BigDecimal.valueOf(quantity));
        }
    }

    private static class ShoppingCart {
        private final HashMap<Integer, CartItem> items = new HashMap<>();

        public boolean addProduct(Product product, int quantity) {
            if (quantity <= 0) {
                System.out.println("Quantity must be positive.");
                return false;
            }
            CartItem item = items.get(product.id);
            if (item == null) items.put(product.id, new CartItem(product, quantity));
            else item.quantity += quantity;
            return true;
        }

        public boolean updateQuantity(int productId, int quantity) {
            if (quantity <= 0) {
                System.out.println("Quantity must be positive; use removeProduct to remove an item.");
                return false;
            }
            CartItem item = items.get(productId);
            if (item == null) return false;
            item.quantity = quantity;
            return true;
        }

        public boolean removeProduct(int productId) { return items.remove(productId) != null; }

        private BigDecimal subtotal() {
            BigDecimal total = BigDecimal.ZERO;
            for (CartItem item : items.values()) total = total.add(item.amount());
            return total;
        }

        private BigDecimal discountRate() {
            BigDecimal total = subtotal();
            if (total.compareTo(new BigDecimal("5000")) >= 0) return new BigDecimal("0.10");
            if (total.compareTo(new BigDecimal("1000")) >= 0) return new BigDecimal("0.05");
            return BigDecimal.ZERO;
        }

        public void displayCart() {
            System.out.printf("%-18s %8s %12s%n", "Product", "Quantity", "Amount");
            for (CartItem item : items.values()) {
                System.out.printf(Locale.US, "%-18s %8d %12s%n", item.product.name,
                        item.quantity, money(item.amount()));
            }
            BigDecimal subtotal = subtotal();
            BigDecimal discount = subtotal.multiply(discountRate());
            BigDecimal finalAmount = subtotal.subtract(discount);
            System.out.println("------------------------------------------");
            System.out.printf("%-27s %12s%n", "Subtotal:", money(subtotal));
            System.out.printf("%-27s %12s%n",
                    "Discount (" + discountRate().multiply(new BigDecimal("100")).stripTrailingZeros()
                            .toPlainString() + "%):", money(discount));
            System.out.printf("%-27s %12s%n", "Final Amount:", money(finalAmount));
        }

        private static String money(BigDecimal amount) {
            return amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
        }
    }

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        Product keyboard = new Product(1, "Keyboard", new BigDecimal("800.00"));
        Product mouse = new Product(2, "Mouse", new BigDecimal("700.00"));
        cart.addProduct(keyboard, 1);
        cart.addProduct(keyboard, 1); // Adding an existing product increases its quantity.
        cart.addProduct(mouse, 1);
        cart.displayCart();
    }
}