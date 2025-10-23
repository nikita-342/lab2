public class TemperatureConverter {
    public static void main(String[] args) {
        System.out.println("=== КОНВЕРТЕР ТЕМПЕРАТУР ===");
        double celsius = 25.0;
        double fahrenheit = 77.0;

        System.out.println(celsius + "°C = " + celsiusToFahrenheit(celsius) + "°F");
        System.out.println(fahrenheit + "°F = " + fahrenheitToCelsius(fahrenheit) + "°C");

        // ВРЕМЕННЫЕ ИЗМЕНЕНИЯ - НЕ ГОТОВЫ К КОММИТУ
        System.out.println("Дополнительная отладочная информация");
        System.out.println("Температура кипения воды: " + celsiusToFahrenheit(100) + "°F");
    }

    public static double celsiusToFahrenheit(double celsius) {
        return celsius * 9/5 + 32;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }
}