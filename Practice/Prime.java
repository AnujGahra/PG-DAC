import java.util.Scanner;


class Prime {
	public static void main(String[] args) {
		System.out.println("Welcome to Prime number checker");
		Scanner sc = new Scanner(System.in);
		System.out.print("Please Enter the Number: ");
		int num = sc.nextInt();
		boolean isPrime = isPrime(num);
		if(isPrime) {
			System.out.println("Your number is Prime");
		} else {
			System.out.println("Your number is not prime");
		}

	}

	public static boolean isPrime(int num) {
		int i = 2;
		while ( i < num/2) {
			if(num % i == 0) {
				return false;
			}
			i++;
		}

		return true;
	}
}