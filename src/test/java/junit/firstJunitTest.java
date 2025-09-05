package junit;

import org.junit.jupiter.api.*;

public class firstJunitTest {
    @BeforeAll
    static void beforeAll() {
        System.out.print(" Это метод @BeforeAll");
    }
    @AfterAll
    static void AfterAll() {
        System.out.print(" Это метод @AfterAll");
    }


    @BeforeEach
    void beforeEach() {
        System.out.print(" Это метод @BeforeEach");
    }

    @AfterEach
    void afterEach() {
        System.out.print(" Это метод @AfterEach");
    }

    @Test
    void firstTest() {
        System.out.println("это тест");
        Assertions.assertTrue(3 > 2);


    }

    @Test
    void secondtTest() {
        System.out.println("secondtTest");
        Assertions.assertTrue(3 > 2);

    }
}

