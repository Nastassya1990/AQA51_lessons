import org.example.CalculateArea;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;


public class CalculateAreaTest {
    @Test
    void calculateArea (){
        CalculateArea calculateArea = new CalculateArea();
        double result = calculateArea.calculateArea(10,5);
        assertEquals(result, 25.0);

    }
}
