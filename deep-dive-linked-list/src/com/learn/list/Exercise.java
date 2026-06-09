package com.learn.list;

import java.util.LinkedList;

public class Exercise {
    public static void main(String[] args) {
        foodNames();
    }
    public static LinkedList<String> foodNames() {
        var foodList = new LinkedList<String>();
        foodList.add("Pizza");
        foodList.add("Burger");
        foodList.add("Salad");
        foodList.add("Noodles");
        foodList.add("Rice");
        System.out.println(foodList);
        return foodList;
    }
}
