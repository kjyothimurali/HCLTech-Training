package com.cvr;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import org.junit.Test;
public class FindFactorialTest {
    FindFactorial f=new FindFactorial();
    @Test
    public void testFactorialPositive(){
        assertEquals(120,f.factorial(5));
    }
    @Test
    public void testFactorialZero(){
        assertEquals(1, f.factorial(0));
    }
    @Test
    public void testFactorialOne(){
        assertEquals(1, f.factorial(1));
    }
    @Test
    public void testFactorialLargeNumber(){
        assertThrows(IllegalArgumentException.class, ()->f.factorial(22));
    }
    @Test
    public void testFactorialNegative(){
        assertThrows(IllegalArgumentException.class, ()->f.factorial(-3));
    }
    
}
