import org.example.Calculator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
public class CalculatorTest {
    private Calculator calculator;

    @BeforeEach
    void createData(){
        calculator = new Calculator();
    }

    @Test
    void addTest(){
        int result = calculator.add(1, 2);
        assertEquals(3, result);
    }
    @Test
    void subtractTest(){
        int result = calculator.subtract(3, 2);
        assertEquals(1, result);
    }

    @Test
    void multiplyTest(){
        int result = calculator.multiply(3, 2);
        assertEquals(6, result);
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
