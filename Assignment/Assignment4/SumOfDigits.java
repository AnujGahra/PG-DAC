// 7. Write a program to calculate the sum of digits of a given number.

import java.util.Scanner;
class SumOfDigits {
	public static void main(String[] args) {
		System.out.println("Welcome to Find Sum of digits.");
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the Digits: ");
		int num = scanner.nextInt();
		System.out.println("Sum of all digits " + sum(num));


	}

	public static int sum(int num){
		int sum = 0;
		while (num > 0) {
            int digit = num % 10;  
            sum += digit;        
            num /= 10;             
        }
        return sum;
	}
}