import java.util.ArrayList;
import java.util.List;

public class Cart {

    private final List<Product> cartItems = new ArrayList<>();

    public void addProduct(Product product) {
        cartItems.add(product);
        System.out.println("Added: " + product.getName());
    }

    public void removeProduct(Product product) {
        cartItems.remove(product);
        System.out.println("Removed: " + product.getName());
    }

    public void showCart() {
        System.out.println("\n=== Your Cart ===");
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty");
        } else {
            cartItems.forEach(System.out::println);
        }
    }
}