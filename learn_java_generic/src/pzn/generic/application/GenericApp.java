package pzn.generic.application;

import pzn.generic.MyData;

public class GenericApp {
    public static void main(String[] args) {
        MyData<String> stringMyData = new MyData<String>("asd");
        MyData<Integer> integerMyData = new MyData<Integer>(10);

        System.out.println(stringMyData.getData());
        System.out.println(integerMyData.getData());
    }
}
