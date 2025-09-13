// 21. Write a program to print the factorial of numbers from 1 to 10.

public class Factorial1To10 {
    public static void main(String[] args) {
        for (int n = 1; n <= 10; n++) {
            long fact = 1;                 // use long for larger values
            for (int i = 1; i <= n; i++) {
                fact = fact * i;
            }
            System.out.println("Factorial of " + n + " is: " + fact);
        }
    }
}
