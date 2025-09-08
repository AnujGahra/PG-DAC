class ConvertDistance {
	public static void main(String[] args) {
		System.out.println("Welcome to Convert a distance from kilometers to miles.");

		if (args.length < 1) {
            System.out.println("Please provide the KIlometer as a command-line argument.");
            return;
        }

        float kilometers = Float.parseFloat(args[0]);
        float miles = kilometers * 0.621371f;

        System.out.println("The " + kilometers + " kilometers to miles is " + miles);

	}
}