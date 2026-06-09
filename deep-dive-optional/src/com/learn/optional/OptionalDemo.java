package com.learn.optional;

import java.util.Optional;
import java.util.Random;

public class OptionalDemo {

    public static void main(String[] args) {
//        String message = sayHello();
//
//        if (message != null) {
//            System.out.println(message.toUpperCase());
//        }

        Optional<String> optionalMsg = sayHi();
//        if (optionalMsg.isPresent()) {
//            System.out.println(optionalMsg.get().toUpperCase());
//        }

//        optionalMsg.ifPresent(msg -> System.out.println("ifPresent " + msg.toUpperCase()));
//        optionalMsg.ifPresentOrElse(msg -> System.out.println("ifPresent " + msg.toUpperCase()),
//                () -> System.out.println("value is absent"));

        String msg1 = optionalMsg.orElse("value is absent");
        System.out.println("orElse " + msg1);

        String msg2 = optionalMsg.orElseGet(() -> "Value is Absent");
        System.out.println("orElseGet " + msg2);

        System.out.println("========================");
        Optional<String> optionalMsg2 = Optional.of("Hi World");
        String msg = optionalMsg2.orElse(createDefaultValue());
        System.out.println(msg);

        System.out.println("========================");
        Optional<String> optionalMsg3 = Optional.of("Hi World");
        String msg4 = optionalMsg3.orElseGet(OptionalDemo::createDefaultValue);
        System.out.println(msg4);

//        System.out.println("========================");
//        String msg5 = optionalMsg.orElseThrow();
//        String msg5 = optionalMsg.orElseThrow(() -> new IllegalStateException("Value is absent!"));
//        System.out.println("orElseThrow : " + msg5);

        System.out.println("========================");
        Optional<String> mapOptionalStr = optionalMsg.map(String::toUpperCase);
        System.out.println(mapOptionalStr);

        System.out.println("========================");
        Optional<String> filterOptionalStr = optionalMsg.filter(s -> s.length()>50);
        System.out.println(filterOptionalStr);


    }

    public static String sayHello() {
        int num = new Random().nextInt();
//        System.out.println(num);
        if (num % 2 == 0) {
            return "Hello World";
        }
        return null;
    }

    public static Optional<String> sayHi() {
        int num = new Random().nextInt();
        String msg = null;
        if (num % 2 == 0) {
            msg = "Hi World";
        }
        return Optional.ofNullable(msg);
    }

    public static String createDefaultValue() {
        System.out.println("Creating default value...");
        return "Value is Absent";
    }
}
