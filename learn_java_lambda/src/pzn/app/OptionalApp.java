package pzn.app;

import java.util.Optional;
import java.util.function.Function;

public class OptionalApp {
    public static void main(String[] args) {

        sayHello("eko");

        String name = null;
        sayHello(name);
    }

    public static void sayHello(String name) {
        //optional manual
//        Optional<String> optionalName = Optional.ofNullable(name);
//        Optional<String> nameUpper = optionalName.map(String::toUpperCase);
//        nameUpper.ifPresent(value -> System.out.println("HENLO " + nameUpper.get()))

        //optional lambda
        Optional.ofNullable(name)
                .map(String::toUpperCase)
                .ifPresentOrElse(
                        value -> System.out.println("HENLO " + value),
                        () -> System.out.println("HELLO")
                );

//        String uppername = Optional.ofNullable(name)
//                .map(String::toUpperCase)
//                .orElse("Teman");
//
//        System.out.println(uppername);
    }
}
