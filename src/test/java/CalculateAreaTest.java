import org.example.CalculateArea;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculateAreaTest {
    @Test
    void calculateArea (){
        CalculateArea calculateArea = new CalculateArea();
        double result = calculateArea.calculateArea(10,5);
        assertEquals(25,result);

    }
}
