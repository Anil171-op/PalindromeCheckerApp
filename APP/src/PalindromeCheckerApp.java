public class UseCase2PalindromeCheckerApp {

    public static void main(String[] args) {
        // Hardcoded string
        String word = "madam";

        // Flag to track if palindrome
        boolean isPalindrome = true;

        // Loop to compare characters from start and end
        for (int i = 0; i < word.length() / 2; i++) {
            if (word.charAt(i) != word.charAt(word.length() - 1 - i)) {
                isPalindrome = false;
                break; // No need to check further
            }
        }

        // Print result
        if (isPalindrome) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
    }
}