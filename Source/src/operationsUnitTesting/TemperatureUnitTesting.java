package operationsUnitTesting;

import operationsLibrary.TemperatureConverter;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class TemperatureUnitTesting {

    @Test
    public void testCelsiusToFahrenheit() {

        double celsius = 0.0;
        double expected = 32.0;

        double actual = TemperatureConverter.celsiusToFahrenheit(celsius);

        assertEquals(expected, actual);
    }

    @Test
    public void testFahrenheitToCelsius() {

        double fahrenheit = 32.0;
        double expected = 0.0;

        double actual = TemperatureConverter.fahrenheitToCelsius(fahrenheit);

        assertEquals(expected, actual);
    }
}