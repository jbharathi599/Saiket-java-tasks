/**
 * TemperatureConverter.java
 * Has all the conversion formulas. Every conversion goes through Celsius.
 */
public class TemperatureConverter {

    // Codes used for the scales
    public static final int CELSIUS = 1;
    public static final int FAHRENHEIT = 2;
    public static final int KELVIN = 3;

    // Lowest possible temperature in Celsius
    private static final double ABSOLUTE_ZERO_C = -273.15;

    public double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public double celsiusToKelvin(double c) {
        return c + 273.15;
    }

    public double kelvinToCelsius(double k) {
        return k - 273.15;
    }

    /** Changes any scale to Celsius. */
    private double toCelsius(double value, int scale) {
        if (scale == FAHRENHEIT) {
            return fahrenheitToCelsius(value);
        } else if (scale == KELVIN) {
            return kelvinToCelsius(value);
        }
        return value; // already Celsius
    }

    /** Changes Celsius to any scale. */
    private double fromCelsius(double celsius, int scale) {
        if (scale == FAHRENHEIT) {
            return celsiusToFahrenheit(celsius);
        } else if (scale == KELVIN) {
            return celsiusToKelvin(celsius);
        }
        return celsius; // stay in Celsius
    }

    /**
     * Converts a temperature from one scale to another.
     * @throws IllegalArgumentException if the temperature is below absolute zero
     */
    public double convert(double value, int fromScale, int toScale) {
        double celsius = toCelsius(value, fromScale);

        // small gap added so that rounding errors do not cause a false error
        if (celsius < ABSOLUTE_ZERO_C - 0.000001) {
            throw new IllegalArgumentException("Temperature cannot be below absolute zero.");
        }
        return fromCelsius(celsius, toScale);
    }

    public static String scaleName(int scale) {
        switch (scale) {
            case CELSIUS:
                return "Celsius";
            case FAHRENHEIT:
                return "Fahrenheit";
            case KELVIN:
                return "Kelvin";
            default:
                return "Unknown";
        }
    }
}
