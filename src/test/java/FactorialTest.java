
import org.example.Factorial;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

public class FactorialTest {
    @Test
    void  factorialTest (){
        Factorial factorial = new Factorial();
        long result = factorial.factorial(5);
        assertEquals(result, 120);

      }

      @Test
      void factorialZeroTest(){
          Factorial factorial = new Factorial();
          long result = factorial.factorial(0);
          assertEquals(result, 1);
      }
    @Test
    void factorialNegativeNumberTest() {
        Factorial factorial = new Factorial();
        assertThrows(IllegalArgumentException.class, () -> {
            factorial.factorial(-5);
        });

    }
}
