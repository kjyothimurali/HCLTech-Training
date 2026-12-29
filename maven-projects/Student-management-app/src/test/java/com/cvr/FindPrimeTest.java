package com.cvr;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import org.junit.Test;
public class FindPrimeTest {
    FindPrime obj=new FindPrime();

    @Test
    public void testPrimeNumber() {
        assertTrue(obj.isPrime(7));
    }

    @Test
    public void testNonPrimeNumber() {
        assertFalse(obj.isPrime(10));
    }

    @Test
    public void testZero() {
        assertFalse(obj.isPrime(0));
    }

    @Test
    public void testOne() {
        assertFalse(obj.isPrime(1));
    }

    @Test
    public void testTwo() {
        assertTrue(obj.isPrime(2));
    }

    @Test
    public void testNegativeNumber() {
        assertThrows(IllegalArgumentException.class,()->obj.isPrime(-7));
    }

}
