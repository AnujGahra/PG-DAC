import java.util.Scanner;
 
class LCM {
	public static void main(String[] args) {
		System.out.println("Welcome to LCM");

		Scanner sc = new Scanner(System.in);
		System.out.print("Please Enter the first Number: ");
		int first = sc.nextInt();
		System.out.print("Please Enter the second Number: ");
		int second = sc.nextInt();

		int lcm = lcm(first, second);
		System.out.println("LCM of the two number is: " + lcm);

	}

	public static int lcm(int first, int second) {
		int i = 1;
		while(true) {
			int factor = first * i;
			if(factor % second == 0) {
				return factor;
			}
			i++;
		}
			}


}