import java.util.Scanner;

class SumOddNumber{
	public static void main(String[] args) {
		System.out.println("Welcome to Sum of Odd Number");
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();
		int sum = 0;

		for(int i = 1; i<= n; i+=2) {
			sum += i;
		}
		System.out.println("The sum of n number is " + sum);
	}
}