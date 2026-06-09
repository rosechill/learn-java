package pzn.test;

import org.junit.jupiter.api.Test;

//independen tidak berhubungan
//setiap object yang dibuat akan dibuat secara terus emnerus di setiap unit test
//Junit mendukung urutan ekseskusi test : @TestMetodOrder ->
//1. Alphanumeric
//2. Random
//3. order Anotation

public class LifecycleTest {

    private String temp;

    @Test
    void testA() {
        temp = "Eko";
    }

    @Test
    void testB() {
        System.out.println(temp);
    }

}
