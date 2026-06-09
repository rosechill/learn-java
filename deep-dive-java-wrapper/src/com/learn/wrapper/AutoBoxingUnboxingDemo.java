package com.learn.wrapper;

public class AutoBoxingUnboxingDemo {

    public static void main(String[] args) {
        //autoboxing
        Integer integer = 16;
        Character character = 'M';
        Boolean boolObj = false;

        //autounboxing
        int num = integer;
        char m = character;
        boolean f = boolObj;

        System.out.println(num);
        System.out.println(m);
        System.out.println(f);

        Integer nullObj = null;
        int num1 = nullObj;
    }
}
