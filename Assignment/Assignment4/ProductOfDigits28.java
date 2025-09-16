import java.util.Scanner;

class ProductOfDigits28{
	public static void main(String[] args) {
		System.out.println("Welcome to Calculate to Product of Given Number.");
		Scanner scanner = new Scanner(System.in);
		System.out.print("Please, Enter a Number: ");
		int num = scanner.nextInt();
		System.out.println("The Product of Given Number is: " + productOfNumber(num));


	}

	public static int productOfNumber(int num) {
		int product = 1;
		int i = 1;
		while(num>0){
			product *= num%10;
			num /= 10;
			i++;
		}
		return product;
	}
}