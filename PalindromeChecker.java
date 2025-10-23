public class PalindromeChecker {
    public static void main(String[] args) {
        String word = "топот";
        System.out.println("Слово '" + word + "' является палиндромом: " + isPalindrome(word));
    }

    public static boolean isPalindrome(String word) {
        String reversed = new StringBuilder(word).reverse().toString();
        return word.equals(reversed);
    }

    public static boolean isPalindrome(String word) {
        String cleanWord = word.toLowerCase();
        String reversed = new StringBuilder(cleanWord).reverse().toString();
        return cleanWord.equals(reversed);
    }
}