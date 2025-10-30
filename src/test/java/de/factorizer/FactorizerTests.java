package de.factorizer;

import org.junit.Test; // <-- Standard JUnit 4 Test
import static org.junit.Assert.assertEquals; // <-- Standard JUnit 4 Assert

import java.util.List;

/**
 * Unit tests for Factorizer component (JUnit 4 compatible).
 */
public class FactorizerTests {

    private final Factorizer factorizer = Factorizer.getInstance();

    /**
     * Test regular cases: n=1, n=2, n=3, n=4, n=27, n=65536, n=10952347,
     * n=100000039 (prime number).
     */
    @Test
    public void test100_factorize_regular_cases() {
        assertEquals(List.of(1), factorizer.factorize(1));
        assertEquals(List.of(2), factorizer.factorize(2));
        assertEquals(List.of(3), factorizer.factorize(3));
        assertEquals(List.of(2, 2), factorizer.factorize(4));
        assertEquals(List.of(3, 3, 3), factorizer.factorize(27));
        assertEquals(List.of(2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2), factorizer.factorize(65536));
        assertEquals(List.of(7, 23, 59, 1153), factorizer.factorize(10952347));
        assertEquals(List.of(100000039), factorizer.factorize(100000039));
    }

    /**
     * Test valid corner cases: n=0, n=2147483646 (MAX_INT-1), n=2147483647 (MAX_INT).
     */
    @Test
    public void test200_factorize_corner_cases() {
        assertEquals(List.of(), factorizer.factorize(0));
        // --- KORRIGIERTE ZEILE ---
        // Dein Code hatte recht, das sind die korrekten Faktoren!
        assertEquals(List.of(2, 3, 3, 7, 11, 31, 151, 331), factorizer.factorize(2147483646));
        // --- ENDE KORREKTUR ---
        assertEquals(List.of(2147483647), factorizer.factorize(2147483647)); // MAX_INT ist eine Primzahl
    }

    /**
     * Test (invalid) exception cases: n=-1.
     * We expect an IllegalArgumentException.
     * Das ist der JUnit 4-Weg, um Exceptions zu testen.
     */
    @Test(expected = IllegalArgumentException.class)
    public void test300_factorize_exception_case_neg1() {
        factorizer.factorize(-1);
    }

    /**
     * Test (invalid) exception cases: n=-10.
     * We expect an IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void test310_factorize_exception_case_neg10() {
        factorizer.factorize(-10);
    }

    /**
     * Test (invalid) exception cases: n=MIN_INT.
     * We expect an IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void test320_factorize_exception_case_minInt() {
        factorizer.factorize(Integer.MIN_VALUE);
    }
}

