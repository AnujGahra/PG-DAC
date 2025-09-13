// Write a program to check if a given number is a palindrome.

import java.util.Scanner;
class PalindromeNum{
	public static void main(String[] args) {
		System.out.println("Welcome to Check Palindrome Number");
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the Digits: ");
		int num = scanner.nextInt();
		int numCopy = num;
		int reverse = palindrome(num);
		if(reverse == numCopy){
			System.out.println("Your Number is Palindrome");
		} else {
			System.out.println("Your Number is not Palindrome");
		}

	}

	public static int palindrome(int num) {
		int reverse = 0;
		while (num > 0) {
            int lastDigit = num % 10;  
            reverse = reverse * 10 + lastDigit;    
            num /= 10;             
        }
        return reverse;

	}
}