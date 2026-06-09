package pzn.generic.application;

import pzn.generic.MyData;

public class ContavariantApp {
    public static void main(String[] args) {

        MyData<Object> objectMyData = new MyData<>("Eko");
//        objectMyData.setData(1000); gaboleh parse int jadi string
        MyData<? super  String> myData = objectMyData;
        process(myData);
    }

    public static void process (MyData<? super String> myData){
        String value = (String) myData.getData();
        System.out.println(value);
        myData.setData("Eko");
    }
}
