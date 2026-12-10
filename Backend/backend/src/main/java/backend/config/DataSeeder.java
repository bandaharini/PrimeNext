package backend.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import backend.model.Product;
import backend.repository.ProductRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository repository;

    public DataSeeder(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }

        List<Product> products = List.of(
                createProduct("Laptop", 54999, 10),
                createProduct("Headphones", 1999, 25),
                createProduct("Keyboard", 1299, 20),
                createProduct("Mobile Phone", 24999, 15),
                createProduct("Smart Watch", 3499, 18),
                createProduct("Tablet", 18999, 12),
                createProduct("Bluetooth Speaker", 2499, 22),
                createProduct("Gaming Mouse", 1499, 30),
                createProduct("Computer Monitor", 12999, 8),
                createProduct("Digital Camera", 32999, 6),
                createProduct("Smart TV", 29999, 7),

                createProduct("Refrigerator", 22999, 5),
                createProduct("Washing Machine", 19499, 6),
                createProduct("Microwave Oven", 7999, 10),
                createProduct("Dishwasher", 26999, 4),
                createProduct("Water Purifier", 8499, 12),
                createProduct("Mixer Grinder", 2999, 18),
                createProduct("Vacuum Cleaner", 5499, 9),

                createProduct("Rice", 699, 50),
                createProduct("Wheat Flour", 399, 45),
                createProduct("Cooking Oil", 249, 60),
                createProduct("Tea Powder", 199, 40),
                createProduct("Coffee Powder", 349, 35),
                createProduct("Biscuits", 99, 80),

                createProduct("Saree", 1799, 15),
                createProduct("Anarkali", 2199, 12),
                createProduct("Kurthi", 899, 25),
                createProduct("Shirt", 999, 30),
                createProduct("Jeans", 1499, 22),
                createProduct("Crop Top", 599, 28),
                createProduct("Short Kurthi", 699, 20),
                createProduct("Cotton Saree", 1299, 16),
                createProduct("Long Kurthi", 1199, 18),
                createProduct("Frock", 1399, 14),
                createProduct("Palazzo Set", 1899, 12)
        );

        repository.saveAll(products);
    }

    private Product createProduct(String name, double price, int quantity) {
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setQuantity(quantity);
        return product;
    }
}
