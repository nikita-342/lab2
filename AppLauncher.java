public class AppLauncher {
    public static void main(String[] args) {
        System.out.println("=== ЗАПУСК ПРИЛОЖЕНИЙ ===");

        // Запуск калькулятора
        System.out.println("\n1. Калькулятор:");
        Calculator.main(new String[]{});

        // Запуск проверки палиндрома
        System.out.println("\n2. Проверка палиндрома:");
        PalindromeChecker.main(new String[]{});

        // Запуск проверки чётности
        System.out.println("\n3. Проверка чётности:");
        EvenOddChecker.main(new String[]{});

        // Запуск конвертера температур
        System.out.println("\n4. Конвертер температур:");
        TemperatureConverter.main(new String[]{});
    }
}