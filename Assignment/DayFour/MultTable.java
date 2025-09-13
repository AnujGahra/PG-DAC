import java.util.Scanner;

class MultTable{
	public static void main(String[] args) {
		System.out.println("*** Print Multiplication Table of Given Number ***");
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = scanner.nextInt();

		for(int i = 1; i<= 10; i++){
			System.out.println(n + " * " + i +" = " + n*i );
		}
	}
}