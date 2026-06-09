package com.learn.object.demo;

public class VarDemo {

    public static void main(String[] args) {
        var message = "Hello World";
        var person = new Person();

        var arr = new ArrayIndexOutOfBoundsException();

        var nums = new int[]{1, 2, 3, 4, 5};
        for (var num: nums) {
            System.out.println(num);
        } //what if it doesnt work ?
        // what if it does work
    }
}
