/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package test.stringutils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Lp_To
 */
public class StringUtilsTest {
    
    public StringUtilsTest() {
    }
    

    @Test
    public void testReverseString() {
        StringUtils utils = new StringUtils();
        assertEquals("olleh", utils.reverseString("hello"));  
    }
    
    @Test
    public void testReverseStringSingle() {
        StringUtils utils = new StringUtils();
        assertEquals("a", utils.reverseString("a"));
    }
    
}
