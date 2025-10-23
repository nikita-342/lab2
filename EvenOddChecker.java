public class EvenOddChecker {
    public static void main(String[] args) {
        int number = 7;
        checkEvenOdd(number);
    }

    public static void checkEvenOdd(int number) {
        if (number % 2 == 0) {
            System.out.println(number + " - чётное число");
        } else {
            System.out.println(number + " - нечётное число");
        }
    }

    public static void checkEvenOdd(int number) {
        if (number == 0) {
            System.out.println("Число равно нулю");
        } else if (number % 2 == 0) {
            System.out.println(number + " - чётное число");
        } else {
            System.out.println(number + " - нечётное число");
        }
    }
}