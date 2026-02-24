public class UseCase4PalindromeCheckerApp {

    public static void main(String[] args) {
        // Hardcoded string to check
        String word = "level";

        // Convert string to character array (char[])
        char[] chars = word.toCharArray();

        // Two-pointer approach
        int start = 0;
        int end = chars.length - 1;
        boolean isPalindrome = true;

        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break; // No need to check further
            }
            start++;
            end--;
        }

        // Print result
        if (isPalindrome) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
    }
}