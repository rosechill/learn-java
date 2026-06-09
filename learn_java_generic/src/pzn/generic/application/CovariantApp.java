package pzn.generic.application;

import pzn.generic.MyData;

public class CovariantApp {
    public static void main(String[] args) {

        MyData<String> stringMyData = new MyData<>("Eko");
        process(stringMyData);

        MyData<?> myData = stringMyData;
    }

    public static void process(MyData<?> myData) {
        //dothing
//        myData.setData("Eko");
    }
}
