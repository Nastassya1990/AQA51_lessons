
import org.example.Factorial;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FactorialTest {
    @Test
    void  factorialTest (){
        Factorial factorial = new Factorial();
        long result = factorial.factorial(5);
        assertEquals(120, result);

      }
      @Test
      void factorialZeroTest(){
          Factorial factorial = new Factorial();
          long result = factorial.factorial(0);
          assertEquals(1, result);
      }
    @Test
    void factorialNegativeNumberTest() {
        Factorial factorial = new Factorial();
        assertThrows(IllegalArgumentException.class, () -> {
            factorial.factorial(-5);
        });

    }
}
