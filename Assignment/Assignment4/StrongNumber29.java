import java.util.Scanner;

class StrongNumber29{

	public static int factorial(int n) {
		if(n == 0 || n == 1){
			return 1;
		} else {
			return n * factorial(n-1);
		}
	}

	public static boolean isStrong(int number) {
		int originalNumber = number;
		int sumOfFactorials = 0;

		while(number>0){
			int digit = number%10;
			sumOfFactorials += factorial(digit);
			number/=10;
		}
		return sumOfFactorials == originalNumber;
	}
	public static void main(String[] args) {
		System.out.println("Welcome to check a given number is strong number or not.");
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a Number: ");
		int num = scanner.nextInt();

		if(isStrong(num)) {
			System.out.println(num + " is a strong number.");
		} else {
			System.out.println(num + " is not a strong number.");
		}


	}
}