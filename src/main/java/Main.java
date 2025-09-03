import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Banana", "Fruit", 30.0),
                new Product("Apple", "Fruit", 20.0),
                new Product("Potato", "Vegetable", 15.0),
                new Product("Beetroot", "Vegetable", 20.0),
                new Product("Raspberry", "Berry", 100.0)
        );

        Map<String, List<Product>> productMap = products.stream().collect(groupingBy(Product::getCategory));
        System.out.println(productMap);

        Map<String, Double> pricesMap = products.stream().collect(groupingBy(Product::getCategory, averagingDouble(Product::getPrice)));
        System.out.println(pricesMap);
        double priciest = pricesMap.values().stream().max(Double::compare).get();
        System.out.println("The most average price: " + priciest);
    }
}
