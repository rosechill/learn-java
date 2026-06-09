package pzn.generic.application;

import pzn.generic.MyData;

public class WildcardApp {
    public static void main(String[] args) {

        print(new MyData<>("Eko"));
        print(new MyData<>(100));
        print(new MyData<MultipleConstraintApp.Manager>(new MultipleConstraintApp.Manager()));
    }

    public static void print(MyData<?> myData) {
        System.out.println(myData.getData());
    }
}
