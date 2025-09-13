// Write a program to check if a given number is Armstrong.


import java.util.Scanner;

public class ArmstrongNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int count = String.valueOf(Math.abs(num)).length(); // number of digits
        int sum = 0;
        int n = Math.abs(num);

        while (n > 0) {
            int digit = n % 10;
            sum += Math.pow(digit, count);
            n /= 10;
        }

        if (sum == original) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is NOT an Armstrong number.");
        }
    }
}
