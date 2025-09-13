// 14. Write a program to find the greatest common divisor (GCD) of two numbers.

import java.util.Scanner;

class GCDNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" *** Welcome to GCD *** ");

        System.out.print("Enter the first number: ");
        int first = sc.nextInt();

        System.out.print("Enter the second number: ");
        int second = sc.nextInt();

        int min = first < second ? first : second;  // start from the smaller number

        for (int i = min; i >= 1; i--) {
            if (first % i == 0 && second % i == 0) {
                System.out.printf("The GCD of %d and %d is %d%n", first, second, i);
                break;
            }
        }

        sc.close();
    }
}
