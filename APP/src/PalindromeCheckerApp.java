public class UseCase3PalindromeCheckerApp {

    public static void main(String[] args) {
        // Original string to check
        String original = "racecar";

        // Reverse string using loop
        String reversed = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i); // String concatenation
        }

        // Compare original and reversed
        if (original.equals(reversed)) { // equals() checks content
            System.out.println(original + " is a palindrome.");
        } else {
            System.out.println(original + " is not a palindrome.");
        }
    }
}