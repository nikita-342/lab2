public class Calculator {
    public static void main(String[] args) {
        System.err.println("КАЛЬКУЛЯТОР - ОСНОВНАЯ ВЕТКА");
        System.err.println("2 + 3" + " результат: " + add(2, 3));
        System.err.println("10 - 4" + " результат: " + subtract(10, 4));
        System.err.println("5 * 4" + " результат: " + multiply(5, 4));
        System.err.println("8 / 2" + " результат: " + divide(8, 2));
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
            System.err.println("Ошибка: деление на ноль!");
            return 0;
        }
        return (double) a / b;
    }
}