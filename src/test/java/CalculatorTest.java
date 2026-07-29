import org.example.Calculator;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class CalculatorTest {
    private Calculator calculator;

    @BeforeMethod
    void createData(){
        calculator = new Calculator();
    }

    @Test
    void addTest(){
        int result = calculator.add(1, 2);
        assertEquals(result, 3);
    }
    @Test
    void subtractTest(){
        int result = calculator.subtract(3, 2);
        assertEquals(result, 1);
    }

    @Test
    void multiplyTest(){
        int result = calculator.multiply(3, 2);
        assertEquals(result, 6);
    }

    @Test
    void divideTest(){
        int result = calculator.divide(4, 2);
        assertEquals(2, result);
        try{
            calculator.divide(2, 0);
        } catch (Exception e) {
            assertEquals("На ноль делить нельзя", e.getMessage());
        }
    }
}
