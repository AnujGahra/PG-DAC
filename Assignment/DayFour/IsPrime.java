// 5. Write a program to check if a given number is prime.

import java.util.Scanner;
class IsPrime {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Welcome to check a Number is Prime or Not.");
		System.out.print("Enter a Number: ");
		int num = scanner.nextInt();

		boolean isPrime = true;
		for(int i = 2; i<=num/2; i++){
			if(num % i == 0){
				isPrime = false;
				break;
			}
		}
		if(isPrime) {
			System.out.println("Your Number is Prime");
		} else {
			System.out.println("Your Number is Not Prime");
		}
	}
}