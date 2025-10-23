public class Calculator {
    public static void main(String[] args) {
        System.out.println("КАЛЬКУЛЯТОР - ОСНОВНАЯ ВЕТКА");
        System.out.println("2 + 3 = " + add(2, 3));
        System.out.println("10 - 4 = " + subtract(10, 4));
    }

    public static int add(int a, int b) {
        System.out.println("Сложение чисел: " + a + " + " + b);
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }
}