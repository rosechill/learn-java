package com.learn.method.reference;

public class ConstructorReferenceDemo {

    public static void main(String[] args) {
        ProductInterface productInterface = (name, price) -> new Product(name, price);
        System.out.println(productInterface.getProduct("Apple mac", 2000));

        ProductInterface constructorReference = Product::new;
        System.out.println(constructorReference.getProduct("Apple mac", 2000));
    }

}
