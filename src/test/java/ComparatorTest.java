
import org.example.Comparator;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class ComparatorTest {
    private Comparator comparator;

    @BeforeTest
    void CreateData() {comparator = new Comparator(); }

    @Test
    void  fistGreaterThanSecond (){
        String result = comparator.compare(10, 3);
        assertEquals(result, "Первое число больше");
    }

    @Test
    void fistLessThanSecond() {
        String result = comparator.compare(10, 30);
        assertEquals(result, "Второе число больше");
    }
    @Test
    void numbersAreEqual() {
        String result = comparator.compare(10, 10);
        assertEquals(result, "Числа равны");

    }
}
