public class Parameter {
	public static void main(String[] args) {
		int num = sumTwoNumbers(4, 7); // argument
		System.out.println(num);
	}


	public static int sumTwoNumbers(int first, int second) { // parameter
		int sum = first + second;
		return sum;
	}
}