import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

class Product {
    private String name;
    private double price;
    private boolean inStock;

    public Product(String name, double price, boolean inStock) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    public double getPrice() { return price; }
    public boolean isInStock() { return inStock; }

    @Override
    public String toString() {
        return String.format("%s ($%.2f) - %s", 
            name, price, (inStock ? "In Stock" : "Out of Stock"));
    }
}

public class Main {
    public static void main(String[] args) {
        List<Product> inventory = new ArrayList<>();
        inventory.add(new Product("Mechanical Keyboard", 45.99, true));
        inventory.add(new Product("Gaming Mouse", 60.00, true)); 
        inventory.add(new Product("USB-C Cable", 15.50, false));  
        inventory.add(new Product("Mousepad", 12.00, true));
        inventory.add(new Product("Webcam", 85.00, false));     

        Predicate<Product> isNotAffordableOrUnavailable = p -> p.getPrice() >= 50 || !p.isInStock();

        inventory.removeIf(isNotAffordableOrUnavailable);

        System.out.println("--- Affordable & Available Items ---");
        inventory.forEach(System.out::println);
    }
}