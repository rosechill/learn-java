package pzn.app;

import pzn.SimpleAction;

public class SimpleActionApp {
    public static void main(String[] args) {
//
//        //before lambda
//        SimpleAction simpleAction1 = new SimpleAction() {
//            @Override
//            public String action() {
//                return "agas";
//            }
//        };
//
//        System.out.println(simpleAction1.action());
//
//        //after lambda
//        SimpleAction simpleAction2 = (name) -> {
//            return name;
//        };
//
//        System.out.println(simpleAction2.action());

        SimpleAction simpleAction1 = (String name) -> {
            return "Hello " + name;
        };

        SimpleAction simpleAction2 = (name) -> {
            return "hello " + name;
        };

        SimpleAction simpleAction3 = name -> "hello " + name;

        System.out.println(simpleAction3.action("bagas"));
    }
}
