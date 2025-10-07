import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class TemperatureConverterTest {

    private TemperatureConverter converter;

    @BeforeEach
    public void setUp() {
        converter = TemperatureConverter.getInstance();
    }


    @Test
    public void testSingletonInstance() {
        TemperatureConverter instance1 = TemperatureConverter.getInstance();
        TemperatureConverter instance2 = TemperatureConverter.getInstance();
        assertSame(instance1, instance2, "Deve retornar a mesma intancia");
    }

    @Test
    public void testSingletonNotNull() {
        TemperatureConverter instance = TemperatureConverter.getInstance();
        assertNotNull(instance, "Istancia nao pode ser nula");
    }

    @Test
    public void testMultipleCallsReturnSameInstance() {
        TemperatureConverter i1 = TemperatureConverter.getInstance();
        TemperatureConverter i2 = TemperatureConverter.getInstance();
        TemperatureConverter i3 = TemperatureConverter.getInstance();

        assertSame(i1, i2);
        assertSame(i2, i3);
        assertSame(i1, i3);
    }


    @Test
    public void testCelsiusToFahrenheit_Zero() {
        assertEquals(32.0, converter.celsiusToFahrenheit(0), 0.001);
    }

    @Test
    public void testCelsiusToFahrenheit_PositiveValue() {
        assertEquals(77.0, converter.celsiusToFahrenheit(25), 0.001);
    }

    @Test
    public void testCelsiusToFahrenheit_NegativeValue() {
        assertEquals(-40.0, converter.celsiusToFahrenheit(-40), 0.001);
    }

    @Test
    public void testCelsiusToFahrenheit_DecimalValue() {
        assertEquals(97.7, converter.celsiusToFahrenheit(36.5), 0.001);
    }


    @Test
    public void testFahrenheitToCelsius_Zero() {
        assertEquals(-17.78, converter.fahrenheitToCelsius(0), 0.001);
    }


    @Test
    public void testFahrenheitToCelsius_PositiveValue() {
        assertEquals(25.0, converter.fahrenheitToCelsius(77), 0.001);
    }

    @Test
    public void testFahrenheitToCelsius_NegativeValue() {
        assertEquals(-40.0, converter.fahrenheitToCelsius(-40), 0.001);
    }
}