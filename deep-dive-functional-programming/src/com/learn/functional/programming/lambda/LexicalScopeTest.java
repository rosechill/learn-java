package com.learn.functional.programming.lambda;

public class LexicalScopeTest {

    public static void main(String[] args) {
        String input = "Hello World";
        Printer printer = input1 -> {
            String something = "something";
            System.out.println(input1 + " " + something);
        };
        printer.print(input);
    }

}
