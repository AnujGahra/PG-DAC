class SumOfSquare23{
	public static void main(String[] args) {
		System.out.println("Welcome to Calculate Sum of Squares of numbers from 1 TO 10.");

		int sum = 0;
		// int product = 1;
		for(int n=1; n<=10; n++){
			sum += n*n;
		}
		System.out.println("Sum of Square of number from 1 To 10 is: " + sum);
	}
}