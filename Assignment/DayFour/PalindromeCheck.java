// 15. Write a program to check if a given string is a palindrome.

import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        if (str.length() < 1) {
            System.out.println("Please enter a string.");
            
            return;                     
        }

        // Reverse the string
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        // Compare original and reversed
        if (str.equals(rev)) {
            System.out.println(str + " is a palindrome string.");
        } else {
            System.out.println(str + " is not a palindrome string.");
        }

        
    }
}
