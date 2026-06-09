package com.learn.functional.programming.lambda;

public class AnonymousDemo {

    public static void main(String[] args) {
        Hello hello = new Hello() {
            @Override
            public void sayHello() {
                System.out.println("Anonymous");
            }

        };
        process(hello);

        process(new Hello() {
            @Override
            public void sayHello() {
                System.out.println("something");
            }
        });
    }

    public static void process(Hello h) {
        h.sayHello();
    }
}
