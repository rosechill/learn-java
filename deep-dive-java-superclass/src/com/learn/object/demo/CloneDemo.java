package com.learn.object.demo;

public class CloneDemo {

    public static void main(String[] args) throws CloneNotSupportedException {
        Person p1 = new Person("John", 25, 'M', 2322423);
        Person p2 = p1;
        p2.setName("John Doe");
        System.out.println(p1.getName());

        Person p3 = (Person) p1.clone();
        System.out.println(p3.getName());
        p3.setName("Will");
        System.out.println(p1.getName());
        System.out.println(p3.getName());
        System.out.println("-----------------");

        Person p4 = new Person("ini p4", 25, 'M', 2322423);
        Person p5 = p4;
        System.out.println(p5.getName());
        p5.setName("asd");
        System.out.println(p5.getName());
        System.out.println(p4.getName());
    }
}
