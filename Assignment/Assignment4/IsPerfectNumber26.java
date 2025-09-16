import java.util.Scanner;

class IsPerfectNumber26 {
	public static void main(String[] args) {
		System.out.println("Welcome to check Number is PerfectNumber or not.");
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a Number: ");
		int num = scanner.nextInt();

		int sum = 0;
		for(int i = 1; i<num; i++){
			if(num%i == 0){
				sum += i;
			}
		}
		if(num == sum){
			System.out.println(num + " Number is a Perfect Number.");
		} else {
			System.out.println(num + " Number is not a Perfect Number.");
		}
	}
}