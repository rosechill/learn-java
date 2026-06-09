package com.learn.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamCollectingAndThenDemo {

    public static void main(String[] args) {
        List<Product> productList = Arrays.asList(
                new Product("Apple", 1200),
                new Product("Samsung", 1000),
                new Product("Nokia", 800),
                new Product("Blackberry", 1000),
                new Product("Apple Pro Max", 1500),
                new Product("Mi", 800),
                new Product("OnePlus", 1000)
        );

        String maxPrice = productList.stream().collect(Collectors.collectingAndThen(
                Collectors.maxBy(Comparator.comparing(Product::getPrice)),
                (productOptional -> productOptional.isPresent() ? productOptional.get().getName() : "None")
        ));

        String minPrice = productList.stream().collect(Collectors.collectingAndThen(
                Collectors.minBy(Comparator.comparing(Product::getPrice)),
                (productOptional -> productOptional.isPresent() ? productOptional.get().getName() : "None")
        ));

        System.out.println(maxPrice);
        System.out.println(minPrice);

        Product maxProduct = productList.stream()
                .max(Comparator.comparing(Product::getPrice))
                .orElse(null);
        System.out.println(maxProduct.toString());
    }

}

