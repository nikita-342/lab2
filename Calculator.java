public class Calculator {
    public static void main(String[] args) {
        System.out.println("КАЛЬКУЛЯТОР - УЛУЧШЕННАЯ ВЕРСИЯ");
        System.out.println("2 + 3 = " + add(2, 3));
        System.out.println("10 - 4 = " + subtract(10, 4));
        System.out.println("5 * 4 = " + multiply(5, 4));
        System.out.println("8 / 2 = " + divide(8, 2));
    }

    public static int add(int a, int b) {
        System.out.println("Сложение чисел: " + a + " + " + b);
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