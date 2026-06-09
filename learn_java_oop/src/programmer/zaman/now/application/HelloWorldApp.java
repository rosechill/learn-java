package programmer.zaman.now.application;

import programmer.zaman.now.data.HelloWorld;

public class HelloWorldApp {

    public static void main(String[] args) {

        HelloWorld english = new HelloWorld() {
            public void sayHello() {
                System.out.println("Hello");
            }
            public void SayHello(String name) {
                System.out.println("Hello " + name);
            }
        };

        HelloWorld indonesia = new HelloWorld() {
            public void sayHello() {
                System.out.println("halo");
            }
            public void SayHello(String name) {
                System.out.println("halo " + name);
            }
        };

        english.sayHello();
        indonesia.sayHello();
    }
}

