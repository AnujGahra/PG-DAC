import java.util.Scanner;

class SumOfDigit {
	public static void main(String[] args) {
		System.out.println("Welcome to Sum of digits");

		Scanner sc = new Scanner(System.in);
		System.out.print("Please Enter the Number: ");
		int num = sc.nextInt();
		int result = sumOfDigit(num);
		System.out.println("The sum of all digits is: " + result);
	}

	public static int sumOfDigit(int num) {
		int sum = 0;
		while(num > 0) {
			sum += num % 10;
			num /= 10;
		}
		return sum;

	}
}