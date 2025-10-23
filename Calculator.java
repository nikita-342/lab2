public class Calculator {
    public static void main(String[] args) {
        System.out.println("🚀 КАЛЬКУЛЯТОР ЗАПУЩЕН");
        System.out.println("======================");

        // Демонстрация работы
        int a = 10, b = 3;
        System.out.println(a + " + " + b + " = " + add(a, b));
        System.out.println(a + " - " + b + " = " + subtract(a, b));
        System.out.println(a + " * " + b + " = " + multiply(a, b));
        System.out.println(a + " / " + b + " = " + divide(a, b));

        System.out.println("======================");
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Ошибка: деление на ноль!");
            return 0;
        }
        return (double) a / b;
    }
}