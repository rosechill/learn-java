package pzn.test;

import org.junit.jupiter.api.*;
import org.opentest4j.TestAbortedException;
import pzn.test.generator.SimpleDisplayNameGenerator;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

//@DisplayName("Calculator class test")
@DisplayNameGeneration(SimpleDisplayNameGenerator.class)
public class CalculatorTest {

    private Calculator calculator = new Calculator();


    @BeforeAll
    public static void beforeAll() {
        System.out.println("before all");
    }

    @AfterAll
    public static void afterAll() {
        System.out.println("after all");
    }

//    @BeforeEach
//    public void setup() {
//        System.out.println("before each");
//    }
//
//    @AfterEach
//    public void tearDown() {
//        System.out.println("after each");
//    }

    @Test
    @DisplayName("Test: Add success")
    public void testAddSuccess() {
        var result = calculator.add(10, 10);
        assertEquals(20, result);
    }

    @Test
    @DisplayName("Test: divide success")
    public void testDivideSuccess() {
        var result = calculator.divide(100, 10);
        assertEquals(10, result);
    }

    @Test
    @DisplayName("Test: divide failed")
    public void testDivideFailed() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(10, 0);
        });
    }

    @Test
    @Disabled
    @DisplayName("Test: divide failed")
    public void testComingSoon() {
    }

    @Test
    public void testAborted() {
        var profile = System.getenv("PROFILE");

        if (!"DEV".equals(profile)) {
            throw new TestAbortedException("Test dibatalkan karena bukan dev");
        }

        //unit test untuk dev
    }

    @Test
    public void testAssumption() {
        assumeTrue("DEV".equals(System.getenv("PROFILE")));
    }
}

