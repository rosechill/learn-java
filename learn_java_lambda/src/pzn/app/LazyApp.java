package pzn.app;

import java.util.function.Supplier;

public class LazyApp {
    public static void main(String[] args) {
        testScoreLazy(90, () -> getName());
    }

    //tanpa lazy parameter
    public static void testScore(int score, String name) {
        if (score > 80) {
            System.out.println("Selamat " + name + ", Anda lulus");
        } else {
            System.out.println("Coba lagi tahun depan");
        }
    }

    //lazy
    public static void testScoreLazy(int score, Supplier<String> name) {
        if (score > 80) {
            System.out.println("Selamat " + name.get() + ", Anda lulus");
        } else {
            System.out.println("Coba lagi tahun depan");
        }
    }

    public static String getName() {
        System.out.println("Method getname() dipanggil");
        return "Eko";
    }
}
