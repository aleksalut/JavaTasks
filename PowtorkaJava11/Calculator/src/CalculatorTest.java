
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class CalculatorTest {
    @Test
    void testAddPositiveNumbers(){
        Calculator calc = new Calculator();
        assertEquals(5, calc.add(2,3));
    }
    @Test
    void testNegativeNumbers(){
        Calculator calc = new Calculator();
        assertEquals(-6,calc.add(-3,-3));
    }
    @Test
    void testNegativeAndPositive(){
        Calculator calc = new Calculator();
        assertEquals(-5,calc.add(5,-10));
        }
    }

