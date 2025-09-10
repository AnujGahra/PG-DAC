class LargestOfThreeNum {
	public static void main(String[] args) {
		System.out.println("Welcome to find the Largest Of Three Number.");

		if (args.length < 2) {
            System.out.println("Please provide a Three number as a command line argument.");
            return;
        }

		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		int c = Integer.parseInt(args[2]);


		if(a > b && a > c) {
			System.out.println(a + " is Largest Number.");
		} else if (b > a && b > c) {
			System.out.println(b + " is Largest Number.");
		} else {
			System.out.println(c + " is Largest Number.");
		}
	}
}