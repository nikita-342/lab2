public class Calculator {
    public static void main(String[] args) {
        System.out.println("=== УЛУЧШЕННЫЙ КАЛЬКУЛЯТОР ===");
        System.out.println("2 + 3 = " + add(2, 3));
        System.out.println("10 - 4 = " + subtract(10, 4));
        System.out.println("5 * 4 = " + multiply(5, 4));
        System.out.println("8 / 2 = " + divide(8, 2));
    }

    public static int add(int a, int b) {
        System.out.print("Сложение: " + a + " + " + b);
        int result = a + b;
        System.out.println(" = " + result);
        return result;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double divide(int a, int b) {
        if (b == 0) {
            System.err.println("ОШИБКА: Деление на ноль!");
            return 0;
        }
        return (double) a / b;
    }
}