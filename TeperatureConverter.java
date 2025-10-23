public class TemperatureConverter {
    public static void main(String[] args) {
        System.out.println("Конвертер температур");
        double celsius = 25.0;
        System.out.println(celsius + "°C = " + celsiusToFahrenheit(celsius) + "°F");
    }

    public static double celsiusToFahrenheit(double celsius) {
        return celsius * 9/5 + 32;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }
}