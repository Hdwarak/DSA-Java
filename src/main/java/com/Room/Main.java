package com.Room;

public class Main {
    public static void main(String[] args) {
        ValidPalindrome checker = new ValidPalindrome();

        // Test cases
        String[] tests = {
                "A man, a plan, a canal: Panama",
                "racecar",
                "No lemon, no melon",
                "Hello, World!",
                "",
                "12321",
                "Not a palindrome"
        };

        for (String s : tests) {
            boolean result = checker.isPalindrome(s);
            System.out.println("\"" + s + "\" -> " + result);
        }
    }
}
