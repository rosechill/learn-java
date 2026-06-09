package com.learn.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class StreamPartitioningByDemo {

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

        Map<Boolean, List<Product>> partitioningBy = productList.stream()
                .collect(Collectors.partitioningBy(product -> product.getPrice() >= 1000));
        System.out.println(partitioningBy);

        System.out.println(partitioningBy.get(true));
        List<Product> expensiveProduct = partitioningBy.get(true);
        int totalPrice = expensiveProduct.stream().mapToInt(Product::getPrice).sum();
        System.out.println(totalPrice);

        List<Product> cheapProduct = partitioningBy.get(false);
        int totalPriceForCheapProduct = cheapProduct.stream().mapToInt(Product::getPrice).sum();
        System.out.println(totalPriceForCheapProduct);

        OptionalInt maximumPriceForCheapProduct = cheapProduct.stream().mapToInt(Product::getPrice).max();
        System.out.println(maximumPriceForCheapProduct.getAsInt());
    }

}
