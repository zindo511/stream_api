import java.util.*;
import java.util.stream.*;

public class App {
    public static void main(String[] args) {
        List<Product> products = MockUp.productList();
        filterExample(products);
        sortExample(products);
        groupingExample(products);
        statisticsExample(products);
        mappingExample(products);
        reportExample(products);
    }

    // Lọc dữ liệu
    private static void filterExample(List<Product> products) {
        System.out.println("\n Sản phẩm có giá > 1000:");
        products.stream()
                .filter(p -> p.getPrice() > 1000)
                .forEach(System.out::println);
    }

    // Sắp xếp
    private static void sortExample(List<Product> products) {
        System.out.println("\n Sắp xếp theo giá giảm dần:");
        products.stream()
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .forEach(System.out::println);
    }

    // Nhóm dữ liệu
    private static void groupingExample(List<Product> products) {
        System.out.println("\n Nhóm theo loại sản phẩm:");
        Map<String, List<Product>> groupByType = products.stream()
                .collect(Collectors.groupingBy(Product::getType));
        groupByType.forEach((type, list) -> {
            System.out.println("- " + type + ":");
            list.forEach(p -> System.out.println("   " + p));
        });
    }

    // Thống kê cơ bản
    private static void statisticsExample(List<Product> products) {
        double totalRevenue = products.stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();
        System.out.println("\n Tổng doanh thu: " + totalRevenue);

        double avgPrice = products.stream()
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0);
        System.out.println(" Giá trung bình: " + avgPrice);

        Product maxPrice = products.stream()
                .max(Comparator.comparingDouble(Product::getPrice))
                .orElse(null);
        System.out.println(" Sản phẩm đắt nhất: " + maxPrice);
    }

    // Chuyển đổi dữ liệu (map)
    private static void mappingExample(List<Product> products) {
        System.out.println("\n Danh sách tên sản phẩm :");
        List<String> names = products.stream()
                .map(p -> p.getName().toUpperCase())
                .collect(Collectors.toList());
        System.out.println(names);
    }

    // Báo cáo tổng hợp (doanh thu theo hãng)
    private static void reportExample(List<Product> products) {
        System.out.println("\n Báo cáo tổng doanh thu theo hãng:");
        Map<String, Double> totalRevenueByVendor = products.stream()
                .collect(Collectors.groupingBy(
                        Product::getVendor,
                        Collectors.summingDouble(p -> p.getPrice() * p.getQuantity())
                ));
        totalRevenueByVendor.forEach((vendor, revenue) ->
                System.out.println(vendor + ": " + revenue));
    }


}
