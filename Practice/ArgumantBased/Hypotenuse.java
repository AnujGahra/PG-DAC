class Hypotenuse{
	public static void main(String[] args) {
		System.out.println("Compute the hypotenuse of a right triangle using the Pythagorean theorem.");

		if (args.length < 2) {
            System.out.println("Please provide both sides (a and b) as command-line arguments.");
            return;
        }

        double a = Double.parseDouble(args[0]);
        double b = Double.parseDouble(args[1]);

        double c = Math.sqrt((a * a) + (b * b));

        System.out.println("The hypotenuse (c) is: " + c);
	}
}