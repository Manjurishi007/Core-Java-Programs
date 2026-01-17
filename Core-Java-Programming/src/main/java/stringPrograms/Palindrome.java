package stringPrograms;

public class Palindrome {

    public static void main(String[] args) {
        palindromeChecker("malayalama");
    }

    public static void palindromeChecker(String str) {
        boolean isPalindrome = true;
        int start = 0;
        int end = str.length() - 1;

        for (int i = start; i < str.length(); i++) {
            if (str.charAt(start) != str.charAt(end)) {
                isPalindrome = false;
            }
            start++;
            end--;
        }
        if (isPalindrome) {
            System.out.println("the word is palindrome");
        } else {
            System.out.println("the  word is not in palindrome");
        }
    }
}
