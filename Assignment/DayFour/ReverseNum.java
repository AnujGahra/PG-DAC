// 12. Write a program to reverse a given number.

import java.util.Scanner;
class ReverseNum {
	public static void main(String[] args) {
		System.out.println("Welcome to print Reverse Number of a Given Number.");
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num = scanner.nextInt();
		System.out.println(num + " of reverse is " + reverseNum(num));
	}

	public static int reverseNum(int num) {
		int reverse = 0;
		while (num > 0) {
            int lastDigit = num % 10;  
            reverse = reverse * 10 + lastDigit;    
            num /= 10;             
        }
        return reverse;

	}
}