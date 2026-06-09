package com.learn.object.demo;

public class StringDemo {

    public static void main(String[] args) {
        String str1 = new String("John");
        String str2 = new String("John");
        System.out.println(str1.toString());
        System.out.println(str1.hashCode());
        System.out.println(str2.hashCode());

    }
}
