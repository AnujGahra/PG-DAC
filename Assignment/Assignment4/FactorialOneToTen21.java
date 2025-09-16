class FactorialOneToTen21{
	public static void main(String[] args) {
		System.out.println("Welcome to Print 1 to 10 factorial");

			for(int n = 1; n<=10; n++){
				long fact = 1;
				for(int i = 1; i<=n; i++){
					fact *= i;
				}
				System.out.println("factorial of " + n + ": " + fact );
			}
	}
}