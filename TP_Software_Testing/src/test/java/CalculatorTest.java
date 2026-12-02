
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void add_twoPositiveNumbers_shouldReturnSum() {

        // Arrange
        Calculator calc = new Calculator();

        // Act
        int result = calc.add(2, 3);

        // Assert
        assertEquals(5, result, "2 + 3 should equal 5");
    }

    @Test
    void subtract_twoNumbers_shouldReturnDifference() {

        // Arrange
        Calculator calc = new Calculator();

        // Act
        int result = calc.subtract(5, 3);

        // Assert
        assertEquals(2, result);
    }

    @Test
    void multiply_twoNumbers_shouldReturnProduct() {

        // Arrange
        Calculator calc = new Calculator();

        // Act
        int result = calc.multiply(4, 3);

        // Assert
        assertEquals(12, result);
    }

    @Test
    void divide_twoNumbers_shouldReturnQuotient() {

        // Arrange
        Calculator calc = new Calculator();

        // Act
        int result = calc.divide(10, 2);

        // Assert
        assertEquals(5, result);
    }

    @Test
    void testDivideByZero() {

        // Arrange
        Calculator calc = new Calculator();

        // Act & Assert
        assertThrows(ArithmeticException.class,
                () -> calc.divide(10, 0));
    }


}
