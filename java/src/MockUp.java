import java.util.*;

public class MockUp {
    public static List<Product> productList() {
        return Arrays.asList(
                new Product("Galaxy S23", "Mobile", "Samsung", 750, 10),
                new Product("iPhone 15", "Mobile", "Apple", 1200, 8),
                new Product("MacBook Air", "Laptop", "Apple", 1400, 5),
                new Product("Galaxy Tab", "Tablet", "Samsung", 600, 6),
                new Product("ThinkPad X1", "Laptop", "Lenovo", 1300, 4),
                new Product("IdeaPad 5", "Laptop", "Lenovo", 900, 7),
                new Product("iPad Pro", "Tablet", "Apple", 1100, 5),
                new Product("Redmi Note", "Mobile", "Xiaomi", 400, 12)
        );
    }
}
