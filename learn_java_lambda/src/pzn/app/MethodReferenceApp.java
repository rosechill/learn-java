package pzn.app;

import pzn.util.StirngUtil;

import java.util.function.Function;
import java.util.function.Predicate;

public class MethodReferenceApp {
    public static void main(String[] args) {

        Predicate<String> predicateIsLowerCase = StirngUtil::isLowerCase;

        System.out.println(predicateIsLowerCase.test("bagas"));


        Function<String, String> functionUpperCase = String::toUpperCase;

        System.out.println(functionUpperCase.apply("bagas"));
    }

    public void run() {
        Predicate<String> predicate = this::isLowerCase;

        System.out.println(predicate.test("asd"));
    }

    public void run2() {
        MethodReferenceApp app = new MethodReferenceApp();

        Predicate<String> predicateIsLowerCase = app::isLowerCase;
        System.out.println();
    }


    public boolean isLowerCase(String value) {
        for (var c : value.toCharArray()) {
            if (!Character.isLowerCase(c)) {
                return false;
            }
        }
        return true;
    }
}
