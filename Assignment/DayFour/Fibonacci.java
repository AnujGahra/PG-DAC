// Write a program to print the Fibonacci series up to a given number of terms.

import java.util.Scanner;
class Fibonacci{
	public static void main(String[] args) {
		System.out.println("Welcome to fibonacci Series.");
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the no of terms needed: ");
		int terms = scanner.nextInt();

		for(int i =0; i<terms; i++) {
        System.out.print( fibonacci(i) + " ");   
         }

	}

	public static int fibonacci(int pos) {
		if(pos <= 1) {
        return pos;
    }
    int current = fibonacci(pos - 1) + fibonacci(pos - 2);
    return current;

	}
}