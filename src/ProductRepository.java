import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        products.add(new Product(1L, "Laptop", 1200));
        products.add(new Product(2L, "Mouse", 25));
        products.add(new Product(3L, "Keyboard", 45));
        products.add(new Product(4L, "Monitor", 300));
    }

    public List<Product> getAll() {
        return products;
    }

    public Product getById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void add(Product product) {
        products.add(product);
    }

    public void delete(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }
}