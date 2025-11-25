import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ProductRepository productRepository = new ProductRepository();

        Cart cart = new Cart();

        while (true) {
            System.out.println("""
                    
                    ==== MENU ====
                    1. Show products
                    2. Add product to cart
                    3. Remove product from cart
                    4. Show cart
                    5. Add new product (CRUD)
                    6. Delete product (CRUD)
                    0. Exit
                    """);

            System.out.print("Choose: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.println("\n=== PRODUCTS ===");
                    productRepository.getAll().forEach(System.out::println);
                }

                case 2 -> {
                    System.out.print("Enter product id: ");
                    long id = scanner.nextLong();
                    Product p = productRepository.getById(id);
                    if (p != null) cart.addProduct(p);
                    else System.out.println("Product not found!");
                }

                case 3 -> {
                    System.out.print("Enter product id: ");
                    long id = scanner.nextLong();
                    Product p = productRepository.getById(id);
                    if (p != null) cart.removeProduct(p);
                    else System.out.println("Product not found!");
                }

                case 4 -> cart.showCart();

                case 5 -> {
                    System.out.print("Enter new product id: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();

                    productRepository.add(new Product(id, name, price));
                    System.out.println("Product added!");
                }

                case 6 -> {
                    System.out.print("Enter id to delete: ");
                    long id = scanner.nextLong();
                    productRepository.delete(id);
                    System.out.println("Deleted!");
                }

                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }

                default -> System.out.println("Invalid option!");
            }
        }
    }
}