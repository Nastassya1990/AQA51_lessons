
import org.example.Comparator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ComparatorTest {
    private Comparator comparator;

    @BeforeEach
    void CreateData() {comparator = new Comparator(); }

    @Test
    void  fistGreaterThanSecond (){
        String result = comparator.compare(10, 3);
        assertEquals( "Первое число больше", result);
    }

    @Test
    void fistLessThanSecond() {
        String result = comparator.compare(10, 30);
        assertEquals( "Второе число больше", result);
    }
    @Test
    void numbersAreEqual() {
        String result = comparator.compare(10, 10);
        assertEquals( "Числа равны", result);

    }
}

