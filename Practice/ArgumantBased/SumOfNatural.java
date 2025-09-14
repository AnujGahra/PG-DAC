class SumOfNatural {
	public static void main(String[] args) {
		System.out.println("Welcome to Calculate the sum of the first n natural numbers.");

		if (args.length < 1) {
            System.out.println("Please provide a number as a command-line argument.");
            return;
        }

        int n = Integer.parseInt(args[0]);
        float sum = (n * (n + 1))/ 2;
        System.out.println("The Sum of " + n + " Natural number is " + sum);

	}
}