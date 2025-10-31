package Testing;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/* this is an old way of doing test
* now what we do is use unit test junit 5 is used in program structure
  public static void main(String[] args) {
  int sum =new Calculator().sum(10,20);
  System.out.println(sum);
  }
*/
public class CalculatorTest {
    Calculator calculator;
    @BeforeEach
    public void setUP() {
         calculator = new Calculator();
    }

    @Test
    public void testSum() {
        //Calculator calculator = new Calculator();
        int actualSum = calculator.sum(5, 10);
        assertEquals(15, actualSum); //expected, actual
    }
    @Test
    public void testProduct() {
        //Calculator calculator = new Calculator(); //object creation
        double result = calculator.product(5, 10, 11);
        assertEquals(550, result);
    }
    @Test
    public void testcheckEvenOrOdd() {
        boolean isEven = calculator.checkEvenOrOdd(20);
        assertEquals(true, isEven);
    }
}
