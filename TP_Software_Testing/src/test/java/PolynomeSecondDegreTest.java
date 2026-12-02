
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PolynomeSecondDegreTest {

    @Test
    void testTwoRealRoots() {

        // Arrange
        PolynomeSecondDegre p = new PolynomeSecondDegre();

        // Act
        double[] roots = p.calculateRoots(1, 1, -2);

        // Assert
        assertEquals(2, roots.length);
        assertEquals(-2.0, roots[0], 0.0001);
        assertEquals(1.0, roots[1], 0.0001);
    }

    @Test
    void testOneRealRoot() {

        // Arrange
        PolynomeSecondDegre p = new PolynomeSecondDegre();

        // Act
        double[] roots = p.calculateRoots(1, -4, 4);

        // Assert
        assertEquals(1, roots.length);
        assertEquals(2.0, roots[0], 0.0001);
    }

    @Test
    void testNoRealRoots() {

        // Arrange
        PolynomeSecondDegre p = new PolynomeSecondDegre();

        // Act
        double[] roots = p.calculateRoots(1, 1, 1);

        // Assert
        assertEquals(0, roots.length);
    }
}
