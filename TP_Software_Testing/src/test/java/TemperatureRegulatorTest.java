
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemperatureRegulatorTest {

    @Test
    void testBelowLowerBoundary() {
        TemperatureRegulator regulator = new TemperatureRegulator();

        TemperatureRegulator.Action result =
                regulator.compute(19.49, 20);

        assertEquals(TemperatureRegulator.Action.HEAT, result);
    }

    @Test
    void testAtLowerBoundary() {
        TemperatureRegulator regulator = new TemperatureRegulator();

        TemperatureRegulator.Action result =
                regulator.compute(19.50, 20);

        assertEquals(TemperatureRegulator.Action.STANDBY, result);
    }

    @Test
    void testAboveLowerBoundary() {
        TemperatureRegulator regulator = new TemperatureRegulator();

        TemperatureRegulator.Action result =
                regulator.compute(19.51, 20);

        assertEquals(TemperatureRegulator.Action.STANDBY, result);
    }

    @Test
    void testBelowUpperBoundary() {
        TemperatureRegulator regulator = new TemperatureRegulator();

        TemperatureRegulator.Action result =
                regulator.compute(20.49, 20);

        assertEquals(TemperatureRegulator.Action.STANDBY, result);
    }

    @Test
    void testAtUpperBoundary() {
        TemperatureRegulator regulator = new TemperatureRegulator();

        TemperatureRegulator.Action result =
                regulator.compute(20.50, 20);

        assertEquals(TemperatureRegulator.Action.STANDBY, result);
    }

    @Test
    void testAboveUpperBoundary() {
        TemperatureRegulator regulator = new TemperatureRegulator();

        TemperatureRegulator.Action result =
                regulator.compute(20.51, 20);

        assertEquals(TemperatureRegulator.Action.COOL, result);
    }
}
