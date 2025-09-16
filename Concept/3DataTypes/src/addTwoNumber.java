import java.util.Scanner;

public class addTwoNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Calculator");
        System.out.print("Please enter First number: ");
        int num1 = input.nextInt();
        System.out.print("Please enter Second number: ");
        int num2 = input.nextInt();
        int result = num1 + num2;
        System.out.println("The sum of Two Number is: " + result);
    }
}
