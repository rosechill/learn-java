class VicePrecident extends Manager {
    VicePrecident(String name) {
        super(name);
    }

    void sayHello(String name) {
        System.out.println("Hi " + name + ", my name is Vice Precident " + this.name);
    }
}
