public class Calculator {
    public static void main(String[] args) {
        // ОБЪЕДИНЁННАЯ ВЕРСИЯ: поддерживаем оба сценария
        if (args.length == 2) {
            // Используем аргументы командной строки
            try {
                int a = Integer.parseInt(args[0]);
                int b = Integer.parseInt(args[1]);
                System.out.println("Режим аргументов:");
                System.out.println(a + " + " + b + " = " + add(a, b));
                System.out.println(a + " - " + b + " = " + subtract(a, b));
                System.out.println(a + " * " + b + " = " + multiply(a, b));
                System.out.println(a + " / " + b + " = " + divide(a, b));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: аргументы должны быть числами");
            }
        } else {
            // Демонстрационный режим
            System.out.println("Демонстрационный режим калькулятора:");
            System.out.println("2 + 3 = " + add(2, 3));
            System.out.println("10 - 4 = " + subtract(10, 4));
            System.out.println("5 * 4 = " + multiply(5, 4));
            System.out.println("8 / 2 = " + divide(8, 2));
        }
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