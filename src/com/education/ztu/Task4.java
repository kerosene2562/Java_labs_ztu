package com.education.ztu;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Task4 {
    public static void main(String[] args) {
        Product[] products = {
            new Product("Молоко", "Ферма", 42.5, 10),
            new Product("Хліб", "КиївХліб", 2500.0, 20),
            new Product("Сир", "Ферма", 120.0, 5),
            new Product("Яблука", "Фруктовий рай", 35.0, 15),
            new Product("Кава", "Jacobs", 210.0, 8),
            new Product("Булочка", "КиївХліб", 30.0, 20),
            new Product("Свинина", "Ферма", 300.0, 5)
        };

        System.out.println("всі бренди: ");
        Stream.of(products)
            .map(product -> product.getBrand())
            .forEach(System.out::println);


        System.out.println("\n2 продукти, ціна яких менше 1000: ");
        Stream.of(products)
            .filter(product -> product.price < 1000)
            .limit(2)
            .forEach(product -> System.out.println(product.name + " ціна: " + product.price));

        System.out.print("\nсума товари, що є на складі: ");
        int total = Stream.of(products)
            .map(product -> product.count)
            .reduce(0, (sum, count) -> sum + count);
        System.out.println(total);

        System.out.println("\nзгруповані товари по бренду: ");
        Stream.of(products)
            .collect(Collectors.groupingBy(product -> product.brand))
            .forEach((brand, groupedProducts) -> {
                System.out.println("бренд: " + brand);
                groupedProducts.forEach(product -> System.out.println(product.name));
                System.out.println("");
            });

        System.out.println("\nвідсортований за зростанням ціни масив товарів: ");
        List<Product> sortedProductList = Stream.of(products)
            .map(product -> product)
            .sorted(Comparator.comparingDouble(product -> product.price))
            .collect(Collectors.toList());
        for (Product item : sortedProductList) {
            System.out.println(item.name + " ціна: " + item.price);
        }

        System.out.print("\nтовар з найвищою ціною: ");
        Product maxPrice = Stream.of(products)
            .max(Comparator.comparing(product -> product.price))
            .orElse(null);
        System.out.println(maxPrice.name + " ціна: " + maxPrice.price);

        System.out.print("\nтовар з найнижчою ціною: ");
        Product minPrice = Stream.of(products)
            .min(Comparator.comparing(product -> product.price))
            .orElse(null);
        System.out.println(minPrice.name + " ціна: " + minPrice.price);
    }
}
