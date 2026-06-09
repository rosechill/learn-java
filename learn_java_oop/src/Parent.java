class Parent {
    String name;

    void doit() {
        System.out.println("Do it on parent");
    }
}

class Child extends Parent {
    String name;

    void doit() {
        System.out.println("Do it on child");
    }
}
