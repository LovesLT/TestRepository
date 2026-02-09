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
public class NumberCheckerTestTest {
    
    public NumberCheckerTestTest() {
    }
   
    @Test
    public void testIsEven() {
        NumberChecker checker = new NumberChecker();
        assertTrue(checker.isEven(4));
    }
    
}
