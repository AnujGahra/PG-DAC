// 17. Write a program to calculate the average of a list of numbers.

import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers do you want to enter? ");
        int count = sc.nextInt();

        if (count <= 0) {
            System.out.println("Please enter a positive count.");
            return;
        }

        double sum = 0;

                for (int i = 1; i <= count; i++) {
        	System.out.print("Enter " + i + " numbers: ");
            double num = sc.nextDouble();
            sum += num;
        }

        double average = sum / count;
        System.out.println("Average of the numbers is: " + average);

            }
}
