// 4. Write a program to find the factorial of a given number.

import java.util.Scanner;

public class Factorial {

    // Recursive method
    static long factorial(int n) {
        if (n <= 1) {               // base case
            return 1;
        } else {
            return n * factorial(n - 1);  // recursive call
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long result = factorial(num);
            System.out.println("Factorial of " + num + " is: " + result);
        }
        sc.close();
    }
}
