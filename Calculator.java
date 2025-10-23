public class Calculator {
    public static void main(String[] args) {
        System.out.print("КАЛЬКУЛЯТОР - ОСНОВНАЯ ВЕТКА");
        System.out.print("2 + 3 = " + add(2, 3));
        System.out.print("10 - 4 = " + subtract(10, 4));
        System.out.print("5 * 4 = " + multiply(5, 4));
        System.out.print("8 / 2 = " + divide(8, 2));
    }

    public static int add(int a, int b) {
        System.out.print("Сложение чисел: " + a + " + " + b);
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
            System.out.print("Ошибка: деление на ноль!");
            return 0;
        }
        return (double) a / b;
    }
}