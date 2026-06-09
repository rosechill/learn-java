package com.learn.wrapper;

public class BoxingDemo {

    public static void main(String[] args) {
        int num = 16;

//        Integer integer = new Integer(num);
//        Double doubleObj = new Double(16.5);
//        Long longObj = new Long("123123M");
//

        Integer integer1 = Integer.valueOf(num);
        Double doubleObj1 = Double.valueOf("3.14");
        Long longObj1 = Long.valueOf("912491293");

       int num1 = Integer.parseInt("18");
       System.out.println(num1);
    }
}
