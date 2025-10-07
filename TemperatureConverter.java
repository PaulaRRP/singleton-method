public class TemperatureConverter {

    private static TemperatureConverter instance;

    private TemperatureConverter() {
    }

    public static TemperatureConverter getInstance() {
        if (instance == null) {
            instance = new TemperatureConverter();
        }
        return instance;
    }

    public double celsiusToFahrenheit(double celsius) {
        double result = (celsius * 9.0 / 5.0) + 32;
        return Math.round(result * 100.0) / 100.0;
    }

    public double fahrenheitToCelsius(double fahrenheit) {
        double result = (fahrenheit - 32) * 5.0 / 9.0;
        return Math.round(result * 100.0) / 100.0;
    }
}